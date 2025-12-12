package com.blog.service;

import com.blog.dto.MessageDTO;
import com.blog.entity.Message;
import com.mybatisflex.core.paginate.Page;

public interface MessageService {
    Page<MessageDTO> getMessagePage(int pageNumber, int pageSize);

    Page<MessageDTO> getMessagePageSorted(int pageNumber, int pageSize);

    boolean saveMessage(Message message);

    Message getMessageById(Integer id);

    boolean deleteMessage(Integer id);

    boolean updateMessage(Message message);

    long count();

}
