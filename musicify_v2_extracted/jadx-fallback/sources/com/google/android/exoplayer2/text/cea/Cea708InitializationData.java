package com.google.android.exoplayer2.text.cea;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Cea708InitializationData {
    public final boolean isWideAspectRatio;

    private Cea708InitializationData(java.util.List<byte[]> r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            java.lang.Object r2 = r2.get(r0)
            byte[] r2 = (byte[]) r2
            r2 = r2[r0]
            if (r2 == 0) goto Lf
            r0 = 1
        Lf:
            r1.isWideAspectRatio = r0
            return
    }

    public static java.util.List<byte[]> buildData(boolean r2) {
            byte r2 = (byte) r2
            r0 = 1
            byte[] r0 = new byte[r0]
            r1 = 0
            r0[r1] = r2
            java.util.List r2 = java.util.Collections.singletonList(r0)
            return r2
    }

    public static com.google.android.exoplayer2.text.cea.Cea708InitializationData fromData(java.util.List<byte[]> r1) {
            com.google.android.exoplayer2.text.cea.Cea708InitializationData r0 = new com.google.android.exoplayer2.text.cea.Cea708InitializationData
            r0.<init>(r1)
            return r0
    }
}
