package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.ExoMediaCrypto;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class DummyExoMediaDrm<T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> implements com.google.android.exoplayer2.drm.ExoMediaDrm<T> {
    public DummyExoMediaDrm() {
            r0 = this;
            r0.<init>()
            return
    }

    public static <T extends com.google.android.exoplayer2.drm.ExoMediaCrypto> com.google.android.exoplayer2.drm.DummyExoMediaDrm<T> getInstance() {
            com.google.android.exoplayer2.drm.DummyExoMediaDrm r0 = new com.google.android.exoplayer2.drm.DummyExoMediaDrm
            r0.<init>()
            return r0
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public void acquire() {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public void closeSession(byte[] r1) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public T createMediaCrypto(byte[] r1) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public java.lang.Class<T> getExoMediaCryptoType() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public com.google.android.exoplayer2.drm.ExoMediaDrm.KeyRequest getKeyRequest(byte[] r1, java.util.List<com.google.android.exoplayer2.drm.DrmInitData.SchemeData> r2, int r3, java.util.HashMap<java.lang.String, java.lang.String> r4) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public android.os.PersistableBundle getMetrics() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public byte[] getPropertyByteArray(java.lang.String r1) {
            r0 = this;
            byte[] r0 = com.google.android.exoplayer2.util.Util.EMPTY_BYTE_ARRAY
            return r0
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public java.lang.String getPropertyString(java.lang.String r1) {
            r0 = this;
            java.lang.String r0 = ""
            return r0
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public com.google.android.exoplayer2.drm.ExoMediaDrm.ProvisionRequest getProvisionRequest() {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public byte[] openSession() throws android.media.MediaDrmException {
            r1 = this;
            android.media.MediaDrmException r1 = new android.media.MediaDrmException
            java.lang.String r0 = "Attempting to open a session using a dummy ExoMediaDrm."
            r1.<init>(r0)
            throw r1
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public byte[] provideKeyResponse(byte[] r1, byte[] r2) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public void provideProvisionResponse(byte[] r1) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public java.util.Map<java.lang.String, java.lang.String> queryKeyStatus(byte[] r1) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public void release() {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public void restoreKeys(byte[] r1, byte[] r2) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public void setOnEventListener(com.google.android.exoplayer2.drm.ExoMediaDrm.OnEventListener<? super T> r1) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public void setOnKeyStatusChangeListener(com.google.android.exoplayer2.drm.ExoMediaDrm.OnKeyStatusChangeListener<? super T> r1) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public void setPropertyByteArray(java.lang.String r1, byte[] r2) {
            r0 = this;
            return
    }

    @Override // com.google.android.exoplayer2.drm.ExoMediaDrm
    public void setPropertyString(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            return
    }
}
