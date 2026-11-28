package R3;

/* JADX INFO: renamed from: R3.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1853c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z3.r f16708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Z3.InterfaceC2806n f16709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Z3.C2802j f16710c;

    public C1853c(Z3.r r1) {
            r0 = this;
            r0.<init>()
            r0.f16708a = r1
            return
    }

    public final long a() {
            r2 = this;
            Z3.j r2 = r2.f16710c
            if (r2 == 0) goto L7
            long r0 = r2.f28092d
            return r0
        L7:
            r0 = -1
            return r0
    }

    public final void b(F3.f r8, android.net.Uri r9, java.util.Map r10, long r11, long r13, R3.F r15) throws java.io.IOException {
            r7 = this;
            Z3.j r1 = new Z3.j
            r2 = r8
            r3 = r11
            r5 = r13
            r1.<init>(r2, r3, r5)
            r7.f16710c = r1
            Z3.n r8 = r7.f16709b
            if (r8 == 0) goto Lf
            return
        Lf:
            Z3.r r8 = r7.f16708a
            Z3.n[] r8 = r8.a(r9, r10)
            int r10 = r8.length
            Uf.E$a r10 = Uf.E.u(r10)
            int r11 = r8.length
            r12 = 1
            r13 = 0
            if (r11 != r12) goto L25
            r8 = r8[r13]
            r7.f16709b = r8
            goto L7c
        L25:
            int r11 = r8.length
            r14 = r13
        L27:
            if (r14 >= r11) goto L78
            r0 = r8[r14]
            boolean r2 = r0.b(r1)     // Catch: java.lang.Throwable -> L36 java.io.EOFException -> L66
            if (r2 == 0) goto L39
            r7.f16709b = r0     // Catch: java.lang.Throwable -> L36 java.io.EOFException -> L66
            r1.f28094f = r13
            goto L78
        L36:
            r0 = move-exception
            r8 = r0
            goto L54
        L39:
            java.util.List r0 = r0.e()     // Catch: java.lang.Throwable -> L36 java.io.EOFException -> L66
            r10.e(r0)     // Catch: java.lang.Throwable -> L36 java.io.EOFException -> L66
            Z3.n r0 = r7.f16709b
            if (r0 != 0) goto L4d
            long r5 = r1.f28092d
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 != 0) goto L4b
            goto L4d
        L4b:
            r0 = r13
            goto L4e
        L4d:
            r0 = r12
        L4e:
            F3.m.y(r0)
            r1.f28094f = r13
            goto L75
        L54:
            Z3.n r7 = r7.f16709b
            if (r7 != 0) goto L60
            long r9 = r1.f28092d
            int r7 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r7 != 0) goto L5f
            goto L60
        L5f:
            r12 = r13
        L60:
            F3.m.y(r12)
            r1.f28094f = r13
            throw r8
        L66:
            Z3.n r0 = r7.f16709b
            if (r0 != 0) goto L73
            long r5 = r1.f28092d
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 != 0) goto L71
            goto L73
        L71:
            r0 = r13
            goto L4e
        L73:
            r0 = r12
            goto L4e
        L75:
            int r14 = r14 + 1
            goto L27
        L78:
            Z3.n r11 = r7.f16709b
            if (r11 == 0) goto L82
        L7c:
            Z3.n r7 = r7.f16709b
            r7.a(r15)
            return
        L82:
            R3.U r7 = new R3.U
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "None of the available extractors ("
            r11.<init>(r12)
            Tf.f r12 = new Tf.f
            java.lang.String r13 = ", "
            r12.<init>(r13)
            Uf.l0 r8 = Uf.E.A(r8)
            H4.b r13 = new H4.b
            r13.<init>()
            java.util.AbstractList r8 = Uf.S.a(r13, r8)
            java.util.Iterator r8 = r8.iterator()
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r12.a(r13, r8)
            java.lang.String r8 = r13.toString()
            r11.append(r8)
            java.lang.String r8 = ") could read the stream."
            r11.append(r8)
            java.lang.String r8 = r11.toString()
            r9.getClass()
            Uf.l0 r9 = r10.g()
            r7.<init>(r8, r9)
            throw r7
    }
}
