package main.java.com.bytestream.common.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@JsonIgnoreProperties(ignoreUnknown = true)
public record RenditionProfile(
        @NotBlank String name,
        @Min(2) int width,
        @Min(2) int height,
        @Min(64) int videoBitrateKbps,
        @Min(32) int audioKbps
) {}
