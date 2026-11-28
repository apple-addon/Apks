package com.apple.android.music.player2;

/* JADX INFO: renamed from: com.apple.android.music.player2.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4004v {

    /* JADX INFO: renamed from: com.apple.android.music.player2.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player2.FullScreenVideoViewModel f47474a;

        public a(com.apple.android.music.player2.FullScreenVideoViewModel r1) {
                r0 = this;
                r0.<init>()
                r0.f47474a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r2, java.lang.Integer r3) {
                r1 = this;
                z0.n r2 = (p506z0.InterfaceC6988n) r2
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                r3 = r3 & 3
                r0 = 2
                if (r3 != r0) goto L18
                boolean r3 = r2.j()
                if (r3 != 0) goto L14
                goto L18
            L14:
                r2.I()
                goto L22
            L18:
                com.apple.android.music.player2.FullScreenVideoViewModel r1 = r1.f47474a
                int r1 = r1.getBottomSheetMenuId()
                r3 = 0
                com.apple.android.music.player2.C4004v.a(r1, r2, r3)
            L22:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player2.v$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    /* JADX INFO: renamed from: com.apple.android.music.player2.v$c */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.player2.VideoBottomSheetContextMenuKt$VideoBottomSheetContextMenu$dismissBottomSheet$1$1$1", f = "VideoBottomSheetContextMenu.kt", l = {79}, m = "invokeSuspend")
    public static final class c extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f47475a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p446w0.C6461n4 f47476b;

        public c(p446w0.C6461n4 r1, kotlin.coroutines.Continuation<? super com.apple.android.music.player2.C4004v.c> r2) {
                r0 = this;
                r0.f47476b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.player2.v$c r1 = new com.apple.android.music.player2.v$c
                w0.n4 r0 = r0.f47476b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.player2.v$c r0 = (com.apple.android.music.player2.C4004v.c) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f47475a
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
                r3.f47475a = r2
                w0.n4 r4 = r3.f47476b
                java.lang.Object r3 = r4.c(r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public static final void a(int r28, p506z0.InterfaceC6988n r29, int r30) {
            r0 = r28
            r1 = r30
            r2 = -1838856908(0xffffffff92654534, float:-7.234496E-28)
            r3 = r29
            z0.q r2 = r3.i(r2)
            boolean r3 = r2.e(r0)
            r4 = 2
            if (r3 == 0) goto L16
            r3 = 4
            goto L17
        L16:
            r3 = r4
        L17:
            r3 = r3 | r1
            r5 = 3
            r3 = r3 & r5
            if (r3 != r4) goto L2a
            boolean r3 = r2.j()
            if (r3 != 0) goto L23
            goto L2a
        L23:
            r2.I()
        L26:
            r24 = r2
            goto Ld4
        L2a:
            r3 = -136600857(0xfffffffff7dba2e7, float:-8.9095083E33)
            r2.P(r3)
            java.lang.Object r3 = r2.A()
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r4) goto L4e
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            com.apple.android.music.player2.m[] r4 = com.apple.android.music.player2.EnumC3996m.values()
            p042bi.s.E(r3, r4)
            com.apple.android.music.player2.p[] r4 = com.apple.android.music.player2.EnumC3999p.values()
            p042bi.s.E(r3, r4)
            r2.t(r3)
        L4e:
            java.util.List r3 = (java.util.List) r3
            r4 = 0
            r2.Y(r4)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L5a:
            boolean r4 = r3.hasNext()
            r6 = 0
            if (r4 == 0) goto L6f
            java.lang.Object r4 = r3.next()
            r7 = r4
            com.apple.android.music.player2.l0 r7 = (com.apple.android.music.player2.l0) r7
            int r7 = r7.getId()
            if (r7 != r0) goto L5a
            goto L70
        L6f:
            r4 = r6
        L70:
            com.apple.android.music.player2.l0 r4 = (com.apple.android.music.player2.l0) r4
            if (r4 == 0) goto L7c
            int r3 = r4.getTitle()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r3)
        L7c:
            if (r6 == 0) goto L26
            int r3 = r6.intValue()
            java.lang.String r3 = O1.q.s(r2, r3)
            O0.i$a r4 = O0.i.a.f14365a
            r6 = 1065353216(0x3f800000, float:1.0)
            O0.i r4 = S.C2062f1.e(r4, r6)
            float r6 = com.apple.android.music.ui.modal.H.f50680a
            r7 = 0
            r8 = 1
            O0.i r4 = S.O0.h(r4, r7, r6, r8)
            z0.E1 r6 = Rb.n.f17009d
            java.lang.Object r6 = r2.y(r6)
            bc.a r6 = (p036bc.a) r6
            long r6 = r6.f35667z
            z0.E1 r8 = Rb.n.f17010e
            java.lang.Object r8 = r2.y(r8)
            bc.g r8 = (p036bc.g) r8
            g8.a r8 = r8.f35707j
            z1.X r23 = r8.d(r2)
            K1.h r15 = new K1.h
            r15.<init>(r5)
            r22 = 0
            r25 = 48
            r5 = r6
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r26 = 0
            r27 = 130040(0x1fbf8, float:1.82225E-40)
            r24 = r2
            p446w0.S5.b(r3, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
        Ld4:
            z0.S0 r2 = r24.a0()
            if (r2 == 0) goto Le1
            com.apple.android.music.player2.u r3 = new com.apple.android.music.player2.u
            r3.<init>(r0, r1)
            r2.f85921d = r3
        Le1:
            return
    }

    public static final void b(p506z0.InterfaceC6988n r20, int r21) {
            r0 = r21
            r1 = 1
            r2 = 3
            r3 = 99832776(0x5f353c8, float:2.2882387E-35)
            r4 = r20
            z0.q r3 = r4.i(r3)
            if (r0 != 0) goto L1d
            boolean r4 = r3.j()
            if (r4 != 0) goto L16
            goto L1d
        L16:
            r3.I()
            r17 = r3
            goto L14b
        L1d:
            r4 = -761543887(0xffffffffd29bc331, float:-3.3449735E11)
            r3.P(r4)
            java.lang.Object r4 = r3.A()
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r5) goto L3c
            java.lang.Class<com.apple.android.music.player2.v$b> r4 = com.apple.android.music.player2.C4004v.b.class
            java.lang.reflect.Method r4 = r4.getEnclosingMethod()
            if (r4 == 0) goto L38
            java.lang.String r4 = r4.getName()
            goto L39
        L38:
            r4 = 0
        L39:
            r3.t(r4)
        L3c:
            java.lang.String r4 = (java.lang.String) r4
            r6 = 0
            r3.Y(r6)
            androidx.lifecycle.g0 r7 = p393t3.a.a(r3)
            if (r7 == 0) goto L159
            boolean r8 = r7 instanceof androidx.lifecycle.InterfaceC2919q
            if (r8 == 0) goto L54
            r8 = r7
            androidx.lifecycle.q r8 = (androidx.lifecycle.InterfaceC2919q) r8
            s3.a r8 = r8.getDefaultViewModelCreationExtras()
            goto L56
        L54:
            s3.a$a r8 = p374s3.a.C0822a.f75177b
        L56:
            kotlin.jvm.internal.H r9 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.player2.FullScreenVideoViewModel> r10 = com.apple.android.music.player2.FullScreenVideoViewModel.class
            vi.d r9 = r9.b(r10)
            androidx.lifecycle.b0 r7 = p393t3.b.a(r9, r7, r8, r3)
            com.apple.android.music.player2.FullScreenVideoViewModel r7 = (com.apple.android.music.player2.FullScreenVideoViewModel) r7
            z0.E1 r8 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r8 = r3.y(r8)
            android.content.Context r8 = (android.content.Context) r8
            w0.n4 r12 = p446w0.N2.f(r6, r3, r6, r2)
            boolean r9 = r7.getShowBottomSheet()
            if (r9 == 0) goto L146
            r7.cancelFadePlayerControlsJob()
            java.lang.Object r9 = r3.A()
            if (r9 != r5) goto L89
            z0.S r9 = p506z0.V.f85954a
            ei.e r9 = r3.p()
            z0.e1 r9 = I.B0.f(r9, r3)
        L89:
            Nj.G r9 = (Nj.G) r9
            r10 = -761518114(0xffffffffd29c27de, float:-3.3534188E11)
            r3.P(r10)
            java.lang.Object r10 = r3.A()
            if (r10 != r5) goto L9f
            androidx.navigation.fragment.f r10 = new androidx.navigation.fragment.f
            r10.<init>(r9, r12, r7, r1)
            r3.t(r10)
        L9f:
            oi.a r10 = (p308oi.a) r10
            r9 = -761502606(0xffffffffd29c6472, float:-3.3585005E11)
            java.lang.Object r9 = J3.C.d(r9, r3, r6)
            if (r9 != r5) goto Lb2
            com.apple.android.music.player2.t r9 = new com.apple.android.music.player2.t
            r9.<init>(r7, r4, r10, r8)
            r3.t(r9)
        Lb2:
            oi.p r9 = (p308oi.p) r9
            r3.Y(r6)
            z0.E1 r4 = Rb.n.f17008c
            java.lang.Object r8 = r3.y(r4)
            bc.l r8 = (p036bc.l) r8
            float r8 = r8.f35811C
            java.lang.Object r10 = r3.y(r4)
            bc.l r10 = (p036bc.l) r10
            float r10 = r10.f35817b
            java.lang.Object r4 = r3.y(r4)
            bc.l r4 = (p036bc.l) r4
            float r4 = r4.f35817b
            r11 = 8
            r13 = 0
            S.T0 r4 = S.O0.b(r10, r8, r4, r13, r11)
            int r8 = r7.getBottomSheetMenuId()
            r10 = 2131364041(0x7f0a08c9, float:1.8347908E38)
            if (r8 != r10) goto Le4
            float r8 = com.apple.android.music.player2.C4001s.f47460b
            goto Le6
        Le4:
            float r8 = com.apple.android.music.player2.C4001s.f47461c
        Le6:
            long r10 = V0.C2558y.f23310h
            r13 = -761360432(0xffffffffd29e8fd0, float:-3.405088E11)
            r3.P(r13)
            boolean r13 = r3.C(r7)
            java.lang.Object r14 = r3.A()
            if (r13 != 0) goto Lfa
            if (r14 != r5) goto L103
        Lfa:
            Sa.o r14 = new Sa.o
            r13 = 7
            r14.<init>(r7, r13)
            r3.t(r14)
        L103:
            r13 = r14
            oi.a r13 = (p308oi.a) r13
            r3.Y(r6)
            r14 = -761371101(0xffffffffd29e6623, float:-3.401592E11)
            r3.P(r14)
            boolean r14 = r3.C(r7)
            java.lang.Object r15 = r3.A()
            if (r14 != 0) goto L11b
            if (r15 != r5) goto L123
        L11b:
            Ba.d0 r15 = new Ba.d0
            r15.<init>(r7, r2, r9)
            r3.t(r15)
        L123:
            oi.l r15 = (p308oi.l) r15
            r3.Y(r6)
            com.apple.android.music.player2.v$a r2 = new com.apple.android.music.player2.v$a
            r2.<init>(r7)
            r5 = -1828797973(0xffffffff92fec1eb, float:-1.6077458E-27)
            H0.h r16 = H0.i.c(r5, r1, r2, r3)
            r14 = 0
            r18 = 3072(0xc00, float:4.305E-42)
            r5 = r4
            r4 = 0
            r6 = r8
            r7 = r10
            r9 = 0
            r11 = 0
            r19 = 305(0x131, float:4.27E-43)
            r17 = r3
            com.apple.android.music.ui.modal.C4132x0.a(r4, r5, r6, r7, r9, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            goto L14b
        L146:
            r17 = r3
            r7.resetFadePlayerControlsJob()
        L14b:
            z0.S0 r1 = r17.a0()
            if (r1 == 0) goto L158
            Z2.I0 r2 = new Z2.I0
            r2.<init>(r0)
            r1.f85921d = r2
        L158:
            return
        L159:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r0.<init>(r1)
            throw r0
    }
}
