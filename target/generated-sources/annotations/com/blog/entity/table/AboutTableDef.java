package com.blog.entity.table;

import com.mybatisflex.core.query.QueryColumn;
import com.mybatisflex.core.table.TableDef;

// Auto generate by mybatis-flex, do not modify it.
public class AboutTableDef extends TableDef {

    public static final AboutTableDef ABOUT = new AboutTableDef();

    public final QueryColumn ID = new QueryColumn(this, "id");

    public final QueryColumn NAME = new QueryColumn(this, "name");

    public final QueryColumn EMAIL = new QueryColumn(this, "email");

    public final QueryColumn INTRO = new QueryColumn(this, "intro");

    public final QueryColumn TITLE = new QueryColumn(this, "title");

    public final QueryColumn YEARS = new QueryColumn(this, "years");

    public final QueryColumn PROJECTS = new QueryColumn(this, "projects");

    public final QueryColumn AVATAR_PATH = new QueryColumn(this, "avatar_path");

    public final QueryColumn CREATE_TIME = new QueryColumn(this, "create_time");

    public final QueryColumn UPDATE_TIME = new QueryColumn(this, "update_time");

    public final QueryColumn PROJECT_DESC = new QueryColumn(this, "project_desc");

    public final QueryColumn PROJECT_NAME = new QueryColumn(this, "project_name");

    public final QueryColumn PROJECT_ROLE = new QueryColumn(this, "project_role");

    public final QueryColumn HOME_PHOTO_IDS = new QueryColumn(this, "home_photo_ids");

    /**
     * 所有字段。
     */
    public final QueryColumn ALL_COLUMNS = new QueryColumn(this, "*");

    /**
     * 默认字段，不包含逻辑删除或者 large 等字段。
     */
    public final QueryColumn[] DEFAULT_COLUMNS = new QueryColumn[]{ID, NAME, EMAIL, INTRO, TITLE, YEARS, PROJECTS, AVATAR_PATH, CREATE_TIME, UPDATE_TIME, PROJECT_DESC, PROJECT_NAME, PROJECT_ROLE, HOME_PHOTO_IDS};

    public AboutTableDef() {
        super("", "about");
    }

    private AboutTableDef(String schema, String name, String alisa) {
        super(schema, name, alisa);
    }

    public AboutTableDef as(String alias) {
        String key = getNameWithSchema() + "." + alias;
        return getCache(key, k -> new AboutTableDef("", "about", alias));
    }

}
