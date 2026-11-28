package D1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2505c;

    public /* synthetic */ h(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f2503a = r2
            r0.f2504b = r1
            r0.f2505c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r6) {
            r5 = this;
            r0 = 0
            r1 = 1
            java.lang.Object r2 = r5.f2505c
            java.lang.Object r3 = r5.f2504b
            int r5 = r5.f2503a
            switch(r5) {
                case 0: goto Lbb;
                case 1: goto Laa;
                case 2: goto L79;
                case 3: goto L50;
                case 4: goto L35;
                default: goto Lb;
            }
        Lb:
            com.apple.android.music.utils.K0 r6 = (com.apple.android.music.utils.K0) r6
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment r3 = (com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment) r3
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r5 = r3.f49280b
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r2 = (com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM) r2
            if (r2 != r5) goto L32
            com.apple.android.music.settings2.model.AccountSettingsSubscriptionViewModel r5 = r3.s1()
            r5.setLoading(r1)
            androidx.fragment.app.t r5 = r3.getActivity()
            boolean r1 = r5 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r1 == 0) goto L27
            r0 = r5
            com.apple.android.music.common.activity.BaseActivity r0 = (com.apple.android.music.common.activity.BaseActivity) r0
        L27:
            if (r0 == 0) goto L2f
            kotlin.jvm.internal.l.d(r6)
            r0.W(r6)
        L2f:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            goto L34
        L32:
            kotlin.Unit r5 = kotlin.Unit.f62964a
        L34:
            return r5
        L35:
            V.x r6 = (V.InterfaceC2532x) r6
            int r5 = com.apple.android.music.library.fragments.LibraryPinsFragment.f43875Q
            java.lang.String r5 = "$this$item"
            kotlin.jvm.internal.l.g(r6, r5)
            android.content.Context r2 = (android.content.Context) r2
            com.apple.android.music.library.fragments.LibraryPinsFragment r3 = (com.apple.android.music.library.fragments.LibraryPinsFragment) r3
            int r5 = r3.y1(r2)
            long r5 = Gj.C1149a.b(r5)
            V.c r0 = new V.c
            r0.<init>(r5)
            return r0
        L50:
            com.apple.android.music.data.emoji.providermodel.EmojiResult r6 = (com.apple.android.music.data.emoji.providermodel.EmojiResult) r6
            java.util.List r5 = r6.getEmojiGroups()
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L6a
            java.util.List r5 = r6.getEmojiItems()
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L76
        L6a:
            r5 = 8
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            r3.setVisibility(r5)
            com.apple.android.music.common.actionsheet.EmojiKeyboardEpoxyController r2 = (com.apple.android.music.common.actionsheet.EmojiKeyboardEpoxyController) r2
            r2.setData(r6)
        L76:
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L79:
            M5.C$b r3 = (M5.C.b) r3
            java.lang.String r2 = (java.lang.String) r2
            o5.a r6 = (p295o5.a) r6
            java.lang.String r5 = "_connection"
            kotlin.jvm.internal.l.g(r6, r5)
            java.lang.String r5 = "UPDATE workspec SET state=? WHERE id=?"
            o5.c r5 = r6.J0(r5)
            int r0 = U5.X.i(r3)     // Catch: java.lang.Throwable -> La5
            long r3 = (long) r0     // Catch: java.lang.Throwable -> La5
            r5.y(r1, r3)     // Catch: java.lang.Throwable -> La5
            r0 = 2
            r5.J(r0, r2)     // Catch: java.lang.Throwable -> La5
            r5.H0()     // Catch: java.lang.Throwable -> La5
            int r6 = D0.n.g(r6)     // Catch: java.lang.Throwable -> La5
            r5.close()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
            return r5
        La5:
            r6 = move-exception
            r5.close()
            throw r6
        Laa:
            z0.S r6 = (p506z0.S) r6
            I.C0 r3 = (I.C0) r3
            M0.q<I.C0<S>$d<?, ?>> r5 = r3.f6566i
            I.C0$d r2 = (I.C0.d) r2
            r5.add(r2)
            I.N0 r5 = new I.N0
            r5.<init>(r3, r2)
            return r5
        Lbb:
            oi.l r6 = (p308oi.l) r6
            D1.i r3 = (D1.i) r3
            D1.m r5 = r3.f2509d
            r5.getClass()
            D1.x r2 = (D1.x) r2
            D1.f r5 = r2.f2529a
            boolean r6 = r5 instanceof D1.l
            if (r6 != 0) goto L10a
            D1.t r6 = r3.f2510e
            r6.getClass()
            int r6 = r2.f2531c
            D1.p r1 = r2.f2530b
            if (r5 == 0) goto Lf6
            boolean r2 = r5 instanceof D1.d
            if (r2 == 0) goto Ldc
            goto Lf6
        Ldc:
            boolean r2 = r5 instanceof D1.r
            if (r2 == 0) goto Le9
            D1.r r5 = (D1.r) r5
            java.lang.String r5 = r5.f2523f
            android.graphics.Typeface r5 = D1.v.c(r5, r1, r6)
            goto Lfa
        Le9:
            boolean r6 = r5 instanceof D1.s
            if (r6 == 0) goto Lff
            D1.s r5 = (D1.s) r5
            E8.d r5 = r5.f2525f
            java.lang.Object r5 = r5.f3264a
            android.graphics.Typeface r5 = (android.graphics.Typeface) r5
            goto Lfa
        Lf6:
            android.graphics.Typeface r5 = D1.v.c(r0, r1, r6)
        Lfa:
            D1.A$a r0 = new D1.A$a
            r0.<init>(r5)
        Lff:
            if (r0 == 0) goto L102
            return r0
        L102:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Could not load font"
            r5.<init>(r6)
            throw r5
        L10a:
            D1.l r5 = (D1.l) r5
            r5.getClass()
            java.util.ArrayList r5 = new java.util.ArrayList
            throw r0
    }
}
