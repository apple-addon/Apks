package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3295k0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f39207c;

    public /* synthetic */ C3295k0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f39205a = r2
            r0.f39206b = r1
            r0.f39207c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r14) {
            r13 = this;
            java.lang.Object r0 = r13.f39207c
            java.lang.Object r1 = r13.f39206b
            int r13 = r13.f39205a
            switch(r13) {
                case 0: goto L8d;
                case 1: goto L38;
                case 2: goto L2d;
                default: goto L9;
            }
        L9:
            r2 = r14
            X0.e r2 = (X0.e) r2
            java.lang.String r13 = "$this$record"
            kotlin.jvm.internal.l.g(r2, r13)
            mh.z r1 = (p268mh.z) r1
            V0.v r3 = r1.f65623c
            r10 = 0
            int r11 = r1.f65622b
            r4 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r12 = 62
            X0.e.J1(r2, r3, r4, r6, r8, r9, r10, r11, r12)
            r11 = 6
            r3 = r0
            V0.v r3 = (V0.AbstractC2555v) r3
            X0.e.J1(r2, r3, r4, r6, r8, r9, r10, r11, r12)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L2d:
            java.util.List r0 = (java.util.List) r0
            o5.a r14 = (p295o5.a) r14
            java.lang.String r1 = (java.lang.String) r1
            java.util.List r13 = com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl.j(r1, r0, r14)
            return r13
        L38:
            m1.A r14 = (p252m1.A) r14
            java.lang.String r13 = "lc"
            kotlin.jvm.internal.l.g(r14, r13)
            com.apple.android.music.common.NavTabsViewModel r1 = (com.apple.android.music.common.NavTabsViewModel) r1
            r1.setTopNavTabsCoordinates(r14)
            long r13 = r14.a()
            com.apple.android.music.common.fragment.MusicContentFragment r0 = (com.apple.android.music.common.fragment.MusicContentFragment) r0
            q8.Q4 r0 = r0.f41442a
            if (r0 == 0) goto L86
            eightbitlab.com.blurview.BlurView r0 = r0.f70873f0
            if (r0 == 0) goto L83
            int r1 = r0.getWidth()
            r2 = 32
            long r2 = r13 >> r2
            int r2 = (int) r2
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            if (r1 != r2) goto L6b
            int r1 = r0.getHeight()
            long r5 = r13 & r3
            int r5 = (int) r5
            if (r1 == r5) goto L83
        L6b:
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            if (r1 == 0) goto L7b
            r1.width = r2
            long r13 = r13 & r3
            int r13 = (int) r13
            r1.height = r13
            r0.setLayoutParams(r1)
            goto L83
        L7b:
            java.lang.NullPointerException r13 = new java.lang.NullPointerException
            java.lang.String r14 = "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams"
            r13.<init>(r14)
            throw r13
        L83:
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
        L86:
            java.lang.String r13 = "binding"
            kotlin.jvm.internal.l.m(r13)
            r13 = 0
            throw r13
        L8d:
            java.lang.Throwable r14 = (java.lang.Throwable) r14
            java.util.HashMap<java.lang.String, java.lang.String> r13 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment) r1
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r1.y1(r0)
            kotlin.Unit r13 = kotlin.Unit.f62964a
            return r13
    }
}
