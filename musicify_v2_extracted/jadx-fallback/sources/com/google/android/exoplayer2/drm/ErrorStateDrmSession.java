package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.ExoMediaCrypto;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class ErrorStateDrmSession<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> implements com.google.android.exoplayer2.drm.DrmSession<T> {
    private final com.google.android.exoplayer2.drm.DrmSession.DrmSessionException error;

    public ErrorStateDrmSession(com.google.android.exoplayer2.drm.DrmSession.DrmSessionException r1) {
            r0 = this;
            r0.<init>()
            java.lang.Object r1 = com.google.android.exoplayer2.util.Assertions.checkNotNull(r1)
            com.google.android.exoplayer2.drm.DrmSession$DrmSessionException r1 = (com.google.android.exoplayer2.drm.DrmSession.DrmSessionException) r1
            r0.error = r1
            return
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public void acquire() {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public com.google.android.exoplayer2.drm.DrmSession.DrmSessionException getError() {
            r0 = this;
            com.google.android.exoplayer2.drm.DrmSession$DrmSessionException r0 = r0.error
            return r0
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public T getMediaCrypto() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public byte[] getOfflineLicenseKeySetId() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public int getState() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public boolean playClearSamplesWithoutKeys() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public java.util.Map<java.lang.String, java.lang.String> queryKeyStatus() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.drm.DrmSession
    public void release() {
            r0 = this;
            return
    }
}
