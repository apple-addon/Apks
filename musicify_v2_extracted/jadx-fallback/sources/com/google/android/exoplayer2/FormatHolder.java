package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class FormatHolder {
    public com.google.android.exoplayer2.drm.DrmSession<?> drmSession;
    public com.google.android.exoplayer2.Format format;
    public boolean includesDrmSession;

    public FormatHolder() {
            r0 = this;
            r0.<init>()
            return
    }

    public void clear() {
            r1 = this;
            r0 = 0
            r1.includesDrmSession = r0
            r0 = 0
            r1.drmSession = r0
            r1.format = r0
            return
    }
}
