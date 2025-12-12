package com.blog.entity.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

// Auto generate by mybatis-flex, do not modify it.
public class PhotoTableDef extends TableDef {

    public static final PhotoTableDef PHOTO = new PhotoTableDef();

    public final QueryColumn ID = new QueryColumn(this, "id");

    public final QueryColumn TITLE = new QueryColumn(this, "title");

    public final QueryColumn IMG_URL = new QueryColumn(this, "img_url");

    /**
     * 所有字段。
     */
    public final QueryColumn ALL_COLUMNS = new QueryColumn(this, "*");

    /**
     * 默认字段，不包含逻辑删除或者 large 等字段。
     */
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{ID, TITLE, IMG_URL};

    public PhotoTableDef() {
        super("", "photos");
    }

    private PhotoTableDef(String schema, String name, String alisa) {
        super(schema, name, alisa);
    }

    public PhotoTableDef as(String alias) {
        String key = getNameWithSchema() + "." + alias;
        return getCache(key, k -> new PhotoTableDef("", "photos", alias));
    }

}
