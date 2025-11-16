package com.sathyam.cqrs_springboot.command;

public interface CommandHandler<C extends Command> {
    void handle(C command);
}
