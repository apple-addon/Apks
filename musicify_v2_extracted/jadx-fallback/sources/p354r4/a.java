package p354r4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f74679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayDeque<p354r4.a.C0817a> f74680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p354r4.d f74681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public r4.b.a f74682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f74683e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f74684f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f74685g;

    /* JADX INFO: renamed from: r4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0817a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f74686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f74687b;

        public C0817a(int r1, long r2) {
                r0 = this;
                r0.<init>()
                r0.f74686a = r1
                r0.f74687b = r2
                return
        }
    }

    public a() {
            r1 = this;
            r1.<init>()
            r0 = 8
            byte[] r0 = new byte[r0]
            r1.f74679a = r0
            java.util.ArrayDeque r0 = new java.util.ArrayDeque
            r0.<init>()
            r1.f74680b = r0
            r4.d r0 = new r4.d
            r0.<init>()
            r1.f74681c = r0
            return
    }

    public final long a(Z3.C2802j r6, int r7) throws java.io.IOException {
            r5 = this;
            byte[] r5 = r5.f74679a
            r0 = 0
            r6.readFully(r5, r0, r7, r0)
            r1 = 0
        L8:
            if (r0 >= r7) goto L16
            r6 = 8
            long r1 = r1 << r6
            r6 = r5[r0]
            r6 = r6 & 255(0xff, float:3.57E-43)
            long r3 = (long) r6
            long r1 = r1 | r3
            int r0 = r0 + 1
            goto L8
        L16:
            return r1
    }
}
