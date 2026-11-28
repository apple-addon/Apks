package p506z0;

/* JADX INFO: renamed from: z0.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6991o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p506z0.l1 f86086a;

    public C6991o0(p506z0.l1 r1) {
            r0 = this;
            r0.<init>()
            r0.f86086a = r1
            return
    }

    public static final void a(p506z0.o1 r1, int r2) {
        L0:
            int r0 = r1.f86107v
            if (r0 < 0) goto Lf
            int r0 = r1.f86106u
            if (r0 > r2) goto Lf
            r1.O()
            r1.j()
            goto L0
        Lf:
            return
    }

    public final F.K b(p506z0.InterfaceC6959c r11, F.P r12) {
            r10 = this;
            r0 = 1
            java.lang.Object[] r1 = r12.f3526a
            int r2 = r12.f3527b
            r3 = 0
            r4 = r3
        L7:
            z0.l1 r5 = r10.f86086a
            if (r4 >= r2) goto L3a
            r6 = r1[r4]
            z0.p0 r6 = (p506z0.C6993p0) r6
            z0.a r6 = r6.f86115e
            boolean r6 = r5.q(r6)
            if (r6 != 0) goto L38
            F.H r1 = new F.H
            r2 = 0
            r1.<init>(r2)
            java.lang.Object[] r2 = r12.f3526a
            int r12 = r12.f3527b
            r4 = r3
        L22:
            if (r4 >= r12) goto L36
            r6 = r2[r4]
            r7 = r6
            z0.p0 r7 = (p506z0.C6993p0) r7
            z0.a r7 = r7.f86115e
            boolean r7 = r5.q(r7)
            if (r7 == 0) goto L34
            r1.g(r6)
        L34:
            int r4 = r4 + r0
            goto L22
        L36:
            r12 = r1
            goto L3a
        L38:
            int r4 = r4 + r0
            goto L7
        L3a:
            Ba.f0 r1 = new Ba.f0
            r2 = 8
            r1.<init>(r10, r2)
            int r10 = r12.f3527b
            if (r10 > r0) goto L46
            goto L99
        L46:
            java.lang.Object r10 = r12.b(r3)
            java.lang.Object r10 = r1.invoke(r10)
            java.lang.Comparable r10 = (java.lang.Comparable) r10
            int r2 = r12.f3527b
            r4 = r0
        L53:
            if (r4 >= r2) goto L99
            java.lang.Object r6 = r12.b(r4)
            java.lang.Object r6 = r1.invoke(r6)
            java.lang.Comparable r6 = (java.lang.Comparable) r6
            int r10 = r10.compareTo(r6)
            if (r10 <= 0) goto L96
            F.H r10 = new F.H
            int r2 = r12.f3527b
            r10.<init>(r2)
            java.lang.Object[] r2 = r12.f3526a
            int r12 = r12.f3527b
            r4 = r3
        L71:
            if (r4 >= r12) goto L7a
            r6 = r2[r4]
            r10.g(r6)
            int r4 = r4 + r0
            goto L71
        L7a:
            F.H$b<E> r12 = r10.f3483c
            if (r12 == 0) goto L7f
            goto L86
        L7f:
            F.H$b r12 = new F.H$b
            r12.<init>(r10)
            r10.f3483c = r12
        L86:
            F.H<T> r2 = r12.f3486a
            int r2 = r2.f3527b
            if (r2 <= r0) goto L94
            B0.a r2 = new B0.a
            r2.<init>(r1, r3)
            p042bi.s.P(r12, r2)
        L94:
            r12 = r10
            goto L99
        L96:
            int r4 = r4 + r0
            r10 = r6
            goto L53
        L99:
            boolean r10 = r12.d()
            if (r10 == 0) goto La7
            F.K r10 = F.W.f3553b
            java.lang.String r11 = "null cannot be cast to non-null type androidx.collection.ScatterMap<K of androidx.collection.ScatterMapKt.emptyScatterMap, V of androidx.collection.ScatterMapKt.emptyScatterMap>"
            kotlin.jvm.internal.l.e(r10, r11)
            return r10
        La7:
            F.K r10 = F.W.b()
            z0.o1 r1 = r5.g()
            java.lang.Object[] r2 = r12.f3526a     // Catch: java.lang.Throwable -> L100
            int r12 = r12.f3527b     // Catch: java.lang.Throwable -> L100
            r4 = r3
        Lb4:
            if (r4 >= r12) goto L102
            r5 = r2[r4]     // Catch: java.lang.Throwable -> L100
            z0.p0 r5 = (p506z0.C6993p0) r5     // Catch: java.lang.Throwable -> L100
            z0.a r6 = r5.f86115e     // Catch: java.lang.Throwable -> L100
            int r6 = r1.c(r6)     // Catch: java.lang.Throwable -> L100
            int[] r7 = r1.f86088b     // Catch: java.lang.Throwable -> L100
            int r7 = r1.G(r6, r7)     // Catch: java.lang.Throwable -> L100
            a(r1, r7)     // Catch: java.lang.Throwable -> L100
            a(r1, r7)     // Catch: java.lang.Throwable -> L100
        Lcc:
            int r8 = r1.f86105t     // Catch: java.lang.Throwable -> L100
            if (r8 == r7) goto Le4
            int r9 = r1.f86106u     // Catch: java.lang.Throwable -> L100
            if (r8 != r9) goto Ld5
            goto Le4
        Ld5:
            int r9 = r1.u(r8)     // Catch: java.lang.Throwable -> L100
            int r9 = r9 + r8
            if (r7 >= r9) goto Le0
            r1.R()     // Catch: java.lang.Throwable -> L100
            goto Lcc
        Le0:
            r1.N()     // Catch: java.lang.Throwable -> L100
            goto Lcc
        Le4:
            if (r8 != r7) goto Le7
            goto Lec
        Le7:
            java.lang.String r7 = "Unexpected slot table structure"
            p506z0.C7003v.a(r7)     // Catch: java.lang.Throwable -> L100
        Lec:
            r1.R()     // Catch: java.lang.Throwable -> L100
            int r7 = r1.f86105t     // Catch: java.lang.Throwable -> L100
            int r6 = r6 - r7
            r1.a(r6)     // Catch: java.lang.Throwable -> L100
            z0.L r6 = r5.f86113c     // Catch: java.lang.Throwable -> L100
            z0.o0 r6 = p506z0.C7003v.c(r6, r5, r1, r11)     // Catch: java.lang.Throwable -> L100
            r10.m(r5, r6)     // Catch: java.lang.Throwable -> L100
            int r4 = r4 + r0
            goto Lb4
        L100:
            r10 = move-exception
            goto L10e
        L102:
            r11 = 2147483647(0x7fffffff, float:NaN)
            a(r1, r11)     // Catch: java.lang.Throwable -> L100
            kotlin.Unit r11 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L100
            r1.e(r0)
            return r10
        L10e:
            r1.e(r3)
            throw r10
    }
}
