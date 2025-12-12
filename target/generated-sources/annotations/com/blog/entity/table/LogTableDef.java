package com.blog.entity.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

// Auto generate by mybatis-flex, do not modify it.
public class LogTableDef extends TableDef {

    public static final LogTableDef LOG = new LogTableDef();

    public final QueryColumn ID = new QueryColumn(this, "id");

    public final QueryColumn TIME = new QueryColumn(this, "time");

    public final QueryColumn TITLE = new QueryColumn(this, "title");

    public final QueryColumn CONTENT = new QueryColumn(this, "content");

    /**
     * 所有字段。
     */
    public final QueryColumn ALL_COLUMNS = new QueryColumn(this, "*");

    /**
     * 默认字段，不包含逻辑删除或者 large 等字段。
     */
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{ID, TIME, TITLE, CONTENT};

    public LogTableDef() {
        super("", "log");
    }

    private LogTableDef(String schema, String name, String alisa) {
        super(schema, name, alisa);
    }

    public LogTableDef as(String alias) {
        String key = getNameWithSchema() + "." + alias;
        return getCache(key, k -> new LogTableDef("", "log", alias));
    }

}
