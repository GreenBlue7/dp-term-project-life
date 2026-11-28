package com.holub.life.command;

/**
 * An action run from a menu item, a button, or the player on each tick.
 * Unlike ActionListener it does not depend on Swing, so the same
 * command can also be run from a test.
 * Stateless commands are usually written as lambdas.
 *
 * <p>Pattern: Command. This is the command interface.
 */
@FunctionalInterface
public interface Command {
    void execute();
}
