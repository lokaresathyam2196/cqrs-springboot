package com.sathyam.cqrs_springboot.command;

import org.springframework.stereotype.Component;

import java.lang.reflect.ParameterizedType;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class RegistryCommandBus implements CommandBus {

    private final Map<Class<?>, CommandHandler<?>> handlers;

    public RegistryCommandBus(List<CommandHandler<?>> handlerList) {
        this.handlers = new HashMap<>();
        for (CommandHandler<?> handler : handlerList) {
            Class<?> commandType = resolveCommandType(handler);
            handlers.put(commandType, handler);
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public <C extends Command> void dispatch(C command) {
        CommandHandler<C> handler = (CommandHandler<C>) handlers.get(command.getClass());
        if (handler == null)
            throw new IllegalArgumentException("No handler for command: " + command.getClass());
        handler.handle(command);
    }

    private Class<?> resolveCommandType(CommandHandler<?> handler) {
        ParameterizedType type = (ParameterizedType) handler.getClass().getGenericInterfaces()[0];
        return (Class<?>) type.getActualTypeArguments()[0];
    }
}
