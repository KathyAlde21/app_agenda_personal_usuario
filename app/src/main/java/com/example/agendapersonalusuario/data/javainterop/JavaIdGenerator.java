package com.example.agendapersonalusuario.data.javainterop;

import org.jetbrains.annotations.NotNull;
import java.util.UUID;

public final class JavaIdGenerator {
    private JavaIdGenerator() {}

    @NotNull
    public static String newId() {
        // UUID v4; si prefieres sin guiones: replace("-", "")
        return UUID.randomUUID().toString();
    }
}
