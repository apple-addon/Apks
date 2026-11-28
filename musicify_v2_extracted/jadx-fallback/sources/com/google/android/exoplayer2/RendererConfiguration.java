package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RendererConfiguration {
    public static final com.google.android.exoplayer2.RendererConfiguration DEFAULT = null;
    public final int tunnelingAudioSessionId;

    static {
            com.google.android.exoplayer2.RendererConfiguration r0 = new com.google.android.exoplayer2.RendererConfiguration
            r1 = 0
            r0.<init>(r1)
            com.google.android.exoplayer2.RendererConfiguration.DEFAULT = r0
            return
    }

    public RendererConfiguration(int r1) {
            r0 = this;
            r0.<init>()
            r0.tunnelingAudioSessionId = r1
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L19
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<com.google.android.exoplayer2.RendererConfiguration> r3 = com.google.android.exoplayer2.RendererConfiguration.class
            if (r3 == r2) goto L10
            goto L19
        L10:
            com.google.android.exoplayer2.RendererConfiguration r5 = (com.google.android.exoplayer2.RendererConfiguration) r5
            int r4 = r4.tunnelingAudioSessionId
            int r5 = r5.tunnelingAudioSessionId
            if (r4 != r5) goto L19
            return r0
        L19:
            return r1
    }

    public int hashCode() {
            r0 = this;
            int r0 = r0.tunnelingAudioSessionId
            return r0
    }
}
