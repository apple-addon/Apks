package com.google.android.exoplayer2.extractor.flv;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
abstract class TagPayloadReader {
    protected final com.google.android.exoplayer2.extractor.TrackOutput output;

    /* JADX INFO: compiled from: MusicApp */
    public static final class UnsupportedFormatException extends com.google.android.exoplayer2.ParserException {
        public UnsupportedFormatException(java.lang.String r1) {
                r0 = this;
                r0.<init>(r1)
                return
        }
    }

    public TagPayloadReader(com.google.android.exoplayer2.extractor.TrackOutput r1) {
            r0 = this;
            r0.<init>()
            r0.output = r1
            return
    }

    public final boolean consume(com.google.android.exoplayer2.util.ParsableByteArray r2, long r3) throws com.google.android.exoplayer2.ParserException {
            r1 = this;
            boolean r0 = r1.parseHeader(r2)
            if (r0 == 0) goto Le
            boolean r1 = r1.parsePayload(r2, r3)
            if (r1 == 0) goto Le
            r1 = 1
            return r1
        Le:
            r1 = 0
            return r1
    }

    public abstract boolean parseHeader(com.google.android.exoplayer2.util.ParsableByteArray r1) throws com.google.android.exoplayer2.ParserException;

    public abstract boolean parsePayload(com.google.android.exoplayer2.util.ParsableByteArray r1, long r2) throws com.google.android.exoplayer2.ParserException;

    public abstract void seek();
}
