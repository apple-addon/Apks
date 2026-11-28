package com.apple.android.music.settings.activity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p020ai.InterfaceC2824d
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;", "Lcom/apple/android/music/common/activity/BaseActivity;", "LM9/m;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountSettingsSubscriptionActivity extends com.apple.android.music.common.activity.BaseActivity implements M9.m {

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public static final /* synthetic */ int f49111U0 = 0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM f49112S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public com.apple.android.music.common.views.Loader f49113T0;

    public AccountSettingsSubscriptionActivity() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final void Y0(com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity r5) {
            r0 = 0
            r5.o0(r0)
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r1 = r5.f49112S0
            if (r1 == 0) goto L1c
            com.apple.android.music.viewmodel.SingleLiveEventObservable r1 = r1.getSubscriptionsLiveData()
            if (r1 == 0) goto L1c
            S.g0 r2 = new S.g0
            r3 = 3
            r2.<init>(r5, r3)
            com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity$sam$androidx_lifecycle_Observer$0
            r3.<init>(r2)
            r1.observe(r5, r3)
        L1c:
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r1 = r5.f49112S0
            if (r1 == 0) goto L34
            androidx.lifecycle.MutableLiveData r1 = r1.getPageAction()
            if (r1 == 0) goto L34
            U5.G r2 = new U5.G
            r3 = 7
            r2.<init>(r5, r3)
            com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity$sam$androidx_lifecycle_Observer$0
            r3.<init>(r2)
            r1.observe(r5, r3)
        L34:
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r1 = r5.f49112S0
            if (r1 == 0) goto L4c
            androidx.lifecycle.MutableLiveData r1 = r1.getFusePurchaseResultLiveData()
            if (r1 == 0) goto L4c
            U5.H r2 = new U5.H
            r3 = 3
            r2.<init>(r5, r3)
            com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity$sam$androidx_lifecycle_Observer$0
            r3.<init>(r2)
            r1.observe(r5, r3)
        L4c:
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r1 = r5.f49112S0
            r2 = 0
            if (r1 == 0) goto L56
            com.apple.android.music.viewmodel.SingleLiveEventObservable r1 = r1.getPartnerBuyParamsLiveData()
            goto L57
        L56:
            r1 = r2
        L57:
            if (r1 == 0) goto L71
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r1 = r5.f49112S0
            if (r1 == 0) goto L71
            com.apple.android.music.viewmodel.SingleLiveEventObservable r1 = r1.getPartnerBuyParamsLiveData()
            if (r1 == 0) goto L71
            b9.m r3 = new b9.m
            r4 = 5
            r3.<init>(r5, r4)
            com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity$sam$androidx_lifecycle_Observer$0 r4 = new com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity$sam$androidx_lifecycle_Observer$0
            r4.<init>(r3)
            r1.observe(r5, r4)
        L71:
            r1 = 2131363655(0x7f0a0747, float:1.8347125E38)
            android.view.View r1 = r5.findViewById(r1)
            com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment r3 = new com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment
            r3.<init>()
            androidx.fragment.app.H r4 = r5.M()
            boolean r4 = r4.Q()
            if (r4 != 0) goto La2
            r5.o0(r0)
            androidx.fragment.app.H r5 = r5.M()
            r5.getClass()
            androidx.fragment.app.a r4 = new androidx.fragment.app.a
            r4.<init>(r5)
            int r5 = r1.getId()
            r1 = 1
            r4.d(r5, r3, r2, r1)
            r4.h(r0)
            return
        La2:
            r3.toString()
            return
    }

    public final void Z0() {
            r2 = this;
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r0 = Ma.a.C0116a.a(r2)
            r2.f49112S0 = r0
            if (r0 != 0) goto L10
            r0 = -1
            r1 = 0
            r2.setResult(r0, r1)
            r2.finish()
        L10:
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r2 = r2.f49112S0
            java.util.Objects.toString(r2)
            return
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    public final com.apple.android.music.common.views.Loader c0() {
            r0 = this;
            com.apple.android.music.common.views.Loader r0 = r0.f49113T0
            return r0
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity
    public final boolean e0() {
            r3 = this;
            androidx.fragment.app.H r0 = r3.M()
            boolean r0 = r0.Q()
            r1 = 0
            if (r0 == 0) goto Lc
            return r1
        Lc:
            androidx.fragment.app.H r0 = r3.M()
            r0.H()
            androidx.fragment.app.H r0 = r3.M()
            int r0 = r0.H()
            r2 = 1
            if (r0 <= r2) goto L26
            androidx.fragment.app.H r3 = r3.M()
            r3.T()
            return r2
        L26:
            super.e0()
            return r1
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity
    @p020ai.InterfaceC2824d
    public final void h0(I7.b r3) {
            r2 = this;
            java.lang.String r0 = "e"
            kotlin.jvm.internal.l.g(r3, r0)
            r3.c()
            boolean r0 = r3.c()
            if (r0 != 0) goto L20
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r3 = r2.f49112S0
            if (r3 == 0) goto L17
            android.content.Intent r3 = r3.getPageResultIntent()
            goto L18
        L17:
            r3 = 0
        L18:
            r0 = -1
            r2.setResult(r0, r3)
            r2.finish()
            return
        L20:
            com.apple.android.music.utils.C4153i.v(r2)
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r0 = r2.f49112S0
            if (r0 == 0) goto L2a
            r0.swapOutViewModel()
        L2a:
            boolean r0 = com.apple.android.music.utils.C4153i.v(r2)
            if (r0 == 0) goto L3e
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r0 = r2.f49112S0
            if (r0 == 0) goto L3e
            boolean r0 = r0.swapOutViewModel()
            r1 = 1
            if (r0 != r1) goto L3e
            r2.Z0()
        L3e:
            boolean r3 = r3.b()
            if (r3 == 0) goto L4b
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r2 = r2.f49112S0
            if (r2 == 0) goto L4b
            r2.loadSubscriptionData()
        L4b:
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(android.os.Bundle r4) {
            r3 = this;
            super.onCreate(r4)
            android.content.Intent r4 = r3.getIntent()
            java.lang.String r0 = "intent_key_is_top_level_activity"
            r1 = 0
            r4.getBooleanExtra(r0, r1)
            r4 = 2131558435(0x7f0d0023, float:1.8742186E38)
            r3.setContentView(r4)
            r4 = 2131364151(0x7f0a0937, float:1.834813E38)
            android.view.View r4 = r3.findViewById(r4)
            androidx.recyclerview.widget.RecyclerView r4 = (androidx.recyclerview.widget.RecyclerView) r4
            r4 = 1
            r3.o0(r4)
            r3.v0()
            k.a r0 = r3.P()
            if (r0 == 0) goto L2c
            r0.o(r4)
        L2c:
            r0 = 2131361955(0x7f0a00a3, float:1.8343677E38)
            android.view.View r0 = r3.findViewById(r0)
            java.lang.String r1 = "null cannot be cast to non-null type com.apple.android.music.common.views.Loader"
            kotlin.jvm.internal.l.e(r0, r1)
            com.apple.android.music.common.views.Loader r0 = (com.apple.android.music.common.views.Loader) r0
            r3.f49113T0 = r0
            r0.setClickable(r4)
            androidx.lifecycle.x r4 = E.a.g(r3)
            com.apple.android.music.settings.activity.a r0 = new com.apple.android.music.settings.activity.a
            r1 = 0
            r0.<init>(r3, r1)
            r2 = 3
            Nj.C1699g.c(r4, r1, r1, r0, r2)
            r3.S()
            r3.X()
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onDestroy() {
            r0 = this;
            r0.Y()
            super.onDestroy()
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p089e.i, android.app.Activity
    public final void onNewIntent(android.content.Intent r3) {
            r2 = this;
            java.lang.String r0 = "intent"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onNewIntent(r3)
            android.os.Bundle r0 = r3.getExtras()
            if (r0 == 0) goto L59
            java.lang.String r0 = "url"
            boolean r1 = r3.hasExtra(r0)
            if (r1 == 0) goto L59
            java.lang.String r3 = r3.getStringExtra(r0)
            if (r3 == 0) goto L59
            int r0 = r3.length()
            if (r0 != 0) goto L23
            goto L59
        L23:
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r0 = r2.f49112S0
            if (r0 == 0) goto L2e
            android.net.Uri r3 = android.net.Uri.parse(r3)
            r0.setStudentVerificationTokens(r3)
        L2e:
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r3 = r2.f49112S0
            r0 = 0
            if (r3 == 0) goto L3e
            android.net.Uri r3 = r3.getStudentVerificationTokens()
            if (r3 == 0) goto L3e
            java.lang.String r3 = r3.getQuery()
            goto L3f
        L3e:
            r3 = r0
        L3f:
            if (r3 == 0) goto L59
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r3 = r2.f49112S0
            if (r3 == 0) goto L49
            java.lang.String r0 = r3.getStudentOfferId()
        L49:
            if (r0 == 0) goto L59
            com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM r3 = r2.f49112S0
            if (r3 == 0) goto L59
            java.lang.String r0 = r3.getStudentOfferId()
            kotlin.jvm.internal.l.d(r0)
            r3.onOfferClicked(r2, r0)
        L59:
            return
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, android.app.Activity
    public final boolean onOptionsItemSelected(android.view.MenuItem r3) {
            r2 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r3, r0)
            int r0 = r3.getItemId()
            r1 = 16908332(0x102002c, float:2.3877352E-38)
            if (r0 != r1) goto L29
            boolean r3 = r2.isTaskRoot()
            if (r3 != 0) goto L27
            boolean r3 = r2.e0()
            if (r3 != 0) goto L27
            android.content.ComponentName r3 = r2.getCallingActivity()
            if (r3 == 0) goto L24
            r3 = -1
            r2.setResult(r3)
        L24:
            r2.finish()
        L27:
            r2 = 1
            return r2
        L29:
            boolean r2 = super.onOptionsItemSelected(r3)
            return r2
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final int w0() {
            r0 = this;
            r0 = 0
            return r0
    }
}
