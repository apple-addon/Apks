package com.google.android.exoplayer2.source.hls;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class SampleQueueMappingException extends java.io.IOException {
    public SampleQueueMappingException(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "Unable to bind a sample queue to TrackGroup with mime type "
            java.lang.String r1 = "."
            java.lang.String r3 = F9.j.c(r0, r3, r1)
            r2.<init>(r3)
            return
    }
}
