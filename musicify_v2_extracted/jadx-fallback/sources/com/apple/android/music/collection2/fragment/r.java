package com.apple.android.music.collection2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class r implements p308oi.s<O0.i, java.lang.Boolean, p308oi.a<? extends p397t7.b>, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B7.e f39799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection2.fragment.AlbumPageFragment f39800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B7.d f39801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p268mh.C5525w f39802d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Rb.C1875d f39803e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p435v7.F f39804f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f39805g;

    public r(B7.e r1, com.apple.android.music.collection2.fragment.AlbumPageFragment r2, B7.d r3, p268mh.C5525w r4, Rb.C1875d r5, p435v7.F r6, boolean r7) {
            r0 = this;
            r0.<init>()
            r0.f39799a = r1
            r0.f39800b = r2
            r0.f39801c = r3
            r0.f39802d = r4
            r0.f39803e = r5
            r0.f39804f = r6
            r0.f39805g = r7
            return
    }

    @Override // p308oi.s
    public final kotlin.Unit k(O0.i r18, java.lang.Boolean r19, p308oi.a<? extends p397t7.b> r20, p506z0.InterfaceC6988n r21, java.lang.Integer r22) {
            r17 = this;
            r0 = r17
            r1 = r18
            O0.i r1 = (O0.i) r1
            r2 = r19
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r4 = r20
            oi.a r4 = (p308oi.a) r4
            r10 = r21
            z0.n r10 = (p506z0.InterfaceC6988n) r10
            r3 = r22
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.String r5 = "artworkModifier"
            kotlin.jvm.internal.l.g(r1, r5)
            java.lang.String r5 = "scrollEffect"
            kotlin.jvm.internal.l.g(r4, r5)
            r5 = r3 & 6
            r6 = 2
            if (r5 != 0) goto L38
            boolean r5 = r10.O(r1)
            if (r5 == 0) goto L35
            r5 = 4
            goto L36
        L35:
            r5 = r6
        L36:
            r5 = r5 | r3
            goto L39
        L38:
            r5 = r3
        L39:
            r7 = r3 & 48
            if (r7 != 0) goto L49
            boolean r7 = r10.c(r2)
            if (r7 == 0) goto L46
            r7 = 32
            goto L48
        L46:
            r7 = 16
        L48:
            r5 = r5 | r7
        L49:
            r3 = r3 & 384(0x180, float:5.38E-43)
            if (r3 != 0) goto L59
            boolean r3 = r10.C(r4)
            if (r3 == 0) goto L56
            r3 = 256(0x100, float:3.59E-43)
            goto L58
        L56:
            r3 = 128(0x80, float:1.8E-43)
        L58:
            r5 = r5 | r3
        L59:
            r3 = r5 & 1171(0x493, float:1.641E-42)
            r7 = 1170(0x492, float:1.64E-42)
            if (r3 != r7) goto L6b
            boolean r3 = r10.j()
            if (r3 != 0) goto L66
            goto L6b
        L66:
            r10.I()
            goto L124
        L6b:
            B7.e r3 = r0.f39799a
            z0.C0 r3 = r3.f942c
            java.lang.Object r3 = r3.getValue()
            B7.b r3 = (B7.b) r3
            if (r3 == 0) goto L124
            r7 = r5
            mh.w r5 = r0.f39802d
            B7.a r3 = r3.f925a
            B7.d r8 = r0.f39801c
            com.apple.android.music.collection2.fragment.AlbumPageFragment r9 = r0.f39800b
            java.lang.String r11 = "com.apple.android.music:id/collection_header_image_view"
            r12 = 0
            if (r2 == 0) goto Lb8
            r0 = -488741563(0xffffffffe2de6545, float:-2.0512372E21)
            r10.P(r0)
            O0.i r6 = com.apple.android.music.utils.ExtensionsKt.b(r1, r11, r10)
            int r0 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r0 = r9.y1()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getData()
            com.apple.android.music.mediaapi.models.Album r0 = (com.apple.android.music.mediaapi.models.Album) r0
            if (r0 == 0) goto La2
            java.lang.String r0 = r0.getId()
            goto La3
        La2:
            r0 = r12
        La3:
            if (r8 == 0) goto La9
            java.lang.String r12 = r8.getTitle()
        La9:
            r8 = r12
            int r1 = r7 >> 3
            r11 = r1 & 112(0x70, float:1.57E-43)
            r9 = 0
            r7 = r0
            p435v7.p.g(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r10.J()
            goto L124
        Lb8:
            r2 = -488087587(0xffffffffe2e85fdd, float:-2.1432762E21)
            r10.P(r2)
            Rb.d r2 = r0.f39803e
            long r13 = r2.f16992b
            int r13 = F3.m.L(r13)
            boolean r2 = r2.f16991a
            int r2 = p258m7.g.a(r13, r2)
            long r13 = F3.m.c(r2)
            O0.i r1 = com.apple.android.music.utils.ExtensionsKt.b(r1, r11, r10)
            v7.F r2 = r0.f39804f
            v7.s r2 = r2.f77444k
            r11 = 0
            float r15 = r2.f77532a
            O0.i r1 = S.O0.h(r1, r15, r11, r6)
            r6 = 0
            r11 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.J0.a(r1, r11, r6)
            r6 = 25
            float r6 = (float) r6
            boolean r0 = r0.f39805g
            r11 = r0 ^ 1
            int r0 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r0 = r9.y1()
            com.apple.android.music.mediaapi.models.MediaEntity r0 = r0.getData()
            com.apple.android.music.mediaapi.models.Album r0 = (com.apple.android.music.mediaapi.models.Album) r0
            if (r0 == 0) goto L100
            java.lang.String r0 = r0.getId()
            goto L101
        L100:
            r0 = r12
        L101:
            if (r8 == 0) goto L107
            java.lang.String r12 = r8.getTitle()
        L107:
            int r7 = r7 << 9
            r8 = 458752(0x70000, float:6.42848E-40)
            r7 = r7 & r8
            r7 = r7 | 384(0x180, float:5.38E-43)
            r16 = r7
            r7 = r13
            r14 = 0
            float r2 = r2.f77534c
            r9 = r4
            r15 = r10
            r13 = r12
            r12 = r0
            r4 = r3
            r10 = r5
            r5 = r6
            r3 = r1
            r6 = r2
            p435v7.p.f(r3, r4, r5, r6, r7, r9, r10, r11, r12, r13, r14, r15, r16)
            r10 = r15
            r10.J()
        L124:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
