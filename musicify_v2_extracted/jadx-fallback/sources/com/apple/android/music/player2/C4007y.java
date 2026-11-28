package com.apple.android.music.player2;

/* JADX INFO: renamed from: com.apple.android.music.player2.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4007y implements p308oi.r<U.InterfaceC2404d, java.lang.Integer, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<com.apple.android.music.playback.model.MediaPlayerTrackInfo> f47488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<com.apple.android.music.player2.EnumC3996m, java.lang.Integer, kotlin.Unit> f47489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.player2.EnumC3996m f47490c;

    public C4007y(java.util.List<com.apple.android.music.playback.model.MediaPlayerTrackInfo> r1, p308oi.p<? super com.apple.android.music.player2.EnumC3996m, ? super java.lang.Integer, kotlin.Unit> r2, com.apple.android.music.player2.EnumC3996m r3) {
            r0 = this;
            r0.<init>()
            r0.f47488a = r1
            r0.f47489b = r2
            r0.f47490c = r3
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
            r9 = r31
            z0.n r9 = (p506z0.InterfaceC6988n) r9
            r3 = r32
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.String r4 = "$this$items"
            kotlin.jvm.internal.l.g(r1, r4)
            r1 = r3 & 48
            if (r1 != 0) goto L2f
            boolean r1 = r9.e(r2)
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
            boolean r1 = r9.j()
            if (r1 != 0) goto L3c
            goto L41
        L3c:
            r9.I()
            goto L223
        L41:
            androidx.lifecycle.g0 r1 = p393t3.a.a(r9)
            if (r1 == 0) goto L22b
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
            java.lang.Class<com.apple.android.music.player2.FullScreenVideoViewModel> r5 = com.apple.android.music.player2.FullScreenVideoViewModel.class
            vi.d r4 = r4.b(r5)
            androidx.lifecycle.b0 r1 = p393t3.b.a(r4, r1, r3, r9)
            com.apple.android.music.player2.FullScreenVideoViewModel r1 = (com.apple.android.music.player2.FullScreenVideoViewModel) r1
            java.util.List<com.apple.android.music.playback.model.MediaPlayerTrackInfo> r3 = r0.f47488a
            java.lang.Object r2 = r3.get(r2)
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r2 = (com.apple.android.music.playback.model.MediaPlayerTrackInfo) r2
            O0.i$a r3 = O0.i.a.f14365a
            r11 = 1065353216(0x3f800000, float:1.0)
            O0.i r4 = S.C2062f1.e(r3, r11)
            float r5 = com.apple.android.music.ui.modal.H.f50681b
            O0.i r12 = S.C2062f1.f(r4, r5)
            r4 = 1597710882(0x5f3b2222, float:1.3484378E19)
            r9.P(r4)
            oi.p<com.apple.android.music.player2.m, java.lang.Integer, kotlin.Unit> r4 = r0.f47489b
            boolean r5 = r9.O(r4)
            com.apple.android.music.player2.m r0 = r0.f47490c
            boolean r6 = r9.O(r0)
            r5 = r5 | r6
            boolean r6 = r9.C(r2)
            r5 = r5 | r6
            java.lang.Object r6 = r9.A()
            if (r5 != 0) goto L9b
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r6 != r5) goto La4
        L9b:
            com.apple.android.music.player2.x r6 = new com.apple.android.music.player2.x
            r5 = 0
            r6.<init>(r4, r0, r2, r5)
            r9.t(r6)
        La4:
            r16 = r6
            oi.a r16 = (p308oi.a) r16
            r9.J()
            r14 = 0
            r17 = 15
            r13 = 0
            r15 = 0
            O0.i r0 = K.U.c(r12, r13, r14, r15, r16, r17)
            S.e$k r4 = S.C2057e.f18731a
            O0.e$b r5 = O0.c.a.f14349k
            r6 = 54
            S.a1 r4 = S.Y0.a(r4, r5, r9, r6)
            long r7 = r9.m()
            int r5 = java.lang.Long.hashCode(r7)
            z0.J0 r7 = r9.q()
            O0.i r0 = O0.h.c(r0, r9)
            o1.g$a r8 = p291o1.InterfaceC5563g.f66765I
            r8.getClass()
            o1.E$a r8 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r10 = r9.k()
            if (r10 == 0) goto L226
            r9.G()
            boolean r10 = r9.g()
            if (r10 == 0) goto Le8
            r9.H(r8)
            goto Leb
        Le8:
            r9.r()
        Leb:
            o1.g$a$c r8 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r4, r8, r9)
            o1.g$a$e r4 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r7, r4, r9)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r5)
            o1.g$a$b r5 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r9, r4, r5)
            o1.g$a$a r4 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r9, r4)
            o1.g$a$d r4 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r4, r9)
            z0.E1 r0 = p312p1.C5675o0.f67966h
            java.lang.Object r0 = r9.y(r0)
            O1.c r0 = (O1.c) r0
            float r0 = r0.y1()
            java.lang.String r4 = r2.getDisplayName()
            r5 = 728121670(0x2b664146, float:8.1803E-13)
            r9.P(r5)
            if (r4 != 0) goto L127
            r4 = 2132020187(0x7f140bdb, float:1.967873E38)
            java.lang.String r4 = O1.q.s(r9, r4)
        L127:
            r9.J()
            float r5 = com.apple.android.music.ui.modal.H.f50686g
            float r5 = r5 * r0
            O0.i r12 = S.C2062f1.f(r3, r5)
            z0.E1 r0 = Rb.n.f17008c
            java.lang.Object r0 = r9.y(r0)
            bc.l r0 = (p036bc.l) r0
            float r15 = r0.f35822g
            r13 = 0
            r17 = 11
            r14 = 0
            r16 = 0
            O0.i r5 = S.O0.j(r12, r13, r14, r15, r16, r17)
            r0 = 2131231945(0x7f0804c9, float:1.8079985E38)
            b1.d r3 = p411u1.f.b(r0, r9, r6)
            r0 = 728136495(0x2b667b2f, float:8.1883366E-13)
            r9.P(r0)
            com.apple.android.music.playback.model.MediaPlayerTrackInfo r0 = r1.getSelectedSubtitleTrack()
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L168
            z0.E1 r0 = Rb.n.f17009d
            java.lang.Object r0 = r9.y(r0)
            bc.a r0 = (p036bc.a) r0
            long r0 = r0.f35667z
        L166:
            r6 = r0
            goto L16b
        L168:
            long r0 = V0.C2558y.f23310h
            goto L166
        L16b:
            r9.J()
            r8 = r9
            r9 = 0
            r10 = 0
            p446w0.R1.c(r3, r4, r5, r6, r8, r9, r10)
            r3 = r4
            int r0 = r2.getType()
            r1 = 3
            r4 = 0
            if (r0 != r1) goto L17f
            r0 = 1
            goto L180
        L17f:
            r0 = r4
        L180:
            boolean r1 = com.apple.android.music.utils.ExtensionsKt.r(r2)
            double r5 = (double) r11
            r9 = 0
            int r2 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r2 <= 0) goto L18c
            goto L191
        L18c:
            java.lang.String r2 = "invalid weight; must be greater than zero"
            T.a.a(r2)
        L191:
            S.x0 r12 = new S.x0
            r12.<init>(r11, r4)
            if (r0 != 0) goto L19e
            if (r1 == 0) goto L19b
            goto L19e
        L19b:
            float r2 = (float) r4
        L19c:
            r15 = r2
            goto L1a1
        L19e:
            float r2 = com.apple.android.music.player2.C4001s.f47459a
            goto L19c
        L1a1:
            r13 = 0
            r17 = 11
            r14 = 0
            r16 = 0
            O0.i r4 = S.O0.j(r12, r13, r14, r15, r16, r17)
            z0.E1 r2 = Rb.n.f17010e
            java.lang.Object r2 = r8.y(r2)
            bc.g r2 = (p036bc.g) r2
            g8.a r2 = r2.l
            z1.X r23 = r2.d(r8)
            z0.E1 r2 = Rb.n.f17009d
            java.lang.Object r2 = r8.y(r2)
            bc.a r2 = (p036bc.a) r2
            long r5 = r2.f35667z
            r26 = 0
            r27 = 131064(0x1fff8, float:1.8366E-40)
            r9 = r8
            r7 = 0
            r24 = r9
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
            if (r0 == 0) goto L1ff
            r0 = 1098483091(0x41798593, float:15.595111)
            r8.P(r0)
            r6 = 0
            r10 = 0
            r3 = 0
            r4 = 0
            r7 = 0
            r9 = r8
            r8 = 0
            Sb.C2234l4.a(r3, r4, r6, r7, r8, r9, r10)
            r8 = r9
            r8.J()
            goto L220
        L1ff:
            if (r1 == 0) goto L217
            r0 = 1098553895(0x417a9a27, float:15.662635)
            r8.P(r0)
            r6 = 0
            r10 = 0
            r3 = 0
            r4 = 0
            r7 = 0
            r9 = r8
            r8 = 0
            Sb.C2234l4.c(r3, r4, r6, r7, r8, r9, r10)
            r8 = r9
            r8.J()
            goto L220
        L217:
            r0 = 1098617321(0x417b91e9, float:15.723123)
            r8.P(r0)
            r8.J()
        L220:
            r8.u()
        L223:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L226:
            Nj.K.g()
            r0 = 0
            throw r0
        L22b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
            r0.<init>(r1)
            throw r0
    }
}
