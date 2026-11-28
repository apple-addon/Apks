package com.google.android.exoplayer2.extractor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
final class ExtractorUtil {
    private ExtractorUtil() {
            r0 = this;
            r0.<init>()
            return
    }

    public static int peekToLength(com.google.android.exoplayer2.extractor.ExtractorInput r3, byte[] r4, int r5, int r6) throws java.io.IOException, java.lang.InterruptedException {
            r0 = 0
        L1:
            if (r0 >= r6) goto L11
            int r1 = r5 + r0
            int r2 = r6 - r0
            int r1 = r3.peek(r4, r1, r2)
            r2 = -1
            if (r1 != r2) goto Lf
            goto L11
        Lf:
            int r0 = r0 + r1
            goto L1
        L11:
            return r0
    }
}
