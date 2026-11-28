package androidx.media3.exoplayer.drm;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface p {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f31950a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f31951b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f31952c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final java.util.List<p509z3.C7053p.b> f31953d;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public a(int r1, java.lang.String r2, java.util.List r3, byte[] r4) {
                r0 = this;
                r0.<init>()
                r0.f31950a = r4
                r0.f31951b = r2
                r0.f31952c = r1
                r0.f31953d = r3
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f31954a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f31955b;

        public b(byte[] r1, java.lang.String r2) {
                r0 = this;
                r0.<init>()
                r0.f31954a = r1
                r0.f31955b = r2
                return
        }
    }

    void a(byte[] r1);

    default androidx.media3.exoplayer.drm.p.a b(byte[] r1, byte[] r2, java.util.List<p509z3.C7053p.b> r3, int r4, java.util.HashMap<java.lang.String, java.lang.String> r5) throws android.media.NotProvisionedException {
            r0 = this;
            androidx.media3.exoplayer.drm.p$a r0 = new androidx.media3.exoplayer.drm.p$a
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = 0
            r0.<init>(r1, r2, r2, r2)
            return r0
    }

    default void c(byte[] r1, J3.R0 r2) {
            r0 = this;
            return
    }

    void closeSession(byte[] r1);

    byte[] d();

    void e(androidx.media3.exoplayer.drm.b.a r1);

    int f();

    default int g() {
            r0 = this;
            r0 = 0
            return r0
    }

    java.lang.String getPropertyString(java.lang.String r1);

    androidx.media3.exoplayer.drm.p.b getProvisionRequest();

    H3.b h(byte[] r1) throws android.media.MediaCryptoException;

    default int i() {
            r0 = this;
            r0 = 0
            return r0
    }

    boolean j(java.lang.String r1, byte[] r2);

    byte[] openSession() throws android.media.MediaDrmException;

    byte[] provideKeyResponse(byte[] r1, byte[] r2) throws android.media.NotProvisionedException, android.media.DeniedByServerException;

    void provideProvisionResponse(byte[] r1) throws android.media.DeniedByServerException;

    java.util.Map<java.lang.String, java.lang.String> queryKeyStatus(byte[] r1);

    void release();

    void restoreKeys(byte[] r1, byte[] r2);
}
