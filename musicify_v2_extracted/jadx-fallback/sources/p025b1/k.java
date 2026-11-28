package p025b1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends p025b1.m implements java.lang.Iterable<p025b1.m>, p328pi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f34949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f34950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f34951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f34952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f34953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f34954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f34955g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f34956h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.util.List<p025b1.g> f34957j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.util.List<p025b1.m> f34958k;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.util.Iterator<p025b1.m>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.util.Iterator<p025b1.m> f34959a;

        public a(p025b1.k r1) {
                r0 = this;
                r0.<init>()
                java.util.List<b1.m> r1 = r1.f34958k
                java.util.Iterator r1 = r1.iterator()
                r0.f34959a = r1
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r0 = this;
                java.util.Iterator<b1.m> r0 = r0.f34959a
                boolean r0 = r0.hasNext()
                return r0
        }

        @Override // java.util.Iterator
        public final p025b1.m next() {
                r0 = this;
                java.util.Iterator<b1.m> r0 = r0.f34959a
                java.lang.Object r0 = r0.next()
                b1.m r0 = (p025b1.m) r0
                return r0
        }

        @Override // java.util.Iterator
        public final void remove() {
                r1 = this;
                java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
                java.lang.String r0 = "Operation is not supported for read-only collection"
                r1.<init>(r0)
                throw r1
        }
    }

    public k() {
            r11 = this;
            bi.x r9 = p042bi.x.f36258a
            int r0 = p025b1.l.f34960a
            r7 = 0
            r8 = 0
            java.lang.String r1 = ""
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 1065353216(0x3f800000, float:1.0)
            r6 = 1065353216(0x3f800000, float:1.0)
            r10 = r9
            r0 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public k(java.lang.String r1, float r2, float r3, float r4, float r5, float r6, float r7, float r8, java.util.List<? extends p025b1.g> r9, java.util.List<? extends p025b1.m> r10) {
            r0 = this;
            r0.<init>()
            r0.f34949a = r1
            r0.f34950b = r2
            r0.f34951c = r3
            r0.f34952d = r4
            r0.f34953e = r5
            r0.f34954f = r6
            r0.f34955g = r7
            r0.f34956h = r8
            r0.f34957j = r9
            r0.f34958k = r10
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L68
            boolean r2 = r5 instanceof p025b1.k
            if (r2 != 0) goto Lc
            goto L68
        Lc:
            b1.k r5 = (p025b1.k) r5
            java.lang.String r2 = r5.f34949a
            java.lang.String r3 = r4.f34949a
            boolean r2 = kotlin.jvm.internal.l.c(r3, r2)
            if (r2 != 0) goto L19
            return r1
        L19:
            float r2 = r4.f34950b
            float r3 = r5.f34950b
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L68
            float r2 = r4.f34951c
            float r3 = r5.f34951c
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L68
            float r2 = r4.f34952d
            float r3 = r5.f34952d
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L68
            float r2 = r4.f34953e
            float r3 = r5.f34953e
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L68
            float r2 = r4.f34954f
            float r3 = r5.f34954f
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L68
            float r2 = r4.f34955g
            float r3 = r5.f34955g
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L68
            float r2 = r4.f34956h
            float r3 = r5.f34956h
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L68
            java.util.List<b1.g> r2 = r4.f34957j
            java.util.List<b1.g> r3 = r5.f34957j
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L5c
            return r1
        L5c:
            java.util.List<b1.m> r4 = r4.f34958k
            java.util.List<b1.m> r5 = r5.f34958k
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L67
            return r1
        L67:
            return r0
        L68:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.f34949a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f34950b
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f34951c
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f34952d
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f34953e
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f34954f
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f34955g
            int r0 = F9.g.b(r2, r0, r1)
            float r2 = r3.f34956h
            int r0 = F9.g.b(r2, r0, r1)
            java.util.List<b1.g> r2 = r3.f34957j
            int r0 = F9.i.d(r0, r1, r2)
            java.util.List<b1.m> r3 = r3.f34958k
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator<p025b1.m> iterator() {
            r1 = this;
            b1.k$a r0 = new b1.k$a
            r0.<init>(r1)
            return r0
    }
}
