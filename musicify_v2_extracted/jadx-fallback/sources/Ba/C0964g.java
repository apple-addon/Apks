package Ba;

/* JADX INFO: renamed from: Ba.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0964g implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1119b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1120c;

    public /* synthetic */ C0964g(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f1118a = r2
            r0.f1119b = r1
            r0.f1120c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r6) {
            r5 = this;
            r0 = 0
            r1 = 0
            java.lang.Object r2 = r5.f1120c
            java.lang.Object r3 = r5.f1119b
            int r5 = r5.f1118a
            switch(r5) {
                case 0: goto Lf4;
                case 1: goto Lcc;
                case 2: goto L56;
                case 3: goto L48;
                default: goto Lb;
            }
        Lb:
            java.io.Serializable r6 = (java.io.Serializable) r6
            java.lang.String r5 = "it"
            kotlin.jvm.internal.l.g(r6, r5)
            boolean r5 = r6 instanceof java.lang.Integer
            if (r5 == 0) goto L19
            java.lang.Integer r6 = (java.lang.Integer) r6
            goto L1a
        L19:
            r6 = r0
        L1a:
            com.apple.android.music.settings2.fragment.ListPreferenceFragment r3 = (com.apple.android.music.settings2.fragment.ListPreferenceFragment) r3
            if (r6 == 0) goto L23
            int r5 = r6.intValue()
            goto L25
        L23:
            int r5 = r3.f49436b
        L25:
            int r6 = com.apple.android.music.settings2.fragment.ListPreferenceFragment.f49434g
            z0.r0 r2 = (p506z0.InterfaceC6996r0) r2
            r2.f(r5)
            androidx.lifecycle.d0 r6 = r3.f49435a
            java.lang.Object r6 = r6.getValue()
            com.apple.android.music.settings2.model.SettingsViewModel r6 = (com.apple.android.music.settings2.model.SettingsViewModel) r6
            u3.a r6 = androidx.lifecycle.c0.a(r6)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            com.apple.android.music.settings2.fragment.C r2 = new com.apple.android.music.settings2.fragment.C
            r2.<init>(r3, r5, r0)
            r5 = 2
            Nj.C1699g.c(r6, r1, r0, r2, r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L48:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            int r5 = com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment.f49278h
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment r3 = (com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment) r3
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r2 = (com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM) r2
            r3.u1(r2)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L56:
            Kf.i r2 = (Kf.i) r2
            Kf.b r6 = (Kf.b) r6
            com.apple.android.music.AppleMusicApplication r5 = com.apple.android.music.AppleMusicApplication.f37873Q
            if (r6 == 0) goto L69
            java.lang.Integer r5 = r6.a()
            if (r5 == 0) goto L69
            int r5 = r5.intValue()
            goto L6a
        L69:
            r5 = r1
        L6a:
            com.apple.android.music.AppleMusicApplication r3 = (com.apple.android.music.AppleMusicApplication) r3
            ja.b r6 = p202ja.C5105b.f60694a
            r6.getClass()
            ja.E0 r6 = p202ja.C5105b.a()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
            O2.e$a<java.lang.Integer> r4 = p202ja.C5105b.f60699f
            r6.h(r4, r0)
            r6 = 1
            if (r5 != r6) goto Lb0
            Kf.f r5 = new Kf.f     // Catch: java.lang.Exception -> La7
            r5.<init>(r1)     // Catch: java.lang.Exception -> La7
            Ve.F r5 = r2.b(r5)     // Catch: java.lang.Exception -> La7
            I3.v r6 = new I3.v     // Catch: java.lang.Exception -> La7
            r0 = 4
            r6.<init>(r3, r0)     // Catch: java.lang.Exception -> La7
            r5.getClass()     // Catch: java.lang.Exception -> La7
            Ve.E r0 = Ve.m.f24188a     // Catch: java.lang.Exception -> La7
            r5.e(r0, r6)     // Catch: java.lang.Exception -> La7
            Sa.E r6 = new Sa.E     // Catch: java.lang.Exception -> La7
            r6.<init>(r3)     // Catch: java.lang.Exception -> La7
            I3.x r2 = new I3.x     // Catch: java.lang.Exception -> La7
            r4 = 3
            r2.<init>(r6, r4)     // Catch: java.lang.Exception -> La7
            r5.g(r0, r2)     // Catch: java.lang.Exception -> La7
            goto Lc9
        La7:
            com.apple.android.music.u r5 = new com.apple.android.music.u
            r5.<init>(r1)
            C3.C0984b.j(r3, r5)
            goto Lc9
        Lb0:
            com.apple.android.mediaservices.javanative.utils.SVErrorReporter$SVErrorReporterPtr r6 = com.apple.android.music.AppleMusicApplication.a.b()
            com.apple.android.mediaservices.javanative.utils.SVErrorReporter$SVErrorReporterNative r6 = r6.get()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Google Play Age Signals not shared, status: "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r6.logError(r5)
        Lc9:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        Lcc:
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r5 = r6.intValue()
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r6 = r2.get(r5)
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            java.lang.String r6 = r6.getId()
            if (r6 != 0) goto Le6
            java.lang.String r6 = "idx-"
            java.lang.String r6 = F9.c.a(r5, r6)
        Le6:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r0 = "#"
            java.lang.String r5 = F9.k.c(r5, r3, r0, r6)
            return r5
        Lf4:
            android.content.Context r6 = (android.content.Context) r6
            java.lang.String r5 = "context"
            kotlin.jvm.internal.l.g(r6, r5)
            android.view.LayoutInflater r5 = android.view.LayoutInflater.from(r6)
            q8.W2 r6 = androidx.databinding.g.f30585b
            r4 = 2131559582(0x7f0d049e, float:1.8744512E38)
            androidx.databinding.ViewDataBinding r5 = androidx.databinding.g.d(r5, r4, r0, r1, r6)
            q8.Na r5 = (p338q8.Na) r5
            eightbitlab.com.blurview.BlurView r5 = r5.f70659X
            android.app.Activity r3 = (android.app.Activity) r3
            android.view.Window r6 = r3.getWindow()
            android.view.View r6 = r6.getDecorView()
            java.lang.String r0 = "getDecorView(...)"
            kotlin.jvm.internal.l.f(r6, r0)
            eightbitlab.com.blurview.BlurTarget r2 = (eightbitlab.com.blurview.BlurTarget) r2
            nh.a r0 = r5.b(r2)
            nh.a r0 = r0.c()
            android.graphics.drawable.Drawable r6 = r6.getBackground()
            r0.d(r6)
            return r5
    }
}
