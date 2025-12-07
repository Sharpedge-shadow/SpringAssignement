package com.assignment.implementation;

import com.assignment.interfaces.Tyres;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class MRFTyres implements Tyres {
    @Override
    public String rotate() {
        return "Vehicle moving with MRF tyres";
    }
}
