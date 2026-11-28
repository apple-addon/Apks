package X3;

/* JADX INFO: renamed from: X3.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2712f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public X3.C2712f.a f25592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public X3.C2712f.a f25593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f25594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f25595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25596e;

    /* JADX INFO: renamed from: X3.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f25597a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f25598b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f25599c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f25600d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f25601e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f25602f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean[] f25603g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f25604h;

        public a() {
                r1 = this;
                r1.<init>()
                r0 = 15
                boolean[] r0 = new boolean[r0]
                r1.f25603g = r0
                return
        }

        public final boolean a() {
                r4 = this;
                long r0 = r4.f25600d
                r2 = 15
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 <= 0) goto Le
                int r4 = r4.f25604h
                if (r4 != 0) goto Le
                r4 = 1
                return r4
            Le:
                r4 = 0
                return r4
        }

        public final void b(long r11) {
                r10 = this;
                long r0 = r10.f25600d
                r2 = 0
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                r3 = 1
                if (r2 != 0) goto Ld
                r10.f25597a = r11
                goto L58
            Ld:
                int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
                if (r2 != 0) goto L1c
                long r0 = r10.f25597a
                long r0 = r11 - r0
                r10.f25598b = r0
                r10.f25602f = r0
                r10.f25601e = r3
                goto L58
            L1c:
                long r5 = r10.f25599c
                long r5 = r11 - r5
                r7 = 15
                long r0 = r0 % r7
                int r0 = (int) r0
                long r1 = r10.f25598b
                long r1 = r5 - r1
                long r1 = java.lang.Math.abs(r1)
                r7 = 1000000(0xf4240, double:4.940656E-318)
                int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
                boolean[] r2 = r10.f25603g
                r7 = 1
                if (r1 > 0) goto L4d
                long r8 = r10.f25601e
                long r8 = r8 + r3
                r10.f25601e = r8
                long r8 = r10.f25602f
                long r8 = r8 + r5
                r10.f25602f = r8
                boolean r1 = r2[r0]
                if (r1 == 0) goto L58
                r1 = 0
                r2[r0] = r1
                int r0 = r10.f25604h
                int r0 = r0 - r7
                r10.f25604h = r0
                goto L58
            L4d:
                boolean r1 = r2[r0]
                if (r1 != 0) goto L58
                r2[r0] = r7
                int r0 = r10.f25604h
                int r0 = r0 + r7
                r10.f25604h = r0
            L58:
                long r0 = r10.f25600d
                long r0 = r0 + r3
                r10.f25600d = r0
                r10.f25599c = r11
                return
        }

        public final void c() {
                r2 = this;
                r0 = 0
                r2.f25600d = r0
                r2.f25601e = r0
                r2.f25602f = r0
                r0 = 0
                r2.f25604h = r0
                boolean[] r2 = r2.f25603g
                java.util.Arrays.fill(r2, r0)
                return
        }
    }
}
