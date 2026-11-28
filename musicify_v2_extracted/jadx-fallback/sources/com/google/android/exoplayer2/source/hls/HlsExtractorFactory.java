package com.google.android.exoplayer2.source.hls;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface HlsExtractorFactory {
    public static final com.google.android.exoplayer2.source.hls.HlsExtractorFactory DEFAULT = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Result {
        public final com.google.android.exoplayer2.extractor.Extractor extractor;
        public final boolean isPackedAudioExtractor;
        public final boolean isReusable;

        public Result(com.google.android.exoplayer2.extractor.Extractor r1, boolean r2, boolean r3) {
                r0 = this;
                r0.<init>()
                r0.extractor = r1
                r0.isPackedAudioExtractor = r2
                r0.isReusable = r3
                return
        }
    }

    static {
            com.google.android.exoplayer2.source.hls.DefaultHlsExtractorFactory r0 = new com.google.android.exoplayer2.source.hls.DefaultHlsExtractorFactory
            r0.<init>()
            com.google.android.exoplayer2.source.hls.HlsExtractorFactory.DEFAULT = r0
            return
    }

    com.google.android.exoplayer2.source.hls.HlsExtractorFactory.Result createExtractor(com.google.android.exoplayer2.extractor.Extractor r1, android.net.Uri r2, com.google.android.exoplayer2.Format r3, java.util.List<com.google.android.exoplayer2.Format> r4, com.google.android.exoplayer2.util.TimestampAdjuster r5, java.util.Map<java.lang.String, java.util.List<java.lang.String>> r6, com.google.android.exoplayer2.extractor.ExtractorInput r7) throws java.lang.InterruptedException, java.io.IOException;
}
