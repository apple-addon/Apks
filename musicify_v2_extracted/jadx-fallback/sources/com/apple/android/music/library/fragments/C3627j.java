package com.apple.android.music.library.fragments;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3627j implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Integer[] f44017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Aa.l f44018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f44019c;

    public C3627j(java.lang.Integer[] r1, Aa.l r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f44017a = r1
            r0.f44018b = r2
            r0.f44019c = r3
            return
    }

    @Override // p308oi.r
    public final kotlin.Unit invoke(U.InterfaceC2404d r29, java.lang.Integer r30, p506z0.InterfaceC6988n r31, java.lang.Integer r32) {
            r28 = this;
            r0 = r28
            r1 = r29
            U.d r1 = (U.InterfaceC2404d) r1
            r2 = r30
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            r8 = r31
            z0.n r8 = (p506z0.InterfaceC6988n) r8
            r3 = r32
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.String r4 = "$this$items"
            kotlin.jvm.internal.l.g(r1, r4)
            r1 = r3 & 48
            if (r1 != 0) goto L2f
            boolean r1 = r8.e(r2)
            if (r1 == 0) goto L2c
            r1 = 32
            goto L2e
        L2c:
            r1 = 16
        L2e:
            r3 = r3 | r1
        L2f:
            r1 = r3 & 145(0x91, float:2.03E-43)
            r3 = 144(0x90, float:2.02E-43)
            if (r1 != r3) goto L41
            boolean r1 = r8.j()
            if (r1 != 0) goto L3c
            goto L41
        L3c:
            r8.I()
            goto L213
        L41:
            androidx.lifecycle.g0 r1 = p393t3.a.a(r8)
            if (r1 == 0) goto L21a
            boolean r3 = r1 instanceof androidx.lifecycle.InterfaceC2919q
            if (r3 == 0) goto L53
            r3 = r1
            androidx.lifecycle.q r3 = (androidx.lifecycle.InterfaceC2919q) r3
            s3.a r3 = r3.getDefaultViewModelCreationExtras()
            goto L55
        L53:
            s3.a$a r3 = p374s3.a.C0822a.f75177b
        L55:
            kotlin.jvm.internal.H r4 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.library.LibraryDetailsViewModel> r5 = com.apple.android.music.library.LibraryDetailsViewModel.class
            vi.d r4 = r4.b(r5)
            androidx.lifecycle.b0 r1 = p393t3.b.a(r4, r1, r3, r8)
            com.apple.android.music.library.LibraryDetailsViewModel r1 = (com.apple.android.music.library.LibraryDetailsViewModel) r1
            java.lang.Integer[] r3 = r0.f44017a
            r2 = r3[r2]
            int r2 = r2.intValue()
            O0.i$a r11 = O0.i.a.f14365a
            r12 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.e(r11, r12)
            float r4 = com.apple.android.music.ui.modal.H.f50681b
            O0.i r13 = S.C2062f1.f(r3, r4)
            r3 = -455000571(0xffffffffe4e13e05, float:-3.3239891E22)
            r8.P(r3)
            Aa.l r3 = r0.f44018b
            boolean r4 = r8.O(r3)
            boolean r5 = r8.e(r2)
            r4 = r4 | r5
            java.lang.Object r5 = r8.A()
            if (r4 != 0) goto L94
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != r4) goto L9c
        L94:
            com.apple.android.music.library.fragments.i r5 = new com.apple.android.music.library.fragments.i
            r5.<init>(r3, r2)
            r8.t(r5)
        L9c:
            r17 = r5
            oi.a r17 = (p308oi.a) r17
            r8.J()
            r15 = 0
            r18 = 15
            r14 = 0
            r16 = 0
            O0.i r3 = K.U.c(r13, r14, r15, r16, r17, r18)
            S.e$k r4 = S.C2057e.f18731a
            O0.e$b r5 = O0.c.a.f14349k
            r6 = 54
            S.a1 r4 = S.Y0.a(r4, r5, r8, r6)
            long r9 = r8.m()
            int r5 = java.lang.Long.hashCode(r9)
            z0.J0 r7 = r8.q()
            O0.i r3 = O0.h.c(r3, r8)
            o1.g$a r9 = p291o1.InterfaceC5563g.f66765I
            r9.getClass()
            o1.E$a r9 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r10 = r8.k()
            r13 = 0
            if (r10 == 0) goto L216
            r8.G()
            boolean r10 = r8.g()
            if (r10 == 0) goto Le2
            r8.H(r9)
            goto Le5
        Le2:
            r8.r()
        Le5:
            o1.g$a$c r9 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r4, r9, r8)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r7, r4, r8)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            o1.g$a$b r5 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r8, r4, r5)
            o1.g$a$a r4 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r8, r4)
            o1.g$a$d r4 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r4, r8)
            z0.E1 r3 = p312p1.C5675o0.f67966h
            java.lang.Object r3 = r8.y(r3)
            O1.c r3 = (O1.c) r3
            float r3 = r3.y1()
            r14 = 100
            if (r2 != r14) goto L12c
            r4 = 673997081(0x282c6119, float:9.568973E-15)
            r8.P(r4)
            java.lang.Integer r4 = r1.getAllItemsMenuItemTitle()
            if (r4 != 0) goto L11f
            goto L127
        L11f:
            int r4 = r4.intValue()
            java.lang.String r13 = O1.q.s(r8, r4)
        L127:
            r8.J()
        L12a:
            r4 = r13
            goto L137
        L12c:
            r4 = 674112463(0x282e23cf, float:9.666705E-15)
            r5 = 2132018674(0x7f1405f2, float:1.9675661E38)
            java.lang.String r13 = C3.C0993k.b(r8, r4, r5, r8)
            goto L12a
        L137:
            int r0 = r0.f44019c
            r13 = 0
            if (r0 != r2) goto L13e
            r0 = 1
            goto L13f
        L13e:
            r0 = r13
        L13f:
            float r5 = com.apple.android.music.ui.modal.H.f50686g
            float r15 = r5 * r3
            O0.i r16 = S.C2062f1.f(r11, r15)
            z0.E1 r3 = Rb.n.f17008c
            java.lang.Object r5 = r8.y(r3)
            bc.l r5 = (p036bc.l) r5
            float r5 = r5.f35822g
            r17 = 0
            r21 = 11
            r18 = 0
            r20 = 0
            r19 = r5
            O0.i r5 = S.O0.j(r16, r17, r18, r19, r20, r21)
            r7 = 2131231945(0x7f0804c9, float:1.8079985E38)
            b1.d r6 = p411u1.f.b(r7, r8, r6)
            r7 = -255331071(0xfffffffff0c7f501, float:-4.9506967E29)
            r8.P(r7)
            if (r0 == 0) goto L179
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r0 = r8.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r9 = r0.f35667z
            goto L17b
        L179:
            long r9 = V0.C2558y.f23310h
        L17b:
            r8.J()
            r0 = r3
            r3 = r6
            r6 = r9
            r9 = 0
            r10 = 0
            p446w0.R1.c(r3, r4, r5, r6, r8, r9, r10)
            O0.i r16 = S.C2062f1.f(r11, r15)
            java.lang.Object r0 = r8.y(r0)
            bc.l r0 = (p036bc.l) r0
            float r0 = r0.f35822g
            r17 = 0
            r21 = 11
            r18 = 0
            r20 = 0
            r19 = r0
            O0.i r5 = S.O0.j(r16, r17, r18, r19, r20, r21)
            if (r2 != r14) goto L1a7
            int r0 = r1.getAllItemsMenuItemIcon()
            goto L1aa
        L1a7:
            r0 = 2131232372(0x7f080674, float:1.8080851E38)
        L1aa:
            r1 = 6
            b1.d r3 = p411u1.f.b(r0, r8, r1)
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r1 = r8.y(r0)
            bc.a r1 = (p036bc.a) r1
            long r6 = r1.f35667z
            r9 = 0
            r10 = 0
            p446w0.R1.c(r3, r4, r5, r6, r8, r9, r10)
            double r1 = (double) r12
            r5 = 0
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 <= 0) goto L1c7
        L1c5:
            r1 = r4
            goto L1cd
        L1c7:
            java.lang.String r1 = "invalid weight; must be greater than zero"
            T.a.a(r1)
            goto L1c5
        L1cd:
            S.x0 r4 = new S.x0
            r4.<init>(r12, r13)
            if (r1 != 0) goto L1d6
            java.lang.String r1 = ""
        L1d6:
            r3 = r1
            z0.E1 r1 = Rb.n.f17010e
            java.lang.Object r1 = r8.y(r1)
            bc.g r1 = (p036bc.g) r1
            g8.a r1 = r1.l
            z1.X r23 = r1.d(r8)
            java.lang.Object r0 = r8.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r5 = r0.f35667z
            r26 = 0
            r27 = 131064(0x1fff8, float:1.8366E-40)
            r24 = r8
            r7 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r25 = 0
            p446w0.S5.b(r3, r4, r5, r7, r9, r10, r11, r12, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27)
            r8 = r24
            r8.u()
        L213:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L216:
            Nj.K.g()
            throw r13
        L21a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r0.<init>(r1)
            throw r0
    }
}
