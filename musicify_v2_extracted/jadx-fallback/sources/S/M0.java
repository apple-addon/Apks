package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class M0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18627b;

    public /* synthetic */ M0(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f18626a = r2
            r0.f18627b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r28) {
            r27 = this;
            r0 = r27
            java.lang.String r1 = "$this$graphicsLayer"
            r2 = 3
            r3 = 8
            r4 = 5
            r5 = 1
            r6 = 0
            r7 = 0
            java.lang.Object r8 = r0.f18627b
            int r0 = r0.f18626a
            switch(r0) {
                case 0: goto L3d4;
                case 1: goto L3c5;
                case 2: goto L372;
                case 3: goto L361;
                case 4: goto L34f;
                case 5: goto L327;
                case 6: goto L2d6;
                case 7: goto L2cb;
                case 8: goto L27a;
                case 9: goto L26e;
                case 10: goto L242;
                case 11: goto L20e;
                case 12: goto L1e6;
                case 13: goto L1cd;
                case 14: goto L23;
                default: goto L12;
            }
        L12:
            r0 = r28
            X0.e r0 = (X0.e) r0
            java.lang.String r1 = "$this$record"
            kotlin.jvm.internal.l.g(r0, r1)
            X0.c r8 = (X0.c) r8
            r8.Z1()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L23:
            r0 = r28
            ab.c r0 = (p013ab.c) r0
            java.lang.String r1 = "data"
            kotlin.jvm.internal.l.g(r0, r1)
            int r1 = com.apple.android.music.social.fragments.SocialProfileFragment.f50066g
            com.apple.android.music.social.fragments.SocialProfileFragment r8 = (com.apple.android.music.social.fragments.SocialProfileFragment) r8
            com.apple.android.music.model.SocialProfileStatus r1 = com.apple.android.music.model.SocialProfileStatus.PROFILE_SELF
            com.apple.android.music.model.SocialProfileStatus r2 = r0.f28947e
            if (r2 != r1) goto L38
            r1 = r5
            goto L39
        L38:
            r1 = r7
        L39:
            com.apple.android.music.model.SocialProfileStatus r9 = com.apple.android.music.model.SocialProfileStatus.PROFILE_BLOCKED
            if (r2 != r9) goto L3f
            r9 = r5
            goto L40
        L3f:
            r9 = r7
        L40:
            com.apple.android.music.model.SocialProfileStatus r10 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOWING
            if (r2 == r10) goto L4a
            com.apple.android.music.model.SocialProfileStatus r10 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOW_REQUESTED
            if (r2 != r10) goto L49
            goto L4a
        L49:
            r5 = r7
        L4a:
            com.apple.android.music.ui.modal.Z r10 = new com.apple.android.music.ui.modal.Z
            r2 = 2131231957(0x7f0804d5, float:1.808001E38)
            com.apple.android.music.ui.modal.X r12 = com.apple.android.music.social.fragments.SocialProfileFragment.w1(r8, r2)
            com.apple.android.music.ui.modal.c0 r13 = new com.apple.android.music.ui.modal.c0
            r2 = 2132019632(0x7f1409b0, float:1.9677604E38)
            java.lang.String r15 = r8.getString(r2)
            r18 = 0
            r19 = 0
            r14 = 0
            r16 = 0
            r20 = 125(0x7d, float:1.75E-43)
            r13.<init>(r14, r15, r16, r18, r19, r20)
            K.L0 r14 = new K.L0
            r14.<init>(r8, r4)
            r15 = 0
            java.lang.String r11 = "share"
            r10.<init>(r11, r12, r13, r14, r15)
            r2 = 2131231536(0x7f080330, float:1.8079156E38)
            if (r1 == 0) goto Laa
            com.apple.android.music.ui.modal.Z r11 = new com.apple.android.music.ui.modal.Z
            com.apple.android.music.ui.modal.X r13 = com.apple.android.music.social.fragments.SocialProfileFragment.w1(r8, r2)
            com.apple.android.music.ui.modal.c0 r14 = new com.apple.android.music.ui.modal.c0
            r1 = 2132019249(0x7f140831, float:1.9676828E38)
            java.lang.String r16 = r8.getString(r1)
            r19 = 0
            r20 = 0
            r15 = 0
            r17 = 0
            r21 = 125(0x7d, float:1.75E-43)
            r14.<init>(r15, r16, r17, r19, r20, r21)
            F7.j r15 = new F7.j
            r15.<init>(r8, r3)
            r16 = 0
            java.lang.String r12 = "edit"
            r11.<init>(r12, r13, r14, r15, r16)
            com.apple.android.music.ui.modal.Z[] r1 = new com.apple.android.music.ui.modal.Z[]{r10, r11}
            java.util.List r1 = p042bi.o.t(r1)
        La7:
            r10 = r1
            goto L178
        Laa:
            if (r9 == 0) goto Le0
            com.apple.android.music.ui.modal.Z r11 = new com.apple.android.music.ui.modal.Z
            r1 = 2131231557(0x7f080345, float:1.8079198E38)
            com.apple.android.music.ui.modal.X r13 = com.apple.android.music.social.fragments.SocialProfileFragment.w1(r8, r1)
            com.apple.android.music.ui.modal.c0 r14 = new com.apple.android.music.ui.modal.c0
            r1 = 2132020075(0x7f140b6b, float:1.9678503E38)
            java.lang.String r16 = r8.getString(r1)
            r19 = 0
            r20 = 0
            r15 = 0
            r17 = 0
            r21 = 125(0x7d, float:1.75E-43)
            r14.<init>(r15, r16, r17, r19, r20, r21)
            Ba.i r15 = new Ba.i
            r1 = 6
            r15.<init>(r8, r1)
            r16 = 0
            java.lang.String r12 = "unblock"
            r11.<init>(r12, r13, r14, r15, r16)
            com.apple.android.music.ui.modal.Z[] r1 = new com.apple.android.music.ui.modal.Z[]{r10, r11}
            java.util.List r1 = p042bi.o.t(r1)
            goto La7
        Le0:
            com.apple.android.music.ui.modal.Z r11 = new com.apple.android.music.ui.modal.Z
            if (r5 == 0) goto Le7
            r2 = 2131231558(0x7f080346, float:1.80792E38)
        Le7:
            com.apple.android.music.ui.modal.X r13 = com.apple.android.music.social.fragments.SocialProfileFragment.w1(r8, r2)
            com.apple.android.music.ui.modal.c0 r14 = new com.apple.android.music.ui.modal.c0
            if (r5 == 0) goto Lf3
            r1 = 2132020085(0x7f140b75, float:1.9678523E38)
            goto Lf6
        Lf3:
            r1 = 2132018540(0x7f14056c, float:1.967539E38)
        Lf6:
            java.lang.String r16 = r8.getString(r1)
            r19 = 0
            r20 = 0
            r15 = 0
            r17 = 0
            r21 = 125(0x7d, float:1.75E-43)
            r14.<init>(r15, r16, r17, r19, r20, r21)
            O4.u r15 = new O4.u
            r15.<init>(r8, r4)
            r16 = 0
            java.lang.String r12 = "follow"
            r11.<init>(r12, r13, r14, r15, r16)
            com.apple.android.music.ui.modal.Z r12 = new com.apple.android.music.ui.modal.Z
            r1 = 2131231528(0x7f080328, float:1.807914E38)
            com.apple.android.music.ui.modal.X r14 = com.apple.android.music.social.fragments.SocialProfileFragment.w1(r8, r1)
            com.apple.android.music.ui.modal.c0 r15 = new com.apple.android.music.ui.modal.c0
            r1 = 2132017770(0x7f14026a, float:1.9673828E38)
            java.lang.String r17 = r8.getString(r1)
            r20 = 0
            r21 = 0
            r16 = 0
            r18 = 0
            r22 = 125(0x7d, float:1.75E-43)
            r15.<init>(r16, r17, r18, r20, r21, r22)
            F7.c r1 = new F7.c
            r1.<init>(r8, r3)
            r17 = 0
            java.lang.String r13 = "block"
            r16 = r1
            r12.<init>(r13, r14, r15, r16, r17)
            com.apple.android.music.ui.modal.Z r13 = new com.apple.android.music.ui.modal.Z
            r1 = 2131231551(0x7f08033f, float:1.8079186E38)
            com.apple.android.music.ui.modal.X r15 = com.apple.android.music.social.fragments.SocialProfileFragment.w1(r8, r1)
            com.apple.android.music.ui.modal.c0 r16 = new com.apple.android.music.ui.modal.c0
            r1 = 2132019254(0x7f140836, float:1.9676838E38)
            java.lang.String r18 = r8.getString(r1)
            r21 = 0
            r22 = 0
            r17 = 0
            r19 = 0
            r23 = 125(0x7d, float:1.75E-43)
            r16.<init>(r17, r18, r19, r21, r22, r23)
            I.A0 r1 = new I.A0
            r2 = 12
            r1.<init>(r8, r2)
            r18 = 0
            java.lang.String r14 = "report"
            r17 = r1
            r13.<init>(r14, r15, r16, r17, r18)
            com.apple.android.music.ui.modal.Z[] r1 = new com.apple.android.music.ui.modal.Z[]{r11, r10, r12, r13}
            java.util.List r1 = p042bi.o.t(r1)
            goto La7
        L178:
            java.lang.String r13 = r0.f28946d
            if (r13 == 0) goto L1a2
            com.apple.android.music.ui.modal.X r11 = new com.apple.android.music.ui.modal.X
            O0.i$a r1 = O0.i.a.f14365a
            a0.g r2 = p003a0.h.f28635a
            O0.i r15 = Kf.f.f(r1, r2)
            r24 = 0
            r25 = 0
            r12 = 0
            r14 = 0
            r16 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r26 = 1048565(0xffff5, float:1.469353E-39)
            r11.<init>(r12, r13, r14, r15, r16, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            r2 = r11
            goto L1a3
        L1a2:
            r2 = r6
        L1a3:
            com.apple.android.music.ui.modal.c0 r3 = new com.apple.android.music.ui.modal.c0
            java.lang.String r13 = r0.f28944b
            r16 = 0
            r17 = 0
            r12 = 0
            r14 = 0
            r18 = 125(0x7d, float:1.75E-43)
            r11 = r3
            r11.<init>(r12, r13, r14, r16, r17, r18)
            com.apple.android.music.ui.modal.b1 r1 = new com.apple.android.music.ui.modal.b1
            r4 = 0
            r7 = 20
            r5 = 0
            r6 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            com.apple.android.music.ui.modal.O0 r9 = new com.apple.android.music.ui.modal.O0
            r11 = 0
            r14 = 22
            r13 = r1
            r9.<init>(r10, r11, r12, r13, r14)
            r8.showModalBottomSheet(r9)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L1cd:
            r0 = r28
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            r0.getClass()
            int r0 = com.apple.android.music.settings2.fragment.SettingsFragment.f49489Y
            com.apple.android.music.settings2.fragment.SettingsFragment r8 = (com.apple.android.music.settings2.fragment.SettingsFragment) r8
            androidx.lifecycle.d0 r0 = r8.f49501c
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.settings2.model.PinViewModel r0 = (com.apple.android.music.settings2.model.PinViewModel) r0
            r0.open()
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L1e6:
            r0 = r28
            java.lang.String r0 = (java.lang.String) r0
            D8.f r1 = D8.f.f2775a     // Catch: java.lang.Exception -> L1f8
            r1.getClass()     // Catch: java.lang.Exception -> L1f8
            java.lang.String r1 = D8.f.c()     // Catch: java.lang.Exception -> L1f8
            java.lang.String r0 = p473x8.a.a(r0, r1)     // Catch: java.lang.Exception -> L1f8
            return r0
        L1f8:
            r0 = move-exception
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.access$getTAG$cp()
            r0.getMessage()
            D8.f r1 = D8.f.f2775a
            com.apple.android.music.model.PlaybackItem r8 = (com.apple.android.music.model.PlaybackItem) r8
            java.lang.String r2 = r8.offlineLyricsFilePath()
            r1.getClass()
            D8.f.d(r2)
            throw r0
        L20e:
            r0 = r28
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$d r0 = (com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.d) r0
            java.lang.String r1 = com.apple.android.music.player.fragment.PlayerLyricsViewFragment.f46527o1
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment r8 = (com.apple.android.music.player.fragment.PlayerLyricsViewFragment) r8
            int[] r1 = com.apple.android.music.player.fragment.PlayerLyricsViewFragment.q.f46619b
            int r0 = r0.ordinal()
            r0 = r1[r0]
            if (r0 == r5) goto L235
            r1 = 2
            if (r0 == r1) goto L22a
            if (r0 == r2) goto L226
            goto L23f
        L226:
            r8.s2()
            goto L23f
        L22a:
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment$u r0 = r8.f46575r0
            com.apple.android.music.player.fragment.E r1 = new com.apple.android.music.player.fragment.E
            r1.<init>(r8)
            r0.h(r1)
            goto L23f
        L235:
            com.apple.android.music.player.fragment.PlayerLyricsViewFragment$u r0 = r8.f46575r0
            com.apple.android.music.player.fragment.D r1 = new com.apple.android.music.player.fragment.D
            r1.<init>(r8)
            r0.h(r1)
        L23f:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L242:
            r0 = r28
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            com.apple.android.music.library3.LibraryComposeContentFragment r8 = (com.apple.android.music.library3.LibraryComposeContentFragment) r8
            r8.f44398y = r6
            if (r0 != 0) goto L268
            androidx.lifecycle.H r0 = r8.getViewLifecycleOwnerLiveData()
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.C r0 = (androidx.lifecycle.C) r0
            if (r0 != 0) goto L25b
            kotlin.Unit r0 = kotlin.Unit.f62964a
            goto L26d
        L25b:
            androidx.lifecycle.x r0 = E.a.g(r0)
            com.apple.android.music.library3.E r1 = new com.apple.android.music.library3.E
            r1.<init>(r8, r6)
            Nj.C1699g.c(r0, r6, r6, r1, r2)
            goto L26b
        L268:
            r0.toString()
        L26b:
            kotlin.Unit r0 = kotlin.Unit.f62964a
        L26d:
            return r0
        L26e:
            r0 = r28
            com.apple.android.music.data.emoji.providermodel.EmojiResult r0 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r0
            com.apple.android.music.common.actionsheet.EmojiKeyboardEpoxyController r8 = (com.apple.android.music.common.actionsheet.EmojiKeyboardEpoxyController) r8
            r8.setData(r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L27a:
            r0 = r28
            com.apple.android.music.common.T0 r0 = (com.apple.android.music.common.T0) r0
            java.lang.String r1 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40971b0
            java.lang.String r1 = "result"
            kotlin.jvm.internal.l.g(r0, r1)
            com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.CONFIRMATION_REQUIRED
            com.apple.android.music.common.U0 r2 = r0.f40702a
            if (r2 != r1) goto L2c8
            com.apple.android.music.common.actionsheet.lyrics.f r1 = new com.apple.android.music.common.actionsheet.lyrics.f
            r1.<init>(r0)
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r8 = (com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment) r8
            android.content.Context r0 = r8.getContext()
            if (r0 == 0) goto L2c2
            androidx.appcompat.app.d$a r2 = new androidx.appcompat.app.d$a
            r2.<init>(r0)
            androidx.appcompat.app.AlertController$b r0 = r2.f29340a
            android.view.ContextThemeWrapper r3 = r0.f29312a
            r4 = 2132019340(0x7f14088c, float:1.9677012E38)
            java.lang.CharSequence r3 = r3.getText(r4)
            r0.f29315d = r3
            r0 = 2132019339(0x7f14088b, float:1.967701E38)
            r2.a(r0)
            r0 = 2132019338(0x7f14088a, float:1.9677008E38)
            androidx.appcompat.app.d$a r0 = r2.setPositiveButton(r0, r1)
            r2 = 2132017813(0x7f140295, float:1.9673915E38)
            androidx.appcompat.app.d$a r0 = r0.setNegativeButton(r2, r1)
            r0.d()
            goto L2c8
        L2c2:
            r0 = -1
            r1.onClick(r6, r0)
            kotlin.Unit r0 = kotlin.Unit.f62964a
        L2c8:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L2cb:
            com.apple.android.music.common.BaseActivityFragment r8 = (com.apple.android.music.common.BaseActivityFragment) r8
            r0 = r28
            java.lang.Integer r0 = (java.lang.Integer) r0
            kotlin.Unit r0 = com.apple.android.music.common.BaseActivityFragment.g1(r8, r0)
            return r0
        L2d6:
            r0 = r28
            com.apple.android.music.commerce.model.FuseSkuDetailsResponse r0 = (com.apple.android.music.commerce.model.FuseSkuDetailsResponse) r0
            com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment r8 = (com.apple.android.music.commerce.fragments.GoogleWelcomeUpsellFragment) r8
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r1 = r8.n1()
            kotlin.jvm.internal.l.d(r0)
            r1.setData(r0)
            r8.p1(r0)
            com.apple.android.music.common.views.CustomTextView r1 = r8.f40073T
            if (r1 == 0) goto L2f5
            com.apple.android.music.commerce.fragments.g r2 = new com.apple.android.music.commerce.fragments.g
            r2.<init>(r8, r7, r0)
            r1.setOnClickListener(r2)
        L2f5:
            com.apple.android.music.common.views.CustomTextButton r1 = r8.f40072Q
            if (r1 == 0) goto L301
            com.apple.android.music.commerce.fragments.h r2 = new com.apple.android.music.commerce.fragments.h
            r2.<init>(r8, r0)
            r1.setOnClickListener(r2)
        L301:
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r1 = r8.q1()
            boolean r1 = r1.getContinuePurchaseAfterAuth()
            if (r1 == 0) goto L31c
            com.apple.android.music.commerce.billing.viewmodel.GoogleBillingViewModel r1 = r8.q1()
            r1.setContinuePurchaseAfterAuth(r7)
            com.apple.android.music.commerce.billing.viewmodel.WelcomeUpsellViewModel r1 = r8.n1()
            r1.setNoLongerStudentFlow(r7)
            r8.s1(r0)
        L31c:
            r8.showLoader(r7, r7)
            com.apple.android.music.metrics.b r0 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.metrics.c.i(r8, r6)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L327:
            r0 = r28
            V0.M r0 = (V0.M) r0
            kotlin.jvm.internal.l.g(r0, r1)
            oi.a r8 = (p308oi.a) r8
            java.lang.Object r1 = r8.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            r0.r0(r1)
            r0.f1(r1)
            r0.r(r1)
            r1 = 1056964608(0x3f000000, float:0.5)
            long r1 = V0.C2551q.a(r1, r1)
            r0.y0(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L34f:
            r0 = r28
            V0.M r0 = (V0.M) r0
            kotlin.jvm.internal.l.g(r0, r1)
            V0.n r8 = (V0.C2548n) r8
            r0.L(r8)
            r0.v0(r7)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L361:
            r0 = r28
            z0.S r0 = (p506z0.S) r0
            java.lang.String r1 = "$this$DisposableEffect"
            kotlin.jvm.internal.l.g(r0, r1)
            Ua.a0 r0 = new Ua.a0
            z0.t0 r8 = (p506z0.InterfaceC7000t0) r8
            r0.<init>(r8)
            return r0
        L372:
            r9 = r28
            X0.e r9 = (X0.e) r9
            java.lang.String r0 = "$this$drawBehind"
            kotlin.jvm.internal.l.g(r9, r0)
            long r0 = r9.c()
            float r0 = U0.f.c(r0)
            r1 = 1073741824(0x40000000, float:2.0)
            float r12 = r0 / r1
            long r2 = r9.c()
            r0 = 32
            long r2 = r2 >> r0
            int r2 = (int) r2
            float r2 = java.lang.Float.intBitsToFloat(r2)
            float r2 = r2 / r1
            long r3 = r9.c()
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            int r3 = (int) r3
            float r3 = java.lang.Float.intBitsToFloat(r3)
            float r3 = r3 / r1
            int r1 = java.lang.Float.floatToRawIntBits(r2)
            long r1 = (long) r1
            int r3 = java.lang.Float.floatToRawIntBits(r3)
            long r3 = (long) r3
            long r0 = r1 << r0
            long r2 = r3 & r5
            long r13 = r0 | r2
            Sb.g4 r8 = (Sb.C2199g4) r8
            r16 = 0
            r17 = 0
            long r10 = r8.f20178c
            r15 = 0
            r18 = 120(0x78, float:1.68E-43)
            X0.e.k1(r9, r10, r12, r13, r15, r16, r17, r18)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        L3c5:
            r0 = r28
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            com.apple.android.music.settings2.model.NotificationsSettingsViewModel r8 = (com.apple.android.music.settings2.model.NotificationsSettingsViewModel) r8
            kotlin.Unit r0 = com.apple.android.music.settings2.model.NotificationsSettingsViewModel.f(r8, r0)
            return r0
        L3d4:
            r0 = r28
            p1.I0 r0 = (p312p1.I0) r0
            r0.getClass()
            java.lang.String r1 = "paddingValues"
            bi.u r0 = r0.f67807a
            S.R0 r8 = (S.R0) r8
            r0.c(r1, r8)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
