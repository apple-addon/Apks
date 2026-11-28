package com.apple.android.music.common.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TopNavigationActivity extends com.apple.android.music.common.activity.BaseActivity {

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public static boolean f41292a1;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public com.apple.android.music.utils.C4147f f41293S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public Q7.i f41294T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public boolean f41295U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public boolean f41296V0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public java.lang.String f41297W0;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public com.apple.android.music.collection.DialogFlowViewModel f41298X0;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public final com.apple.android.music.common.activity.TopNavigationActivity.a f41299Y0;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public com.apple.android.music.common.activity.O f41300Z0;







    /* JADX INFO: compiled from: MusicApp */
    public class a extends androidx.fragment.app.G.m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.activity.TopNavigationActivity f41301a;

        public a(com.apple.android.music.common.activity.TopNavigationActivity r1) {
                r0 = this;
                r0.f41301a = r1
                r0.<init>()
                return
        }

        @Override // androidx.fragment.app.G.m
        public final void a(androidx.fragment.app.ComponentCallbacksC2867o r2) {
                r1 = this;
                boolean r0 = r1.i(r2)
                if (r0 == 0) goto L7
                return
            L7:
                com.apple.android.music.common.BaseActivityFragment r2 = (com.apple.android.music.common.BaseActivityFragment) r2
                r0 = 0
                r2.onFragmentChange(r0)
                com.apple.android.music.common.activity.TopNavigationActivity r1 = r1.f41301a
                N8.d r2 = r2.getMetricImpressionLogger()
                r1.f41174z0 = r2
                return
        }

        @Override // androidx.fragment.app.G.m
        public final void b(androidx.fragment.app.ComponentCallbacksC2867o r1) {
                r0 = this;
                r0.i(r1)
                return
        }

        @Override // androidx.fragment.app.G.m
        public final void c(androidx.fragment.app.ComponentCallbacksC2867o r2) {
                r1 = this;
                boolean r0 = r1.i(r2)
                if (r0 == 0) goto L7
                return
            L7:
                com.apple.android.music.common.activity.TopNavigationActivity r1 = r1.f41301a
                r1.V0(r2)
                return
        }

        @Override // androidx.fragment.app.G.m
        public final void d(androidx.fragment.app.ComponentCallbacksC2867o r1, android.os.Bundle r2) {
                r0 = this;
                return
        }

        @Override // androidx.fragment.app.G.m
        public final void e(androidx.fragment.app.ComponentCallbacksC2867o r3) {
                r2 = this;
                boolean r0 = r2.i(r3)
                if (r0 == 0) goto L7
                return
            L7:
                r0 = r3
                com.apple.android.music.common.BaseActivityFragment r0 = (com.apple.android.music.common.BaseActivityFragment) r0
                r1 = 0
                r0.onFragmentChange(r1)
                com.apple.android.music.common.activity.TopNavigationActivity r2 = r2.f41301a
                N8.d r0 = r0.getMetricImpressionLogger()
                r2.f41174z0 = r0
                r2.T0(r3)
                return
        }

        @Override // androidx.fragment.app.G.m
        public final void f(androidx.fragment.app.ComponentCallbacksC2867o r1) {
                r0 = this;
                return
        }

        @Override // androidx.fragment.app.G.m
        public final void g(androidx.fragment.app.G r1, androidx.fragment.app.ComponentCallbacksC2867o r2, android.view.View r3, android.os.Bundle r4) {
                r0 = this;
                boolean r1 = r0.i(r2)
                if (r1 == 0) goto L7
                return
            L7:
                r1 = r2
                com.apple.android.music.common.BaseActivityFragment r1 = (com.apple.android.music.common.BaseActivityFragment) r1
                r3 = 0
                r1.onFragmentChange(r3)
                com.apple.android.music.common.activity.TopNavigationActivity r0 = r0.f41301a
                N8.d r1 = r1.getMetricImpressionLogger()
                r0.f41174z0 = r1
                r0.T0(r2)
                return
        }

        @Override // androidx.fragment.app.G.m
        public final void h(androidx.fragment.app.ComponentCallbacksC2867o r2) {
                r1 = this;
                boolean r0 = r1.i(r2)
                if (r0 == 0) goto L7
                return
            L7:
                com.apple.android.music.common.activity.TopNavigationActivity r1 = r1.f41301a
                r1.V0(r2)
                return
        }

        public final boolean i(androidx.fragment.app.ComponentCallbacksC2867o r4) {
                r3 = this;
                boolean r0 = r4 instanceof com.apple.android.music.common.BaseActivityFragment
                r1 = 1
                if (r0 != 0) goto L6
                return r1
            L6:
                androidx.lifecycle.u r0 = r4.getLifecycle()
                androidx.lifecycle.u$b r0 = r0.b()
                androidx.lifecycle.u$b r2 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
                if (r0 != r2) goto L13
                goto L22
            L13:
                com.apple.android.music.common.activity.TopNavigationActivity r3 = r3.f41301a
                com.apple.android.music.common.BaseActivityFragment r0 = r3.Y0()
                if (r4 == r0) goto L22
                com.apple.android.music.common.BaseActivityFragment r3 = r3.Z0()
                if (r4 == r3) goto L22
                return r1
            L22:
                r3 = 0
                return r3
        }
    }

    public TopNavigationActivity() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.f41296V0 = r0
            java.lang.String r0 = ""
            r1.f41297W0 = r0
            jc.a r0 = new jc.a
            r0.<init>()
            Q7.g r0 = new Q7.g
            r0.<init>()
            com.apple.android.music.common.activity.TopNavigationActivity$a r0 = new com.apple.android.music.common.activity.TopNavigationActivity$a
            r0.<init>(r1)
            r1.f41299Y0 = r0
            return
    }

    public static void c1(com.apple.android.music.storeapi.model.UserProfile r3) {
            if (r3 == 0) goto L35
            boolean r3 = r3.isOnBoarded()
            if (r3 == 0) goto L35
            ja.T0 r3 = p202ja.T0.f60558a
            ja.E0 r3 = p202ja.T0.e()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r1 = p202ja.T0.f60569m
            java.lang.Object r3 = r3.d(r1, r0)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            kb.v r0 = new kb.v
            r0.<init>(r3)
            Mh.a r3 = new Mh.a
            r3.<init>(r0)
            J3.v r0 = new J3.v
            r1 = 4
            r0.<init>(r1)
            J3.w r1 = new J3.w
            r2 = 3
            r1.<init>(r2)
            r3.j(r0, r1)
        L35:
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final void L0() {
            r3 = this;
            super.L0()
            com.apple.android.music.common.ActivityViewModel r0 = r3.f41154I0
            com.apple.android.music.common.activity.TopNavigationActivity$2 r1 = new com.apple.android.music.common.activity.TopNavigationActivity$2
            r1.<init>(r3, r3)
            r2 = 13
            r0.observeEvent(r2, r1)
            com.apple.android.music.common.ActivityViewModel r0 = r3.f41154I0
            com.apple.android.music.common.activity.TopNavigationActivity$3 r1 = new com.apple.android.music.common.activity.TopNavigationActivity$3
            r1.<init>(r3, r3)
            r2 = 14
            r0.observeEvent(r2, r1)
            com.apple.android.music.common.ActivityViewModel r0 = r3.f41154I0
            com.apple.android.music.common.activity.TopNavigationActivity$4 r1 = new com.apple.android.music.common.activity.TopNavigationActivity$4
            r1.<init>(r3, r3)
            r2 = 46
            r0.observeAttribute(r2, r1)
            com.apple.android.music.common.ActivityViewModel r0 = r3.f41154I0
            com.apple.android.music.common.activity.TopNavigationActivity$5 r1 = new com.apple.android.music.common.activity.TopNavigationActivity$5
            r1.<init>(r3, r3)
            r2 = 69
            r0.observeEvent(r2, r1)
            com.apple.android.music.common.ActivityViewModel r0 = r3.f41154I0
            com.apple.android.music.common.activity.TopNavigationActivity$6 r1 = new com.apple.android.music.common.activity.TopNavigationActivity$6
            r1.<init>(r3, r3)
            r2 = 80
            r0.observeEvent(r2, r1)
            com.apple.android.music.common.ActivityViewModel r0 = r3.f41154I0
            com.apple.android.music.common.activity.TopNavigationActivity$7 r1 = new com.apple.android.music.common.activity.TopNavigationActivity$7
            r1.<init>(r3, r3)
            r3 = 47
            r0.observeAttribute(r3, r1)
            return
    }

    public abstract com.apple.android.music.common.BaseActivityFragment Y0();

    public abstract com.apple.android.music.common.BaseActivityFragment Z0();

    public final N8.q a1() {
            r1 = this;
            androidx.fragment.app.H r1 = r1.M()
            androidx.fragment.app.o r1 = r1.f30903y
            boolean r0 = r1 instanceof N8.q
            if (r0 == 0) goto Ld
            N8.q r1 = (N8.q) r1
            return r1
        Ld:
            N8.a r1 = new N8.a
            r1.<init>()
            return r1
    }

    public final void b1() {
            r4 = this;
            ja.c r0 = p202ja.C5107c.f60731a
            r0.getClass()
            ja.E0 r1 = p202ja.C5107c.f()
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r3 = p202ja.C5107c.f60723S
            java.lang.Object r1 = r1.d(r3, r2)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L26
            r0.getClass()
            ja.E0 r0 = p202ja.C5107c.f()
            r0.h(r3, r2)
            com.apple.android.music.pushnotifications.PushNotificationsHandler.forceInappNotificationsSyncJob()
        L26:
            Q7.i r0 = r4.f41294T0
            if (r0 != 0) goto L40
            Q7.i r0 = new Q7.i
            r0.<init>(r4)
            r4.f41294T0 = r0
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.music.model.notifications.NotificationsDB r0 = com.apple.android.music.model.notifications.InappNotificationsDB.getInstance(r0)
            Q7.i r4 = r4.f41294T0
            r0.addDBChangeListener(r4)
        L40:
            return
    }

    public final void d1(boolean r4, boolean r5) {
            r3 = this;
            int r0 = com.apple.android.music.utils.C4153i.i()
            lb.b r1 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r1 = r1.d()
            com.apple.android.music.storeapi.model.BagConfig r1 = r1.lastBagConfig()
            java.util.Objects.toString(r1)
            boolean r1 = p202ja.L0.d()
            if (r1 != 0) goto L8b
            if (r4 != 0) goto L31
            ja.L0 r4 = p202ja.L0.f60507a
            ja.E0 r4 = p202ja.L0.a()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r2 = p202ja.L0.f60518m
            java.lang.Object r4 = r4.d(r2, r1)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 != 0) goto L8b
        L31:
            r4 = 2
            if (r0 != r4) goto L3c
            if (r0 != r4) goto L8b
            boolean r4 = com.apple.android.music.utils.C4153i.z()
            if (r4 != 0) goto L8b
        L3c:
            com.apple.android.music.utils.C4153i.z()
            com.apple.android.music.common.activity.N r4 = new com.apple.android.music.common.activity.N
            r4.<init>(r0)
            com.apple.android.music.settings.fragment.p r0 = new com.apple.android.music.settings.fragment.p
            r0.<init>(r3, r4)
            android.content.res.Resources r4 = r3.getResources()
            if (r5 == 0) goto L53
            r1 = 2132019157(0x7f1407d5, float:1.967664E38)
            goto L56
        L53:
            r1 = 2132018471(0x7f140527, float:1.967525E38)
        L56:
            java.lang.String r4 = r4.getString(r1)
            android.content.res.Resources r1 = r3.getResources()
            if (r5 == 0) goto L64
            r5 = 2132019156(0x7f1407d4, float:1.9676639E38)
            goto L67
        L64:
            r5 = 2132018470(0x7f140526, float:1.9675248E38)
        L67:
            java.lang.String r5 = r1.getString(r5)
            r0.f40223a = r4
            r0.f40224b = r5
            com.apple.android.music.commerce.fragments.b r4 = r0.a()
            r5 = 0
            r4.setCancelable(r5)
            androidx.fragment.app.H r3 = r3.M()
            java.lang.String r5 = "b"
            r4.show(r3, r5)
            ja.E0 r3 = p202ja.L0.a()
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            O2.e$a<java.lang.Boolean> r5 = p202ja.L0.f60518m
            r3.h(r5, r4)
        L8b:
            return
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    public final void f0() {
            r1 = this;
            r0 = 3
            r1.A0(r0)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity
    public final void g0(com.apple.android.music.storeapi.model.Error r1) {
            r0 = this;
            super.g0(r1)
            r1 = 2
            r0.A0(r1)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, N8.q
    public final java.lang.String getMetricPageContext() {
            r0 = this;
            N8.q r0 = r0.a1()
            java.lang.String r0 = r0.getMetricPageContext()
            return r0
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, N8.q
    public final java.util.HashMap<java.lang.String, java.lang.Object> getMetricPageDetails() {
            r0 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            return r0
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, N8.q
    public final java.lang.String getMetricPageId() {
            r0 = this;
            N8.q r0 = r0.a1()
            java.lang.String r0 = r0.getMetricPageId()
            return r0
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            N8.q r0 = r0.a1()
            java.lang.String r0 = r0.getMetricPageType()
            return r0
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, N8.q
    public final boolean isMetricImpressionEnabled() {
            r0 = this;
            N8.q r0 = r0.a1()
            boolean r0 = r0.isMetricImpressionEnabled()
            return r0
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, androidx.fragment.app.ActivityC2871t, p089e.i, android.app.Activity
    public final void onActivityResult(int r5, int r6, android.content.Intent r7) {
            r4 = this;
            p202ja.a1.m()
            java.util.Objects.toString(r7)
            r0 = 1008(0x3f0, float:1.413E-42)
            r1 = -1
            if (r5 == r0) goto Lb2
            r0 = 3457(0xd81, float:4.844E-42)
            if (r5 != r0) goto L11
            goto Lb2
        L11:
            r0 = 1007(0x3ef, float:1.411E-42)
            java.lang.String r2 = "key_needs_family_setup"
            if (r5 != r0) goto L2c
            if (r6 != r1) goto L2c
            if (r7 == 0) goto L2c
            r4.toString()
            boolean r0 = r7.hasExtra(r2)
            if (r0 == 0) goto L28
            super.onActivityResult(r5, r6, r7)
            return
        L28:
            super.onActivityResult(r5, r6, r7)
            return
        L2c:
            java.lang.String r0 = "key_close_goto_url"
            r3 = 1001(0x3e9, float:1.403E-42)
            if (r5 != r3) goto L88
            if (r6 != r1) goto L88
            r4.toString()
            java.util.Objects.toString(r7)
            if (r7 == 0) goto L4c
            boolean r1 = r7.hasExtra(r2)
            if (r1 != 0) goto L48
            boolean r0 = r7.hasExtra(r0)
            if (r0 == 0) goto L4c
        L48:
            super.onActivityResult(r5, r6, r7)
            return
        L4c:
            if (r7 == 0) goto L61
            java.lang.String r0 = "key_needs_subscription_management"
            boolean r0 = r7.hasExtra(r0)
            if (r0 == 0) goto L61
            android.content.Intent r5 = new android.content.Intent
            java.lang.Class<com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity> r6 = com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity.class
            r5.<init>(r4, r6)
            r4.startActivity(r5)
            return
        L61:
            if (r7 == 0) goto L79
            java.lang.String r0 = "key_cancel_url"
            boolean r1 = r7.hasExtra(r0)
            if (r1 == 0) goto L79
            G7.a r5 = new G7.a
            java.lang.String r6 = r7.getStringExtra(r0)
            r7 = 1
            r5.<init>(r6, r7)
            r4.i0(r5)
            return
        L79:
            boolean r0 = r4.f41296V0
            if (r0 == 0) goto L84
            r5 = 0
            r4.f41296V0 = r5
            r4.d1(r5, r5)
            return
        L84:
            super.onActivityResult(r5, r6, r7)
            return
        L88:
            r1 = 34
            if (r5 != r1) goto L9b
            r4.b1()
            if (r7 == 0) goto Lc9
            boolean r5 = r7.hasExtra(r0)
            if (r5 == 0) goto Lc9
            super.onActivityResult(r3, r6, r7)
            return
        L9b:
            r0 = 21
            if (r5 != r0) goto Lae
            Qb.a r5 = Qb.a.f15781a
            r5.getClass()
            boolean r5 = Qb.a.j()
            if (r5 == 0) goto Lc9
            r4.P0()
            return
        Lae:
            super.onActivityResult(r5, r6, r7)
            return
        Lb2:
            Qb.a r5 = Qb.a.f15781a
            r5.getClass()
            Qb.a.h()
            if (r6 != r1) goto Ld9
            boolean r5 = Qb.a.h()
            if (r5 == 0) goto Ld9
            java.util.Objects.toString(r7)
            com.apple.android.music.navigation.deeplink.A$a r5 = com.apple.android.music.navigation.deeplink.A.f45558b
            if (r5 != 0) goto Lca
        Lc9:
            return
        Lca:
            com.apple.android.music.navigation.deeplink.A r6 = com.apple.android.music.navigation.deeplink.A.f45557a
            r6.getClass()
            java.lang.String r6 = r5.f45564d
            java.lang.String r7 = r5.f45565e
            java.lang.String r5 = r5.f45562b
            com.apple.android.music.navigation.deeplink.A.f(r6, r7, r5, r4)
            return
        Ld9:
            com.apple.android.music.navigation.deeplink.e r5 = com.apple.android.music.navigation.deeplink.C3836e.f45607a
            com.apple.android.music.navigation.deeplink.A r5 = com.apple.android.music.navigation.deeplink.A.f45557a
            r5.getClass()
            com.apple.android.music.navigation.deeplink.A.c(r6, r7, r4)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p212k.d, android.app.Activity, android.view.Window.Callback
    public final void onContentChanged() {
            r5 = this;
            super.onContentChanged()
            com.apple.android.music.storeapi.model.UserProfile r0 = Xa.c.c()
            if (r0 == 0) goto L57
            boolean r1 = Xa.c.e()
            if (r1 == 0) goto L57
            com.google.android.material.bottomnavigation.BottomNavigationView r1 = r5.f41164p0
            if (r1 == 0) goto L57
            Qb.a r1 = Qb.a.f15781a
            r1.getClass()
            boolean r1 = Qb.a.h()
            if (r1 == 0) goto L53
            ja.T0 r1 = p202ja.T0.f60558a
            ja.E0 r1 = p202ja.T0.e()
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r3 = p202ja.T0.l
            java.lang.Object r1 = r1.d(r3, r2)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r1.getClass()
            boolean r1 = Xa.c.e()
            if (r1 == 0) goto L53
            boolean r1 = r0.isOnBoarded()
            if (r1 == 0) goto L53
            boolean r1 = r0.isOnboardingBlocked()
            if (r1 != 0) goto L53
            long r1 = r0.getDiscoverabilityConsentVersion()
            r3 = 1
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L53
            r1 = 2131364368(0x7f0a0a10, float:1.8348571E38)
            M9.p.a(r5, r1)
        L53:
            c1(r0)
            return
        L57:
            c1(r0)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public void onCreate(android.os.Bundle r7) {
            r6 = this;
            super.onCreate(r7)
            r0 = 2131361956(0x7f0a00a4, float:1.8343679E38)
            android.view.View r0 = r6.findViewById(r0)
            r1 = 2131361952(0x7f0a00a0, float:1.834367E38)
            android.view.View r1 = r6.findViewById(r1)
            android.view.View[] r0 = new android.view.View[]{r0, r1}
            r1 = 2131363657(0x7f0a0749, float:1.834713E38)
            android.view.View r1 = r6.findViewById(r1)
            com.apple.android.music.common.activity.O r2 = r6.f41300Z0
            if (r2 != 0) goto L32
            com.apple.android.music.common.activity.O r2 = new com.apple.android.music.common.activity.O
            r2.<init>(r6, r1, r0)
            r6.f41300Z0 = r2
            if (r1 == 0) goto L32
            android.view.ViewTreeObserver r0 = r1.getViewTreeObserver()
            com.apple.android.music.common.activity.O r1 = r6.f41300Z0
            r0.addOnGlobalLayoutListener(r1)
        L32:
            androidx.lifecycle.f0 r0 = r6.getViewModelStore()
            androidx.lifecycle.e0$c r1 = r6.getDefaultViewModelProviderFactory()
            s3.a r2 = r6.getDefaultViewModelCreationExtras()
            java.lang.String r3 = "factory"
            u3.d r0 = C3.C0993k.c(r1, r3, r0, r1, r2)
            java.lang.Class<com.apple.android.music.collection.DialogFlowViewModel> r1 = com.apple.android.music.collection.DialogFlowViewModel.class
            vi.d r1 = p287ni.a.k(r1)
            java.lang.String r2 = r1.h()
            if (r2 == 0) goto L129
            java.lang.String r3 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r2 = r3.concat(r2)
            androidx.lifecycle.b0 r0 = r0.a(r2, r1)
            com.apple.android.music.collection.DialogFlowViewModel r0 = (com.apple.android.music.collection.DialogFlowViewModel) r0
            r6.f41298X0 = r0
            android.content.Intent r0 = r6.getIntent()
            r1 = 1
            if (r7 != 0) goto Ldb
            if (r0 == 0) goto Ldb
            android.content.Intent r0 = r6.getIntent()
            ja.a1 r2 = p202ja.a1.f60659a
            r2.getClass()
            ja.E0 r2 = p202ja.a1.j()
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r4 = p202ja.a1.f60655F
            java.lang.Object r2 = r2.d(r4, r3)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L87
            r6.f41295U0 = r1
            goto Ldb
        L87:
            java.lang.String r2 = "key_close_goto_url"
            boolean r3 = r0.hasExtra(r2)
            if (r3 == 0) goto Lac
            java.lang.String r0 = r0.getStringExtra(r2)
            android.net.Uri r0 = android.net.Uri.parse(r0)
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r3 = "android.intent.action.VIEW"
            r2.<init>(r3, r0)
            android.content.pm.PackageManager r0 = r6.getPackageManager()
            android.content.ComponentName r0 = r2.resolveActivity(r0)
            if (r0 == 0) goto Ldb
            r6.startActivity(r2)
            goto Ldb
        Lac:
            java.lang.String r2 = "intent_key_bundle_extra"
            android.os.Bundle r3 = r0.getBundleExtra(r2)
            if (r3 == 0) goto Ldb
            android.os.Bundle r3 = r0.getBundleExtra(r2)
            java.lang.String r4 = "intent_key_is_nativepage_url"
            r5 = 0
            boolean r3 = r3.getBoolean(r4, r5)
            if (r3 == 0) goto Ldb
            android.os.Bundle r0 = r0.getBundleExtra(r2)
            java.lang.String r3 = "pageType"
            java.lang.String r3 = r0.getString(r3)
            com.apple.android.music.utils.K0 r4 = new com.apple.android.music.utils.K0
            r4.<init>(r3)
            java.io.Serializable r0 = r0.getSerializable(r2)
            java.util.HashMap r0 = (java.util.HashMap) r0
            r4.f51144d = r0
            r6.W(r4)
        Ldb:
            com.apple.android.music.utils.f r0 = new com.apple.android.music.utils.f
            androidx.fragment.app.H r2 = r6.M()
            r0.<init>(r6, r2)
            r6.f41293S0 = r0
            if (r7 == 0) goto Lf0
            java.lang.String r0 = "store_front_id"
            java.lang.String r7 = r7.getString(r0)
            r6.f39974k0 = r7
        Lf0:
            boolean r6 = com.apple.android.music.common.activity.TopNavigationActivity.f41292a1
            if (r6 != 0) goto L128
            boolean r6 = A.b.g()
            if (r6 == 0) goto L128
            com.apple.android.music.common.activity.TopNavigationActivity.f41292a1 = r1
            N5.Z r6 = N5.Z.e()
            if (r6 == 0) goto L120
            M5.B$a r7 = new M5.B$a
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.DAYS
            java.lang.Class<com.apple.android.music.pushnotifications.jobschedule.InappNotificationSyncWorker> r1 = com.apple.android.music.pushnotifications.jobschedule.InappNotificationSyncWorker.class
            r2 = 7
            r7.<init>(r1, r2, r0)
            java.util.Set<java.lang.String> r0 = r7.f12245c
            java.lang.String r1 = "inapp_notification_periodic_sync"
            r0.add(r1)
            M5.E r7 = r7.a()
            M5.B r7 = (M5.B) r7
            M5.i r0 = M5.EnumC1649i.KEEP
            r6.d(r1, r0, r7)
            return
        L120:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "WorkManager is not initialized properly.  The most likely cause is that you disabled WorkManagerInitializer in your manifest but forgot to call WorkManager#initialize in your Application#onCreate or a ContentProvider."
            r6.<init>(r7)
            throw r6
        L128:
            return
        L129:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "Local and anonymous classes can not be ViewModels"
            r6.<init>(r7)
            throw r6
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onDestroy() {
            r3 = this;
            r0 = 0
            r3.f41293S0 = r0
            Q7.i r1 = r3.f41294T0
            if (r1 == 0) goto L18
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            com.apple.android.music.model.notifications.NotificationsDB r1 = com.apple.android.music.model.notifications.InappNotificationsDB.getInstance(r1)
            Q7.i r2 = r3.f41294T0
            r1.removeDBChangeListener(r2)
            r3.f41294T0 = r0
        L18:
            com.apple.android.music.common.ActivityViewModel r1 = r3.f41154I0
            r1.clearAllObservers(r3)
            r1 = 2131363657(0x7f0a0749, float:1.834713E38)
            android.view.View r1 = r3.findViewById(r1)
            com.apple.android.music.common.activity.O r2 = r3.f41300Z0
            if (r2 == 0) goto L35
            if (r1 == 0) goto L35
            android.view.ViewTreeObserver r1 = r1.getViewTreeObserver()
            com.apple.android.music.common.activity.O r2 = r3.f41300Z0
            r1.removeOnGlobalLayoutListener(r2)
            r3.f41300Z0 = r0
        L35:
            super.onDestroy()
            return
    }

    public void onEventMainThread(com.apple.android.medialibrary.events.updateLibrary.UpdateLibraryEvent r3) {
            r2 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.HashSet<java.lang.ref.WeakReference<com.apple.android.music.viewmodel.c>> r2 = r2.f41156K0
            r0.<init>(r2)
            java.util.Iterator r2 = r0.iterator()
        Lb:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L25
            java.lang.Object r0 = r2.next()
            java.lang.ref.WeakReference r0 = (java.lang.ref.WeakReference) r0
            java.lang.Object r0 = r0.get()
            com.apple.android.music.viewmodel.c r0 = (com.apple.android.music.viewmodel.c) r0
            if (r0 == 0) goto Lb
            r1 = 60
            r0.notifyStickyEvent(r1, r3)
            goto Lb
        L25:
            return
    }

    public void onEventMainThread(com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState r2) {
            r1 = this;
            r0 = 55
            r1.B0(r0, r2)
            return
    }

    public void onEventMainThread(com.apple.android.music.commerce.events.ExplicitTimeStampUpdatedEvent r2) {
            r1 = this;
            r0 = 36
            r1.B0(r0, r2)
            return
    }

    public void onEventMainThread(com.apple.android.music.commerce.events.StoreFrontUpdateEvent r3) {
            r2 = this;
            r0 = 8
            r2.A0(r0)
            r3.getClass()
            r3 = 0
            r2.f39974k0 = r3
            ja.E0 r3 = p202ja.L0.a()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r1 = p202ja.L0.f60518m
            r3.h(r1, r0)
            boolean r3 = r2.d0()
            if (r3 == 0) goto L20
            r3 = 1
            r2.f41296V0 = r3
            return
        L20:
            r3 = 0
            r2.d1(r3, r3)
            return
    }

    public void onEventMainThread(com.apple.android.music.common.event.UpsellEvent r9) {
            r8 = this;
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            boolean r0 = Qb.a.k()
            r1 = 1001(0x3e9, float:1.403E-42)
            if (r0 == 0) goto L23
            com.apple.android.music.utils.J0 r9 = r8.f39973j0
            java.lang.String r6 = r8.f41297W0
            r9.getClass()
            java.lang.String r3 = "carrierAccountLinking"
            java.lang.String r4 = "upsell"
            r5 = 0
            r7 = 0
            r2 = r8
            android.content.Intent r8 = com.apple.android.music.utils.J0.e(r2, r3, r4, r5, r6, r7)
            r2.s0(r8, r1)
            return
        L23:
            r2 = r8
            com.apple.android.music.utils.x r8 = com.apple.android.music.utils.C4153i.s()
            com.apple.android.music.utils.x r0 = com.apple.android.music.utils.EnumC4182x.NOT_CIP_ELIGIBLE
            if (r8 == r0) goto L2d
            return
        L2d:
            java.lang.String r8 = "contextualUpsell"
            boolean r0 = com.apple.android.music.utils.J0.h(r2, r8)
            if (r0 == 0) goto L4c
            com.apple.android.music.model.CollectionItemView r9 = r9.f41427a
            com.apple.android.music.utils.K0 r0 = new com.apple.android.music.utils.K0
            r0.<init>(r8)
            java.lang.String r8 = r2.f41297W0
            r0.f51143c = r8
            if (r9 == 0) goto L48
            com.apple.android.music.mediaapi.models.MediaEntity r8 = C9.C1012e.i(r9)
            r0.f51145e = r8
        L48:
            r2.W(r0)
            return
        L4c:
            com.apple.android.music.model.CollectionItemView r8 = r9.f41427a
            java.lang.String r6 = r2.f41297W0
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            if (r8 != 0) goto L62
            r5 = 0
            r6 = 0
            java.lang.String r3 = "subscribe"
            java.lang.String r4 = "upsell"
            android.content.Intent r8 = com.apple.android.music.utils.J0.e(r2, r3, r4, r5, r6, r7)
            goto L77
        L62:
            java.lang.String r5 = com.apple.android.music.utils.B0.a(r8)
            java.lang.String r8 = r8.getId()
            java.lang.String r9 = "adamId"
            r7.put(r9, r8)
            java.lang.String r3 = "contextualUpsell"
            java.lang.String r4 = "upsell"
            android.content.Intent r8 = com.apple.android.music.utils.J0.e(r2, r3, r4, r5, r6, r7)
        L77:
            r2.s0(r8, r1)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void onEventMainThread(com.apple.android.music.download.events.DownloadServiceProgressAvailableEvent r2) {
            r1 = this;
            super.onEventMainThread(r2)
            r0 = 63
            r1.B0(r0, r2)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void onEventMainThread(com.apple.android.music.events.ConnectedToCellularEvent r2) {
            r1 = this;
            super.onEventMainThread(r2)
            r0 = 65
            r1.B0(r0, r2)
            return
    }

    public void onEventMainThread(com.apple.android.music.events.ConnectedToNetworkEvent r2) {
            r1 = this;
            r0 = 45
            r1.B0(r0, r2)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void onEventMainThread(com.apple.android.music.events.ConnectedToWifiEvent r2) {
            r1 = this;
            super.onEventMainThread(r2)
            r0 = 66
            r1.B0(r0, r2)
            return
    }

    public void onEventMainThread(com.apple.android.music.events.NoNetworkEvent r2) {
            r1 = this;
            r0 = 46
            r1.B0(r0, r2)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void onEventMainThread(com.apple.android.music.events.RecentlyPlayedUpdateEvent r2) {
            r1 = this;
            super.onEventMainThread(r2)
            r0 = 74
            r1.B0(r0, r2)
            return
    }

    public void onEventMainThread(com.apple.android.music.medialibrary.actions.AddToLibraryMLAction.AddToLibraryStartMLEvent r2) {
            r1 = this;
            r0 = 40
            r1.B0(r0, r2)
            return
    }

    public void onEventMainThread(com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction.RemoveFromLibraryStartMLEvent r2) {
            r1 = this;
            r0 = 42
            r1.B0(r0, r2)
            return
    }

    public void onEventMainThread(com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction.RemoveOfflineAvailableFailedMLEvent r2) {
            r1 = this;
            r0 = 37
            r1.B0(r0, r2)
            return
    }

    public void onEventMainThread(com.apple.android.music.medialibrary.events.AddToLibraryFailedMLEvent r2) {
            r1 = this;
            r0 = 41
            r1.B0(r0, r2)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void onEventMainThread(com.apple.android.music.medialibrary.events.AddToLibrarySuccessMLEvent r2) {
            r1 = this;
            super.onEventMainThread(r2)
            r0 = 27
            r1.B0(r0, r2)
            return
    }

    public void onEventMainThread(com.apple.android.music.medialibrary.events.ItemLoveSuccessMLEvent r2) {
            r1 = this;
            r0 = 33
            r1.B0(r0, r2)
            return
    }

    public void onEventMainThread(com.apple.android.music.medialibrary.events.RemoveFromLibraryFailedMLEvent r2) {
            r1 = this;
            r0 = 39
            r1.B0(r0, r2)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void onEventMainThread(com.apple.android.music.medialibrary.events.RemoveFromLibrarySuccessMLEvent r2) {
            r1 = this;
            super.onEventMainThread(r2)
            r0 = 29
            r1.B0(r0, r2)
            return
    }

    public void onEventMainThread(com.apple.android.music.medialibrary.events.RemoveFromPlaylistSuccessMLEvent r2) {
            r1 = this;
            r0 = 73
            r1.B0(r0, r2)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public void onEventMainThread(com.apple.android.music.medialibrary.events.RemoveOfflineAvailableSuccessMLEvent r2) {
            r1 = this;
            super.onEventMainThread(r2)
            r0 = 44
            r1.B0(r0, r2)
            return
    }

    public void onEventMainThread(com.apple.android.music.medialibrary.events.SetOfflineAvailableSuccessMLEvent r2) {
            r1 = this;
            r0 = 38
            r1.B0(r0, r2)
            return
    }

    public void onEventMainThread(com.apple.android.music.medialibrary.events.UndoRemoveFromLibraryEvent r2) {
            r1 = this;
            r0 = 76
            r1.B0(r0, r2)
            return
    }

    public void onEventMainThread(com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload r3) {
            r2 = this;
            com.apple.android.music.utils.K0 r0 = new com.apple.android.music.utils.K0
            java.lang.String r1 = r3.f51550a
            r0.<init>(r1)
            java.lang.String r1 = r3.f51551b
            r0.f51143c = r1
            java.lang.String r1 = r3.f51552c
            r0.f51142b = r1
            com.apple.android.music.mediaapi.models.MediaEntity r3 = r3.f51553d
            r0.f51145e = r3
            r2.q0(r0)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p089e.i, android.app.Activity
    public void onNewIntent(android.content.Intent r2) {
            r1 = this;
            super.onNewIntent(r2)
            r0 = 4
            r1.B0(r0, r2)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onResume() {
            r2 = this;
            super.onResume()
            Qb.a r0 = Qb.a.f15781a
            r0.getClass()
            com.apple.android.music.model.subscription.MusicReason r0 = p202ja.a1.h()
            com.apple.android.music.model.subscription.MusicReason r1 = com.apple.android.music.model.subscription.MusicReason.INVALID_TOKEN
            if (r0 != r1) goto L14
            r0 = 0
            r2.p0(r0)
        L14:
            boolean r0 = r2.f41295U0
            if (r0 == 0) goto L3f
            r0 = 0
            r2.f41295U0 = r0
            p202ja.a1.m()
            com.apple.android.music.utils.x r0 = com.apple.android.music.utils.C4153i.s()
            com.apple.android.music.utils.x r1 = com.apple.android.music.utils.EnumC4182x.HAS_CIP_LINKED_INDICATOR
            if (r0 != r1) goto L31
            com.apple.android.music.viewmodel.SingleLiveEventObservable<G7.a> r2 = com.apple.android.music.utils.StoreListener.f51171a
            com.apple.android.music.utils.StoreListener$c r2 = new com.apple.android.music.utils.StoreListener$c
            r2.<init>()
            com.apple.android.music.utils.StoreListener.c(r2)
            return
        L31:
            com.apple.android.music.utils.K0 r0 = new com.apple.android.music.utils.K0
            java.lang.String r1 = "subscribe"
            r0.<init>(r1)
            java.lang.String r1 = "welcomeAppLaunch"
            r0.f51142b = r1
            r2.q0(r0)
        L3f:
            return
    }

    @Override // p089e.i, p215k2.f, android.app.Activity
    public final void onSaveInstanceState(android.os.Bundle r2) {
            r1 = this;
            super.onSaveInstanceState(r2)
            java.lang.String r0 = "store_front_id"
            java.lang.String r1 = r1.f39974k0
            r2.putString(r0, r1)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onStart() {
            r2 = this;
            super.onStart()
            com.apple.android.music.utils.f r0 = r2.f41293S0
            r0.a()
            lb.b r0 = D1.v.e()
            java.lang.String r0 = r0.k()
            java.lang.String r1 = r2.f39974k0
            if (r1 == 0) goto L25
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L25
            r2.f39974k0 = r0
            r0 = 0
            r2.d1(r0, r0)
            r0 = 8
            r2.A0(r0)
        L25:
            r2.b1()
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.common.P0
    public final boolean useWidescreenLayout() {
            r1 = this;
            com.apple.android.music.common.BaseActivityFragment r0 = r1.Y0()
            if (r0 == 0) goto Lf
            com.apple.android.music.common.BaseActivityFragment r1 = r1.Y0()
            boolean r1 = r1.useWidescreenLayout()
            return r1
        Lf:
            boolean r1 = com.apple.android.music.utils.f1.j(r1)
            return r1
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final int w0() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final java.lang.String x0() {
            r0 = this;
            java.lang.String r0 = r0.f41297W0
            return r0
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public android.view.View y0() {
            r1 = this;
            r0 = 2131362481(0x7f0a02b1, float:1.8344744E38)
            android.view.View r1 = r1.findViewById(r0)
            return r1
    }
}
