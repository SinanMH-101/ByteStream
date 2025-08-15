package main.java.com.bytestream.common.dto;

public final class Profiles {
    private Profiles() {}
    public static final RenditionProfile HLS_1080P =
            new RenditionProfile("hls_1080p", 1920, 1080, 5000, 128);
    public static final RenditionProfile HLS_720P  =
            new RenditionProfile("hls_720p", 1280,  720, 2800, 128);
    public static final RenditionProfile HLS_480P  =
            new RenditionProfile("hls_480p",  854,  480, 1200,  96);
}
