package p291o1;

/* JADX INFO: renamed from: o1.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5551a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p252m1.y0 f66663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f66664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f66665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f66666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f66667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f66668f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f66669g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p291o1.InterfaceC5553b f66670h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final java.util.HashMap f66671i;

    /* JADX INFO: renamed from: o1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0782a extends kotlin.jvm.internal.n implements p308oi.l<p291o1.InterfaceC5553b, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p291o1.AbstractC5551a f66672a;

        public C0782a(p291o1.AbstractC5551a r1) {
                r0 = this;
                r0.f66672a = r1
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(p291o1.InterfaceC5553b r6) {
                r5 = this;
                o1.b r6 = (p291o1.InterfaceC5553b) r6
                int r0 = r6.w()
                r1 = 2147483647(0x7fffffff, float:NaN)
                if (r0 != r1) goto Ld
                goto L89
            Ld:
                o1.a r0 = r6.j()
                boolean r0 = r0.f66664b
                if (r0 == 0) goto L18
                r6.l()
            L18:
                o1.a r0 = r6.j()
                java.util.HashMap r0 = r0.f66671i
                java.util.Set r0 = r0.entrySet()
                java.util.Iterator r0 = r0.iterator()
            L26:
                boolean r1 = r0.hasNext()
                o1.a r2 = r5.f66672a
                if (r1 == 0) goto L4c
                java.lang.Object r1 = r0.next()
                java.util.Map$Entry r1 = (java.util.Map.Entry) r1
                java.lang.Object r3 = r1.getKey()
                m1.a r3 = (p252m1.AbstractC5433a) r3
                java.lang.Object r1 = r1.getValue()
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                o1.v r4 = r6.s()
                p291o1.AbstractC5551a.a(r2, r3, r1, r4)
                goto L26
            L4c:
                o1.v r5 = r6.s()
                o1.d0 r5 = r5.f66712V
                kotlin.jvm.internal.l.d(r5)
            L55:
                m1.y0 r6 = r2.f66663a
                o1.v r6 = r6.s()
                boolean r6 = r5.equals(r6)
                if (r6 != 0) goto L89
                java.util.Map r6 = r2.c(r5)
                java.util.Set r6 = r6.keySet()
                java.lang.Iterable r6 = (java.lang.Iterable) r6
                java.util.Iterator r6 = r6.iterator()
            L6f:
                boolean r0 = r6.hasNext()
                if (r0 == 0) goto L83
                java.lang.Object r0 = r6.next()
                m1.a r0 = (p252m1.AbstractC5433a) r0
                int r1 = r2.d(r5, r0)
                p291o1.AbstractC5551a.a(r2, r0, r1, r5)
                goto L6f
            L83:
                o1.d0 r5 = r5.f66712V
                kotlin.jvm.internal.l.d(r5)
                goto L55
            L89:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public AbstractC5551a(p291o1.InterfaceC5553b r1) {
            r0 = this;
            r0.<init>()
            m1.y0 r1 = (p252m1.y0) r1
            r0.f66663a = r1
            r1 = 1
            r0.f66664b = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r0.f66671i = r1
            return
    }

    public static final void a(p291o1.AbstractC5551a r8, p252m1.AbstractC5433a r9, int r10, p291o1.AbstractC5558d0 r11) {
            r8.getClass()
            float r10 = (float) r10
            int r0 = java.lang.Float.floatToRawIntBits(r10)
            long r0 = (long) r0
            int r10 = java.lang.Float.floatToRawIntBits(r10)
            long r2 = (long) r10
            r10 = 32
            long r0 = r0 << r10
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
        L17:
            long r0 = r0 | r2
        L18:
            long r0 = r8.b(r11, r0)
            o1.d0 r11 = r11.f66712V
            kotlin.jvm.internal.l.d(r11)
            m1.y0 r2 = r8.f66663a
            o1.v r2 = r2.s()
            boolean r2 = r11.equals(r2)
            if (r2 != 0) goto L4b
            java.util.Map r2 = r8.c(r11)
            boolean r2 = r2.containsKey(r9)
            if (r2 == 0) goto L18
            int r0 = r8.d(r11, r9)
            float r0 = (float) r0
            int r1 = java.lang.Float.floatToRawIntBits(r0)
            long r1 = (long) r1
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r6 = (long) r0
            long r0 = r1 << r10
            long r2 = r6 & r4
            goto L17
        L4b:
            boolean r11 = r9 instanceof p252m1.C5461o
            if (r11 == 0) goto L57
            long r10 = r0 & r4
            int r10 = (int) r10
            float r10 = java.lang.Float.intBitsToFloat(r10)
            goto L5e
        L57:
            long r10 = r0 >> r10
            int r10 = (int) r10
            float r10 = java.lang.Float.intBitsToFloat(r10)
        L5e:
            int r10 = java.lang.Math.round(r10)
            java.util.HashMap r8 = r8.f66671i
            boolean r11 = r8.containsKey(r9)
            if (r11 == 0) goto L8a
            java.lang.Object r11 = p042bi.H.q(r9, r8)
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            m1.o r0 = p252m1.C5435b.f64951a
            kotlin.jvm.internal.k r0 = r9.f64950a
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Object r10 = r0.invoke(r11, r10)
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
        L8a:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r8.put(r9, r10)
            return
    }

    public abstract long b(p291o1.AbstractC5558d0 r1, long r2);

    public abstract java.util.Map<p252m1.AbstractC5433a, java.lang.Integer> c(p291o1.AbstractC5558d0 r1);

    public abstract int d(p291o1.AbstractC5558d0 r1, p252m1.AbstractC5433a r2);

    public final boolean e() {
            r1 = this;
            boolean r0 = r1.f66665c
            if (r0 != 0) goto L13
            boolean r0 = r1.f66667e
            if (r0 != 0) goto L13
            boolean r0 = r1.f66668f
            if (r0 != 0) goto L13
            boolean r1 = r1.f66669g
            if (r1 == 0) goto L11
            goto L13
        L11:
            r1 = 0
            return r1
        L13:
            r1 = 1
            return r1
    }

    public final boolean f() {
            r0 = this;
            r0.i()
            o1.b r0 = r0.f66670h
            if (r0 == 0) goto L9
            r0 = 1
            return r0
        L9:
            r0 = 0
            return r0
    }

    public final void g() {
            r3 = this;
            r0 = 1
            r3.f66664b = r0
            m1.y0 r0 = r3.f66663a
            o1.b r1 = r0.g()
            if (r1 != 0) goto Lc
            return
        Lc:
            boolean r2 = r3.f66665c
            if (r2 == 0) goto L14
            r1.O()
            goto L1f
        L14:
            boolean r2 = r3.f66667e
            if (r2 != 0) goto L1c
            boolean r2 = r3.f66666d
            if (r2 == 0) goto L1f
        L1c:
            r1.requestLayout()
        L1f:
            boolean r2 = r3.f66668f
            if (r2 == 0) goto L26
            r0.O()
        L26:
            boolean r3 = r3.f66669g
            if (r3 == 0) goto L2d
            r0.requestLayout()
        L2d:
            o1.a r3 = r1.j()
            r3.g()
            return
    }

    public final void h() {
            r3 = this;
            java.util.HashMap r0 = r3.f66671i
            r0.clear()
            o1.a$a r1 = new o1.a$a
            r1.<init>(r3)
            m1.y0 r2 = r3.f66663a
            r2.n(r1)
            o1.v r1 = r2.s()
            java.util.Map r1 = r3.c(r1)
            r0.putAll(r1)
            r0 = 0
            r3.f66664b = r0
            return
    }

    public final void i() {
            r2 = this;
            boolean r0 = r2.e()
            m1.y0 r1 = r2.f66663a
            if (r0 == 0) goto L9
            goto L51
        L9:
            o1.b r0 = r1.g()
            if (r0 != 0) goto L10
            goto L53
        L10:
            o1.a r0 = r0.j()
            o1.b r1 = r0.f66670h
            if (r1 == 0) goto L23
            o1.a r0 = r1.j()
            boolean r0 = r0.e()
            if (r0 == 0) goto L23
            goto L51
        L23:
            o1.b r0 = r2.f66670h
            if (r0 == 0) goto L53
            o1.a r1 = r0.j()
            boolean r1 = r1.e()
            if (r1 == 0) goto L32
            goto L53
        L32:
            o1.b r1 = r0.g()
            if (r1 == 0) goto L41
            o1.a r1 = r1.j()
            if (r1 == 0) goto L41
            r1.i()
        L41:
            o1.b r0 = r0.g()
            if (r0 == 0) goto L50
            o1.a r0 = r0.j()
            if (r0 == 0) goto L50
            o1.b r1 = r0.f66670h
            goto L51
        L50:
            r1 = 0
        L51:
            r2.f66670h = r1
        L53:
            return
    }
}
