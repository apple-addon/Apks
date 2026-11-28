package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l1 implements N0.e, java.lang.Iterable<java.lang.Object>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f86067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f86068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.lang.Object[] f86069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f86070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f86071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.Object f86072f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f86073g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f86074h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.util.ArrayList<p506z0.C6953a> f86075j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.util.HashMap<p506z0.C6953a, p506z0.C6954a0> f86076k;
    public F.B<F.C> l;

    public l1() {
            r2 = this;
            r2.<init>()
            r0 = 0
            int[] r1 = new int[r0]
            r2.f86067a = r1
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r2.f86069c = r0
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r2.f86072f = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f86075j = r0
            return
    }

    public final int d(p506z0.C6953a r1) {
            r0 = this;
            boolean r0 = r0.f86073g
            if (r0 == 0) goto L9
            java.lang.String r0 = "Use active SlotWriter to determine anchor location instead"
            p506z0.C7003v.a(r0)
        L9:
            boolean r0 = r1.a()
            if (r0 != 0) goto L14
            java.lang.String r0 = "Anchor refers to a group that was removed"
            p506z0.K0.a(r0)
        L14:
            int r0 = r1.f85995a
            return r0
    }

    public final void e() {
            r1 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.f86076k = r0
            return
    }

    public final p506z0.k1 f() {
            r1 = this;
            boolean r0 = r1.f86073g
            if (r0 != 0) goto L10
            int r0 = r1.f86071e
            int r0 = r0 + 1
            r1.f86071e = r0
            z0.k1 r0 = new z0.k1
            r0.<init>(r1)
            return r0
        L10:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot read while a writer is pending"
            r1.<init>(r0)
            throw r1
    }

    public final p506z0.o1 g() {
            r2 = this;
            boolean r0 = r2.f86073g
            if (r0 == 0) goto L9
            java.lang.String r0 = "Cannot start a writer when another writer is pending"
            p506z0.C7003v.a(r0)
        L9:
            int r0 = r2.f86071e
            if (r0 > 0) goto Le
            goto L13
        Le:
            java.lang.String r0 = "Cannot start a writer when a reader is pending"
            p506z0.C7003v.a(r0)
        L13:
            r0 = 1
            r2.f86073g = r0
            int r1 = r2.f86074h
            int r1 = r1 + r0
            r2.f86074h = r1
            z0.o1 r0 = new z0.o1
            r0.<init>(r2)
            return r0
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator<java.lang.Object> iterator() {
            r3 = this;
            z0.Z r0 = new z0.Z
            r1 = 0
            int r2 = r3.f86068b
            r0.<init>(r3, r1, r2)
            return r0
    }

    public final boolean q(p506z0.C6953a r4) {
            r3 = this;
            boolean r0 = r4.a()
            if (r0 == 0) goto L20
            java.util.ArrayList<z0.a> r0 = r3.f86075j
            int r1 = r4.f85995a
            int r2 = r3.f86068b
            int r0 = p506z0.n1.e(r0, r1, r2)
            if (r0 < 0) goto L20
            java.util.ArrayList<z0.a> r3 = r3.f86075j
            java.lang.Object r3 = r3.get(r0)
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 == 0) goto L20
            r3 = 1
            return r3
        L20:
            r3 = 0
            return r3
    }

    public final p506z0.C6954a0 s(int r4) {
            r3 = this;
            java.util.HashMap<z0.a, z0.a0> r0 = r3.f86076k
            r1 = 0
            if (r0 == 0) goto L2d
            boolean r2 = r3.f86073g
            if (r2 == 0) goto Le
            java.lang.String r2 = "use active SlotWriter to crate an anchor for location instead"
            p506z0.C7003v.a(r2)
        Le:
            if (r4 < 0) goto L23
            int r2 = r3.f86068b
            if (r4 >= r2) goto L23
            java.util.ArrayList<z0.a> r3 = r3.f86075j
            int r4 = p506z0.n1.e(r3, r4, r2)
            if (r4 < 0) goto L23
            java.lang.Object r3 = r3.get(r4)
            z0.a r3 = (p506z0.C6953a) r3
            goto L24
        L23:
            r3 = r1
        L24:
            if (r3 == 0) goto L2d
            java.lang.Object r3 = r0.get(r3)
            z0.a0 r3 = (p506z0.C6954a0) r3
            return r3
        L2d:
            return r1
    }
}
