package H3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class f extends H3.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p509z3.r f6066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final H3.c f6067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.nio.ByteBuffer f6068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f6070f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.nio.ByteBuffer f6071g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f6072h;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends java.lang.IllegalStateException {
    }

    static {
            java.lang.String r0 = "media3.decoder"
            p509z3.x.a(r0)
            return
    }

    public f(int r2) {
            r1 = this;
            r1.<init>()
            H3.c r0 = new H3.c
            r0.<init>()
            r1.f6067c = r0
            r1.f6072h = r2
            return
    }

    public void g() {
            r2 = this;
            r0 = 0
            r2.f6053a = r0
            java.nio.ByteBuffer r1 = r2.f6068d
            if (r1 == 0) goto La
            r1.clear()
        La:
            java.nio.ByteBuffer r1 = r2.f6071g
            if (r1 == 0) goto L11
            r1.clear()
        L11:
            r2.f6069e = r0
            return
    }

    public final java.nio.ByteBuffer n(int r5) {
            r4 = this;
            r0 = 1
            int r1 = r4.f6072h
            if (r1 != r0) goto La
            java.nio.ByteBuffer r4 = java.nio.ByteBuffer.allocate(r5)
            return r4
        La:
            r0 = 2
            if (r1 != r0) goto L12
            java.nio.ByteBuffer r4 = java.nio.ByteBuffer.allocateDirect(r5)
            return r4
        L12:
            java.nio.ByteBuffer r4 = r4.f6068d
            if (r4 != 0) goto L18
            r4 = 0
            goto L1c
        L18:
            int r4 = r4.capacity()
        L1c:
            H3.f$a r0 = new H3.f$a
            java.lang.String r1 = "Buffer too small ("
            java.lang.String r2 = " < "
            java.lang.String r3 = ")"
            java.lang.String r4 = B3.b.a(r1, r4, r2, r5, r3)
            r0.<init>(r4)
            throw r0
    }

    public final void o(int r4) {
            r3 = this;
            java.nio.ByteBuffer r0 = r3.f6068d
            if (r0 != 0) goto Lb
            java.nio.ByteBuffer r4 = r3.n(r4)
            r3.f6068d = r4
            return
        Lb:
            int r1 = r0.capacity()
            int r2 = r0.position()
            int r4 = r4 + r2
            if (r1 < r4) goto L19
            r3.f6068d = r0
            return
        L19:
            java.nio.ByteBuffer r4 = r3.n(r4)
            java.nio.ByteOrder r1 = r0.order()
            r4.order(r1)
            if (r2 <= 0) goto L2c
            r0.flip()
            r4.put(r0)
        L2c:
            r3.f6068d = r4
            return
    }

    public final void p() {
            r1 = this;
            java.nio.ByteBuffer r0 = r1.f6068d
            if (r0 == 0) goto L7
            r0.flip()
        L7:
            java.nio.ByteBuffer r1 = r1.f6071g
            if (r1 == 0) goto Le
            r1.flip()
        Le:
            return
    }
}
