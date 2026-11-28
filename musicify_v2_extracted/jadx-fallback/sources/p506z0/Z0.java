package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z0<N> implements p506z0.InterfaceC6959c<N> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.A f85992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F.H<java.lang.Object> f85993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final N f85994c;

    public Z0(N r3) {
            r2 = this;
            r2.<init>()
            F.A r0 = new F.A
            r0.<init>()
            r2.f85992a = r0
            F.H r0 = new F.H
            r1 = 0
            r0.<init>(r1)
            r2.f85993b = r0
            r2.f85994c = r3
            return
    }

    @Override // p506z0.InterfaceC6959c
    public final void a(java.lang.Object r3, p308oi.p r4) {
            r2 = this;
            F.A r0 = r2.f85992a
            r1 = 7
            r0.e(r1)
            F.H<java.lang.Object> r2 = r2.f85993b
            r2.g(r4)
            r2.g(r3)
            return
    }

    @Override // p506z0.InterfaceC6959c
    public final N b() {
            r0 = this;
            N r0 = r0.f85994c
            return r0
    }

    @Override // p506z0.InterfaceC6959c
    public final void c(int r2, int r3, int r4) {
            r1 = this;
            F.A r1 = r1.f85992a
            r0 = 3
            r1.e(r0)
            r1.e(r2)
            r1.e(r3)
            r1.e(r4)
            return
    }

    @Override // p506z0.InterfaceC6959c
    public final void d(int r2, int r3) {
            r1 = this;
            F.A r1 = r1.f85992a
            r0 = 2
            r1.e(r0)
            r1.e(r2)
            r1.e(r3)
            return
    }

    @Override // p506z0.InterfaceC6959c
    public final void e(int r3, N r4) {
            r2 = this;
            F.A r0 = r2.f85992a
            r1 = 6
            r0.e(r1)
            r0.e(r3)
            F.H<java.lang.Object> r2 = r2.f85993b
            r2.g(r4)
            return
    }

    public final void f(p310p.b r11, H0.o r12) {
            r10 = this;
            F.A r3 = r10.f85992a
            int r0 = r3.f3637b
            F.H r2 = new F.H
            r1 = 0
            r2.<init>(r1)
            r11.getClass()
            r1 = 0
            r4 = r1
            r5 = r4
            r6 = r5
        L11:
            F.H<java.lang.Object> r1 = r10.f85993b
            if (r4 >= r0) goto Lcd
            int r7 = r4 + 1
            int r8 = r3.b(r4)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            switch(r8) {
                case 0: goto Lc9;
                case 1: goto Lbe;
                case 2: goto Lad;
                case 3: goto L8c;
                case 4: goto L88;
                case 5: goto L78;
                case 6: goto L62;
                case 7: goto L46;
                case 8: goto L1f;
                default: goto L1e;
            }     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
        L1e:
            goto L60
        L1f:
            java.lang.Object r4 = r11.f67475c     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            boolean r8 = r4 instanceof p506z0.InterfaceC6980j     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            if (r8 == 0) goto L3f
            r8 = r4
            z0.j r8 = (p506z0.InterfaceC6980j) r8     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            B0.c<java.lang.Object> r9 = r12.f5958f     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            boolean r9 = r9.s(r8)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            if (r9 == 0) goto L3f
            r8.e()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            goto L3f
        L34:
            r5 = r10
            r4 = r7
            goto Le0
        L38:
            r0 = move-exception
            r10 = r0
            goto Le8
        L3c:
            r0 = move-exception
            r10 = r0
            goto L34
        L3f:
            r2.g(r4)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            r11.k()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            goto L60
        L46:
            int r4 = r5 + 1
            java.lang.Object r8 = r1.b(r5)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            java.lang.String r9 = "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>"
            kotlin.jvm.internal.l.e(r8, r9)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            r9 = 2
            kotlin.jvm.internal.J.d(r9, r8)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            oi.p r8 = (p308oi.p) r8     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            int r5 = r5 + 2
            java.lang.Object r4 = r1.b(r4)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            r11.a(r4, r8)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
        L60:
            r4 = r7
            goto L11
        L62:
            int r4 = r4 + 2
            int r7 = r3.b(r7)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L73
            int r8 = r5 + 1
            java.lang.Object r5 = r1.b(r5)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L73
            r11.e(r7, r5)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L73
        L71:
            r5 = r8
            goto L11
        L73:
            r0 = move-exception
            r10 = r0
            r5 = r10
            goto Le0
        L78:
            int r4 = r4 + 2
            int r7 = r3.b(r7)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L73
            int r8 = r5 + 1
            java.lang.Object r5 = r1.b(r5)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L73
            r11.i(r7, r5)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L73
            goto L71
        L88:
            r11.clear()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            goto L60
        L8c:
            int r8 = r4 + 2
            int r7 = r3.b(r7)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> La8
            int r9 = r4 + 3
            int r8 = r3.b(r8)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> La3
            int r4 = r4 + 4
            int r9 = r3.b(r9)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L73
            r11.c(r7, r8, r9)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L73
            goto L11
        La3:
            r0 = move-exception
            r10 = r0
            r5 = r10
            r4 = r9
            goto Le0
        La8:
            r0 = move-exception
            r10 = r0
            r5 = r10
            r4 = r8
            goto Le0
        Lad:
            int r8 = r4 + 2
            int r7 = r3.b(r7)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> La8
            int r4 = r4 + 3
            int r8 = r3.b(r8)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L73
            r11.d(r7, r8)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L73
            goto L11
        Lbe:
            int r4 = r5 + 1
            java.lang.Object r5 = r1.b(r5)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            r11.j(r5)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            r5 = r4
            goto L60
        Lc9:
            r11.l()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L3c
            goto L60
        Lcd:
            int r10 = r1.f3527b     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L73
            if (r5 != r10) goto Ld2
            goto Ld7
        Ld2:
            java.lang.String r10 = "Applier operation size mismatch"
            p506z0.C7003v.a(r10)     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L73
        Ld7:
            r1.j()     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L73
            r3.f3637b = r6     // Catch: java.lang.Throwable -> L38 java.lang.Exception -> L73
            r11.g()
            return
        Le0:
            z0.l r0 = new z0.l     // Catch: java.lang.Throwable -> L38
            int r4 = r4 + (-1)
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L38
            throw r0     // Catch: java.lang.Throwable -> L38
        Le8:
            r11.g()
            throw r10
    }

    @Override // p506z0.InterfaceC6959c
    public final void i(int r3, N r4) {
            r2 = this;
            F.A r0 = r2.f85992a
            r1 = 5
            r0.e(r1)
            r0.e(r3)
            F.H<java.lang.Object> r2 = r2.f85993b
            r2.g(r4)
            return
    }

    @Override // p506z0.InterfaceC6959c
    public final void j(N r3) {
            r2 = this;
            F.A r0 = r2.f85992a
            r1 = 1
            r0.e(r1)
            F.H<java.lang.Object> r2 = r2.f85993b
            r2.g(r3)
            return
    }

    @Override // p506z0.InterfaceC6959c
    public final void k() {
            r1 = this;
            F.A r1 = r1.f85992a
            r0 = 8
            r1.e(r0)
            return
    }

    @Override // p506z0.InterfaceC6959c
    public final void l() {
            r1 = this;
            F.A r1 = r1.f85992a
            r0 = 0
            r1.e(r0)
            return
    }
}
