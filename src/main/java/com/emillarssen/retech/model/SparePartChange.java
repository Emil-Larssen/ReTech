package com.emillarssen.retech.model;

public record SparePartChange(
        Long sparePartId,
        int requiredQuantityChange,
        int consumedQuantityChange
) {}
