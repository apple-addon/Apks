package androidx.media3.exoplayer.drm;

import android.media.MediaDrmException;
import java.util.Map;
import p047C3.C0519d0;
import p154H3.InterfaceC1886b;

/* JADX INFO: renamed from: androidx.media3.exoplayer.drm.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9215n implements InterfaceC9217p {
    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    /* JADX INFO: renamed from: d */
    public final byte[] mo12996d() {
        return C0519d0.f1718f;
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    /* JADX INFO: renamed from: f */
    public final int mo12998f() {
        return 1;
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    public final String getPropertyString(String str) {
        return "";
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    public final InterfaceC9217p.b getProvisionRequest() {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    /* JADX INFO: renamed from: h */
    public final InterfaceC1886b mo12999h(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    /* JADX INFO: renamed from: j */
    public final boolean mo13000j(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    public final byte[] openSession() throws MediaDrmException {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    public final byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    public final void provideProvisionResponse(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    public final Map<String, String> queryKeyStatus(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    public final void restoreKeys(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    public final void release() {
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    /* JADX INFO: renamed from: a */
    public final void mo12995a(byte[] bArr) {
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    public final void closeSession(byte[] bArr) {
    }

    @Override // androidx.media3.exoplayer.drm.InterfaceC9217p
    /* JADX INFO: renamed from: e */
    public final void mo12997e(C9203b.a aVar) {
    }
}
