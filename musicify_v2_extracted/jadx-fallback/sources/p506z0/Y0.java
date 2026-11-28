package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2", f = "Recomposer.kt", l = {598, 609}, m = "invokeSuspend", v = 1)
public final class Y0 extends p150gi.i implements p308oi.q<Nj.G, p506z0.InterfaceC6983k0, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.List f85978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.util.List f85979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.List f85980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public F.L f85981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public F.L f85982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public F.L f85983f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.util.Set f85984g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public F.L f85985h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f85986j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public /* synthetic */ p506z0.InterfaceC6983k0 f85987k;
    public final /* synthetic */ p506z0.U0 l;

    public Y0(p506z0.U0 r1, kotlin.coroutines.Continuation<? super p506z0.Y0> r2) {
            r0 = this;
            r0.l = r1
            r1 = 3
            r0.<init>(r1, r2)
            return
    }

    public static final void c(p506z0.U0 r22, java.util.List<p506z0.L> r23, java.util.List<p506z0.C6993p0> r24, java.util.List<p506z0.L> r25, F.L<p506z0.L> r26, F.L<p506z0.L> r27, F.L<java.lang.Object> r28, F.L<p506z0.L> r29) {
            r0 = r22
            r1 = r25
            r2 = r26
            r3 = r27
            r4 = r29
            java.lang.Object r5 = r0.f85932d
            monitor-enter(r5)
            r23.clear()     // Catch: java.lang.Throwable -> L2c
            r24.clear()     // Catch: java.lang.Throwable -> L2c
            r6 = r1
            java.util.Collection r6 = (java.util.Collection) r6     // Catch: java.lang.Throwable -> L2c
            int r6 = r6.size()     // Catch: java.lang.Throwable -> L2c
            r8 = 0
        L1b:
            if (r8 >= r6) goto L2f
            java.lang.Object r9 = r1.get(r8)     // Catch: java.lang.Throwable -> L2c
            z0.L r9 = (p506z0.L) r9     // Catch: java.lang.Throwable -> L2c
            r9.y()     // Catch: java.lang.Throwable -> L2c
            r0.O(r9)     // Catch: java.lang.Throwable -> L2c
            int r8 = r8 + 1
            goto L1b
        L2c:
            r0 = move-exception
            goto L10a
        L2f:
            r1.clear()     // Catch: java.lang.Throwable -> L2c
            java.lang.Object[] r1 = r2.f3555b     // Catch: java.lang.Throwable -> L2c
            long[] r6 = r2.f3554a     // Catch: java.lang.Throwable -> L2c
            int r8 = r6.length     // Catch: java.lang.Throwable -> L2c
            int r8 = r8 + (-2)
            r7 = 8
            r24 = 128(0x80, double:6.3E-322)
            if (r8 < 0) goto L7b
            r9 = 0
            r16 = 255(0xff, double:1.26E-321)
        L42:
            r11 = r6[r9]     // Catch: java.lang.Throwable -> L2c
            r10 = 7
            r18 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = ~r11     // Catch: java.lang.Throwable -> L2c
            long r13 = r13 << r10
            long r13 = r13 & r11
            long r13 = r13 & r18
            int r13 = (r13 > r18 ? 1 : (r13 == r18 ? 0 : -1))
            if (r13 == 0) goto L76
            int r13 = r9 - r8
            int r13 = ~r13     // Catch: java.lang.Throwable -> L2c
            int r13 = r13 >>> 31
            int r13 = 8 - r13
            r14 = 0
        L5b:
            if (r14 >= r13) goto L74
            long r20 = r11 & r16
            int r15 = (r20 > r24 ? 1 : (r20 == r24 ? 0 : -1))
            if (r15 >= 0) goto L70
            int r15 = r9 << 3
            int r15 = r15 + r14
            r15 = r1[r15]     // Catch: java.lang.Throwable -> L2c
            z0.L r15 = (p506z0.L) r15     // Catch: java.lang.Throwable -> L2c
            r15.y()     // Catch: java.lang.Throwable -> L2c
            r0.O(r15)     // Catch: java.lang.Throwable -> L2c
        L70:
            long r11 = r11 >> r7
            int r14 = r14 + 1
            goto L5b
        L74:
            if (r13 != r7) goto L83
        L76:
            if (r9 == r8) goto L83
            int r9 = r9 + 1
            goto L42
        L7b:
            r10 = 7
            r16 = 255(0xff, double:1.26E-321)
            r18 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
        L83:
            r2.e()     // Catch: java.lang.Throwable -> L2c
            java.lang.Object[] r1 = r3.f3555b     // Catch: java.lang.Throwable -> L2c
            long[] r2 = r3.f3554a     // Catch: java.lang.Throwable -> L2c
            int r6 = r2.length     // Catch: java.lang.Throwable -> L2c
            int r6 = r6 + (-2)
            if (r6 < 0) goto Lc0
            r8 = 0
        L90:
            r11 = r2[r8]     // Catch: java.lang.Throwable -> L2c
            long r13 = ~r11     // Catch: java.lang.Throwable -> L2c
            long r13 = r13 << r10
            long r13 = r13 & r11
            long r13 = r13 & r18
            int r9 = (r13 > r18 ? 1 : (r13 == r18 ? 0 : -1))
            if (r9 == 0) goto Lbb
            int r9 = r8 - r6
            int r9 = ~r9     // Catch: java.lang.Throwable -> L2c
            int r9 = r9 >>> 31
            int r9 = 8 - r9
            r13 = 0
        La3:
            if (r13 >= r9) goto Lb9
            long r14 = r11 & r16
            int r14 = (r14 > r24 ? 1 : (r14 == r24 ? 0 : -1))
            if (r14 >= 0) goto Lb5
            int r14 = r8 << 3
            int r14 = r14 + r13
            r14 = r1[r14]     // Catch: java.lang.Throwable -> L2c
            z0.L r14 = (p506z0.L) r14     // Catch: java.lang.Throwable -> L2c
            r14.z()     // Catch: java.lang.Throwable -> L2c
        Lb5:
            long r11 = r11 >> r7
            int r13 = r13 + 1
            goto La3
        Lb9:
            if (r9 != r7) goto Lc0
        Lbb:
            if (r8 == r6) goto Lc0
            int r8 = r8 + 1
            goto L90
        Lc0:
            r3.e()     // Catch: java.lang.Throwable -> L2c
            r28.e()     // Catch: java.lang.Throwable -> L2c
            java.lang.Object[] r1 = r4.f3555b     // Catch: java.lang.Throwable -> L2c
            long[] r2 = r4.f3554a     // Catch: java.lang.Throwable -> L2c
            int r3 = r2.length     // Catch: java.lang.Throwable -> L2c
            int r3 = r3 + (-2)
            if (r3 < 0) goto L103
            r6 = 0
        Ld0:
            r8 = r2[r6]     // Catch: java.lang.Throwable -> L2c
            long r11 = ~r8     // Catch: java.lang.Throwable -> L2c
            long r11 = r11 << r10
            long r11 = r11 & r8
            long r11 = r11 & r18
            int r11 = (r11 > r18 ? 1 : (r11 == r18 ? 0 : -1))
            if (r11 == 0) goto Lfe
            int r11 = r6 - r3
            int r11 = ~r11     // Catch: java.lang.Throwable -> L2c
            int r11 = r11 >>> 31
            int r11 = 8 - r11
            r12 = 0
        Le3:
            if (r12 >= r11) goto Lfc
            long r13 = r8 & r16
            int r13 = (r13 > r24 ? 1 : (r13 == r24 ? 0 : -1))
            if (r13 >= 0) goto Lf8
            int r13 = r6 << 3
            int r13 = r13 + r12
            r13 = r1[r13]     // Catch: java.lang.Throwable -> L2c
            z0.L r13 = (p506z0.L) r13     // Catch: java.lang.Throwable -> L2c
            r13.y()     // Catch: java.lang.Throwable -> L2c
            r0.O(r13)     // Catch: java.lang.Throwable -> L2c
        Lf8:
            long r8 = r8 >> r7
            int r12 = r12 + 1
            goto Le3
        Lfc:
            if (r11 != r7) goto L103
        Lfe:
            if (r6 == r3) goto L103
            int r6 = r6 + 1
            goto Ld0
        L103:
            r4.e()     // Catch: java.lang.Throwable -> L2c
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r5)
            return
        L10a:
            monitor-exit(r5)
            throw r0
    }

    public static final void i(java.util.List<p506z0.C6993p0> r6, p506z0.U0 r7) {
            r6.clear()
            java.lang.Object r0 = r7.f85932d
            monitor-enter(r0)
            java.util.ArrayList r1 = r7.l     // Catch: java.lang.Throwable -> L1e
            int r2 = r1.size()     // Catch: java.lang.Throwable -> L1e
            r3 = 0
        Ld:
            if (r3 >= r2) goto L20
            java.lang.Object r4 = r1.get(r3)     // Catch: java.lang.Throwable -> L1e
            z0.p0 r4 = (p506z0.C6993p0) r4     // Catch: java.lang.Throwable -> L1e
            r5 = r6
            java.util.Collection r5 = (java.util.Collection) r5     // Catch: java.lang.Throwable -> L1e
            r5.add(r4)     // Catch: java.lang.Throwable -> L1e
            int r3 = r3 + 1
            goto Ld
        L1e:
            r6 = move-exception
            goto L29
        L20:
            java.util.ArrayList r6 = r7.l     // Catch: java.lang.Throwable -> L1e
            r6.clear()     // Catch: java.lang.Throwable -> L1e
            kotlin.Unit r6 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1e
            monitor-exit(r0)
            return
        L29:
            monitor-exit(r0)
            throw r6
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(Nj.G r1, p506z0.InterfaceC6983k0 r2, kotlin.coroutines.Continuation<? super kotlin.Unit> r3) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            z0.k0 r2 = (p506z0.InterfaceC6983k0) r2
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            z0.Y0 r1 = new z0.Y0
            z0.U0 r0 = r0.l
            r1.<init>(r0, r3)
            r1.f85987k = r2
            kotlin.Unit r0 = kotlin.Unit.f62964a
            java.lang.Object r0 = r1.invokeSuspend(r0)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            r22 = this;
            r0 = r22
            r1 = 1
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r0.f85986j
            r4 = 0
            r5 = 2
            if (r3 == 0) goto L63
            if (r3 == r1) goto L3b
            if (r3 != r5) goto L33
            F.L r3 = r0.f85985h
            java.util.Set r6 = r0.f85984g
            java.util.Set r6 = (java.util.Set) r6
            F.L r7 = r0.f85983f
            F.L r8 = r0.f85982e
            F.L r9 = r0.f85981d
            java.util.List r10 = r0.f85980c
            java.util.List r10 = (java.util.List) r10
            java.util.List r11 = r0.f85979b
            java.util.List r11 = (java.util.List) r11
            java.util.List r12 = r0.f85978a
            java.util.List r12 = (java.util.List) r12
            z0.k0 r13 = r0.f85987k
            p020ai.r.b(r23)
            r21 = r13
            r13 = r3
            r3 = r21
            goto L147
        L33:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3b:
            F.L r3 = r0.f85985h
            java.util.Set r6 = r0.f85984g
            java.util.Set r6 = (java.util.Set) r6
            F.L r7 = r0.f85983f
            F.L r8 = r0.f85982e
            F.L r9 = r0.f85981d
            java.util.List r10 = r0.f85980c
            java.util.List r10 = (java.util.List) r10
            java.util.List r11 = r0.f85979b
            java.util.List r11 = (java.util.List) r11
            java.util.List r12 = r0.f85978a
            java.util.List r12 = (java.util.List) r12
            z0.k0 r13 = r0.f85987k
            p020ai.r.b(r23)
            r14 = r9
            r9 = r3
            r3 = r13
            r13 = r10
            r10 = r12
            r12 = r14
        L5e:
            r15 = r6
            r14 = r8
            r8 = r7
            goto L107
        L63:
            p020ai.r.b(r23)
            z0.k0 r3 = r0.f85987k
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            F.L r9 = F.Y.a()
            F.L r10 = F.Y.a()
            F.L r11 = new F.L
            r11.<init>(r4)
            B0.e r12 = new B0.e
            r12.<init>(r11)
            F.L r13 = F.Y.a()
            r21 = r12
            r12 = r6
            r6 = r21
            r21 = r11
            r11 = r7
            r7 = r21
            r21 = r10
            r10 = r8
            r8 = r21
        L9c:
            z0.U0 r14 = r0.l
            java.lang.Object r14 = r14.f85932d
            monitor-enter(r14)
            monitor-exit(r14)
            z0.U0 r14 = r0.l
            r0.f85987k = r3
            r15 = r12
            java.util.List r15 = (java.util.List) r15
            r0.f85978a = r15
            r15 = r11
            java.util.List r15 = (java.util.List) r15
            r0.f85979b = r15
            r15 = r10
            java.util.List r15 = (java.util.List) r15
            r0.f85980c = r15
            r0.f85981d = r9
            r0.f85982e = r8
            r0.f85983f = r7
            r15 = r6
            java.util.Set r15 = (java.util.Set) r15
            r0.f85984g = r15
            r0.f85985h = r13
            r0.f85986j = r1
            boolean r15 = r14.F()
            if (r15 != 0) goto Lfb
            Nj.l r15 = new Nj.l
            kotlin.coroutines.Continuation r4 = com.apple.android.music.library3.W.c(r0)
            r15.<init>(r1, r4)
            r15.s()
            java.lang.Object r4 = r14.f85932d
            monitor-enter(r4)
            boolean r16 = r14.F()     // Catch: java.lang.Throwable -> Lf8
            if (r16 == 0) goto Le1
            r14 = r15
            goto Le4
        Le1:
            r14.f85946s = r15     // Catch: java.lang.Throwable -> Lf8
            r14 = 0
        Le4:
            monitor-exit(r4)
            if (r14 == 0) goto Lec
            kotlin.Unit r4 = kotlin.Unit.f62964a
            r14.resumeWith(r4)
        Lec:
            java.lang.Object r4 = r15.r()
            fi.a r14 = p129fi.a.COROUTINE_SUSPENDED
            if (r4 != r14) goto Lf5
            goto Lfd
        Lf5:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            goto Lfd
        Lf8:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        Lfb:
            kotlin.Unit r4 = kotlin.Unit.f62964a
        Lfd:
            if (r4 != r2) goto L100
            goto L13e
        L100:
            r14 = r12
            r12 = r9
            r9 = r13
            r13 = r10
            r10 = r14
            goto L5e
        L107:
            z0.U0 r4 = r0.l
            Qj.y0 r6 = p506z0.U0.f85927A
            boolean r4 = r4.N()
            if (r4 == 0) goto L200
            z0.U0 r7 = r0.l
            z0.X0 r6 = new z0.X0
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r0.f85987k = r3
            r4 = r10
            java.util.List r4 = (java.util.List) r4
            r0.f85978a = r4
            r4 = r11
            java.util.List r4 = (java.util.List) r4
            r0.f85979b = r4
            r4 = r13
            java.util.List r4 = (java.util.List) r4
            r0.f85980c = r4
            r0.f85981d = r12
            r0.f85982e = r14
            r0.f85983f = r8
            r4 = r15
            java.util.Set r4 = (java.util.Set) r4
            r0.f85984g = r4
            r0.f85985h = r9
            r0.f85986j = r5
            java.lang.Object r4 = r3.o(r6, r0)
            if (r4 != r2) goto L13f
        L13e:
            return r2
        L13f:
            r6 = r13
            r13 = r9
            r9 = r12
            r12 = r10
            r10 = r6
            r7 = r8
            r8 = r14
            r6 = r15
        L147:
            z0.U0 r4 = r0.l
            java.lang.Object r14 = r4.f85932d
            monitor-enter(r14)
            F.K<java.lang.Object, java.lang.Object> r15 = r4.f85940m     // Catch: java.lang.Throwable -> L1a7
            boolean r15 = r15.f()     // Catch: java.lang.Throwable -> L1a7
            r16 = r1
            if (r15 == 0) goto L1b1
            F.K<java.lang.Object, java.lang.Object> r15 = r4.f85940m     // Catch: java.lang.Throwable -> L1a7
            F.H r15 = B0.b.e(r15)     // Catch: java.lang.Throwable -> L1a7
            F.K<java.lang.Object, java.lang.Object> r5 = r4.f85940m     // Catch: java.lang.Throwable -> L1a7
            r5.g()     // Catch: java.lang.Throwable -> L1a7
            b0.b1 r5 = r4.f85941n     // Catch: java.lang.Throwable -> L1a7
            java.lang.Object r1 = r5.f34472a     // Catch: java.lang.Throwable -> L1a7
            F.K r1 = (F.K) r1     // Catch: java.lang.Throwable -> L1a7
            r1.g()     // Catch: java.lang.Throwable -> L1a7
            java.lang.Object r1 = r5.f34473b     // Catch: java.lang.Throwable -> L1a7
            F.K r1 = (F.K) r1     // Catch: java.lang.Throwable -> L1a7
            r1.g()     // Catch: java.lang.Throwable -> L1a7
            F.K<java.lang.Object, java.lang.Object> r1 = r4.f85943p     // Catch: java.lang.Throwable -> L1a7
            r1.g()     // Catch: java.lang.Throwable -> L1a7
            F.H r1 = new F.H     // Catch: java.lang.Throwable -> L1a7
            int r5 = r15.f3527b     // Catch: java.lang.Throwable -> L1a7
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L1a7
            java.lang.Object[] r5 = r15.f3526a     // Catch: java.lang.Throwable -> L1a7
            int r15 = r15.f3527b     // Catch: java.lang.Throwable -> L1a7
            r17 = r2
            r2 = 0
        L184:
            if (r2 >= r15) goto L1a9
            r18 = r5[r2]     // Catch: java.lang.Throwable -> L1a7
            r19 = r2
            r2 = r18
            z0.p0 r2 = (p506z0.C6993p0) r2     // Catch: java.lang.Throwable -> L1a7
            r18 = r3
            F.K<z0.p0, z0.o0> r3 = r4.f85942o     // Catch: java.lang.Throwable -> L1a7
            java.lang.Object r3 = r3.d(r2)     // Catch: java.lang.Throwable -> L1a7
            r20 = r5
            kotlin.Pair r5 = new kotlin.Pair     // Catch: java.lang.Throwable -> L1a7
            r5.<init>(r2, r3)     // Catch: java.lang.Throwable -> L1a7
            r1.g(r5)     // Catch: java.lang.Throwable -> L1a7
            int r2 = r19 + 1
            r3 = r18
            r5 = r20
            goto L184
        L1a7:
            r0 = move-exception
            goto L1fe
        L1a9:
            r18 = r3
            F.K<z0.p0, z0.o0> r2 = r4.f85942o     // Catch: java.lang.Throwable -> L1a7
            r2.g()     // Catch: java.lang.Throwable -> L1a7
            goto L1bd
        L1b1:
            r17 = r2
            r18 = r3
            java.lang.String r1 = "null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.emptyObjectList>"
            F.H r2 = F.Q.f3530b     // Catch: java.lang.Throwable -> L1a7
            kotlin.jvm.internal.l.e(r2, r1)     // Catch: java.lang.Throwable -> L1a7
            r1 = r2
        L1bd:
            monitor-exit(r14)
            java.lang.Object[] r2 = r1.f3526a
            int r1 = r1.f3527b
            r3 = 0
        L1c3:
            if (r3 >= r1) goto L1df
            r4 = r2[r3]
            kotlin.Pair r4 = (kotlin.Pair) r4
            java.lang.Object r5 = r4.component1()
            z0.p0 r5 = (p506z0.C6993p0) r5
            java.lang.Object r4 = r4.component2()
            z0.o0 r4 = (p506z0.C6991o0) r4
            if (r4 == 0) goto L1dc
            z0.L r5 = r5.f86113c
            r5.j(r4)
        L1dc:
            int r3 = r3 + 1
            goto L1c3
        L1df:
            z0.U0 r1 = r0.l
            z0.w0 r1 = r1.f85931c
            H0.a r2 = r1.f86201a
            r3 = 0
            r2.set(r3)
            Sb.O4 r2 = new Sb.O4
            r3 = 6
            r2.<init>(r3)
            H0.c<z0.w0$a> r1 = r1.f86202b
            r1.b(r2)
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = 0
            r5 = 2
            goto L9c
        L1fe:
            monitor-exit(r14)
            throw r0
        L200:
            r4 = r13
            r13 = r9
            r9 = r12
            r12 = r10
            r10 = r4
            r7 = r8
            r8 = r14
            r6 = r15
            r4 = 0
            goto L9c
    }
}
