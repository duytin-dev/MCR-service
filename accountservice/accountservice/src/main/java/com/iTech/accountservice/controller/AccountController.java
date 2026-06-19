package com.iTech.accountservice.controller;

import java.util.Date;
import java.util.List;
import java.util.Optional;

import com.iTech.accountservice.client.NotificationService;
import com.iTech.accountservice.client.StatisticService;
import com.iTech.accountservice.dto.AccountDTO;
import com.iTech.accountservice.dto.MessageDTO;
import com.iTech.accountservice.dto.StatisticDTO;
import com.iTech.accountservice.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class AccountController {
    private final AccountService accountService;
    private final StatisticService statisticService;
    private final NotificationService notificationService;
    public AccountController(AccountService accountService,StatisticService statisticService,NotificationService notificationService){
        this.accountService = accountService;
        this.statisticService = statisticService;
        this.notificationService = notificationService;

    }

    // add new
    @PostMapping("/account")
    public AccountDTO addAccount(@RequestBody AccountDTO accountDTO) {
        accountService.add(accountDTO);
        statisticService.add(new StatisticDTO("Account " + accountDTO.getUsername()+ " is created", new Date()));
        MessageDTO msg = new MessageDTO();
        msg.setFrom("nduytin13112005@gmail.com");
        msg.setTo(accountDTO.getUsername());
        msg.setToName(accountDTO.getName());
        msg.setSubject("Welcome to my microservice !");
        msg.setContent("Hi ,I am test in fpt tele");

        notificationService.sendNotification(msg);
        return accountDTO;
    }

    // get all
    @GetMapping("/accounts")
    public List<AccountDTO> getAll() {
        return accountService.getAll();
    }

    @GetMapping("/account/{id}")
    public ResponseEntity<AccountDTO> get(@PathVariable(name = "id") Long id) {
        return Optional.of(new ResponseEntity<AccountDTO>(accountService.getOne(id), HttpStatus.OK))
                .orElse(new ResponseEntity<AccountDTO>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/account/{id}")
    public void delete(@PathVariable(name = "id") Long id) {
        accountService.delete(id);
    }

    @PutMapping("/account")
    public void update(@RequestBody AccountDTO accountDTO) {
        accountService.update(accountDTO);
    }
}
