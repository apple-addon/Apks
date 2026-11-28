package K;

/* JADX INFO: renamed from: K.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1535g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f9677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f9679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.widget.EdgeEffect f9680d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.widget.EdgeEffect f9681e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.widget.EdgeEffect f9682f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public android.widget.EdgeEffect f9683g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.widget.EdgeEffect f9684h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public android.widget.EdgeEffect f9685i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.widget.EdgeEffect f9686j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public android.widget.EdgeEffect f9687k;

    public C1535g0(android.content.Context r1, int r2) {
            r0 = this;
            r0.<init>()
            r0.f9677a = r1
            r0.f9678b = r2
            r1 = 0
            r0.f9679c = r1
            return
    }

    public static boolean f(android.widget.EdgeEffect r0) {
            if (r0 != 0) goto L4
            r0 = 0
            return r0
        L4:
            boolean r0 = r0.isFinished()
            r0 = r0 ^ 1
            return r0
    }

    public static boolean g(android.widget.EdgeEffect r4) {
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            r3 = 0
            if (r1 < r2) goto L10
            float r4 = K.C1561u.b(r4)
            goto L11
        L10:
            r4 = r3
        L11:
            int r4 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            r1 = 1
            if (r4 != 0) goto L17
            r0 = r1
        L17:
            r4 = r0 ^ 1
            return r4
    }

    public final android.widget.EdgeEffect a(O.D0 r7) {
            r6 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            android.content.Context r2 = r6.f9677a
            if (r0 < r1) goto Ld
            android.widget.EdgeEffect r0 = K.C1561u.a(r2)
            goto L12
        Ld:
            K.o0 r0 = new K.o0
            r0.<init>(r2)
        L12:
            int r1 = r6.f9678b
            r0.setColor(r1)
            long r1 = r6.f9679c
            r3 = 0
            boolean r1 = O1.l.b(r1, r3)
            if (r1 != 0) goto L41
            O.D0 r1 = O.D0.Vertical
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r4 = 32
            if (r7 != r1) goto L37
            long r6 = r6.f9679c
            long r4 = r6 >> r4
            int r1 = (int) r4
            long r6 = r6 & r2
            int r6 = (int) r6
            r0.setSize(r1, r6)
            return r0
        L37:
            long r6 = r6.f9679c
            long r1 = r6 & r2
            int r1 = (int) r1
            long r6 = r6 >> r4
            int r6 = (int) r6
            r0.setSize(r1, r6)
        L41:
            return r0
    }

    public final android.widget.EdgeEffect b() {
            r1 = this;
            android.widget.EdgeEffect r0 = r1.f9681e
            if (r0 != 0) goto Lc
            O.D0 r0 = O.D0.Vertical
            android.widget.EdgeEffect r0 = r1.a(r0)
            r1.f9681e = r0
        Lc:
            return r0
    }

    public final android.widget.EdgeEffect c() {
            r1 = this;
            android.widget.EdgeEffect r0 = r1.f9682f
            if (r0 != 0) goto Lc
            O.D0 r0 = O.D0.Horizontal
            android.widget.EdgeEffect r0 = r1.a(r0)
            r1.f9682f = r0
        Lc:
            return r0
    }

    public final android.widget.EdgeEffect d() {
            r1 = this;
            android.widget.EdgeEffect r0 = r1.f9683g
            if (r0 != 0) goto Lc
            O.D0 r0 = O.D0.Horizontal
            android.widget.EdgeEffect r0 = r1.a(r0)
            r1.f9683g = r0
        Lc:
            return r0
    }

    public final android.widget.EdgeEffect e() {
            r1 = this;
            android.widget.EdgeEffect r0 = r1.f9680d
            if (r0 != 0) goto Lc
            O.D0 r0 = O.D0.Vertical
            android.widget.EdgeEffect r0 = r1.a(r0)
            r1.f9680d = r0
        Lc:
            return r0
    }
}
