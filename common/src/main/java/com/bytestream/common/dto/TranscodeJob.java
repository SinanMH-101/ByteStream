package main.java.com.bytestream.common.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.Instant;
import java.util.UUID;

@JsonIgnoreProperties(ignoreUnknown = true)
public record TranscodeJob(
        UUID jobId,
        UUID videoId,
        String originalKey,
        RenditionProfile profile,
        Instant enqueuedAt
) {}
