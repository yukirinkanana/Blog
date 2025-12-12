package com.blog.service.impl;

import com.blog.dto.MessageDTO;
import com.blog.entity.Message;
import com.blog.entity.table.MessageTableDef;
import com.blog.entity.table.UserTableDef;
import com.blog.mapper.MessageMapper;
import com.blog.service.MessageService;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MessageServiceImpl implements MessageService {

    @Autowired
    private MessageMapper messageMapper;

    @Autowired
    private com.blog.mapper.AboutMapper aboutMapper;

    @Override
    public Page<MessageDTO> getMessagePage(int pageNumber, int pageSize) {
        QueryWrapper queryWrapper = QueryWrapper.create()
                .select(MessageTableDef.MESSAGE.ALL_COLUMNS, UserTableDef.USER.USERNAME)
                .from(MessageTableDef.MESSAGE)
                .leftJoin(UserTableDef.USER).on(MessageTableDef.MESSAGE.USER_ID.eq(UserTableDef.USER.ID))
                .orderBy(MessageTableDef.MESSAGE.CREATE_TIME.desc());

        Page<MessageDTO> dtoPage = messageMapper.paginateAs(pageNumber, pageSize, queryWrapper, MessageDTO.class);
        return dtoPage;
    }

    @Override
    public Page<MessageDTO> getMessagePageSorted(int pageNumber, int pageSize) {
        QueryWrapper queryWrapper = QueryWrapper.create()
                .select(MessageTableDef.MESSAGE.ALL_COLUMNS, UserTableDef.USER.USERNAME)
                .from(MessageTableDef.MESSAGE)
                .leftJoin(UserTableDef.USER).on(MessageTableDef.MESSAGE.USER_ID.eq(UserTableDef.USER.ID))
                .orderBy(MessageTableDef.MESSAGE.IS_PINNED.desc())
                .orderBy(MessageTableDef.MESSAGE.CREATE_TIME.desc());

        Page<MessageDTO> dtoPage = messageMapper.paginateAs(pageNumber, pageSize, queryWrapper, MessageDTO.class);

        String adminName = "管理员";
        com.blog.entity.About about = aboutMapper.selectOneById(1L);
        if (about != null && about.getName() != null) {
            adminName = about.getName();
        }

        if (dtoPage != null && dtoPage.getRecords() != null) {
            for (MessageDTO dto : dtoPage.getRecords()) {
                if (dto.getUserId() != null && dto.getUserId() == 0L) {
                    dto.setUserName(adminName);
                }
            }
        }

        return dtoPage;
    }

    @Override
    public boolean saveMessage(Message message) {
        java.util.List<Message> allMessages = messageMapper.selectAll();
        java.util.Set<Integer> existingIds = allMessages.stream()
                .map(Message::getId)
                .collect(java.util.stream.Collectors.toSet());
        int newId = 1;
        while (existingIds.contains(newId)) {
            newId++;
        }
        message.setId(newId);

        return messageMapper.insertWithPk(message) > 0;
    }

    @Override
    public Message getMessageById(Integer id) {
        return messageMapper.selectOneById(id);
    }

    @Override
    @org.springframework.transaction.annotation.Transactional(rollbackFor = Exception.class)
    public boolean deleteMessage(Integer id) {
        boolean result = messageMapper.deleteById(id) > 0;
        if (result) {
            com.mybatisflex.core.row.Db.updateBySql("UPDATE message SET id = id - 1 WHERE id > ?", id);
        }
        return result;
    }

    @Override
    public boolean updateMessage(Message message) {
        return messageMapper.update(message) > 0;
    }

    @Override
    public long count() {
        return messageMapper.selectCountByQuery(QueryWrapper.create());
    }
}
