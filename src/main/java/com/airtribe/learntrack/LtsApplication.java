package com.airtribe.learntrack;

import com.airtribe.learntrack.Service.LtsService;
import com.airtribe.learntrack.exception.ExceptionHandler;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class LtsApplication {
    public static void main(String[] args) {
        System.out.println("Hello and welcome to LearnTrack!");
        LtsService ltsService = new LtsService();
        try {
            ltsService.start();
        } catch (Exception exception) {
            ExceptionHandler.handle(exception);
        }
    }
}