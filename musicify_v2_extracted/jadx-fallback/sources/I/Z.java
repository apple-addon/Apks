package I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z<T> implements I.A<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I.Z.a<T> f6693a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends I.Y<T, I.X.a<T>> {
        public a() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    public Z(I.Z.a<T> r1) {
            r0 = this;
            r0.<init>()
            r0.f6693a = r1
            return
    }

    @Override // I.InterfaceC1249l
    public final /* bridge */ /* synthetic */ I.j1 a(I.S0 r1) {
            r0 = this;
            I.n1 r0 = r0.a(r1)
            return r0
    }

    @Override // I.A, I.InterfaceC1249l
    public final <V extends I.AbstractC1262s> I.n1<V> a(I.S0<T, V> r20) {
            r19 = this;
            r0 = r19
            I.Z$a<T> r0 = r0.f6693a
            F.A r1 = new F.A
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
            if (r7 < 0) goto L89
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
            if (r12 == 0) goto L8b
            int r12 = r9 - r7
            int r12 = ~r12
            int r12 = r12 >>> 31
            r13 = 8
            int r12 = 8 - r12
            r14 = 0
        L3c:
            if (r14 >= r12) goto L81
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r10
            r17 = 128(0x80, double:6.3E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L70
            int r15 = r9 << 3
            int r15 = r15 + r14
            r8 = r4[r15]
            r15 = r5[r15]
            I.X$a r15 = (I.X.a) r15
            r1.e(r8)
            r16 = r13
            kotlin.Pair r13 = new kotlin.Pair
            r17 = r4
            oi.l r4 = r20.a()
            r18 = r5
            java.lang.Object r5 = r15.f499a
            java.lang.Object r4 = r4.invoke(r5)
            java.lang.Object r5 = r15.f500b
            I.B r5 = (I.B) r5
            r13.<init>(r4, r5)
            r3.i(r8, r13)
            goto L76
        L70:
            r17 = r4
            r18 = r5
            r16 = r13
        L76:
            long r10 = r10 >> r16
            int r14 = r14 + 1
            r13 = r16
            r4 = r17
            r5 = r18
            goto L3c
        L81:
            r17 = r4
            r18 = r5
            r4 = r13
            if (r12 != r4) goto L89
            goto L8f
        L89:
            r4 = 0
            goto L98
        L8b:
            r17 = r4
            r18 = r5
        L8f:
            if (r9 == r7) goto L89
            int r9 = r9 + 1
            r4 = r17
            r5 = r18
            goto L22
        L98:
            boolean r5 = r2.a(r4)
            if (r5 != 0) goto La1
            r1.d()
        La1:
            int r4 = r0.f6689a
            boolean r2 = r2.a(r4)
            if (r2 != 0) goto Lae
            int r2 = r0.f6689a
            r1.e(r2)
        Lae:
            int r2 = r1.f3637b
            if (r2 != 0) goto Lb3
            goto Lbe
        Lb3:
            int[] r4 = r1.f3636a
            java.lang.String r5 = "<this>"
            kotlin.jvm.internal.l.g(r4, r5)
            r5 = 0
            java.util.Arrays.sort(r4, r5, r2)
        Lbe:
            I.u1 r2 = new I.u1
            int r4 = r0.f6689a
            int r0 = r0.f6690b
            r2.<init>(r1, r3, r4, r0)
            return r2
    }
}
