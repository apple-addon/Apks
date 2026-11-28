package androidx.media3.exoplayer.drm;

import J3.R0;
import android.media.DeniedByServerException;
import android.media.MediaCryptoException;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p509z3.C7053p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface p {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f31950a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f31951b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f31952c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<C7053p.b> f31953d;

        public a() {
            throw null;
        }

        public a(int i10, String str, List list, byte[] bArr) {
            this.f31950a = bArr;
            this.f31951b = str;
            this.f31952c = i10;
            this.f31953d = list;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f31954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f31955b;

        public b(byte[] bArr, String str) {
            this.f31954a = bArr;
            this.f31955b = str;
        }
    }

    void a(byte[] bArr);

    default a b(byte[] bArr, byte[] bArr2, List<C7053p.b> list, int i10, HashMap<String, String> map) throws NotProvisionedException {
        return new a(Integer.MIN_VALUE, null, null, null);
    }

    void closeSession(byte[] bArr);

    byte[] d();

    void e(androidx.media3.exoplayer.drm.b.a aVar);

    int f();

    default int g() {
        return 0;
    }

    String getPropertyString(String str);

    b getProvisionRequest();

    H3.b h(byte[] bArr) throws MediaCryptoException;

    default int i() {
        return 0;
    }

    boolean j(String str, byte[] bArr);

    byte[] openSession() throws MediaDrmException;

    byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException;

    void provideProvisionResponse(byte[] bArr) throws DeniedByServerException;

    Map<String, String> queryKeyStatus(byte[] bArr);

    void release();

    void restoreKeys(byte[] bArr, byte[] bArr2);

    default void c(byte[] bArr, R0 r10) {
    }
}
