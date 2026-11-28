package com.apple.android.music.library.fragments;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3625h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.apple.android.music.library.fragments.C3625h f44011a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p506z0.C0 f44012b = null;

    /* JADX INFO: renamed from: com.apple.android.music.library.fragments.h$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.library.fragments.LibraryDetailsAppBarInitializer$LibraryDetailsBottomSheetContextMenu$dismissBottomSheet$1$1$1", f = "LibraryDetailsAppBarInitializer.kt", l = {246}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f44013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p446w0.C6461n4 f44014b;

        public a(p446w0.C6461n4 r1, kotlin.coroutines.Continuation<? super com.apple.android.music.library.fragments.C3625h.a> r2) {
                r0 = this;
                r0.f44014b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.library.fragments.h$a r1 = new com.apple.android.music.library.fragments.h$a
                w0.n4 r0 = r0.f44014b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.library.fragments.h$a r0 = (com.apple.android.music.library.fragments.C3625h.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r3.f44013a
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
                r3.f44013a = r2
                w0.n4 r4 = r3.f44014b
                java.lang.Object r3 = r4.c(r3)
                if (r3 != r0) goto L23
                return r0
            L23:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    static {
            com.apple.android.music.library.fragments.h r0 = new com.apple.android.music.library.fragments.h
            r0.<init>()
            com.apple.android.music.library.fragments.C3625h.f44011a = r0
            r0 = 0
            z0.C0 r0 = C4.f.h(r0)
            com.apple.android.music.library.fragments.C3625h.f44012b = r0
            return
    }

    public final void a(p506z0.InterfaceC6988n r28, int r29) {
            r27 = this;
            r0 = r29
            r1 = 808162015(0x302b92df, float:6.2418154E-10)
            r2 = r28
            z0.q r1 = r2.i(r1)
            r2 = r0 & 3
            r3 = 2
            if (r2 != r3) goto L1d
            boolean r2 = r1.j()
            if (r2 != 0) goto L17
            goto L1d
        L17:
            r1.I()
            r23 = r1
            goto L8a
        L1d:
            z0.C0 r2 = com.apple.android.music.library.fragments.C3625h.f44012b
            java.lang.Object r2 = r2.getValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 != 0) goto L28
            goto L35
        L28:
            int r2 = r2.intValue()
            r3 = 2131361899(0x7f0a006b, float:1.8343563E38)
            if (r2 != r3) goto L35
            r2 = 2132018666(0x7f1405ea, float:1.9675645E38)
            goto L38
        L35:
            r2 = 2132019204(0x7f140804, float:1.9676736E38)
        L38:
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
        L8a:
            z0.S0 r1 = r23.a0()
            if (r1 == 0) goto L9a
            b0.R1 r2 = new b0.R1
            r3 = 1
            r4 = r27
            r2.<init>(r0, r3, r4)
            r1.f85921d = r2
        L9a:
            return
    }

    public final void b(p308oi.l<? super java.lang.Integer, kotlin.Unit> r22, p308oi.l<? super Oa.d, kotlin.Unit> r23, p506z0.InterfaceC6988n r24, int r25) {
            r21 = this;
            r0 = r22
            r1 = r23
            r2 = r25
            r3 = 1
            r4 = -1854113236(0xffffffff917c7a2c, float:-1.9916942E-28)
            r5 = r24
            z0.q r4 = r5.i(r4)
            boolean r5 = r4.C(r0)
            r6 = 2
            r7 = 4
            if (r5 == 0) goto L1a
            r5 = r7
            goto L1b
        L1a:
            r5 = r6
        L1b:
            r5 = r5 | r2
            boolean r8 = r4.C(r1)
            if (r8 == 0) goto L25
            r8 = 32
            goto L27
        L25:
            r8 = 16
        L27:
            r5 = r5 | r8
            r8 = r5 & 147(0x93, float:2.06E-43)
            r10 = 146(0x92, float:2.05E-43)
            if (r8 != r10) goto L3c
            boolean r8 = r4.j()
            if (r8 != 0) goto L35
            goto L3c
        L35:
            r4.I()
        L38:
            r18 = r4
            goto L111
        L3c:
            r8 = 3
            r10 = 0
            w0.n4 r13 = p446w0.N2.f(r10, r4, r10, r8)
            androidx.lifecycle.g0 r8 = p393t3.a.a(r4)
            if (r8 == 0) goto L121
            boolean r11 = r8 instanceof androidx.lifecycle.InterfaceC2919q
            if (r11 == 0) goto L54
            r11 = r8
            androidx.lifecycle.q r11 = (androidx.lifecycle.InterfaceC2919q) r11
            s3.a r11 = r11.getDefaultViewModelCreationExtras()
            goto L56
        L54:
            s3.a$a r11 = p374s3.a.C0822a.f75177b
        L56:
            kotlin.jvm.internal.H r12 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.library.LibraryDetailsViewModel> r14 = com.apple.android.music.library.LibraryDetailsViewModel.class
            vi.d r12 = r12.b(r14)
            androidx.lifecycle.b0 r8 = p393t3.b.a(r12, r8, r11, r4)
            com.apple.android.music.library.LibraryDetailsViewModel r8 = (com.apple.android.music.library.LibraryDetailsViewModel) r8
            z0.C0 r11 = com.apple.android.music.library.fragments.C3625h.f44012b
            java.lang.Object r11 = r11.getValue()
            java.lang.Integer r11 = (java.lang.Integer) r11
            if (r11 == 0) goto L38
            java.lang.Object r11 = r4.A()
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            if (r11 != r12) goto L80
            z0.S r11 = p506z0.V.f85954a
            ei.e r11 = r4.p()
            z0.e1 r11 = I.B0.f(r11, r4)
        L80:
            Nj.G r11 = (Nj.G) r11
            r14 = -853949799(0xffffffffcd19c299, float:-1.612292E8)
            r4.P(r14)
            java.lang.Object r14 = r4.A()
            if (r14 != r12) goto L96
            com.apple.android.music.collection2.fragment.c r14 = new com.apple.android.music.collection2.fragment.c
            r14.<init>(r11, r3, r13)
            r4.t(r14)
        L96:
            oi.a r14 = (p308oi.a) r14
            r4.Y(r10)
            z0.E1 r11 = Rb.n.f17008c
            java.lang.Object r11 = r4.y(r11)
            bc.l r11 = (p036bc.l) r11
            float r11 = r11.f35817b
            S.T0 r6 = S.O0.a(r11, r6)
            float r11 = com.apple.android.music.library.fragments.C3632o.f44029a
            long r15 = V0.C2558y.f23310h
            r9 = -853875925(0xffffffffcd1ae32b, float:-1.6241118E8)
            r4.P(r9)
            java.lang.Object r9 = r4.A()
            if (r9 != r12) goto Lc1
            Sa.h r9 = new Sa.h
            r9.<init>(r3)
            r4.t(r9)
        Lc1:
            oi.a r9 = (p308oi.a) r9
            r4.Y(r10)
            r3 = -853922989(0xffffffffcd1a2b53, float:-1.6165816E8)
            r4.P(r3)
            boolean r3 = r4.C(r8)
            r10 = r5 & 14
            if (r10 != r7) goto Ld6
            r7 = 1
            goto Ld7
        Ld6:
            r7 = 0
        Ld7:
            r3 = r3 | r7
            r5 = r5 & 112(0x70, float:1.57E-43)
            r7 = 32
            if (r5 != r7) goto Le1
            r17 = 1
            goto Le3
        Le1:
            r17 = 0
        Le3:
            r3 = r3 | r17
            java.lang.Object r5 = r4.A()
            if (r3 != 0) goto Led
            if (r5 != r12) goto Lf5
        Led:
            com.apple.android.music.library.fragments.e r5 = new com.apple.android.music.library.fragments.e
            r5.<init>(r8, r0, r14, r1)
            r4.t(r5)
        Lf5:
            oi.l r5 = (p308oi.l) r5
            r3 = 0
            r4.Y(r3)
            H0.h r17 = com.apple.android.music.library.fragments.C3618a.f43981c
            r14 = r9
            r8 = r15
            r15 = 0
            r19 = 12586368(0xc00d80, float:1.7637258E-38)
            r16 = r5
            r5 = 0
            r7 = r11
            r10 = 0
            r12 = 0
            r20 = 305(0x131, float:4.27E-43)
            r18 = r4
            com.apple.android.music.ui.modal.C4132x0.a(r5, r6, r7, r8, r10, r12, r13, r14, r15, r16, r17, r18, r19, r20)
        L111:
            z0.S0 r3 = r18.a0()
            if (r3 == 0) goto L120
            com.apple.android.music.library.fragments.f r4 = new com.apple.android.music.library.fragments.f
            r5 = r21
            r4.<init>(r5, r0, r1, r2)
            r3.f85921d = r4
        L120:
            return
        L121:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r0.<init>(r1)
            throw r0
    }
}
