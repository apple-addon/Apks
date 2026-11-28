package androidx.media3.exoplayer.drm;

import C3.d0;
import android.media.MediaDrmException;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n implements p {
    @Override // androidx.media3.exoplayer.drm.p
    public final byte[] d() {
        return d0.f1725f;
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final int f() {
        return 1;
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final String getPropertyString(String str) {
        return "";
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final p.b getProvisionRequest() {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final H3.b h(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final boolean j(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final byte[] openSession() throws MediaDrmException {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final void provideProvisionResponse(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final Map<String, String> queryKeyStatus(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final void restoreKeys(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final void release() {
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final void a(byte[] bArr) {
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final void closeSession(byte[] bArr) {
    }

    @Override // androidx.media3.exoplayer.drm.p
    public final void e(b.a aVar) {
    }
}
