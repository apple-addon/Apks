package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X<T> implements I.A<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I.X.b<T> f6687a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends Aj.C {
        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public a(java.lang.Object r2) {
                r1 = this;
                I.C r0 = I.D.f6597d
                r1.<init>()
                r1.f499a = r2
                r1.f500b = r0
                return
        }

        public final boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r4 != r3) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof I.X.a
                if (r1 != 0) goto L9
                goto L24
            L9:
                I.X$a r4 = (I.X.a) r4
                java.lang.Object r1 = r4.f499a
                java.lang.Object r2 = r3.f499a
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                if (r1 == 0) goto L24
                java.lang.Object r4 = r4.f500b
                I.B r4 = (I.B) r4
                java.lang.Object r3 = r3.f500b
                I.B r3 = (I.B) r3
                boolean r3 = kotlin.jvm.internal.l.c(r4, r3)
                if (r3 == 0) goto L24
                return r0
            L24:
                r3 = 0
                return r3
        }

        public final int hashCode() {
                r3 = this;
                r0 = 0
                java.lang.Object r1 = r3.f499a
                if (r1 == 0) goto La
                int r1 = r1.hashCode()
                goto Lb
            La:
                r1 = r0
            Lb:
                r2 = 31
                int r1 = r1 * r2
                int r0 = I.W.a(r0, r1, r2)
                java.lang.Object r3 = r3.f500b
                I.B r3 = (I.B) r3
                int r3 = r3.hashCode()
                int r3 = r3 + r0
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<T> extends I.Y<T, I.X.a<T>> {
        public b() {
                r0 = this;
                r0.<init>()
                return
        }

        public final I.X.a b(int r2, java.lang.Object r3) {
                r1 = this;
                I.X$a r0 = new I.X$a
                r0.<init>(r3)
                F.B<E extends Aj.C> r1 = r1.f6691c
                r1.i(r2, r0)
                return r0
        }
    }

    public X(I.X.b<T> r1) {
            r0 = this;
            r0.<init>()
            r0.f6687a = r1
            return
    }

    @Override // I.InterfaceC1249l
    public final /* bridge */ /* synthetic */ I.j1 a(I.S0 r1) {
            r0 = this;
            I.t1 r0 = r0.f(r1)
            return r0
    }

    @Override // I.A, I.InterfaceC1249l
    public final /* bridge */ /* synthetic */ I.n1 a(I.S0 r1) {
            r0 = this;
            I.t1 r0 = r0.f(r1)
            return r0
    }

    public final <V extends I.AbstractC1262s> I.t1<V> f(I.S0<T, V> r21) {
            r20 = this;
            F.A r1 = new F.A
            r0 = r20
            I.X$b<T> r0 = r0.f6687a
            F.B<E extends Aj.C> r2 = r0.f6691c
            int r3 = r2.f3643e
            int r3 = r3 + 2
            r1.<init>(r3)
            F.B r3 = new F.B
            int r4 = r2.f3643e
            r3.<init>(r4)
            int[] r4 = r2.f3640b
            java.lang.Object[] r5 = r2.f3641c
            long[] r6 = r2.f3639a
            int r7 = r6.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L8b
            r9 = 0
        L22:
            r10 = r6[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L8d
            int r12 = r9 - r7
            int r12 = ~r12
            int r12 = r12 >>> 31
            r13 = 8
            int r12 = 8 - r12
            r14 = 0
        L3c:
            if (r14 >= r12) goto L83
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r10
            r17 = 128(0x80, double:6.3E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L72
            int r15 = r9 << 3
            int r15 = r15 + r14
            r8 = r4[r15]
            r15 = r5[r15]
            I.X$a r15 = (I.X.a) r15
            r1.e(r8)
            r16 = r13
            I.s1 r13 = new I.s1
            r17 = r4
            oi.l r4 = r21.a()
            r18 = r5
            java.lang.Object r5 = r15.f499a
            java.lang.Object r4 = r4.invoke(r5)
            I.s r4 = (I.AbstractC1262s) r4
            java.lang.Object r5 = r15.f500b
            I.B r5 = (I.B) r5
            r13.<init>(r4, r5)
            r3.i(r8, r13)
            goto L78
        L72:
            r17 = r4
            r18 = r5
            r16 = r13
        L78:
            long r10 = r10 >> r16
            int r14 = r14 + 1
            r13 = r16
            r4 = r17
            r5 = r18
            goto L3c
        L83:
            r17 = r4
            r18 = r5
            r4 = r13
            if (r12 != r4) goto L8b
            goto L91
        L8b:
            r4 = 0
            goto L9a
        L8d:
            r17 = r4
            r18 = r5
        L91:
            if (r9 == r7) goto L8b
            int r9 = r9 + 1
            r4 = r17
            r5 = r18
            goto L22
        L9a:
            boolean r5 = r2.a(r4)
            if (r5 != 0) goto La3
            r1.d()
        La3:
            int r4 = r0.f6689a
            boolean r2 = r2.a(r4)
            if (r2 != 0) goto Lb0
            int r2 = r0.f6689a
            r1.e(r2)
        Lb0:
            int r2 = r1.f3637b
            if (r2 != 0) goto Lb5
            goto Lc0
        Lb5:
            int[] r4 = r1.f3636a
            java.lang.String r5 = "<this>"
            kotlin.jvm.internal.l.g(r4, r5)
            r5 = 0
            java.util.Arrays.sort(r4, r5, r2)
        Lc0:
            I.t1 r2 = new I.t1
            r4 = r2
            r2 = r3
            int r3 = r0.f6689a
            int r0 = r0.f6690b
            I.C r5 = I.D.f6597d
            r19 = r4
            r4 = r0
            r0 = r19
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
    }
}
