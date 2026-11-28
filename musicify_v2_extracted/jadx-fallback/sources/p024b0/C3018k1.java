package p024b0;

/* JADX INFO: renamed from: b0.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3018k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p507z1.C7015c f34566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p507z1.X f34567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f34570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f34571f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final O1.c f34572g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final D1.f.a f34573h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.util.List<p507z1.C7015c.d<p507z1.A>> f34574i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p507z1.C7031t f34575j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public O1.n f34576k;

    public C3018k1(p507z1.C7015c r1, p507z1.X r2, boolean r3, O1.c r4, D1.f.a r5, int r6) {
            r0 = this;
            bi.x r6 = p042bi.x.f36258a
            r0.<init>()
            r0.f34566a = r1
            r0.f34567b = r2
            r1 = 2147483647(0x7fffffff, float:NaN)
            r0.f34568c = r1
            r1 = 1
            r0.f34569d = r1
            r0.f34570e = r3
            r0.f34571f = r1
            r0.f34572g = r4
            r0.f34573h = r5
            r0.f34574i = r6
            return
    }

    public final void a(O1.n r8) {
            r7 = this;
            z1.t r0 = r7.f34575j
            if (r0 == 0) goto Le
            O1.n r1 = r7.f34576k
            if (r8 != r1) goto Le
            boolean r1 = r0.a()
            if (r1 == 0) goto L24
        Le:
            r7.f34576k = r8
            z1.X r0 = r7.f34567b
            z1.X r3 = p507z1.Y.a(r0, r8)
            z1.t r1 = new z1.t
            z1.c r2 = r7.f34566a
            java.util.List<z1.c$d<z1.A>> r4 = r7.f34574i
            O1.c r5 = r7.f34572g
            D1.f$a r6 = r7.f34573h
            r1.<init>(r2, r3, r4, r5, r6)
            r0 = r1
        L24:
            r7.f34575j = r0
            return
    }
}
