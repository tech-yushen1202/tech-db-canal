package org.tech.canal.mq.dto;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class FlatMessage {
    private Long id;
    private String database;
    private String table;
    private String type;
    private List<Map<String, String>> data;
    private List<Map<String, String>> old;
    private Long es;
    private Long ts;
    private Long sqlType;
    private Long mysqlType;
    private String sql;
}