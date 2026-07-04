package org.tech.canal.listener;

import com.alibaba.otter.canal.client.CanalConnector;
import com.alibaba.otter.canal.client.CanalConnectors;
import com.alibaba.otter.canal.protocol.CanalEntry;
import com.alibaba.otter.canal.protocol.Message;
import org.tech.canal.config.CanalProperties;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.net.InetSocketAddress;
import java.util.List;

@Slf4j
@Component
public class CanalDataListener {

    private final CanalProperties canalProperties;
    private CanalConnector connector;
    private Thread canalThread;
    private volatile boolean running = true;

    public CanalDataListener(CanalProperties canalProperties) {
        this.canalProperties = canalProperties;
    }

    @PostConstruct
    public void start() {
        connector = CanalConnectors.newSingleConnector(
                new InetSocketAddress(canalProperties.getServer().split(":")[0],
                        Integer.parseInt(canalProperties.getServer().split(":")[1])),
                canalProperties.getDestination(),
                "",
                ""
        );
        connector.connect();
        connector.subscribe("example_db\\..*");
        connector.rollback();

        canalThread = new Thread(this::process, "Canal-Listener-Thread");
        canalThread.start();
        log.info("Canal listener started successfully");
    }

    @PreDestroy
    public void stop() {
        running = false;
        if (canalThread != null) {
            canalThread.interrupt();
        }
        if (connector != null) {
            connector.disconnect();
        }
        log.info("Canal listener stopped");
    }

    private void process() {
        while (running) {
            try {
                Message message = connector.getWithoutAck(100);
                long batchId = message.getId();
                int size = message.getEntries().size();

                if (batchId == -1 || size == 0) {
                    Thread.sleep(1000);
                    continue;
                }

                processEntries(message.getEntries());
                connector.ack(batchId);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            } catch (Exception e) {
                log.error("Canal process error", e);
                connector.rollback();
            }
        }
    }

    private void processEntries(List<CanalEntry.Entry> entries) {
        for (CanalEntry.Entry entry : entries) {
            if (entry.getEntryType() == CanalEntry.EntryType.TRANSACTIONBEGIN
                    || entry.getEntryType() == CanalEntry.EntryType.TRANSACTIONEND) {
                continue;
            }

            CanalEntry.RowChange rowChange;
            try {
                rowChange = CanalEntry.RowChange.parseFrom(entry.getStoreValue());
            } catch (Exception e) {
                log.error("Parse row change error", e);
                continue;
            }

            CanalEntry.EventType eventType = rowChange.getEventType();
            String tableName = entry.getHeader().getTableName();
            long executeTime = entry.getHeader().getExecuteTime();

            log.info("========== Canal Event ==========");
            log.info("Table: {}", tableName);
            log.info("Event Type: {}", eventType);
            log.info("Execute Time: {}", executeTime);

            for (CanalEntry.RowData rowData : rowChange.getRowDatasList()) {
                if (eventType == CanalEntry.EventType.DELETE) {
                    log.info("Deleted Data: {}", rowData.getBeforeColumnsList());
                } else if (eventType == CanalEntry.EventType.INSERT) {
                    log.info("Inserted Data: {}", rowData.getAfterColumnsList());
                } else if (eventType == CanalEntry.EventType.UPDATE) {
                    log.info("Before Update: {}", rowData.getBeforeColumnsList());
                    log.info("After Update: {}", rowData.getAfterColumnsList());
                }
            }
            log.info("==================================");
        }
    }
}