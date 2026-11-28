package O3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface o {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final O3.r f14480a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.media.MediaFormat f14481b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final p509z3.r f14482c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final android.view.Surface f14483d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final android.media.MediaCrypto f14484e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final O3.n f14485f;

        public a(O3.r r1, android.media.MediaFormat r2, p509z3.r r3, android.view.Surface r4, android.media.MediaCrypto r5, O3.n r6) {
                r0 = this;
                r0.<init>()
                r0.f14480a = r1
                r0.f14481b = r2
                r0.f14482c = r3
                r0.f14483d = r4
                r0.f14484e = r5
                r0.f14485f = r6
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        O3.o a(O3.o.a r1) throws java.io.IOException;
    }

    void a(int r1, H3.c r2, long r3, int r5);

    void b(android.os.Bundle r1);

    void c(int r1, int r2, long r3, int r5);

    default void d(O3.t r1) {
            r0 = this;
            r1.run()
            return
    }

    default boolean e(O3.u.b r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    android.media.MediaFormat f();

    void flush();

    void g();

    java.nio.ByteBuffer h(int r1);

    void i(android.view.Surface r1);

    void j(int r1);

    void k(int r1, long r2);

    int l();

    int m(android.media.MediaCodec.BufferInfo r1);

    java.nio.ByteBuffer n(int r1);

    void o(java.util.ArrayList r1);

    void p(java.util.ArrayList r1);

    void q(X3.C2715i.e r1, android.os.Handler r2);

    void release();

    void setVideoScalingMode(int r1);
}
