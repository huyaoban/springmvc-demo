package com.huyaoban.springmvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.huyaoban.springmvc.config.Constants;
import com.huyaoban.springmvc.config.Result;

@Controller
public class EchoController {

    @ResponseBody
    @RequestMapping(value = "/echo", method = RequestMethod.POST,
                    produces = "application/json")
    public Result<String> echo(
            @RequestParam(value = "input", required = true) String input) {
        return new Result<String>(Constants.SUCCESS, Constants.MSG_SUCCESS,
                "Hello LoopForge, " + input);
    }
}
