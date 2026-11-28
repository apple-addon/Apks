package com.google.android.exoplayer2.drm;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements com.google.android.exoplayer2.drm.ExoMediaDrm.Provider {
    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm.Provider
    public final com.google.android.exoplayer2.drm.ExoMediaDrm acquireExoMediaDrm(java.util.UUID r1) {
            r0 = this;
            com.google.android.exoplayer2.drm.ExoMediaDrm r0 = com.google.android.exoplayer2.drm.FrameworkMediaDrm.a(r1)
            return r0
    }
}
