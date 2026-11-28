package p447w1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.util.Comparator<p447w1.y>[] f80120a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w1.P.a f80121b = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.p<p447w1.y, p447w1.y, java.lang.Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final w1.P.a f80122a = null;

        static {
                w1.P$a r0 = new w1.P$a
                r1 = 2
                r0.<init>(r1)
                w1.P.a.f80122a = r0
                return
        }

        @Override // p308oi.p
        public final java.lang.Integer invoke(p447w1.y r2, p447w1.y r3) {
                r1 = this;
                w1.y r2 = (p447w1.y) r2
                w1.y r3 = (p447w1.y) r3
                w1.q r1 = r2.f80189d
                w1.K<java.lang.Float> r2 = p447w1.D.f80084t
                w1.N r0 = p447w1.N.f80118a
                java.lang.Object r1 = r1.q(r2, r0)
                java.lang.Number r1 = (java.lang.Number) r1
                float r1 = r1.floatValue()
                w1.q r3 = r3.f80189d
                w1.O r0 = p447w1.O.f80119a
                java.lang.Object r2 = r3.q(r2, r0)
                java.lang.Number r2 = (java.lang.Number) r2
                float r2 = r2.floatValue()
                int r1 = java.lang.Float.compare(r1, r2)
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> implements java.util.Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.Comparator f80123a;

        public b(java.util.Comparator r2) {
                r1 = this;
                o1.E$c r0 = p291o1.E.f66463u0
                r1.<init>()
                r1.f80123a = r2
                return
        }

        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
                r0 = this;
                java.util.Comparator r0 = r0.f80123a
                int r0 = r0.compare(r1, r2)
                if (r0 == 0) goto L9
                return r0
            L9:
                w1.y r1 = (p447w1.y) r1
                o1.E r0 = r1.f80188c
                w1.y r2 = (p447w1.y) r2
                o1.E r1 = r2.f80188c
                o1.D r2 = p291o1.E.f66466x0
                int r0 = r2.compare(r0, r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> implements java.util.Comparator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ w1.P.b f80124a;

        public c(w1.P.b r1) {
                r0 = this;
                r0.<init>()
                r0.f80124a = r1
                return
        }

        @Override // java.util.Comparator
        public final int compare(T r1, T r2) {
                r0 = this;
                w1.P$b r0 = r0.f80124a
                int r0 = r0.compare(r1, r2)
                if (r0 == 0) goto L9
                return r0
            L9:
                w1.y r1 = (p447w1.y) r1
                int r0 = r1.f80192g
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                w1.y r2 = (p447w1.y) r2
                int r1 = r2.f80192g
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                int r0 = com.apple.android.music.library3.librarypin.o.g(r0, r1)
                return r0
        }
    }

    static {
            r0 = 2
            java.util.Comparator[] r1 = new java.util.Comparator[r0]
            r2 = 0
        L4:
            if (r2 >= r0) goto L1e
            if (r2 != 0) goto Lb
            w1.m r3 = p447w1.C6558m.f80146a
            goto Ld
        Lb:
            w1.j r3 = p447w1.C6555j.f80140a
        Ld:
            o1.E$c r4 = p291o1.E.f66463u0
            w1.P$b r4 = new w1.P$b
            r4.<init>(r3)
            w1.P$c r3 = new w1.P$c
            r3.<init>(r4)
            r1[r2] = r3
            int r2 = r2 + 1
            goto L4
        L1e:
            p447w1.P.f80120a = r1
            w1.P$a r0 = w1.P.a.f80122a
            p447w1.P.f80121b = r0
            return
    }

    public static final void a(p447w1.y r3, java.util.ArrayList r4, Y5.t r5, p312p1.C5691x r6, F.B r7) {
            w1.q r0 = r3.f80189d
            w1.K<java.lang.Boolean> r1 = p447w1.D.f80077m
            w1.Q r2 = p447w1.Q.f80125a
            java.lang.Object r0 = r0.q(r1, r2)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L1e
            java.lang.Object r1 = r6.invoke(r3)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L2d
        L1e:
            java.lang.Object r1 = r5.invoke(r3)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L2d
            r4.add(r3)
        L2d:
            r1 = 7
            if (r0 == 0) goto L3e
            java.util.List r4 = p447w1.y.j(r1, r3)
            java.util.ArrayList r4 = b(r3, r5, r6, r4)
            int r3 = r3.f80192g
            r7.i(r3, r4)
            return
        L3e:
            java.util.List r3 = p447w1.y.j(r1, r3)
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
            r1 = 0
        L4a:
            if (r1 >= r0) goto L58
            java.lang.Object r2 = r3.get(r1)
            w1.y r2 = (p447w1.y) r2
            a(r2, r4, r5, r6, r7)
            int r1 = r1 + 1
            goto L4a
        L58:
            return
    }

    public static final java.util.ArrayList b(p447w1.y r18, Y5.t r19, p312p1.C5691x r20, java.util.List r21) {
            r0 = r20
            r1 = r21
            r2 = 1
            F.B r3 = F.C1104l.f3644a
            F.B r3 = new F.B
            r3.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r5 = r1
            java.util.Collection r5 = (java.util.Collection) r5
            int r5 = r5.size()
            r7 = 0
        L19:
            if (r7 >= r5) goto L28
            java.lang.Object r8 = r1.get(r7)
            w1.y r8 = (p447w1.y) r8
            r9 = r19
            a(r8, r4, r9, r0, r3)
            int r7 = r7 + r2
            goto L19
        L28:
            r7 = r18
            o1.E r1 = r7.f80188c
            O1.n r1 = r1.f66483c0
            O1.n r5 = O1.n.Rtl
            if (r1 != r5) goto L34
            r1 = r2
            goto L35
        L34:
            r1 = 0
        L35:
            java.util.ArrayList r5 = new java.util.ArrayList
            int r7 = r4.size()
            int r7 = r7 / 2
            r5.<init>(r7)
            int r7 = p042bi.o.s(r4)
            if (r7 < 0) goto Lf9
            r8 = 0
        L47:
            java.lang.Object r9 = r4.get(r8)
            w1.y r9 = (p447w1.y) r9
            if (r8 == 0) goto Ldb
            U0.d r10 = r9.h()
            U0.d r11 = r9.h()
            float r10 = r10.f21746b
            float r11 = r11.f21748d
            int r12 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r12 < 0) goto L61
            r12 = r2
            goto L62
        L61:
            r12 = 0
        L62:
            int r13 = p042bi.o.s(r5)
            if (r13 < 0) goto Ldb
            r14 = 0
        L69:
            java.lang.Object r15 = r5.get(r14)
            kotlin.Pair r15 = (kotlin.Pair) r15
            java.lang.Object r15 = r15.getFirst()
            U0.d r15 = (U0.d) r15
            r16 = r2
            float r2 = r15.f21746b
            float r6 = r15.f21748d
            int r17 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r17 < 0) goto L82
            r17 = r16
            goto L84
        L82:
            r17 = 0
        L84:
            if (r12 != 0) goto Ld4
            if (r17 != 0) goto Ld4
            float r2 = java.lang.Math.max(r10, r2)
            float r17 = java.lang.Math.min(r11, r6)
            int r2 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r2 >= 0) goto Ld4
            U0.d r2 = new U0.d
            float r12 = r15.f21745a
            r13 = 0
            float r12 = java.lang.Math.max(r12, r13)
            float r13 = r15.f21746b
            float r10 = java.lang.Math.max(r13, r10)
            float r13 = r15.f21747c
            r15 = 2139095040(0x7f800000, float:Infinity)
            float r13 = java.lang.Math.min(r13, r15)
            float r6 = java.lang.Math.min(r6, r11)
            r2.<init>(r12, r10, r13, r6)
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.Object r10 = r5.get(r14)
            kotlin.Pair r10 = (kotlin.Pair) r10
            java.lang.Object r10 = r10.getSecond()
            r6.<init>(r2, r10)
            r5.set(r14, r6)
            java.lang.Object r2 = r5.get(r14)
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r2 = r2.getSecond()
            java.util.List r2 = (java.util.List) r2
            r2.add(r9)
            goto Lf1
        Ld4:
            if (r14 == r13) goto Ldd
            int r14 = r14 + 1
            r2 = r16
            goto L69
        Ldb:
            r16 = r2
        Ldd:
            U0.d r2 = r9.h()
            kotlin.Pair r6 = new kotlin.Pair
            w1.y[] r9 = new p447w1.y[]{r9}
            java.util.ArrayList r9 = p042bi.o.v(r9)
            r6.<init>(r2, r9)
            r5.add(r6)
        Lf1:
            if (r8 == r7) goto Lfb
            int r8 = r8 + 1
            r2 = r16
            goto L47
        Lf9:
            r16 = r2
        Lfb:
            w1.S r2 = p447w1.S.f80126a
            p042bi.s.P(r5, r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1 = r1 ^ 1
            java.util.Comparator<w1.y>[] r4 = p447w1.P.f80120a
            r1 = r4[r1]
            int r4 = r5.size()
            r6 = 0
        L110:
            if (r6 >= r4) goto L12d
            java.lang.Object r7 = r5.get(r6)
            kotlin.Pair r7 = (kotlin.Pair) r7
            java.lang.Object r8 = r7.getSecond()
            java.util.List r8 = (java.util.List) r8
            p042bi.s.P(r8, r1)
            java.lang.Object r7 = r7.getSecond()
            java.util.Collection r7 = (java.util.Collection) r7
            r2.addAll(r7)
            int r6 = r6 + 1
            goto L110
        L12d:
            w1.M r1 = new w1.M
            w1.P$a r4 = p447w1.P.f80121b
            r1.<init>(r4)
            p042bi.s.P(r2, r1)
            r6 = 0
        L138:
            int r1 = p042bi.o.s(r2)
            if (r6 > r1) goto L173
            java.lang.Object r1 = r2.get(r6)
            w1.y r1 = (p447w1.y) r1
            int r1 = r1.f80192g
            java.lang.Object r1 = r3.b(r1)
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L170
            java.lang.Object r4 = r2.get(r6)
            java.lang.Object r4 = r0.invoke(r4)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 != 0) goto L162
            r2.remove(r6)
            goto L164
        L162:
            int r6 = r6 + 1
        L164:
            r4 = r1
            java.util.Collection r4 = (java.util.Collection) r4
            r2.addAll(r6, r4)
            int r1 = r1.size()
            int r6 = r6 + r1
            goto L138
        L170:
            int r6 = r6 + 1
            goto L138
        L173:
            return r2
    }
}
