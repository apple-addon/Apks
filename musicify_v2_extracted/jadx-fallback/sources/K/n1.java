package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9749b;

    public /* synthetic */ n1(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f9748a = r2
            r0.f9749b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r9) {
            r8 = this;
            r0 = 0
            java.lang.Object r1 = r8.f9749b
            int r8 = r8.f9748a
            switch(r8) {
                case 0: goto L129;
                case 1: goto Lf8;
                case 2: goto Le7;
                case 3: goto Ld2;
                case 4: goto L8a;
                case 5: goto L6a;
                case 6: goto L61;
                case 7: goto L54;
                case 8: goto L17;
                default: goto L8;
            }
        L8:
            U0.c r9 = (U0.c) r9
            w0.M4 r1 = (p446w0.M4) r1
            r1.b(r0)
            Aa.f r8 = r1.f78397o
            r8.invoke()
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L17:
            X0.c r9 = (X0.c) r9
            java.lang.String r8 = "$this$drawWithContent"
            kotlin.jvm.internal.l.g(r9, r8)
            X0.a$b r8 = r9.E1()
            V0.x r8 = r8.a()
            U0.d r2 = new U0.d
            long r3 = r9.c()
            r5 = 32
            long r3 = r3 >> r5
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            long r4 = r9.c()
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r6
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            r2.<init>(r0, r0, r3, r4)
            V0.W r1 = (V0.W) r1
            r8.n(r2, r1)
            r9.Z1()
            r8.g()
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L54:
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r1 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r1
            com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r9 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r9
            boolean r8 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView.c(r1, r9)
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            return r8
        L61:
            oi.l r1 = (p308oi.l) r1
            java.lang.String r9 = (java.lang.String) r9
            kotlin.Unit r8 = com.apple.mediaservices.amsuikit.pageview.controls.PhoneNumberFieldKt.b(r9, r1)
            return r8
        L6a:
            java.lang.Integer r9 = (java.lang.Integer) r9
            android.view.View r1 = (android.view.View) r1
            android.view.ViewGroup$LayoutParams r8 = r1.getLayoutParams()
            if (r8 == 0) goto L82
            android.view.ViewGroup$MarginLayoutParams r8 = (android.view.ViewGroup.MarginLayoutParams) r8
            int r9 = r9.intValue()
            r8.topMargin = r9
            r1.setLayoutParams(r8)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L82:
            java.lang.NullPointerException r8 = new java.lang.NullPointerException
            java.lang.String r9 = "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams"
            r8.<init>(r9)
            throw r8
        L8a:
            com.apple.android.music.common.actionsheet.v r9 = (com.apple.android.music.common.actionsheet.DialogC3430v) r9
            java.lang.String r8 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40971b0
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r8 = r9.f41127U
            com.apple.android.music.common.actionsheet.lyrics.g r0 = new com.apple.android.music.common.actionsheet.lyrics.g
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r1 = (com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment) r1
            r0.<init>(r9, r1)
            r8.x(r0)
            android.view.View r8 = r1.getView()
            if (r8 == 0) goto Lcf
            boolean r0 = r8.isLaidOut()
            if (r0 == 0) goto Lc7
            boolean r0 = r8.isLayoutRequested()
            if (r0 != 0) goto Lc7
            android.view.Window r8 = r9.getWindow()
            if (r8 == 0) goto Lc0
            android.content.Context r0 = r1.requireContext()
            r1 = 2131099698(0x7f060032, float:1.7811757E38)
            int r0 = r0.getColor(r1)
            r8.setNavigationBarColor(r0)
        Lc0:
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View> r8 = r9.f41127U
            r9 = 3
            r8.M(r9)
            goto Lcf
        Lc7:
            com.apple.android.music.common.actionsheet.lyrics.h r0 = new com.apple.android.music.common.actionsheet.lyrics.h
            r0.<init>(r9, r1)
            r8.addOnLayoutChangeListener(r0)
        Lcf:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        Ld2:
            android.net.Uri r9 = (android.net.Uri) r9
            java.util.HashMap<java.lang.String, java.lang.String> r8 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment.f38841g
            java.lang.String r8 = "uri"
            kotlin.jvm.internal.l.g(r9, r8)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment) r1
            com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel r8 = r1.x1()
            r8.updatePlaylistWithCroppedImage(r9)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        Le7:
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r8 = r9.intValue()
            V.S r1 = (V.S) r1
            int r8 = r1.c(r8)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            return r8
        Lf8:
            java.lang.Integer r9 = (java.lang.Integer) r9
            int r8 = r9.intValue()
            com.apple.android.music.settings2.model.b$a r1 = (com.apple.android.music.settings2.model.b.a) r1
            java.lang.String r9 = r1.f49935a
            java.util.List<com.apple.android.music.settings2.model.b$b> r0 = r1.f49937c
            java.lang.Object r0 = r0.get(r8)
            com.apple.android.music.settings2.model.b$b r0 = (com.apple.android.music.settings2.model.b.AbstractC0601b) r0
            java.lang.String r0 = r0.a()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r9)
            java.lang.String r9 = "_"
            r1.append(r9)
            r1.append(r8)
            r1.append(r9)
            r1.append(r0)
            java.lang.String r8 = r1.toString()
            return r8
        L129:
            java.lang.Float r9 = (java.lang.Float) r9
            float r8 = r9.floatValue()
            K.p1 r1 = (K.p1) r1
            z0.A0 r9 = r1.f9759a
            int r9 = r9.p()
            float r9 = (float) r9
            float r9 = r9 + r8
            float r2 = r1.f9764f
            float r9 = r9 + r2
            z0.A0 r2 = r1.f9763e
            int r2 = r2.p()
            float r2 = (float) r2
            float r0 = p425ui.j.g(r9, r0, r2)
            int r9 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r9 != 0) goto L14d
            r9 = 1
            goto L14e
        L14d:
            r9 = 0
        L14e:
            z0.A0 r2 = r1.f9759a
            int r3 = r2.p()
            float r3 = (float) r3
            float r0 = r0 - r3
            int r3 = java.lang.Math.round(r0)
            int r4 = r2.p()
            int r4 = r4 + r3
            r2.f(r4)
            float r2 = (float) r3
            float r2 = r0 - r2
            r1.f9764f = r2
            if (r9 != 0) goto L16a
            r8 = r0
        L16a:
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            return r8
    }
}
