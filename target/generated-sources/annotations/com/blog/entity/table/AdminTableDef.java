package com.blog.entity.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

// Auto generate by mybatis-flex, do not modify it.
public class AdminTableDef extends TableDef {

    public static final AdminTableDef ADMIN = new AdminTableDef();

    public final QueryColumn ID = new QueryColumn(this, "id");

    public final QueryColumn PASSWORD = new QueryColumn(this, "password");

    public final QueryColumn USERNAME = new QueryColumn(this, "username");

    public final QueryColumn CREATE_TIME = new QueryColumn(this, "create_time");

    /**
     * 所有字段。
     */
    public final QueryColumn ALL_COLUMNS = new QueryColumn(this, "*");

    /**
     * 默认字段，不包含逻辑删除或者 large 等字段。
     */
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{ID, PASSWORD, USERNAME, CREATE_TIME};

    public AdminTableDef() {
        super("", "admin");
    }

    private AdminTableDef(String schema, String name, String alisa) {
        super(schema, name, alisa);
    }

    public AdminTableDef as(String alias) {
        String key = getNameWithSchema() + "." + alias;
        return getCache(key, k -> new AdminTableDef("", "admin", alias));
    }

}
