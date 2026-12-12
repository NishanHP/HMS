package com.example.HMS;

import org.junit.jupiter.api.Test;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.modulith.docs.Documenter;

public class ModularityTests {

    ApplicationModules modules = ApplicationModules.of(HmsApplication.class);

    @Test
    void verifiesModularStructure(){
        modules.verify();
    }

    @Test
    void writeDocumentation(){
        new Documenter(modules).writeDocumentation();
    }
}
