package com.blog.entity.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

// Auto generate by mybatis-flex, do not modify it.
public class TechStackTableDef extends TableDef {

    public static final TechStackTableDef TECH_STACK = new TechStackTableDef();

    public final QueryColumn ID = new QueryColumn(this, "id");

    public final QueryColumn NAME = new QueryColumn(this, "name");

    public final QueryColumn SORT_ORDER = new QueryColumn(this, "sort_order");

    /**
     * 所有字段。
     */
    public final QueryColumn ALL_COLUMNS = new QueryColumn(this, "*");

    /**
     * 默认字段，不包含逻辑删除或者 large 等字段。
     */
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{ID, NAME, SORT_ORDER};

    public TechStackTableDef() {
        super("", "tech_stack");
    }

    private TechStackTableDef(String schema, String name, String alisa) {
        super(schema, name, alisa);
    }

    public TechStackTableDef as(String alias) {
        String key = getNameWithSchema() + "." + alias;
        return getCache(key, k -> new TechStackTableDef("", "tech_stack", alias));
    }

}
