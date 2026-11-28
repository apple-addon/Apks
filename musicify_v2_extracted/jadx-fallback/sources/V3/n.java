package V3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final V3.l f23443g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final V3.m f23444h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList<V3.n.a> f23445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V3.n.a[] f23446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f23450f;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f23451a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f23452b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f23453c;

        public a() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            V3.l r0 = new V3.l
            r0.<init>()
            V3.n.f23443g = r0
            V3.m r0 = new V3.m
            r1 = 0
            r0.<init>(r1)
            V3.n.f23444h = r0
            return
    }

    public n() {
            r1 = this;
            r1.<init>()
            r0 = 5
            V3.n$a[] r0 = new V3.n.a[r0]
            r1.f23446b = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f23445a = r0
            r0 = -1
            r1.f23447c = r0
            return
    }

    public final void a(int r6, float r7) {
            r5 = this;
            int r0 = r5.f23447c
            java.util.ArrayList<V3.n$a> r1 = r5.f23445a
            r2 = 1
            if (r0 == r2) goto Le
            V3.l r0 = V3.n.f23443g
            java.util.Collections.sort(r1, r0)
            r5.f23447c = r2
        Le:
            int r0 = r5.f23450f
            V3.n$a[] r3 = r5.f23446b
            if (r0 <= 0) goto L1a
            int r0 = r0 - r2
            r5.f23450f = r0
            r0 = r3[r0]
            goto L1f
        L1a:
            V3.n$a r0 = new V3.n$a
            r0.<init>()
        L1f:
            int r2 = r5.f23448d
            int r4 = r2 + 1
            r5.f23448d = r4
            r0.f23451a = r2
            r0.f23452b = r6
            r0.f23453c = r7
            r1.add(r0)
            int r7 = r5.f23449e
            int r7 = r7 + r6
            r5.f23449e = r7
        L33:
            int r6 = r5.f23449e
            r7 = 2000(0x7d0, float:2.803E-42)
            if (r6 <= r7) goto L63
            int r6 = r6 + (-2000)
            r7 = 0
            java.lang.Object r0 = r1.get(r7)
            V3.n$a r0 = (V3.n.a) r0
            int r2 = r0.f23452b
            if (r2 > r6) goto L5a
            int r6 = r5.f23449e
            int r6 = r6 - r2
            r5.f23449e = r6
            r1.remove(r7)
            int r6 = r5.f23450f
            r7 = 5
            if (r6 >= r7) goto L33
            int r7 = r6 + 1
            r5.f23450f = r7
            r3[r6] = r0
            goto L33
        L5a:
            int r2 = r2 - r6
            r0.f23452b = r2
            int r7 = r5.f23449e
            int r7 = r7 - r6
            r5.f23449e = r7
            goto L33
        L63:
            return
    }

    public final float b() {
            r5 = this;
            int r0 = r5.f23447c
            java.util.ArrayList<V3.n$a> r1 = r5.f23445a
            r2 = 0
            if (r0 == 0) goto Le
            V3.m r0 = V3.n.f23444h
            java.util.Collections.sort(r1, r0)
            r5.f23447c = r2
        Le:
            int r5 = r5.f23449e
            float r5 = (float) r5
            r0 = 1056964608(0x3f000000, float:0.5)
            float r0 = r0 * r5
            r5 = r2
        L15:
            int r3 = r1.size()
            if (r2 >= r3) goto L2f
            java.lang.Object r3 = r1.get(r2)
            V3.n$a r3 = (V3.n.a) r3
            int r4 = r3.f23452b
            int r5 = r5 + r4
            float r4 = (float) r5
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 < 0) goto L2c
            float r5 = r3.f23453c
            return r5
        L2c:
            int r2 = r2 + 1
            goto L15
        L2f:
            boolean r5 = r1.isEmpty()
            if (r5 == 0) goto L38
            r5 = 2143289344(0x7fc00000, float:NaN)
            return r5
        L38:
            r5 = 1
            java.lang.Object r5 = J3.C1330c.b(r5, r1)
            V3.n$a r5 = (V3.n.a) r5
            float r5 = r5.f23453c
            return r5
    }
}
