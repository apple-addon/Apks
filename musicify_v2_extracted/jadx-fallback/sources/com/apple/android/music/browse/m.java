package com.apple.android.music.browse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.apple.android.music.browse.m f38382a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p506z0.C0 f38383b = null;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.browse.TopChartsAppBarInitializer$ChartGenreBottomSheetContextMenu$dismissBottomSheet$1$1$1", f = "TopChartsAppBarInitializer.kt", l = {95}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p446w0.C6461n4 f38385b;

        public a(p446w0.C6461n4 r1, kotlin.coroutines.Continuation<? super com.apple.android.music.browse.m.a> r2) {
                r0 = this;
                r0.f38385b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.browse.m$a r1 = new com.apple.android.music.browse.m$a
                w0.n4 r0 = r0.f38385b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.browse.m$a r0 = (com.apple.android.music.browse.m.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f38384a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r4)
                goto L23
            Ld:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
                java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
                r3.<init>(r4)
                throw r3
            L15:
                p020ai.r.b(r4)
                r3.f38384a = r2
                w0.n4 r4 = r3.f38385b
                java.lang.Object r3 = r4.c(r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    static {
            com.apple.android.music.browse.m r0 = new com.apple.android.music.browse.m
            r0.<init>()
            com.apple.android.music.browse.m.f38382a = r0
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r0 = C4.f.h(r0)
            com.apple.android.music.browse.m.f38383b = r0
            return
    }

    public final void a(p308oi.l<? super com.apple.android.music.model.Link, kotlin.Unit> r23, p506z0.InterfaceC6988n r24, int r25) {
            r22 = this;
            r0 = r23
            r1 = r25
            r2 = 0
            r3 = 4
            r4 = 2
            r5 = -1996113913(0xffffffff8905b807, float:-1.6095822E-33)
            r6 = r24
            z0.q r5 = r6.i(r5)
            boolean r6 = r5.C(r0)
            if (r6 == 0) goto L18
            r6 = r3
            goto L19
        L18:
            r6 = r4
        L19:
            r6 = r6 | r1
            r7 = r6 & 19
            r8 = 18
            if (r7 != r8) goto L2e
            boolean r7 = r5.j()
            if (r7 != 0) goto L27
            goto L2e
        L27:
            r5.I()
        L2a:
            r19 = r5
            goto Lf9
        L2e:
            androidx.lifecycle.g0 r7 = p393t3.a.a(r5)
            if (r7 == 0) goto L109
            boolean r8 = r7 instanceof androidx.lifecycle.InterfaceC2919q
            if (r8 == 0) goto L40
            r8 = r7
            androidx.lifecycle.q r8 = (androidx.lifecycle.InterfaceC2919q) r8
            s3.a r8 = r8.getDefaultViewModelCreationExtras()
            goto L42
        L40:
            s3.a$a r8 = p374s3.a.C0822a.f75177b
        L42:
            kotlin.jvm.internal.H r9 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.browse.TopChartViewModel> r10 = com.apple.android.music.browse.TopChartViewModel.class
            vi.d r9 = r9.b(r10)
            androidx.lifecycle.b0 r7 = p393t3.b.a(r9, r7, r8, r5)
            com.apple.android.music.browse.TopChartViewModel r7 = (com.apple.android.music.browse.TopChartViewModel) r7
            r8 = 3
            w0.n4 r14 = p446w0.N2.f(r2, r5, r2, r8)
            z0.C0 r8 = com.apple.android.music.browse.m.f38383b
            java.lang.Object r8 = r8.getValue()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L2a
            java.lang.Object r8 = r5.A()
            z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 != r9) goto L75
            z0.S r8 = p506z0.V.f85954a
            ei.e r8 = r5.p()
            z0.e1 r8 = I.B0.f(r8, r5)
        L75:
            Nj.G r8 = (Nj.G) r8
            r10 = -1805951975(0xffffffff945b5c19, float:-1.10748375E-26)
            r5.P(r10)
            java.lang.Object r10 = r5.A()
            if (r10 != r9) goto L8b
            Ba.F r10 = new Ba.F
            r10.<init>(r8, r3, r14)
            r5.t(r10)
        L8b:
            oi.a r10 = (p308oi.a) r10
            r5.Y(r2)
            z0.E1 r8 = Rb.n.f17008c
            java.lang.Object r8 = r5.y(r8)
            bc.l r8 = (p036bc.l) r8
            float r8 = r8.f35817b
            S.T0 r8 = S.O0.a(r8, r4)
            r11 = r8
            float r8 = com.apple.android.music.browse.a.f38360a
            long r12 = V0.C2558y.f23310h
            r15 = -1805912373(0xffffffff945bf6cb, float:-1.1105346E-26)
            r5.P(r15)
            java.lang.Object r15 = r5.A()
            if (r15 != r9) goto Lb7
            Sa.i r15 = new Sa.i
            r15.<init>(r4)
            r5.t(r15)
        Lb7:
            oi.a r15 = (p308oi.a) r15
            r5.Y(r2)
            r4 = -1805926330(0xffffffff945bc046, float:-1.1094594E-26)
            r5.P(r4)
            boolean r4 = r5.C(r7)
            r6 = r6 & 14
            if (r6 != r3) goto Lcc
            r3 = 1
            goto Lcd
        Lcc:
            r3 = r2
        Lcd:
            r3 = r3 | r4
            java.lang.Object r4 = r5.A()
            if (r3 != 0) goto Ld6
            if (r4 != r9) goto Lde
        Ld6:
            com.apple.android.music.browse.j r4 = new com.apple.android.music.browse.j
            r4.<init>(r7, r0, r10)
            r5.t(r4)
        Lde:
            r17 = r4
            oi.l r17 = (p308oi.l) r17
            r5.Y(r2)
            H0.h r18 = com.apple.android.music.browse.b.f38362b
            r16 = 0
            r20 = 12586368(0xc00d80, float:1.7637258E-38)
            r6 = 0
            r7 = r11
            r9 = r12
            r11 = 0
            r13 = 0
            r21 = 305(0x131, float:4.27E-43)
            r19 = r5
            com.apple.android.music.ui.modal.C4132x0.a(r6, r7, r8, r9, r11, r13, r14, r15, r16, r17, r18, r19, r20, r21)
        Lf9:
            z0.S0 r3 = r19.a0()
            if (r3 == 0) goto L108
            com.apple.android.music.browse.k r4 = new com.apple.android.music.browse.k
            r5 = r22
            r4.<init>(r5, r0, r1, r2)
            r3.f85921d = r4
        L108:
            return
        L109:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r0.<init>(r1)
            throw r0
    }

    public final void b(p506z0.InterfaceC6988n r28, int r29) {
            r27 = this;
            r0 = r29
            r1 = 1497185603(0x593d3d43, float:3.329133E15)
            r2 = r28
            z0.q r1 = r2.i(r1)
            r2 = r0 & 1
            if (r2 != 0) goto L1c
            boolean r2 = r1.j()
            if (r2 != 0) goto L16
            goto L1c
        L16:
            r1.I()
            r23 = r1
            goto L71
        L1c:
            r2 = 2132018573(0x7f14058d, float:1.9675456E38)
            java.lang.String r2 = O1.q.s(r1, r2)
            O0.i$a r3 = O0.i.a.f14365a
            r4 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.e(r3, r4)
            float r4 = com.apple.android.music.ui.modal.H.f50680a
            r5 = 0
            r6 = 1
            O0.i r3 = S.O0.h(r3, r5, r4, r6)
            z0.E1 r4 = Rb.n.f17009d
            java.lang.Object r4 = r1.y(r4)
            bc.a r4 = (p036bc.a) r4
            long r4 = r4.f35667z
            z0.E1 r6 = Rb.n.f17010e
            java.lang.Object r6 = r1.y(r6)
            bc.g r6 = (p036bc.g) r6
            g8.a r6 = r6.f35707j
            z1.X r22 = r6.d(r1)
            K1.h r14 = new K1.h
            r6 = 3
            r14.<init>(r6)
            r21 = 0
            r24 = 48
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r13 = 0
            r15 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r25 = 0
            r26 = 130040(0x1fbf8, float:1.82225E-40)
            r23 = r1
            p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
        L71:
            z0.S0 r1 = r23.a0()
            if (r1 == 0) goto L80
            com.apple.android.music.browse.i r2 = new com.apple.android.music.browse.i
            r3 = r27
            r2.<init>(r3, r0)
            r1.f85921d = r2
        L80:
            return
    }
}
