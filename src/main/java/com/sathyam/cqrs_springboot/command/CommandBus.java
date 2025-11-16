package com.sathyam.cqrs_springboot.command;

public interface CommandBus {
    <C extends Command> void dispatch(C command);
}