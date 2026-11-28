package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3300m implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.AlbumFragment f39219a;

    public C3300m(com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r1) {
            r0 = this;
            r0.<init>()
            r0.f39219a = r1
            return
    }

    @Override // p308oi.p
    public final kotlin.Unit invoke(p506z0.InterfaceC6988n r25, java.lang.Integer r26) {
            r24 = this;
            r1 = 0
            r2 = 3
            r3 = 2
            r9 = r25
            z0.n r9 = (p506z0.InterfaceC6988n) r9
            r4 = r26
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            r4 = r4 & r2
            if (r4 != r3) goto L1e
            boolean r4 = r9.j()
            if (r4 != 0) goto L19
            goto L1e
        L19:
            r9.I()
            goto L22d
        L1e:
            int r4 = com.apple.android.music.collection.mediaapi.fragment.AlbumFragment.f38618a0
            r4 = r24
            com.apple.android.music.collection.mediaapi.fragment.AlbumFragment r4 = r4.f39219a
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r5 = r4.w1()
            androidx.lifecycle.H r5 = r5.getObservableAlbum()
            z0.t0 r5 = com.apple.android.music.library3.librarypin.j.g(r5, r9)
            r6 = -1558028597(0xffffffffa3225ecb, float:-8.802111E-18)
            r9.P(r6)
            java.lang.Object r5 = r5.getValue()
            com.apple.android.music.mediaapi.models.Album r5 = (com.apple.android.music.mediaapi.models.Album) r5
            if (r5 == 0) goto L43
            java.lang.String r5 = r5.getId()
            goto L44
        L43:
            r5 = 0
        L44:
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 == 0) goto L6f
            int r5 = r5.length()
            if (r5 != 0) goto L4f
            goto L6f
        L4f:
            r5 = -1558024686(0xffffffffa3226e12, float:-8.805346E-18)
            r9.P(r5)
            boolean r5 = r9.C(r4)
            java.lang.Object r8 = r9.A()
            if (r5 != 0) goto L61
            if (r8 != r7) goto L69
        L61:
            Ba.i r8 = new Ba.i
            r8.<init>(r4, r3)
            r9.t(r8)
        L69:
            oi.a r8 = (p308oi.a) r8
            r9.J()
            goto L70
        L6f:
            r8 = 0
        L70:
            r9.J()
            Ba.C r5 = Ba.C.f988a
            r10 = 1409512834(0x54037582, float:2.2584487E12)
            r9.P(r10)
            com.apple.android.music.collection.mediaapi.viewmodel.AlbumViewModel r10 = r4.w1()
            androidx.lifecycle.H r10 = r10.getObservableAlbum()
            z0.t0 r10 = com.apple.android.music.library3.librarypin.j.g(r10, r9)
            z0.E1 r11 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29972b
            java.lang.Object r11 = r9.y(r11)
            android.content.Context r11 = (android.content.Context) r11
            java.lang.Object r12 = r10.getValue()
            com.apple.android.music.mediaapi.models.Album r12 = (com.apple.android.music.mediaapi.models.Album) r12
            if (r12 == 0) goto La2
            com.apple.android.music.mediaapi.models.internals.Attributes r12 = r12.getAttributes()
            if (r12 == 0) goto La2
            java.lang.String r12 = r12.getClassicalUrl()
            goto La3
        La2:
            r12 = 0
        La3:
            k7.e r13 = r4.f38619H
            if (r13 == 0) goto L230
            boolean r13 = r13.a()
            if (r13 == 0) goto Lb1
            if (r12 == 0) goto Lb1
            r13 = 1
            goto Lb2
        Lb1:
            r13 = r1
        Lb2:
            ja.B r14 = p202ja.B.f60375a
            ja.E0 r14 = p202ja.B.b()
            java.lang.Boolean r15 = java.lang.Boolean.FALSE
            r24 = 0
            O2.e$a<java.lang.Boolean> r6 = p202ja.B.f60396x
            Qj.g r6 = r14.c(r6, r15)
            r14 = 48
            p333q3.b.b(r6, r15, r9, r14)
            ja.c r6 = p202ja.C5107c.f60731a
            r6.getClass()
            ja.E0 r6 = p202ja.C5107c.f()
            O2.e$a<java.lang.Boolean> r14 = p202ja.C5107c.f60762z
            Qj.g r6 = r6.c(r14, r15)
            boolean r14 = p202ja.C5107c.c()
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r14)
            z0.t0 r6 = p333q3.b.b(r6, r14, r9, r1)
            r14 = 806369322(0x3010382a, float:5.246671E-10)
            r9.P(r14)
            if (r13 == 0) goto L121
            java.lang.Object r14 = r10.getValue()
            com.apple.android.music.mediaapi.models.Album r14 = (com.apple.android.music.mediaapi.models.Album) r14
            if (r14 == 0) goto Lf7
            java.lang.String r14 = r14.getId()
            goto Lf9
        Lf7:
            r14 = r24
        Lf9:
            r15 = 806372536(0x301044b8, float:5.248455E-10)
            r9.P(r15)
            boolean r15 = r9.O(r6)
            boolean r16 = r9.C(r4)
            r15 = r15 | r16
            java.lang.Object r0 = r9.A()
            if (r15 != 0) goto L111
            if (r0 != r7) goto L119
        L111:
            O.b0 r0 = new O.b0
            r0.<init>(r4, r2, r6)
            r9.t(r0)
        L119:
            oi.l r0 = (p308oi.l) r0
            r9.J()
            p506z0.V.c(r14, r0, r9)
        L121:
            r9.J()
            z0.J r0 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f29973c
            java.lang.Object r0 = r9.y(r0)
            android.content.res.Resources r0 = (android.content.res.Resources) r0
            java.lang.Object r2 = r10.getValue()
            com.apple.android.music.mediaapi.models.Album r2 = (com.apple.android.music.mediaapi.models.Album) r2
            if (r2 == 0) goto L139
            java.lang.String r2 = r2.getId()
            goto L13b
        L139:
            r2 = r24
        L13b:
            if (r2 == 0) goto L146
            int r2 = r2.length()
            if (r2 != 0) goto L144
            goto L146
        L144:
            r2 = r1
            goto L147
        L146:
            r2 = 1
        L147:
            java.lang.Object r14 = r6.getValue()
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            r15 = 806399569(0x3010ae51, float:5.2634613E-10)
            r9.P(r15)
            boolean r15 = r9.c(r13)
            boolean r2 = r9.c(r2)
            r2 = r2 | r15
            boolean r15 = r9.O(r0)
            r2 = r2 | r15
            boolean r14 = r9.c(r14)
            r2 = r2 | r14
            boolean r14 = r9.O(r12)
            r2 = r2 | r14
            java.lang.Object r14 = r9.A()
            if (r2 != 0) goto L177
            if (r14 != r7) goto L219
        L177:
            N5.U r2 = new N5.U
            r2.<init>(r3)
            ai.t r2 = p020ai.l.b(r2)
            java.lang.String r3 = "getString(...)"
            if (r13 == 0) goto L1cb
            if (r12 != 0) goto L18a
        L186:
            r6 = r24
            goto L215
        L18a:
            java.lang.Object r7 = r2.getValue()
            java.util.List r7 = (java.util.List) r7
            Ba.C$d r17 = new Ba.C$d
            r13 = 2132019115(0x7f1407ab, float:1.9676556E38)
            java.lang.String r13 = r0.getString(r13)
            kotlin.jvm.internal.l.f(r13, r3)
            java.lang.Object r6 = r6.getValue()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 != 0) goto L1b0
            com.apple.android.music.collection.mediaapi.fragment.g r6 = new com.apple.android.music.collection.mediaapi.fragment.g
            r6.<init>(r4, r1)
            r21 = r6
            goto L1b2
        L1b0:
            r21 = r24
        L1b2:
            Sb.k5 r1 = new Sb.k5
            r6 = 1
            r1.<init>(r4, r11, r12, r6)
            r20 = 0
            r23 = 4
            r19 = 2131232226(0x7f0805e2, float:1.8080555E38)
            r22 = r1
            r18 = r13
            r17.<init>(r18, r19, r20, r21, r22, r23)
            r1 = r17
            r7.add(r1)
        L1cb:
            java.lang.Object r1 = r10.getValue()
            com.apple.android.music.mediaapi.models.Album r1 = (com.apple.android.music.mediaapi.models.Album) r1
            if (r1 == 0) goto L1d8
            java.lang.String r1 = r1.getId()
            goto L1da
        L1d8:
            r1 = r24
        L1da:
            if (r1 == 0) goto L208
            int r1 = r1.length()
            if (r1 != 0) goto L1e3
            goto L208
        L1e3:
            java.lang.Object r1 = r2.getValue()
            java.util.List r1 = (java.util.List) r1
            Ba.C$d r10 = new Ba.C$d
            r6 = 2132019620(0x7f1409a4, float:1.967758E38)
            java.lang.String r11 = r0.getString(r6)
            kotlin.jvm.internal.l.f(r11, r3)
            I.x0 r15 = new I.x0
            r0 = 4
            r15.<init>(r4, r0)
            r12 = 2131231957(0x7f0804d5, float:1.808001E38)
            r16 = 12
            r13 = 0
            r14 = 0
            r10.<init>(r11, r12, r13, r14, r15, r16)
            r1.add(r10)
        L208:
            boolean r0 = r2.isInitialized()
            if (r0 == 0) goto L186
            java.lang.Object r0 = r2.getValue()
            r6 = r0
            java.util.List r6 = (java.util.List) r6
        L215:
            r9.t(r6)
            r14 = r6
        L219:
            java.util.List r14 = (java.util.List) r14
            r9.J()
            r9.J()
            r10 = 24576(0x6000, float:3.4438E-41)
            r11 = 12
            r7 = 0
            r6 = r8
            r8 = 0
            r4 = r5
            r5 = r14
            r4.a(r5, r6, r7, r8, r9, r10, r11)
        L22d:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L230:
            r24 = 0
            java.lang.String r0 = "classicalHelper"
            kotlin.jvm.internal.l.m(r0)
            throw r24
    }
}
