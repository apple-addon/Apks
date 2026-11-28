package p506z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1", f = "SnapshotFlow.kt", l = {143, 147, 170}, m = "invokeSuspend", v = 1)
public final class A1 extends p150gi.i implements p308oi.p<Qj.InterfaceC1833h<java.lang.Object>, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public F.L f85841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p308oi.l f85842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Pj.h f85843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public M0.e f85844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.Object f85845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f85846f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f85847g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<java.lang.Object> f85848h;

    public A1(p308oi.a<java.lang.Object> r1, kotlin.coroutines.Continuation<? super p506z0.A1> r2) {
            r0 = this;
            r0.f85848h = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
            r1 = this;
            z0.A1 r0 = new z0.A1
            oi.a<java.lang.Object> r1 = r1.f85848h
            r0.<init>(r1, r3)
            r0.f85847g = r2
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Qj.InterfaceC1833h<java.lang.Object> r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Qj.h r1 = (Qj.InterfaceC1833h) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            z0.A1 r0 = (p506z0.A1) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
            r24 = this;
            r0 = r24
            r1 = 6
            r2 = 2
            r3 = 3
            r4 = 1
            fi.a r5 = p129fi.a.COROUTINE_SUSPENDED
            int r6 = r0.f85846f
            if (r6 == 0) goto L5b
            if (r6 == r4) goto L49
            if (r6 == r2) goto L34
            if (r6 != r3) goto L2c
            java.lang.Object r1 = r0.f85845e
            M0.e r6 = r0.f85844d
            Pj.h r7 = r0.f85843c
            oi.l r8 = r0.f85842b
            F.L r9 = r0.f85841a
            java.lang.Object r10 = r0.f85847g
            Qj.h r10 = (Qj.InterfaceC1833h) r10
            p020ai.r.b(r25)     // Catch: java.lang.Throwable -> L29
            r2 = r3
            r17 = r4
            r4 = r5
            goto L19b
        L29:
            r0 = move-exception
            goto L1c4
        L2c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L34:
            java.lang.Object r1 = r0.f85845e
            M0.e r6 = r0.f85844d
            Pj.h r7 = r0.f85843c
            oi.l r8 = r0.f85842b
            F.L r9 = r0.f85841a
            java.lang.Object r10 = r0.f85847g
            Qj.h r10 = (Qj.InterfaceC1833h) r10
            p020ai.r.b(r25)     // Catch: java.lang.Throwable -> L29
            r11 = r25
            goto Ld9
        L49:
            java.lang.Object r1 = r0.f85845e
            M0.e r6 = r0.f85844d
            Pj.h r7 = r0.f85843c
            oi.l r8 = r0.f85842b
            F.L r9 = r0.f85841a
            java.lang.Object r10 = r0.f85847g
            Qj.h r10 = (Qj.InterfaceC1833h) r10
            p020ai.r.b(r25)     // Catch: java.lang.Throwable -> L29
            goto Lc4
        L5b:
            p020ai.r.b(r25)
            java.lang.Object r6 = r0.f85847g
            r10 = r6
            Qj.h r10 = (Qj.InterfaceC1833h) r10
            F.L r9 = new F.L
            r6 = 0
            r9.<init>(r6)
            Sb.w r8 = new Sb.w
            r8.<init>(r9, r1)
            r7 = 2147483647(0x7fffffff, float:NaN)
            Pj.c r7 = Pj.k.a(r7, r1, r6)
            com.apple.android.music.ui.modal.a0 r1 = new com.apple.android.music.ui.modal.a0
            r1.<init>(r7, r2)
            Ck.J r6 = M0.n.f11906a
            M0.n.e(r6)
            java.lang.Object r6 = M0.n.f11908c
            monitor-enter(r6)
            java.lang.Object r11 = M0.n.f11913h     // Catch: java.lang.Throwable -> L1c8
            java.util.Collection r11 = (java.util.Collection) r11     // Catch: java.lang.Throwable -> L1c8
            java.util.ArrayList r11 = p042bi.v.v0(r1, r11)     // Catch: java.lang.Throwable -> L1c8
            M0.n.f11913h = r11     // Catch: java.lang.Throwable -> L1c8
            kotlin.Unit r11 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L1c8
            monitor-exit(r6)
            J4.o3 r6 = new J4.o3
            r6.<init>(r1, r4)
            M0.g r1 = M0.n.j()     // Catch: java.lang.Throwable -> L29
            M0.g r1 = r1.u(r8)     // Catch: java.lang.Throwable -> L29
            oi.a<java.lang.Object> r11 = r0.f85848h     // Catch: java.lang.Throwable -> L29
            M0.g r12 = r1.j()     // Catch: java.lang.Throwable -> L1bf
            java.lang.Object r11 = r11.invoke()     // Catch: java.lang.Throwable -> L1ba
            M0.g.q(r12)     // Catch: java.lang.Throwable -> L1bf
            r1.c()     // Catch: java.lang.Throwable -> L29
            r0.f85847g = r10     // Catch: java.lang.Throwable -> L29
            r0.f85841a = r9     // Catch: java.lang.Throwable -> L29
            r0.f85842b = r8     // Catch: java.lang.Throwable -> L29
            r0.f85843c = r7     // Catch: java.lang.Throwable -> L29
            r0.f85844d = r6     // Catch: java.lang.Throwable -> L29
            r0.f85845e = r11     // Catch: java.lang.Throwable -> L29
            r0.f85846f = r4     // Catch: java.lang.Throwable -> L29
            java.lang.Object r1 = r10.emit(r11, r0)     // Catch: java.lang.Throwable -> L29
            if (r1 != r5) goto Lc3
        Lc0:
            r4 = r5
            goto L199
        Lc3:
            r1 = r11
        Lc4:
            r0.f85847g = r10     // Catch: java.lang.Throwable -> L29
            r0.f85841a = r9     // Catch: java.lang.Throwable -> L29
            r0.f85842b = r8     // Catch: java.lang.Throwable -> L29
            r0.f85843c = r7     // Catch: java.lang.Throwable -> L29
            r0.f85844d = r6     // Catch: java.lang.Throwable -> L29
            r0.f85845e = r1     // Catch: java.lang.Throwable -> L29
            r0.f85846f = r2     // Catch: java.lang.Throwable -> L29
            java.lang.Object r11 = r7.F(r0)     // Catch: java.lang.Throwable -> L29
            if (r11 != r5) goto Ld9
            goto Lc0
        Ld9:
            java.util.Set r11 = (java.util.Set) r11     // Catch: java.lang.Throwable -> L29
            r13 = 0
        Ldc:
            if (r13 != 0) goto L149
            java.lang.Object[] r13 = r9.f3555b     // Catch: java.lang.Throwable -> L29
            long[] r14 = r9.f3554a     // Catch: java.lang.Throwable -> L29
            int r15 = r14.length     // Catch: java.lang.Throwable -> L29
            int r15 = r15 - r2
            if (r15 < 0) goto L141
            r16 = r13
            r2 = 0
        Le9:
            r12 = r14[r2]     // Catch: java.lang.Throwable -> L29
            r17 = r4
            r18 = r5
            long r4 = ~r12     // Catch: java.lang.Throwable -> L29
            r19 = 7
            long r4 = r4 << r19
            long r4 = r4 & r12
            r19 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r4 = r4 & r19
            int r4 = (r4 > r19 ? 1 : (r4 == r19 ? 0 : -1))
            if (r4 == 0) goto L134
            int r4 = r2 - r15
            int r4 = ~r4     // Catch: java.lang.Throwable -> L29
            int r4 = r4 >>> 31
            r5 = 8
            int r4 = 8 - r4
            r19 = r3
            r3 = 0
        L10c:
            if (r3 >= r4) goto L130
            r20 = 255(0xff, double:1.26E-321)
            long r20 = r12 & r20
            r22 = 128(0x80, double:6.3E-322)
            int r20 = (r20 > r22 ? 1 : (r20 == r22 ? 0 : -1))
            if (r20 >= 0) goto L127
            int r20 = r2 << 3
            int r20 = r20 + r3
            r21 = r5
            r5 = r16[r20]     // Catch: java.lang.Throwable -> L29
            boolean r5 = r11.contains(r5)     // Catch: java.lang.Throwable -> L29
            if (r5 == 0) goto L129
            goto L14f
        L127:
            r21 = r5
        L129:
            long r12 = r12 >> r21
            int r3 = r3 + 1
            r5 = r21
            goto L10c
        L130:
            r3 = r5
            if (r4 != r3) goto L147
            goto L136
        L134:
            r19 = r3
        L136:
            if (r2 == r15) goto L147
            int r2 = r2 + 1
            r4 = r17
            r5 = r18
            r3 = r19
            goto Le9
        L141:
            r19 = r3
            r17 = r4
            r18 = r5
        L147:
            r13 = 0
            goto L151
        L149:
            r19 = r3
            r17 = r4
            r18 = r5
        L14f:
            r13 = r17
        L151:
            java.lang.Object r2 = r7.B()     // Catch: java.lang.Throwable -> L29
            java.lang.Object r2 = Pj.l.b(r2)     // Catch: java.lang.Throwable -> L29
            r11 = r2
            java.util.Set r11 = (java.util.Set) r11     // Catch: java.lang.Throwable -> L29
            if (r11 != 0) goto L1b1
            if (r13 == 0) goto L1a2
            r9.e()     // Catch: java.lang.Throwable -> L29
            M0.g r2 = M0.n.j()     // Catch: java.lang.Throwable -> L29
            M0.g r2 = r2.u(r8)     // Catch: java.lang.Throwable -> L29
            oi.a<java.lang.Object> r3 = r0.f85848h     // Catch: java.lang.Throwable -> L29
            M0.g r4 = r2.j()     // Catch: java.lang.Throwable -> L1ac
            java.lang.Object r3 = r3.invoke()     // Catch: java.lang.Throwable -> L1a7
            M0.g.q(r4)     // Catch: java.lang.Throwable -> L1ac
            r2.c()     // Catch: java.lang.Throwable -> L29
            boolean r2 = kotlin.jvm.internal.l.c(r3, r1)     // Catch: java.lang.Throwable -> L29
            if (r2 != 0) goto L1a2
            r0.f85847g = r10     // Catch: java.lang.Throwable -> L29
            r0.f85841a = r9     // Catch: java.lang.Throwable -> L29
            r0.f85842b = r8     // Catch: java.lang.Throwable -> L29
            r0.f85843c = r7     // Catch: java.lang.Throwable -> L29
            r0.f85844d = r6     // Catch: java.lang.Throwable -> L29
            r0.f85845e = r3     // Catch: java.lang.Throwable -> L29
            r2 = r19
            r0.f85846f = r2     // Catch: java.lang.Throwable -> L29
            java.lang.Object r1 = r10.emit(r3, r0)     // Catch: java.lang.Throwable -> L29
            r4 = r18
            if (r1 != r4) goto L19a
        L199:
            return r4
        L19a:
            r1 = r3
        L19b:
            r3 = r2
            r5 = r4
            r4 = r17
            r2 = 2
            goto Lc4
        L1a2:
            r4 = r18
            r2 = r19
            goto L19b
        L1a7:
            r0 = move-exception
            M0.g.q(r4)     // Catch: java.lang.Throwable -> L1ac
            throw r0     // Catch: java.lang.Throwable -> L1ac
        L1ac:
            r0 = move-exception
            r2.c()     // Catch: java.lang.Throwable -> L29
            throw r0     // Catch: java.lang.Throwable -> L29
        L1b1:
            r4 = r17
            r5 = r18
            r3 = r19
            r2 = 2
            goto Ldc
        L1ba:
            r0 = move-exception
            M0.g.q(r12)     // Catch: java.lang.Throwable -> L1bf
            throw r0     // Catch: java.lang.Throwable -> L1bf
        L1bf:
            r0 = move-exception
            r1.c()     // Catch: java.lang.Throwable -> L29
            throw r0     // Catch: java.lang.Throwable -> L29
        L1c4:
            r6.dispose()
            throw r0
        L1c8:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
    }
}
