package M0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends M0.C1640b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final M0.C1640b f11874o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f11875p;

    public c(long r1, M0.l r3, p308oi.l<java.lang.Object, kotlin.Unit> r4, p308oi.l<java.lang.Object, kotlin.Unit> r5, M0.C1640b r6) {
            r0 = this;
            r0.<init>(r1, r3, r4, r5)
            r0.f11874o = r6
            r6.k()
            return
    }

    @Override // M0.C1640b, M0.g
    public final void c() {
            r1 = this;
            boolean r0 = r1.f11882c
            if (r0 != 0) goto L13
            super.c()
            boolean r0 = r1.f11875p
            if (r0 != 0) goto L13
            r0 = 1
            r1.f11875p = r0
            M0.b r1 = r1.f11874o
            r1.l()
        L13:
            return
    }

    @Override // M0.C1640b
    public final M0.i w() {
            r11 = this;
            r0 = 1
            M0.b r1 = r11.f11874o
            boolean r2 = r1.f11873m
            if (r2 != 0) goto Lb
            boolean r2 = r1.f11882c
            if (r2 == 0) goto Le
        Lb:
            r3 = r11
            goto Lf5
        Le:
            F.L<M0.w> r6 = r11.f11869h
            long r9 = r11.f11881b
            r2 = 0
            if (r6 == 0) goto L25
            long r3 = r1.g()
            M0.b r1 = r11.f11874o
            M0.l r1 = r1.d()
            java.util.HashMap r1 = M0.n.b(r3, r11, r1)
            r7 = r1
            goto L26
        L25:
            r7 = r2
        L26:
            java.lang.Object r1 = M0.n.f11908c
            monitor-enter(r1)
            M0.n.c(r11)     // Catch: java.lang.Throwable -> L63
            if (r6 == 0) goto L32
            int r3 = r6.f3557d     // Catch: java.lang.Throwable -> L63
            if (r3 != 0) goto L34
        L32:
            r3 = r11
            goto L67
        L34:
            M0.b r3 = r11.f11874o     // Catch: java.lang.Throwable -> L63
            long r4 = r3.g()     // Catch: java.lang.Throwable -> L63
            M0.b r3 = r11.f11874o     // Catch: java.lang.Throwable -> L63
            M0.l r8 = r3.d()     // Catch: java.lang.Throwable -> L63
            r3 = r11
            M0.i r11 = r3.z(r4, r6, r7, r8)     // Catch: java.lang.Throwable -> L63
            M0.i$b r4 = M0.i.b.f11885a     // Catch: java.lang.Throwable -> L63
            boolean r4 = kotlin.jvm.internal.l.c(r11, r4)     // Catch: java.lang.Throwable -> L63
            if (r4 != 0) goto L4f
            monitor-exit(r1)
            return r11
        L4f:
            M0.b r11 = r3.f11874o     // Catch: java.lang.Throwable -> L63
            F.L r11 = r11.x()     // Catch: java.lang.Throwable -> L63
            if (r11 == 0) goto L5b
            r11.j(r6)     // Catch: java.lang.Throwable -> L63
            goto L6c
        L5b:
            M0.b r11 = r3.f11874o     // Catch: java.lang.Throwable -> L63
            r11.B(r6)     // Catch: java.lang.Throwable -> L63
            r3.f11869h = r2     // Catch: java.lang.Throwable -> L63
            goto L6c
        L63:
            r0 = move-exception
            r11 = r0
            goto Lf3
        L67:
            r3.a()     // Catch: java.lang.Throwable -> L63
            kotlin.Unit r11 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L63
        L6c:
            M0.b r11 = r3.f11874o     // Catch: java.lang.Throwable -> L63
            long r4 = r11.g()     // Catch: java.lang.Throwable -> L63
            int r11 = kotlin.jvm.internal.l.i(r4, r9)     // Catch: java.lang.Throwable -> L63
            if (r11 >= 0) goto L7d
            M0.b r11 = r3.f11874o     // Catch: java.lang.Throwable -> L63
            r11.v()     // Catch: java.lang.Throwable -> L63
        L7d:
            M0.b r11 = r3.f11874o     // Catch: java.lang.Throwable -> L63
            M0.l r2 = r11.d()     // Catch: java.lang.Throwable -> L63
            M0.l r2 = r2.e(r9)     // Catch: java.lang.Throwable -> L63
            M0.l r4 = r3.f11871j     // Catch: java.lang.Throwable -> L63
            M0.l r2 = r2.d(r4)     // Catch: java.lang.Throwable -> L63
            r11.r(r2)     // Catch: java.lang.Throwable -> L63
            M0.b r11 = r3.f11874o     // Catch: java.lang.Throwable -> L63
            r11.A(r9)     // Catch: java.lang.Throwable -> L63
            M0.b r11 = r3.f11874o     // Catch: java.lang.Throwable -> L63
            int r2 = r3.f11883d     // Catch: java.lang.Throwable -> L63
            r4 = -1
            r3.f11883d = r4     // Catch: java.lang.Throwable -> L63
            if (r2 < 0) goto Lb1
            int[] r4 = r11.f11872k     // Catch: java.lang.Throwable -> L63
            java.lang.String r5 = "<this>"
            kotlin.jvm.internal.l.g(r4, r5)     // Catch: java.lang.Throwable -> L63
            int r5 = r4.length     // Catch: java.lang.Throwable -> L63
            int r6 = r5 + 1
            int[] r4 = java.util.Arrays.copyOf(r4, r6)     // Catch: java.lang.Throwable -> L63
            r4[r5] = r2     // Catch: java.lang.Throwable -> L63
            r11.f11872k = r4     // Catch: java.lang.Throwable -> L63
            goto Lb4
        Lb1:
            r11.getClass()     // Catch: java.lang.Throwable -> L63
        Lb4:
            M0.b r11 = r3.f11874o     // Catch: java.lang.Throwable -> L63
            M0.l r2 = r3.f11871j     // Catch: java.lang.Throwable -> L63
            r11.getClass()     // Catch: java.lang.Throwable -> L63
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L63
            M0.l r4 = r11.f11871j     // Catch: java.lang.Throwable -> Lef
            M0.l r2 = r4.g(r2)     // Catch: java.lang.Throwable -> Lef
            r11.f11871j = r2     // Catch: java.lang.Throwable -> Lef
            kotlin.Unit r11 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Lef
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L63
            M0.b r11 = r3.f11874o     // Catch: java.lang.Throwable -> L63
            int[] r2 = r3.f11872k     // Catch: java.lang.Throwable -> L63
            r11.getClass()     // Catch: java.lang.Throwable -> L63
            int r4 = r2.length     // Catch: java.lang.Throwable -> L63
            if (r4 != 0) goto Ld2
            goto Lde
        Ld2:
            int[] r4 = r11.f11872k     // Catch: java.lang.Throwable -> L63
            int r5 = r4.length     // Catch: java.lang.Throwable -> L63
            if (r5 != 0) goto Ld8
            goto Ldc
        Ld8:
            int[] r2 = p242la.C5335f0.E(r4, r2)     // Catch: java.lang.Throwable -> L63
        Ldc:
            r11.f11872k = r2     // Catch: java.lang.Throwable -> L63
        Lde:
            monitor-exit(r1)
            r3.f11873m = r0
            boolean r11 = r3.f11875p
            if (r11 != 0) goto Lec
            r3.f11875p = r0
            M0.b r11 = r3.f11874o
            r11.l()
        Lec:
            M0.i$b r11 = M0.i.b.f11885a
            return r11
        Lef:
            r0 = move-exception
            r11 = r0
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L63
            throw r11     // Catch: java.lang.Throwable -> L63
        Lf3:
            monitor-exit(r1)
            throw r11
        Lf5:
            M0.i$a r11 = new M0.i$a
            r11.<init>(r3)
            return r11
    }
}
