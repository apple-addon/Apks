package com.apple.android.music.common.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@java.lang.Deprecated
public class y extends com.apple.android.music.common.activity.BaseActivity implements p396t6.b {

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public static final /* synthetic */ int f41336X0 = 0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public android.net.Uri f41337S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public boolean f41338T0;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public boolean f41339U0;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public boolean f41340V0;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public p396t6.a f41341W0;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements kotlin.coroutines.Continuation<com.apple.android.music.mediaapi.models.internals.SubscriptionOffers> {
        @Override // kotlin.coroutines.Continuation
        public final p108ei.e getContext() {
                r0 = this;
                Xj.c r0 = Nj.Y.f13596a
                Oj.e r0 = Uj.q.f22955a
                return r0
        }

        @Override // kotlin.coroutines.Continuation
        public final void resumeWith(java.lang.Object r1) {
                r0 = this;
                int r0 = com.apple.android.music.common.activity.y.f41336X0
                java.util.Objects.toString(r1)
                return
        }
    }

    public y() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p396t6.b
    public final void A() {
            r0 = this;
            return
    }

    public final void Y0() {
            r1 = this;
            android.view.Window r1 = r1.getWindow()
            android.view.View r1 = r1.getDecorView()
            int r0 = r1.getSystemUiVisibility()
            r0 = r0 | 5122(0x1402, float:7.177E-42)
            r1.setSystemUiVisibility(r0)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity
    public final boolean e0() {
            r9 = this;
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication.a.c()
            boolean r0 = com.apple.android.music.AppleMusicApplication.f()
            r1 = 0
            if (r0 == 0) goto L10
            r9.finish()
            return r1
        L10:
            com.apple.android.music.metrics.b r0 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r0 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.BACK
            java.util.HashMap r8 = r0.getActionDetail()
            r7 = 0
            r5 = 0
            r6 = 0
            r2 = r9
            com.apple.android.music.metrics.b.t(r2, r3, r4, r5, r6, r7, r8)
            r9 = 0
            r2.j0(r9)
            return r1
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, N8.q
    public final java.lang.String getMetricPageContext() {
            r0 = this;
            com.apple.android.music.figarometrics.events.Event$PageContext r0 = com.apple.android.music.figarometrics.events.Event.PageContext.Entry
            java.lang.String r0 = r0.name()
            return r0
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, N8.q
    public final java.lang.String getRefApp() {
            r3 = this;
            boolean r3 = p202ja.C5107c.f60726V
            r0 = 1
            if (r3 == 0) goto L7
            r3 = r0
            goto L1e
        L7:
            ja.c r3 = p202ja.C5107c.f60731a
            r3.getClass()
            ja.E0 r3 = p202ja.C5107c.f()
            O2.e$a<java.lang.Boolean> r1 = p202ja.C5107c.f60739e
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            java.lang.Object r3 = r3.d(r1, r2)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
        L1e:
            r1 = 0
            if (r3 == 0) goto L22
            goto L56
        L22:
            p202ja.C5107c.f60726V = r0
            ja.c r3 = p202ja.C5107c.f60731a
            r3.getClass()
            ja.E0 r3 = p202ja.C5107c.f()
            O2.e$a<java.lang.Boolean> r0 = p202ja.C5107c.f60739e
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r3.h(r0, r2)
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            ja.i r0 = new ja.i
            r2 = 2
            r0.<init>(r2, r1)
            java.lang.Object r3 = Nj.C1699g.d(r3, r0)
            ja.c$b r3 = (p202ja.C5107c.b) r3
            boolean r0 = r3.f60765a
            if (r0 == 0) goto L4f
            boolean r3 = r3.f60766b
            if (r3 == 0) goto L56
            java.lang.String r3 = "music_shell_manual_update"
            return r3
        L4f:
            boolean r3 = r3.f60767c
            if (r3 != 0) goto L56
            java.lang.String r3 = "music_shell_auto_update"
            return r3
        L56:
            return r1
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, N8.q
    public final boolean isMetricEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, N8.q
    public final boolean isPageReadyForMetric() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, androidx.fragment.app.ActivityC2871t, p089e.i, android.app.Activity
    public final void onActivityResult(int r15, int r16, android.content.Intent r17) {
            r14 = this;
            r2 = r16
            r3 = r17
            p202ja.a1.m()
            r6 = 1001(0x3e9, float:1.403E-42)
            if (r15 != r6) goto L16c
            r7 = 1
            r4 = 2131364610(0x7f0a0b02, float:1.8349062E38)
            java.lang.String r5 = "intent_destination_id"
            java.lang.Class<com.apple.android.music.common.MainContentActivity> r8 = com.apple.android.music.common.MainContentActivity.class
            r9 = -1
            r10 = 0
            r11 = 0
            if (r2 == r9) goto L27
            if (r2 == 0) goto L1c
            goto L122
        L1c:
            android.content.Intent r1 = new android.content.Intent
            r1.<init>(r14, r8)
            r1.putExtra(r5, r4)
        L24:
            r6 = r11
            goto L136
        L27:
            if (r3 == 0) goto L122
            java.lang.String r12 = "key_needs_family_setup"
            boolean r12 = r3.hasExtra(r12)
            if (r12 == 0) goto L51
            android.content.Intent r1 = new android.content.Intent
            r1.<init>(r14, r8)
            java.lang.String r2 = "intent_start_navigation_tab"
            r4 = 2131362764(0x7f0a03cc, float:1.8345318E38)
            r1.putExtra(r2, r4)
            java.lang.String r2 = "username"
            java.lang.String r4 = r3.getStringExtra(r2)
            r1.putExtra(r2, r4)
            java.lang.String r2 = "password"
            java.lang.String r3 = r3.getStringExtra(r2)
            r1.putExtra(r2, r3)
            goto L24
        L51:
            java.lang.String r12 = "key_needs_subscription_management"
            boolean r12 = r3.hasExtra(r12)
            if (r12 == 0) goto L62
            android.content.Intent r1 = new android.content.Intent
            java.lang.Class<com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity> r2 = com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity.class
            r1.<init>(r14, r2)
            goto L136
        L62:
            java.lang.String r12 = "key_cancel_url"
            boolean r13 = r3.hasExtra(r12)
            if (r13 == 0) goto L77
            G7.a r1 = new G7.a
            java.lang.String r2 = r3.getStringExtra(r12)
            r1.<init>(r2, r7)
            r14.i0(r1)
            return
        L77:
            java.lang.String r12 = "key_close_goto_url"
            boolean r13 = r3.hasExtra(r12)
            if (r13 == 0) goto Lc6
            java.lang.String r1 = r3.getStringExtra(r12)
            android.net.Uri r2 = android.net.Uri.parse(r1)
            java.lang.String r4 = "key_close_goto_url_internal"
            boolean r3 = r3.getBooleanExtra(r4, r7)
            if (r3 == 0) goto L97
            M9.s$a r1 = com.apple.android.music.utils.c1.a(r14, r2, r7)
            r6 = r10
            r10 = r1
            r1 = r6
            goto L24
        L97:
            boolean r3 = r14.isTaskRoot()
            if (r3 != 0) goto Lb5
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r3 = "android.intent.action.VIEW"
            r1.<init>(r3, r2)
            android.content.pm.PackageManager r2 = r14.getPackageManager()
            android.content.ComponentName r2 = r1.resolveActivity(r2)
            if (r2 == 0) goto Lb1
            r14.startActivity(r1)
        Lb1:
            r14.finish()
            return
        Lb5:
            android.content.Intent r2 = new android.content.Intent
            r2.<init>(r14, r8)
            r3 = 2131364612(0x7f0a0b04, float:1.8349066E38)
            r2.putExtra(r5, r3)
            r2.putExtra(r12, r1)
            r1 = r2
            goto L24
        Lc6:
            java.lang.String r12 = "page_context"
            boolean r13 = r3.hasExtra(r12)
            if (r13 == 0) goto L10f
            java.lang.String r1 = r3.getStringExtra(r12)
            java.lang.String r2 = "key_carrier_status"
            java.lang.String r2 = r3.getStringExtra(r2)
            if (r1 == 0) goto L122
            java.lang.String r3 = "carrier"
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L122
            if (r2 == 0) goto L122
            com.apple.android.music.utils.y$c r1 = com.apple.android.music.utils.C4184y.c.STATUS_CANCEL
            java.lang.String r1 = r1.name()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L122
            java.lang.String r1 = com.apple.android.music.utils.J0.f51139a
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            java.lang.String r1 = "splash"
            java.lang.String r2 = "splash"
            if (r2 != r1) goto L104
            java.lang.String r1 = "reason"
            java.lang.String r3 = "welcomeAppLaunch"
            r5.put(r1, r3)
        L104:
            java.lang.String r4 = "welcome"
            java.lang.String r1 = "subscribe"
            r3 = 0
            r0 = r14
            android.content.Intent r1 = com.apple.android.music.utils.J0.e(r0, r1, r2, r3, r4, r5)
            goto L136
        L10f:
            java.lang.String r6 = "key_terms_result"
            boolean r6 = r3.hasExtra(r6)
            if (r6 == 0) goto L122
            java.lang.String r4 = "key_terms_result_details"
            r3.getStringExtra(r4)
            super.onActivityResult(r15, r16, r17)
            r1 = r10
            goto L24
        L122:
            boolean r1 = r14.isTaskRoot()
            if (r1 != 0) goto L12c
            r14.finish()
            return
        L12c:
            android.content.Intent r1 = new android.content.Intent
            r1.<init>(r14, r8)
            r1.putExtra(r5, r4)
            goto L24
        L136:
            boolean r2 = M9.s.a(r14, r10)
            if (r2 == 0) goto L144
            if (r6 <= 0) goto L141
            r14.f41340V0 = r7
            return
        L141:
            r14.f41339U0 = r7
            return
        L144:
            if (r10 == 0) goto L148
            android.content.Intent r1 = r10.f12368b
        L148:
            if (r1 == 0) goto L16b
            java.lang.String r2 = "startEnterTransition"
            r1.putExtra(r2, r9)
            java.lang.String r2 = "startExitTransition"
            r1.putExtra(r2, r9)
            java.lang.String r2 = "finishEnterTransition"
            r1.putExtra(r2, r9)
            java.lang.String r2 = "finishExitTransition"
            r1.putExtra(r2, r9)
            r1.toString()
            r14.s0(r1, r6)
            if (r6 <= 0) goto L169
            r14.f41340V0 = r7
            return
        L169:
            r14.f41339U0 = r7
        L16b:
            return
        L16c:
            r4 = 21
            if (r15 != r4) goto L17a
            Y9.i r1 = new Y9.i
            r2 = 5
            r1.<init>(r14, r2)
            r14.a0(r14, r1)
            return
        L17a:
            super.onActivityResult(r15, r16, r17)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public void onCreate(android.os.Bundle r4) {
            r3 = this;
            super.onCreate(r4)
            java.util.Objects.toString(r4)
            if (r4 == 0) goto L17
            java.lang.String r0 = "childActivityStarted"
            r1 = 0
            boolean r4 = r4.getBoolean(r0, r1)
            r3.f41339U0 = r4
            if (r4 == 0) goto L17
            r3.finish()
            return
        L17:
            com.apple.android.music.AppleMusicApplication r4 = com.apple.android.music.AppleMusicApplication.f37873Q
            com.apple.android.music.AppleMusicApplication.a.c()
            boolean r4 = com.apple.android.music.AppleMusicApplication.f()
            if (r4 == 0) goto L5d
            com.apple.android.music.AppleMusicApplication.a.c()
            com.apple.android.music.AppleMusicApplication.h()
            r4 = 2131558943(0x7f0d021f, float:1.8743216E38)
            androidx.databinding.ViewDataBinding r4 = androidx.databinding.g.e(r3, r4)
            android.widget.FrameLayout$LayoutParams r0 = new android.widget.FrameLayout$LayoutParams
            r1 = -1
            r0.<init>(r1, r1)
            android.view.View r1 = r4.f30564d
            r1.setLayoutParams(r0)
            r3.Y0()
            com.apple.android.music.AppleMusicApplication.a.c()
            boolean r0 = com.apple.android.music.AppleMusicApplication.h()
            com.apple.android.music.common.activity.z r1 = new com.apple.android.music.common.activity.z
            r1.<init>(r3, r0)
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r0 = 388(0x184, float:5.44E-43)
            r4.j0(r0, r3)
            r3 = 92
            r4.j0(r3, r1)
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            r0 = 381(0x17d, float:5.34E-43)
            r4.j0(r0, r3)
            return
        L5d:
            r4 = 2131558450(0x7f0d0032, float:1.8742216E38)
            r3.setContentView(r4)
            android.content.Intent r4 = r3.getIntent()
            r0 = 1
            if (r4 == 0) goto L7e
            android.os.Bundle r1 = r4.getExtras()
            if (r1 == 0) goto L7e
            android.os.Bundle r4 = r4.getExtras()
            java.lang.String r1 = "key_logout"
            boolean r4 = r4.containsKey(r1)
            if (r4 == 0) goto L7e
            r3.f41338T0 = r0
        L7e:
            ja.c r4 = p202ja.C5107c.f60731a
            r4.getClass()
            ja.E0 r4 = p202ja.C5107c.f()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r2 = p202ja.C5107c.f60737d
            java.lang.Object r4 = r4.d(r2, r1)
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 != 0) goto La2
            t6.a r4 = new t6.a
            r4.<init>(r3)
            r3.f41341W0 = r4
            r4.i1(r3)
            goto La5
        La2:
            r3.toString()
        La5:
            Qb.a r3 = Qb.a.f15781a
            r3.getClass()
            boolean r3 = Qb.a.j()
            if (r3 != 0) goto Lb8
            com.apple.android.music.common.activity.y$a r3 = new com.apple.android.music.common.activity.y$a
            r3.<init>()
            Qb.a.g(r0, r3)
        Lb8:
            return
    }

    @Override // androidx.fragment.app.ActivityC2871t, android.app.Activity, android.view.LayoutInflater.Factory
    public final android.view.View onCreateView(java.lang.String r1, android.content.Context r2, android.util.AttributeSet r3) {
            r0 = this;
            r0.Y0()
            android.view.View r0 = super.onCreateView(r1, r2, r3)
            return r0
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, android.app.Activity
    public final void onRestart() {
            r3 = this;
            super.onRestart()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "On Restart "
            r0.<init>(r1)
            boolean r1 = r3.f41340V0
            r0.append(r1)
            java.lang.String r1 = " / "
            r0.append(r1)
            boolean r1 = r3.f41339U0
            r0.append(r1)
            java.lang.String r1 = "this = "
            r0.append(r1)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "y"
            r2 = 0
            R6.b.f(r1, r0, r2)
            boolean r0 = r3.f41340V0
            if (r0 == 0) goto L32
            r3.f41340V0 = r2
            return
        L32:
            boolean r0 = r3.f41339U0
            if (r0 == 0) goto L39
            r3.finish()
        L39:
            return
    }

    @Override // p089e.i, p215k2.f, android.app.Activity
    public final void onSaveInstanceState(android.os.Bundle r2) {
            r1 = this;
            java.lang.String r0 = "childActivityStarted"
            boolean r1 = r1.f41339U0
            r2.putBoolean(r0, r1)
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public void onStop() {
            r1 = this;
            super.onStop()
            android.view.Window r1 = r1.getWindow()
            android.view.View r1 = r1.getDecorView()
            int r0 = r1.getSystemUiVisibility()
            r1.setSystemUiVisibility(r0)
            return
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean r1) {
            r0 = this;
            super.onWindowFocusChanged(r1)
            r0.Y0()
            return
    }

    @Override // p396t6.b
    public final void u(int r12) {
            r11 = this;
            java.lang.String r0 = "apple_link_success"
            java.lang.String r1 = "utm_source"
            java.lang.String r2 = "&"
            r3 = 2
            if (r12 == 0) goto L1d
            r0 = 1
            if (r12 == r0) goto L18
            if (r12 == r3) goto L13
            r11.toString()
            goto L116
        L13:
            r11.toString()
            goto L116
        L18:
            r11.toString()
            goto L116
        L1d:
            t6.a r12 = r11.f41341W0     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            Mf.c r12 = r12.h1()     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            java.lang.Object r12 = r12.f12486a
            android.os.Bundle r12 = (android.os.Bundle) r12
            java.lang.String r4 = "install_referrer"
            java.lang.String r4 = r12.getString(r4)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            java.lang.String r5 = "referrer_click_timestamp_seconds"
            r12.getLong(r5)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            java.lang.String r5 = "install_begin_timestamp_seconds"
            r12.getLong(r5)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            java.lang.String r5 = "google_play_instant"
            r12.getBoolean(r5)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            boolean r12 = r11.f41338T0     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            if (r12 != 0) goto L10e
            if (r4 == 0) goto L10e
            boolean r12 = r4.isEmpty()     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            if (r12 != 0) goto L10e
            ja.c r12 = p202ja.C5107c.f60731a     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            r12.getClass()     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            ja.E0 r12 = p202ja.C5107c.f()     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            O2.e$a<java.lang.Boolean> r6 = p202ja.C5107c.f60750m     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            r12.h(r6, r5)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            java.lang.String r12 = "UTF-8"
            java.lang.String r4 = java.net.URLDecoder.decode(r4, r12)     // Catch: java.lang.Throwable -> L5f java.io.UnsupportedEncodingException -> L62 android.os.RemoteException -> L10e
            goto L62
        L5f:
            r12 = move-exception
            goto L112
        L62:
            java.lang.String[] r12 = r4.split(r2)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            boolean r5 = r4.contains(r1)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            r6 = 0
            java.lang.String r7 = ""
            if (r5 == 0) goto Ld0
            r5 = r6
            r8 = r7
        L71:
            int r9 = r12.length     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            if (r5 >= r9) goto Lc3
            r9 = r12[r5]     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            boolean r10 = r9.contains(r1)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            if (r10 == 0) goto L92
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            r10.<init>()     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            r10.append(r8)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            java.lang.String r8 = "utm_source="
            java.lang.String r8 = r9.replace(r8, r7)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            r10.append(r8)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            java.lang.String r8 = r10.toString()     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            goto Lc0
        L92:
            java.lang.String r10 = "utm"
            boolean r10 = r9.contains(r10)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            if (r10 != 0) goto Lc0
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            r10.<init>()     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            r10.append(r8)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            java.lang.String r8 = "="
            boolean r8 = r9.contains(r8)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            if (r8 == 0) goto Lb9
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            r8.<init>()     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            r8.append(r2)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            r8.append(r9)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            java.lang.String r9 = r8.toString()     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
        Lb9:
            r10.append(r9)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            java.lang.String r8 = r10.toString()     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
        Lc0:
            int r5 = r5 + 1
            goto L71
        Lc3:
            boolean r1 = r8.isEmpty()     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            if (r1 != 0) goto Ld6
            android.net.Uri r1 = android.net.Uri.parse(r8)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            r11.f41337S0 = r1     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            goto Ld6
        Ld0:
            android.net.Uri r1 = android.net.Uri.parse(r4)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            r11.f41337S0 = r1     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
        Ld6:
            boolean r1 = r4.contains(r0)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            if (r1 == 0) goto L109
            int r1 = r12.length     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
        Ldd:
            if (r6 >= r1) goto L109
            r2 = r12[r6]     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            boolean r4 = r2.contains(r0)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            if (r4 == 0) goto L106
            java.lang.String r12 = "apple_link_success="
            java.lang.String r12 = r2.replace(r12, r7)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            java.lang.String r0 = "true"
            boolean r12 = r0.equals(r12)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            if (r12 == 0) goto L109
            ja.a1 r12 = p202ja.a1.f60659a     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            r12.getClass()     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            ja.E0 r12 = p202ja.a1.j()     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            O2.e$a<java.lang.Boolean> r1 = p202ja.a1.f60668j     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            r12.h(r1, r0)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            goto L109
        L106:
            int r6 = r6 + 1
            goto Ldd
        L109:
            android.net.Uri r12 = r11.f41337S0     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
            java.util.Objects.toString(r12)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L10e
        L10e:
            r11.toString()
            goto L116
        L112:
            r11.toString()
            throw r12
        L116:
            t6.a r11 = r11.f41341W0
            if (r11 == 0) goto L132
            r12 = 3
            r11.f76103b = r12
            t6.a$a r12 = r11.f76106e
            r0 = 0
            if (r12 == 0) goto L130
            java.lang.String r12 = "InstallReferrerClient"
            android.util.Log.isLoggable(r12, r3)
            android.content.Context r12 = r11.f76104c
            t6.a$a r1 = r11.f76106e
            r12.unbindService(r1)
            r11.f76106e = r0
        L130:
            r11.f76105d = r0
        L132:
            return
    }
}
