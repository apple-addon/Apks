package androidx.media3.exoplayer.drm;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n implements androidx.media3.exoplayer.drm.p {
    @Override // androidx.media3.exoplayer.drm.p
    public final void a(byte[] r1) {
            r0 = this;
            return
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final void closeSession(byte[] r1) {
            r0 = this;
            return
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final byte[] d() {
            r0 = this;
            byte[] r0 = C3.d0.f1725f
            return r0
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final void e(androidx.media3.exoplayer.drm.b.a r1) {
            r0 = this;
            return
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final int f() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final java.lang.String getPropertyString(java.lang.String r1) {
            r0 = this;
            java.lang.String r0 = ""
            return r0
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final androidx.media3.exoplayer.drm.p.b getProvisionRequest() {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final H3.b h(byte[] r1) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final boolean j(java.lang.String r1, byte[] r2) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final byte[] openSession() throws android.media.MediaDrmException {
            r1 = this;
            android.media.MediaDrmException r1 = new android.media.MediaDrmException
            java.lang.String r0 = "Attempting to open a session using a dummy ExoMediaDrm."
            r1.<init>(r0)
            throw r1
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final byte[] provideKeyResponse(byte[] r1, byte[] r2) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final void provideProvisionResponse(byte[] r1) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final java.util.Map<java.lang.String, java.lang.String> queryKeyStatus(byte[] r1) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final void release() {
            r0 = this;
            return
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final void restoreKeys(byte[] r1, byte[] r2) {
            r0 = this;
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
    }
}
