package androidx.recyclerview.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.b0<androidx.recyclerview.widget.RecyclerView.D, androidx.recyclerview.widget.J.a> f33079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F.C1112u<androidx.recyclerview.widget.RecyclerView.D> f33080b;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final p448w2.c f33081d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public androidx.recyclerview.widget.RecyclerView.k.b f33083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public androidx.recyclerview.widget.RecyclerView.k.b f33084c;

        static {
                w2.c r0 = new w2.c
                r1 = 20
                r0.<init>(r1)
                androidx.recyclerview.widget.J.a.f33081d = r0
                return
        }

        public a() {
                r0 = this;
                r0.<init>()
                return
        }

        public static androidx.recyclerview.widget.J.a a() {
                w2.c r0 = androidx.recyclerview.widget.J.a.f33081d
                java.lang.Object r0 = r0.a()
                androidx.recyclerview.widget.J$a r0 = (androidx.recyclerview.widget.J.a) r0
                if (r0 != 0) goto Lf
                androidx.recyclerview.widget.J$a r0 = new androidx.recyclerview.widget.J$a
                r0.<init>()
            Lf:
                return r0
        }
    }

    public J() {
            r1 = this;
            r1.<init>()
            F.b0 r0 = new F.b0
            r0.<init>()
            r1.f33079a = r0
            F.u r0 = new F.u
            r0.<init>()
            r1.f33080b = r0
            return
    }

    public final void a(androidx.recyclerview.widget.RecyclerView.D r2, androidx.recyclerview.widget.RecyclerView.k.b r3) {
            r1 = this;
            F.b0<androidx.recyclerview.widget.RecyclerView$D, androidx.recyclerview.widget.J$a> r1 = r1.f33079a
            java.lang.Object r0 = r1.get(r2)
            androidx.recyclerview.widget.J$a r0 = (androidx.recyclerview.widget.J.a) r0
            if (r0 != 0) goto L11
            androidx.recyclerview.widget.J$a r0 = androidx.recyclerview.widget.J.a.a()
            r1.put(r2, r0)
        L11:
            r0.f33084c = r3
            int r1 = r0.f33082a
            r1 = r1 | 8
            r0.f33082a = r1
            return
    }

    public final androidx.recyclerview.widget.RecyclerView.k.b b(androidx.recyclerview.widget.RecyclerView.D r5, int r6) {
            r4 = this;
            F.b0<androidx.recyclerview.widget.RecyclerView$D, androidx.recyclerview.widget.J$a> r4 = r4.f33079a
            int r5 = r4.d(r5)
            r0 = 0
            if (r5 >= 0) goto La
            goto L44
        La:
            java.lang.Object r1 = r4.l(r5)
            androidx.recyclerview.widget.J$a r1 = (androidx.recyclerview.widget.J.a) r1
            if (r1 == 0) goto L44
            int r2 = r1.f33082a
            r3 = r2 & r6
            if (r3 == 0) goto L44
            int r3 = ~r6
            r2 = r2 & r3
            r1.f33082a = r2
            r3 = 4
            if (r6 != r3) goto L22
            androidx.recyclerview.widget.RecyclerView$k$b r6 = r1.f33083b
            goto L28
        L22:
            r3 = 8
            if (r6 != r3) goto L3c
            androidx.recyclerview.widget.RecyclerView$k$b r6 = r1.f33084c
        L28:
            r2 = r2 & 12
            if (r2 != 0) goto L3b
            r4.j(r5)
            r4 = 0
            r1.f33082a = r4
            r1.f33083b = r0
            r1.f33084c = r0
            w2.c r4 = androidx.recyclerview.widget.J.a.f33081d
            r4.b(r1)
        L3b:
            return r6
        L3c:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Must provide flag PRE or POST"
            r4.<init>(r5)
            throw r4
        L44:
            return r0
    }

    public final void c(androidx.recyclerview.widget.RecyclerView.D r1) {
            r0 = this;
            F.b0<androidx.recyclerview.widget.RecyclerView$D, androidx.recyclerview.widget.J$a> r0 = r0.f33079a
            java.lang.Object r0 = r0.get(r1)
            androidx.recyclerview.widget.J$a r0 = (androidx.recyclerview.widget.J.a) r0
            if (r0 != 0) goto Lb
            return
        Lb:
            int r1 = r0.f33082a
            r1 = r1 & (-2)
            r0.f33082a = r1
            return
    }

    public final void d(androidx.recyclerview.widget.RecyclerView.D r7) {
            r6 = this;
            F.u<androidx.recyclerview.widget.RecyclerView$D> r0 = r6.f33080b
            int r1 = r0.k()
            r2 = 1
            int r1 = r1 - r2
        L8:
            if (r1 < 0) goto L20
            java.lang.Object r3 = r0.l(r1)
            if (r7 != r3) goto L1d
            java.lang.Object[] r3 = r0.f3676c
            r4 = r3[r1]
            java.lang.Object r5 = F.C1113v.f3678a
            if (r4 == r5) goto L20
            r3[r1] = r5
            r0.f3674a = r2
            goto L20
        L1d:
            int r1 = r1 + (-1)
            goto L8
        L20:
            F.b0<androidx.recyclerview.widget.RecyclerView$D, androidx.recyclerview.widget.J$a> r6 = r6.f33079a
            java.lang.Object r6 = r6.remove(r7)
            androidx.recyclerview.widget.J$a r6 = (androidx.recyclerview.widget.J.a) r6
            if (r6 == 0) goto L37
            r7 = 0
            r6.f33082a = r7
            r7 = 0
            r6.f33083b = r7
            r6.f33084c = r7
            w2.c r7 = androidx.recyclerview.widget.J.a.f33081d
            r7.b(r6)
        L37:
            return
    }
}
