package com.assignment.implementation;

import com.assignment.interfaces.Speakers;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class SonySpeakers implements Speakers {
    @Override
    public String makeSound() {
        return "Playing music with Sony Speakers";
    }
}
