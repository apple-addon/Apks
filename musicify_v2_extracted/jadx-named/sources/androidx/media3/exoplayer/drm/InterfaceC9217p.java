package androidx.media3.exoplayer.drm;

import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p154H3.InterfaceC1886b;
import p195J3.C2478R0;
import p987z3.C25737p;

/* JADX INFO: renamed from: androidx.media3.exoplayer.drm.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC9217p {

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final byte[] f32426a;

        /* JADX INFO: renamed from: b */
        public final String f32427b;

        /* JADX INFO: renamed from: c */
        public final int f32428c;

        /* JADX INFO: renamed from: d */
        public final List<C25737p.b> f32429d;

        public a() {
            throw null;
        }

        public a(int i10, String str, List list, byte[] bArr) {
            this.f32426a = bArr;
            this.f32427b = str;
            this.f32428c = i10;
            this.f32429d = list;
        }
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.p$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final byte[] f32430a;

        /* JADX INFO: renamed from: b */
        public final String f32431b;

        public b(byte[] bArr, String str) {
            this.f32430a = bArr;
            this.f32431b = str;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo12995a(byte[] bArr);

    /* JADX INFO: renamed from: b */
    default a mo13001b(byte[] bArr, byte[] bArr2, List<C25737p.b> list, int i10, HashMap<String, String> map) throws NotProvisionedException {
        return new a(Integer.MIN_VALUE, null, null, null);
    }

    void closeSession(byte[] bArr);

    /* JADX INFO: renamed from: d */
    byte[] mo12996d();

    /* JADX INFO: renamed from: e */
    void mo12997e(C9203b.a aVar);

    /* JADX INFO: renamed from: f */
    int mo12998f();

    /* JADX INFO: renamed from: g */
    default int mo13003g() {
        return 0;
    }

    String getPropertyString(String str);

    b getProvisionRequest();

    /* JADX INFO: renamed from: h */
    InterfaceC1886b mo12999h(byte[] bArr) throws MediaCryptoException;

    /* JADX INFO: renamed from: i */
    default int mo13004i() {
        return 0;
    }

    /* JADX INFO: renamed from: j */
    boolean mo13000j(String str, byte[] bArr);

    byte[] openSession() throws MediaDrmException;

    byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException;

    void provideProvisionResponse(byte[] bArr) throws DeniedByServerException;

    Map<String, String> queryKeyStatus(byte[] bArr);

    void release();

    void restoreKeys(byte[] bArr, byte[] bArr2);

    /* JADX INFO: renamed from: c */
    default void mo13002c(byte[] bArr, C2478R0 c2478r0) {
    }
}
