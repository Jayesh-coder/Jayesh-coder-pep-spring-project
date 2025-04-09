package com.example.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Message;
import com.example.repository.AccountRepository;
import com.example.repository.MessageRepository;

@Service
public class MessageService {
    MessageRepository messageRepository;
    AccountRepository accountRepository;
    @Autowired
    public MessageService(MessageRepository messageRepository, AccountRepository accountRepository){
        this.messageRepository = messageRepository;
        this.accountRepository = accountRepository;
    }

    public Message createMessage(Message message){
        if(message.getMessageText().isBlank() || message.getMessageText().length() > 255) return null;
        if(accountRepository.existsById(message.getPostedBy())) return messageRepository.save(message);
        return null;
    }

    public List<Message> getAllMessages(){
        return messageRepository.findAll();
    }

    public Message getMessageById(int id){
        Optional<Message> foundMessage = messageRepository.findById(id);
        return foundMessage.orElse(null);
    }

    public boolean deleteMessage(int id){
        if(!messageRepository.existsById(id)) return false;
        messageRepository.deleteById(id);
        return true;
    }

    public boolean updateMessage(int id, Message message){
        Optional<Message> optionalMessage = messageRepository.findById(id);
        if(message.getMessageText().isBlank() || message.getMessageText().length() > 255) return false;
        if(optionalMessage.isPresent()){
            Message currentMessage = optionalMessage.get();
            currentMessage.setMessageText(message.getMessageText());
            messageRepository.save(currentMessage);
            return true;
        }
        return false;
    }

    public List<Message> getAllMessagesByAccountId(int accountId){
        List<Message> messageList = messageRepository.findAll();
        List<Message> res = new ArrayList<>();
        for(Message m: messageList){
            if(m.getPostedBy() == accountId){
                res.add(m);
            }
        }
        return res;
    }
}
