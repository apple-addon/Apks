package Z1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p048c2.e f27605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f27610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f27611g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f27612h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f27613i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f27614j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f27615k;
    public float l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f27616m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f27617n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f27618o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f27619p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f27620q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final java.util.HashMap<java.lang.String, W1.a> f27621r;

    public g() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.f27605a = r0
            r0 = 0
            r2.f27606b = r0
            r2.f27607c = r0
            r2.f27608d = r0
            r2.f27609e = r0
            r1 = 2143289344(0x7fc00000, float:NaN)
            r2.f27610f = r1
            r2.f27611g = r1
            r2.f27612h = r1
            r2.f27613i = r1
            r2.f27614j = r1
            r2.f27615k = r1
            r2.l = r1
            r2.f27616m = r1
            r2.f27617n = r1
            r2.f27618o = r1
            r2.f27619p = r1
            r2.f27620q = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.f27621r = r0
            return
    }

    public g(Z1.g r3) {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.f27605a = r0
            r0 = 0
            r2.f27606b = r0
            r2.f27607c = r0
            r2.f27608d = r0
            r2.f27609e = r0
            r1 = 2143289344(0x7fc00000, float:NaN)
            r2.f27610f = r1
            r2.f27611g = r1
            r2.f27612h = r1
            r2.f27613i = r1
            r2.f27614j = r1
            r2.f27615k = r1
            r2.l = r1
            r2.f27616m = r1
            r2.f27617n = r1
            r2.f27618o = r1
            r2.f27619p = r1
            r2.f27620q = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.f27621r = r0
            c2.e r0 = r3.f27605a
            r2.f27605a = r0
            int r0 = r3.f27606b
            r2.f27606b = r0
            int r0 = r3.f27607c
            r2.f27607c = r0
            int r0 = r3.f27608d
            r2.f27608d = r0
            int r0 = r3.f27609e
            r2.f27609e = r0
            r2.c(r3)
            return
    }

    public g(p048c2.e r3) {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.f27605a = r0
            r0 = 0
            r2.f27606b = r0
            r2.f27607c = r0
            r2.f27608d = r0
            r2.f27609e = r0
            r1 = 2143289344(0x7fc00000, float:NaN)
            r2.f27610f = r1
            r2.f27611g = r1
            r2.f27612h = r1
            r2.f27613i = r1
            r2.f27614j = r1
            r2.f27615k = r1
            r2.l = r1
            r2.f27616m = r1
            r2.f27617n = r1
            r2.f27618o = r1
            r2.f27619p = r1
            r2.f27620q = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.f27621r = r0
            r2.f27605a = r3
            return
    }

    public static void a(float r1, java.lang.String r2, java.lang.StringBuilder r3) {
            boolean r0 = java.lang.Float.isNaN(r1)
            if (r0 == 0) goto L7
            return
        L7:
            r3.append(r2)
            java.lang.String r2 = ": "
            r3.append(r2)
            r3.append(r1)
            java.lang.String r1 = ",\n"
            r3.append(r1)
            return
    }

    public static void b(int r2, java.lang.String r3, java.lang.StringBuilder r4) {
            java.lang.String r0 = ": "
            java.lang.String r1 = ",\n"
            J3.B.e(r4, r3, r0, r2, r1)
            return
    }

    public final void c(Z1.g r5) {
            r4 = this;
            if (r5 != 0) goto L3
            goto L6f
        L3:
            float r0 = r5.f27610f
            r4.f27610f = r0
            float r0 = r5.f27611g
            r4.f27611g = r0
            float r0 = r5.f27612h
            r4.f27612h = r0
            float r0 = r5.f27613i
            r4.f27613i = r0
            float r0 = r5.f27614j
            r4.f27614j = r0
            float r0 = r5.f27615k
            r4.f27615k = r0
            float r0 = r5.l
            r4.l = r0
            float r0 = r5.f27616m
            r4.f27616m = r0
            float r0 = r5.f27617n
            r4.f27617n = r0
            float r0 = r5.f27618o
            r4.f27618o = r0
            float r0 = r5.f27619p
            r4.f27619p = r0
            int r0 = r5.f27620q
            r4.f27620q = r0
            java.util.HashMap<java.lang.String, W1.a> r4 = r4.f27621r
            r4.clear()
            java.util.HashMap<java.lang.String, W1.a> r5 = r5.f27621r
            java.util.Collection r5 = r5.values()
            java.util.Iterator r5 = r5.iterator()
        L42:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L6f
            java.lang.Object r0 = r5.next()
            W1.a r0 = (W1.a) r0
            java.lang.String r1 = r0.f24729a
            W1.a r2 = new W1.a
            r2.<init>()
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r2.f24731c = r3
            r3 = 2143289344(0x7fc00000, float:NaN)
            r2.f24732d = r3
            r2.f24729a = r1
            int r3 = r0.f24730b
            r2.f24730b = r3
            int r3 = r0.f24731c
            r2.f24731c = r3
            float r0 = r0.f24732d
            r2.f24732d = r0
            r4.put(r1, r2)
            goto L42
        L6f:
            return
    }
}
