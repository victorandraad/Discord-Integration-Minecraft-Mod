package com.example.discordintegrationmod.performance;

import com.sun.management.OperatingSystemMXBean;

import java.io.File;
import java.lang.management.ManagementFactory;

public class ServerPerformanceService {

    public String checkServerStatus(){
        return this.getPerformanceReport();
    }

    private String getPerformanceReport() {
        Runtime runtime = Runtime.getRuntime();
        long maxMemory = runtime.maxMemory() / 1024 / 1024;
        long usedMemory = (runtime.totalMemory() - runtime.freeMemory()) / 1024 / 1024;

        OperatingSystemMXBean osBean = (OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();
        double cpuLoad = osBean.getCpuLoad() * 100;

        File disk = new File("."); // Referencia a pasta raiz do servidor
        long totalDisk = disk.getTotalSpace() / 1024 / 1024 / 1024; // Convertendo para GB
        long freeDisk = disk.getFreeSpace() / 1024 / 1024 / 1024;
        long usedDisk = totalDisk - freeDisk;

        double diskUsagePercent = ((double) usedDisk / totalDisk) * 100;

        return String.format(
            "🖥️ **Relatório de Desempenho:**\n" +
                "• **RAM:** %dMB / %dMB\n" +
                "• **CPU:** %.1f%%\n" +
                "• **Disco:** %dGB / %dGB (%.1f%% usado)",
            usedMemory, maxMemory, cpuLoad, usedDisk, totalDisk, diskUsagePercent
        );
    }
}
