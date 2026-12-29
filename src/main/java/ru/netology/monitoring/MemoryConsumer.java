package ru.netology.monitoring;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Удерживает выделенные массивы в памяти, чтобы сборщик мусора
 * не мог освободить их. Размер задаётся через MEMORY_LOAD_MB.
 */
@Component
public class MemoryConsumer {

    private final int memoryLoadMb;
    private final List<byte[]> memoryBlocks = new ArrayList<>();

    public MemoryConsumer(@Value("${app.memory-load-mb:500}") int memoryLoadMb) {
        this.memoryLoadMb = memoryLoadMb;
    }

    @PostConstruct
    public void consumeMemory() {
        for (int i = 0; i < memoryLoadMb; i++) {
            byte[] block = new byte[1024 * 1024];

            // Записываем данные в массив, чтобы реально занять память.
            for (int j = 0; j < block.length; j += 4096) {
                block[j] = 1;
            }

            // Сохраняем ссылку: массивы остаются в памяти.
            memoryBlocks.add(block);
        }

        System.out.println("Memory load allocated: " + memoryLoadMb + " MB");
    }
}
