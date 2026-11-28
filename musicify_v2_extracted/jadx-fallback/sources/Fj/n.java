package Fj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f4499b;

    public /* synthetic */ n(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f4498a = r2
            r0.f4499b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r9) {
            r8 = this;
            r0 = 1
            java.lang.Object r1 = r8.f4499b
            int r8 = r8.f4498a
            switch(r8) {
                case 0: goto Lfe;
                case 1: goto Lf2;
                case 2: goto La2;
                case 3: goto L99;
                case 4: goto L7d;
                case 5: goto L74;
                case 6: goto L4e;
                case 7: goto L3a;
                case 8: goto L31;
                case 9: goto L19;
                default: goto L8;
            }
        L8:
            X0.e r9 = (X0.e) r9
            java.lang.String r8 = "$this$drawScaledContent"
            kotlin.jvm.internal.l.g(r9, r8)
            mh.M r1 = (p268mh.M) r1
            Y0.e r8 = r1.f65512g
            Y0.g.a(r9, r8)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L19:
            R0.d r9 = (R0.d) r9
            l0.b1 r1 = (p233l0.b1) r1
            r1.v2()
            m0.q r8 = r1.f63155U
            r8.d()
            M.a r8 = M.c.a(r1)
            if (r8 == 0) goto L2e
            r8.a()
        L2e:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L31:
            com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals r1 = (com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignals) r1
            com.apple.mediaservices.amskit.bindings.AgeSignalsOptional r9 = (com.apple.mediaservices.amskit.bindings.AgeSignalsOptional) r9
            com.apple.mediaservices.amskit.ageassurance.AgeSignals r8 = com.apple.mediaservices.amskit.ageassurance.GetAgeSignalsTask.a(r1, r9)
            return r8
        L3a:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r8 = r9.booleanValue()
            int r9 = com.apple.android.music.settings2.fragment.AccountSettingsFragment.f49250U
            com.apple.android.music.settings2.fragment.AccountSettingsFragment r1 = (com.apple.android.music.settings2.fragment.AccountSettingsFragment) r1
            com.apple.android.music.settings2.model.AccountSettingsViewModel r9 = r1.s1()
            r9.setContactCheckAllowed(r8)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L4e:
            int[] r9 = (int[]) r9
            java.lang.String r8 = "gradientToUse"
            kotlin.jvm.internal.l.g(r9, r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            int r2 = r9.length
            r3 = 0
            r4 = r3
        L5d:
            if (r4 >= r2) goto L73
            r5 = r9[r4]
            r6 = r1
            com.apple.android.music.player.A r6 = (com.apple.android.music.player.A) r6
            int[] r6 = r6.f45825P
            r6 = r6[r3]
            if (r5 == r6) goto L71
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            r8.add(r5)
        L71:
            int r4 = r4 + r0
            goto L5d
        L73:
            return r8
        L74:
            com.apple.android.music.connect.activity.a r1 = (com.apple.android.music.connect.activity.a) r1
            com.apple.android.music.storeapi.model.BagConfig r9 = (com.apple.android.music.storeapi.model.BagConfig) r9
            kotlin.Unit r8 = com.apple.android.music.connect.activity.ReportConcernViewModel.c(r1, r9)
            return r8
        L7d:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r8 = r9.booleanValue()
            com.apple.android.music.commerce.fragments.StorePageFragment r1 = (com.apple.android.music.commerce.fragments.StorePageFragment) r1
            if (r8 == 0) goto L8f
            com.apple.android.music.common.views.Loader r8 = r1.f40139e
            if (r8 == 0) goto L96
            r8.e(r0)
            goto L96
        L8f:
            com.apple.android.music.common.views.Loader r8 = r1.f40139e
            if (r8 == 0) goto L96
            r8.b()
        L96:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L99:
            com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment r1 = (com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment) r1
            android.net.Uri r9 = (android.net.Uri) r9
            kotlin.Unit r8 = com.apple.android.music.collection.mediaapi.fragment.NewPlaylistFragment.w1(r1, r9)
            return r8
        La2:
            e.t r9 = (p089e.t) r9
            int r8 = com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.f43438f
            java.lang.String r8 = "$this$addCallback"
            kotlin.jvm.internal.l.g(r9, r8)
            com.apple.android.music.ui.modal.V r2 = new com.apple.android.music.ui.modal.V
            com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment r1 = (com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment) r1
            r8 = 2132018483(0x7f140533, float:1.9675274E38)
            java.lang.String r4 = r1.getString(r8)
            com.apple.android.music.ui.modal.V$b r8 = new com.apple.android.music.ui.modal.V$b
            r9 = 2132019392(0x7f1408c0, float:1.9677118E38)
            java.lang.String r9 = r1.getString(r9)
            java.lang.String r3 = "getString(...)"
            kotlin.jvm.internal.l.f(r9, r3)
            r5 = 6
            r6 = 0
            r8.<init>(r9, r6, r5)
            com.apple.android.music.ui.modal.V$b r9 = new com.apple.android.music.ui.modal.V$b
            r5 = 2132019393(0x7f1408c1, float:1.967712E38)
            java.lang.String r5 = r1.getString(r5)
            kotlin.jvm.internal.l.f(r5, r3)
            Sb.w1 r3 = new Sb.w1
            r3.<init>(r1, r0)
            r0 = 2
            r9.<init>(r5, r3, r0)
            com.apple.android.music.ui.modal.V$b[] r8 = new com.apple.android.music.ui.modal.V.b[]{r8, r9}
            java.util.List r5 = p042bi.o.t(r8)
            r3 = 0
            r7 = 57
            r2.<init>(r3, r4, r5, r6, r7)
            r1.showAlertDialog(r2)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        Lf2:
            java.util.List r9 = (java.util.List) r9
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            if (r1 == 0) goto Lfb
            r1.setValue(r9)
        Lfb:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        Lfe:
            java.lang.String r8 = "it"
            kotlin.jvm.internal.l.g(r9, r8)
            oi.a r1 = (p308oi.a) r1
            java.lang.Object r8 = r1.invoke()
            return r8
    }
}
