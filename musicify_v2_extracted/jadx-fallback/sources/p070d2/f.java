package p070d2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class f implements p070d2.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p070d2.p f56534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f56535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f56536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p070d2.p f56537d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d2.f.a f56538e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f56539f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f56540g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f56541h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p070d2.g f56542i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f56543j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.ArrayList f56544k;
    public final java.util.ArrayList l;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<d2.f.a> {
        private static final /* synthetic */ d2.f.a[] $VALUES = null;
        public static final d2.f.a BASELINE = null;
        public static final d2.f.a BOTTOM = null;
        public static final d2.f.a HORIZONTAL_DIMENSION = null;
        public static final d2.f.a LEFT = null;
        public static final d2.f.a RIGHT = null;
        public static final d2.f.a TOP = null;
        public static final d2.f.a UNKNOWN = null;
        public static final d2.f.a VERTICAL_DIMENSION = null;

        static {
                d2.f$a r0 = new d2.f$a
                java.lang.String r1 = "UNKNOWN"
                r2 = 0
                r0.<init>(r1, r2)
                d2.f.a.UNKNOWN = r0
                d2.f$a r1 = new d2.f$a
                java.lang.String r2 = "HORIZONTAL_DIMENSION"
                r3 = 1
                r1.<init>(r2, r3)
                d2.f.a.HORIZONTAL_DIMENSION = r1
                d2.f$a r2 = new d2.f$a
                java.lang.String r3 = "VERTICAL_DIMENSION"
                r4 = 2
                r2.<init>(r3, r4)
                d2.f.a.VERTICAL_DIMENSION = r2
                d2.f$a r3 = new d2.f$a
                java.lang.String r4 = "LEFT"
                r5 = 3
                r3.<init>(r4, r5)
                d2.f.a.LEFT = r3
                d2.f$a r4 = new d2.f$a
                java.lang.String r5 = "RIGHT"
                r6 = 4
                r4.<init>(r5, r6)
                d2.f.a.RIGHT = r4
                d2.f$a r5 = new d2.f$a
                java.lang.String r6 = "TOP"
                r7 = 5
                r5.<init>(r6, r7)
                d2.f.a.TOP = r5
                d2.f$a r6 = new d2.f$a
                java.lang.String r7 = "BOTTOM"
                r8 = 6
                r6.<init>(r7, r8)
                d2.f.a.BOTTOM = r6
                d2.f$a r7 = new d2.f$a
                java.lang.String r8 = "BASELINE"
                r9 = 7
                r7.<init>(r8, r9)
                d2.f.a.BASELINE = r7
                d2.f$a[] r0 = new d2.f.a[]{r0, r1, r2, r3, r4, r5, r6, r7}
                d2.f.a.$VALUES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static d2.f.a valueOf(java.lang.String r1) {
                java.lang.Class<d2.f$a> r0 = d2.f.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                d2.f$a r1 = (d2.f.a) r1
                return r1
        }

        public static d2.f.a[] values() {
                d2.f$a[] r0 = d2.f.a.$VALUES
                java.lang.Object r0 = r0.clone()
                d2.f$a[] r0 = (d2.f.a[]) r0
                return r0
        }
    }

    public f(p070d2.p r4) {
            r3 = this;
            r3.<init>()
            r0 = 0
            r3.f56534a = r0
            r1 = 0
            r3.f56535b = r1
            r3.f56536c = r1
            d2.f$a r2 = d2.f.a.UNKNOWN
            r3.f56538e = r2
            r2 = 1
            r3.f56541h = r2
            r3.f56542i = r0
            r3.f56543j = r1
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.f56544k = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.l = r0
            r3.f56537d = r4
            return
    }

    @Override // p070d2.d
    public final void a(p070d2.d r6) {
            r5 = this;
            java.util.ArrayList r6 = r5.l
            java.util.Iterator r0 = r6.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L17
            java.lang.Object r1 = r0.next()
            d2.f r1 = (p070d2.f) r1
            boolean r1 = r1.f56543j
            if (r1 != 0) goto L6
            goto L6c
        L17:
            r0 = 1
            r5.f56536c = r0
            d2.p r1 = r5.f56534a
            if (r1 == 0) goto L21
            r1.a(r5)
        L21:
            boolean r1 = r5.f56535b
            if (r1 == 0) goto L2b
            d2.p r6 = r5.f56537d
            r6.a(r5)
            return
        L2b:
            java.util.Iterator r6 = r6.iterator()
            r1 = 0
            r2 = 0
        L31:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L46
            java.lang.Object r3 = r6.next()
            d2.f r3 = (p070d2.f) r3
            boolean r4 = r3 instanceof p070d2.g
            if (r4 == 0) goto L42
            goto L31
        L42:
            int r2 = r2 + 1
            r1 = r3
            goto L31
        L46:
            if (r1 == 0) goto L65
            if (r2 != r0) goto L65
            boolean r6 = r1.f56543j
            if (r6 == 0) goto L65
            d2.g r6 = r5.f56542i
            if (r6 == 0) goto L5d
            boolean r0 = r6.f56543j
            if (r0 == 0) goto L6c
            int r0 = r5.f56541h
            int r6 = r6.f56540g
            int r0 = r0 * r6
            r5.f56539f = r0
        L5d:
            int r6 = r1.f56540g
            int r0 = r5.f56539f
            int r6 = r6 + r0
            r5.d(r6)
        L65:
            d2.p r6 = r5.f56534a
            if (r6 == 0) goto L6c
            r6.a(r5)
        L6c:
            return
    }

    public final void b(p070d2.p r2) {
            r1 = this;
            java.util.ArrayList r0 = r1.f56544k
            r0.add(r2)
            boolean r1 = r1.f56543j
            if (r1 == 0) goto Lc
            r2.a(r2)
        Lc:
            return
    }

    public final void c() {
            r1 = this;
            java.util.ArrayList r0 = r1.l
            r0.clear()
            java.util.ArrayList r0 = r1.f56544k
            r0.clear()
            r0 = 0
            r1.f56543j = r0
            r1.f56540g = r0
            r1.f56536c = r0
            r1.f56535b = r0
            return
    }

    public void d(int r2) {
            r1 = this;
            boolean r0 = r1.f56543j
            if (r0 == 0) goto L5
            goto L20
        L5:
            r0 = 1
            r1.f56543j = r0
            r1.f56540g = r2
            java.util.ArrayList r1 = r1.f56544k
            java.util.Iterator r1 = r1.iterator()
        L10:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L20
            java.lang.Object r2 = r1.next()
            d2.d r2 = (p070d2.d) r2
            r2.a(r2)
            goto L10
        L20:
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            d2.p r1 = r2.f56537d
            c2.e r1 = r1.f56560b
            java.lang.String r1 = r1.f36449l0
            r0.append(r1)
            java.lang.String r1 = ":"
            r0.append(r1)
            d2.f$a r1 = r2.f56538e
            r0.append(r1)
            java.lang.String r1 = "("
            r0.append(r1)
            boolean r1 = r2.f56543j
            if (r1 == 0) goto L28
            int r1 = r2.f56540g
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            goto L2a
        L28:
            java.lang.String r1 = "unresolved"
        L2a:
            r0.append(r1)
            java.lang.String r1 = ") <t="
            r0.append(r1)
            java.util.ArrayList r1 = r2.l
            int r1 = r1.size()
            r0.append(r1)
            java.lang.String r1 = ":d="
            r0.append(r1)
            java.util.ArrayList r2 = r2.f56544k
            int r2 = r2.size()
            r0.append(r2)
            java.lang.String r2 = ">"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
