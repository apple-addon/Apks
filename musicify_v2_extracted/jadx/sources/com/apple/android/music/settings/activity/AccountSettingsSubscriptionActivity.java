package com.apple.android.music.settings.activity;

import I7.b;
import M9.m;
import Nj.C1699g;
import S.C2064g0;
import U5.G;
import U5.H;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.C2853a;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.R;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.K0;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p020ai.InterfaceC2824d;
import p033b9.C3099m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC2824d
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;", "Lcom/apple/android/music/common/activity/BaseActivity;", "LM9/m;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountSettingsSubscriptionActivity extends BaseActivity implements m {

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public static final /* synthetic */ int f49111U0 = 0;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public ManageSubscriptionsBaseVM f49112S0;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public Loader f49113T0;

    public static final void Y0(AccountSettingsSubscriptionActivity accountSettingsSubscriptionActivity) {
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM;
        SingleLiveEventObservable<K0> partnerBuyParamsLiveData;
        MutableLiveData<Integer> fusePurchaseResultLiveData;
        MutableLiveData<Pair<Integer, Bundle>> pageAction;
        SingleLiveEventObservable<Boolean> subscriptionsLiveData;
        accountSettingsSubscriptionActivity.o0(false);
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM2 = accountSettingsSubscriptionActivity.f49112S0;
        if (manageSubscriptionsBaseVM2 != null && (subscriptionsLiveData = manageSubscriptionsBaseVM2.getSubscriptionsLiveData()) != null) {
            subscriptionsLiveData.observe(accountSettingsSubscriptionActivity, new AccountSettingsSubscriptionActivity$sam$androidx_lifecycle_Observer$0(new C2064g0(accountSettingsSubscriptionActivity, 3)));
        }
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM3 = accountSettingsSubscriptionActivity.f49112S0;
        if (manageSubscriptionsBaseVM3 != null && (pageAction = manageSubscriptionsBaseVM3.getPageAction()) != null) {
            pageAction.observe(accountSettingsSubscriptionActivity, new AccountSettingsSubscriptionActivity$sam$androidx_lifecycle_Observer$0(new G(accountSettingsSubscriptionActivity, 7)));
        }
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM4 = accountSettingsSubscriptionActivity.f49112S0;
        if (manageSubscriptionsBaseVM4 != null && (fusePurchaseResultLiveData = manageSubscriptionsBaseVM4.getFusePurchaseResultLiveData()) != null) {
            fusePurchaseResultLiveData.observe(accountSettingsSubscriptionActivity, new AccountSettingsSubscriptionActivity$sam$androidx_lifecycle_Observer$0(new H(accountSettingsSubscriptionActivity, 3)));
        }
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM5 = accountSettingsSubscriptionActivity.f49112S0;
        if ((manageSubscriptionsBaseVM5 != null ? manageSubscriptionsBaseVM5.getPartnerBuyParamsLiveData() : null) != null && (manageSubscriptionsBaseVM = accountSettingsSubscriptionActivity.f49112S0) != null && (partnerBuyParamsLiveData = manageSubscriptionsBaseVM.getPartnerBuyParamsLiveData()) != null) {
            partnerBuyParamsLiveData.observe(accountSettingsSubscriptionActivity, new AccountSettingsSubscriptionActivity$sam$androidx_lifecycle_Observer$0(new C3099m(accountSettingsSubscriptionActivity, 5)));
        }
        View viewFindViewById = accountSettingsSubscriptionActivity.findViewById(R.id.main_content);
        AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = new AccountSettingsSubscriptionFragment();
        if (accountSettingsSubscriptionActivity.M().Q()) {
            accountSettingsSubscriptionFragment.toString();
            return;
        }
        accountSettingsSubscriptionActivity.o0(false);
        androidx.fragment.app.H hM = accountSettingsSubscriptionActivity.M();
        hM.getClass();
        C2853a c2853a = new C2853a(hM);
        c2853a.d(viewFindViewById.getId(), accountSettingsSubscriptionFragment, null, 1);
        c2853a.h(false);
    }

    public final void Z0() {
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVMA = Ma.a.C0116a.a(this);
        this.f49112S0 = manageSubscriptionsBaseVMA;
        if (manageSubscriptionsBaseVMA == null) {
            setResult(-1, null);
            finish();
        }
        Objects.toString(this.f49112S0);
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    /* JADX INFO: renamed from: c0, reason: from getter */
    public final Loader getF49113T0() {
        return this.f49113T0;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity
    public final boolean e0() {
        if (M().Q()) {
            return false;
        }
        M().H();
        if (M().H() > 1) {
            M().T();
            return true;
        }
        super.e0();
        return false;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity
    @InterfaceC2824d
    public final void h0(b e10) {
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM;
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM2;
        l.g(e10, "e");
        e10.c();
        if (!e10.c()) {
            ManageSubscriptionsBaseVM manageSubscriptionsBaseVM3 = this.f49112S0;
            setResult(-1, manageSubscriptionsBaseVM3 != null ? manageSubscriptionsBaseVM3.getPageResultIntent() : null);
            finish();
            return;
        }
        C4153i.v(this);
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM4 = this.f49112S0;
        if (manageSubscriptionsBaseVM4 != null) {
            manageSubscriptionsBaseVM4.getViewmodelUpdateNeeded();
        }
        if (C4153i.v(this) && (manageSubscriptionsBaseVM2 = this.f49112S0) != null && manageSubscriptionsBaseVM2.getViewmodelUpdateNeeded()) {
            Z0();
        }
        if (!e10.b() || (manageSubscriptionsBaseVM = this.f49112S0) == null) {
            return;
        }
        manageSubscriptionsBaseVM.loadSubscriptionData();
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.p, androidx.fragment.app.ActivityC2871t, p089e.i, p215k2.f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getIntent().getBooleanExtra("intent_key_is_top_level_activity", false);
        setContentView(R.layout.activity_account);
        o0(true);
        v0();
        p212k.a aVarP = P();
        if (aVarP != null) {
            aVarP.o(true);
        }
        View viewFindViewById = findViewById(R.id.activity_loader);
        l.e(viewFindViewById, "null cannot be cast to non-null type com.apple.android.music.common.views.Loader");
        Loader loader = (Loader) viewFindViewById;
        this.f49113T0 = loader;
        loader.setClickable(true);
        C1699g.c(E.a.g(this), null, null, new a(this, null), 3);
        S();
        X();
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p212k.d, androidx.fragment.app.ActivityC2871t, android.app.Activity
    public final void onDestroy() {
        Y();
        super.onDestroy();
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p089e.i, android.app.Activity
    public final void onNewIntent(Intent intent) {
        String stringExtra;
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM;
        Uri studentVerificationTokens;
        l.g(intent, "intent");
        super.onNewIntent(intent);
        if (intent.getExtras() == null || !intent.hasExtra("url") || (stringExtra = intent.getStringExtra("url")) == null || stringExtra.length() == 0) {
            return;
        }
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM2 = this.f49112S0;
        if (manageSubscriptionsBaseVM2 != null) {
            manageSubscriptionsBaseVM2.setStudentVerificationTokens(Uri.parse(stringExtra));
        }
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM3 = this.f49112S0;
        if (((manageSubscriptionsBaseVM3 == null || (studentVerificationTokens = manageSubscriptionsBaseVM3.getStudentVerificationTokens()) == null) ? null : studentVerificationTokens.getQuery()) != null) {
            ManageSubscriptionsBaseVM manageSubscriptionsBaseVM4 = this.f49112S0;
            if ((manageSubscriptionsBaseVM4 != null ? manageSubscriptionsBaseVM4.getStudentOfferId() : null) == null || (manageSubscriptionsBaseVM = this.f49112S0) == null) {
                return;
            }
            String studentOfferId = manageSubscriptionsBaseVM.getStudentOfferId();
            l.d(studentOfferId);
            manageSubscriptionsBaseVM.onOfferClicked(this, studentOfferId);
        }
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        l.g(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        if (isTaskRoot() || e0()) {
            return true;
        }
        if (getCallingActivity() != null) {
            setResult(-1);
        }
        finish();
        return true;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    public final int w0() {
        return 0;
    }
}
