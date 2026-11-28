package com.apple.android.music.settings.activity;

import ai.InterfaceC8527d;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.C8990H;
import androidx.fragment.app.C9008a;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.R;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.views.Loader;
import com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment;
import com.apple.android.music.utils.C15504K0;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p178I7.C2315b;
import p262M9.InterfaceC3668m;
import p263Ma.C3676a;
import p292Nj.C4101g;
import p377S.C5591g0;
import p424U5.C6623G;
import p424U5.C6624H;
import p567b9.C9892m;
import p722k.AbstractC19606a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC8527d
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/settings/activity/AccountSettingsSubscriptionActivity;", "Lcom/apple/android/music/common/activity/BaseActivity;", "LM9/m;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AccountSettingsSubscriptionActivity extends BaseActivity implements InterfaceC3668m {

    /* JADX INFO: renamed from: U0 */
    public static final /* synthetic */ int f50478U0 = 0;

    /* JADX INFO: renamed from: S0 */
    public ManageSubscriptionsBaseVM f50479S0;

    /* JADX INFO: renamed from: T0 */
    public Loader f50480T0;

    /* JADX INFO: renamed from: Y0 */
    public static final void m18958Y0(AccountSettingsSubscriptionActivity accountSettingsSubscriptionActivity) {
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM;
        SingleLiveEventObservable<C15504K0> partnerBuyParamsLiveData;
        MutableLiveData<Integer> fusePurchaseResultLiveData;
        MutableLiveData<Pair<Integer, Bundle>> pageAction;
        SingleLiveEventObservable<Boolean> subscriptionsLiveData;
        accountSettingsSubscriptionActivity.m15649o0(false);
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM2 = accountSettingsSubscriptionActivity.f50479S0;
        if (manageSubscriptionsBaseVM2 != null && (subscriptionsLiveData = manageSubscriptionsBaseVM2.getSubscriptionsLiveData()) != null) {
            subscriptionsLiveData.observe(accountSettingsSubscriptionActivity, new C14771x26a424a0(new C5591g0(accountSettingsSubscriptionActivity, 3)));
        }
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM3 = accountSettingsSubscriptionActivity.f50479S0;
        if (manageSubscriptionsBaseVM3 != null && (pageAction = manageSubscriptionsBaseVM3.getPageAction()) != null) {
            pageAction.observe(accountSettingsSubscriptionActivity, new C14771x26a424a0(new C6623G(accountSettingsSubscriptionActivity, 7)));
        }
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM4 = accountSettingsSubscriptionActivity.f50479S0;
        if (manageSubscriptionsBaseVM4 != null && (fusePurchaseResultLiveData = manageSubscriptionsBaseVM4.getFusePurchaseResultLiveData()) != null) {
            fusePurchaseResultLiveData.observe(accountSettingsSubscriptionActivity, new C14771x26a424a0(new C6624H(accountSettingsSubscriptionActivity, 3)));
        }
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM5 = accountSettingsSubscriptionActivity.f50479S0;
        if ((manageSubscriptionsBaseVM5 != null ? manageSubscriptionsBaseVM5.getPartnerBuyParamsLiveData() : null) != null && (manageSubscriptionsBaseVM = accountSettingsSubscriptionActivity.f50479S0) != null && (partnerBuyParamsLiveData = manageSubscriptionsBaseVM.getPartnerBuyParamsLiveData()) != null) {
            partnerBuyParamsLiveData.observe(accountSettingsSubscriptionActivity, new C14771x26a424a0(new C9892m(accountSettingsSubscriptionActivity, 5)));
        }
        View viewFindViewById = accountSettingsSubscriptionActivity.findViewById(R.id.main_content);
        AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = new AccountSettingsSubscriptionFragment();
        if (accountSettingsSubscriptionActivity.m12337M().m12166Q()) {
            accountSettingsSubscriptionFragment.toString();
            return;
        }
        accountSettingsSubscriptionActivity.m15649o0(false);
        C8990H c8990hM12337M = accountSettingsSubscriptionActivity.m12337M();
        c8990hM12337M.getClass();
        C9008a c9008a = new C9008a(c8990hM12337M);
        c9008a.mo12268d(viewFindViewById.getId(), accountSettingsSubscriptionFragment, null, 1);
        c9008a.m12297h(false);
    }

    /* JADX INFO: renamed from: Z0 */
    public final void m18959Z0() {
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVMM5702a = C3676a.a.m5702a(this);
        this.f50479S0 = manageSubscriptionsBaseVMM5702a;
        if (manageSubscriptionsBaseVMM5702a == null) {
            setResult(-1, null);
            finish();
        }
        Objects.toString(this.f50479S0);
    }

    @Override // com.apple.android.music.commerce.activities.StoreBaseActivity
    /* JADX INFO: renamed from: c0, reason: from getter */
    public final Loader getF50480T0() {
        return this.f50480T0;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity
    /* JADX INFO: renamed from: e0 */
    public final boolean mo15640e0() {
        if (m12337M().m12166Q()) {
            return false;
        }
        m12337M().m12160H();
        if (m12337M().m12160H() > 1) {
            m12337M().m12169T();
            return true;
        }
        super.mo15640e0();
        return false;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity
    @InterfaceC8527d
    /* JADX INFO: renamed from: h0 */
    public final void mo15643h0(C2315b e10) {
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM;
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM2;
        C19981l.m26525g(e10, "e");
        e10.m3646c();
        if (!e10.m3646c()) {
            ManageSubscriptionsBaseVM manageSubscriptionsBaseVM3 = this.f50479S0;
            setResult(-1, manageSubscriptionsBaseVM3 != null ? manageSubscriptionsBaseVM3.getPageResultIntent() : null);
            finish();
            return;
        }
        C15564i.m19439v(this);
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM4 = this.f50479S0;
        if (manageSubscriptionsBaseVM4 != null) {
            manageSubscriptionsBaseVM4.getViewmodelUpdateNeeded();
        }
        if (C15564i.m19439v(this) && (manageSubscriptionsBaseVM2 = this.f50479S0) != null && manageSubscriptionsBaseVM2.getViewmodelUpdateNeeded()) {
            m18959Z0();
        }
        if (!e10.m3645b() || (manageSubscriptionsBaseVM = this.f50479S0) == null) {
            return;
        }
        manageSubscriptionsBaseVM.loadSubscriptionData();
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, com.apple.android.music.commerce.activities.StoreBaseActivity, com.apple.android.music.commerce.activities.ActivityC11278p, androidx.fragment.app.ActivityC9033t, p609e.ActivityC18198i, p725k2.ActivityC19646f, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getIntent().getBooleanExtra("intent_key_is_top_level_activity", false);
        setContentView(R.layout.activity_account);
        m15649o0(true);
        m15978v0();
        AbstractC19606a abstractC19606aM26102P = m26102P();
        if (abstractC19606aM26102P != null) {
            abstractC19606aM26102P.mo26085o(true);
        }
        View viewFindViewById = findViewById(R.id.activity_loader);
        C19981l.m26523e(viewFindViewById, "null cannot be cast to non-null type com.apple.android.music.common.views.Loader");
        Loader loader = (Loader) viewFindViewById;
        this.f50480T0 = loader;
        loader.setClickable(true);
        C4101g.m6221c(C0911a.m1575g(this), null, null, new C14772a(this, null), 3);
        m15655S();
        m15659X();
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p722k.ActivityC19609d, androidx.fragment.app.ActivityC9033t, android.app.Activity
    public final void onDestroy() {
        m15660Y();
        super.onDestroy();
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, p609e.ActivityC18198i, android.app.Activity
    public final void onNewIntent(Intent intent) {
        String stringExtra;
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM;
        Uri studentVerificationTokens;
        C19981l.m26525g(intent, "intent");
        super.onNewIntent(intent);
        if (intent.getExtras() == null || !intent.hasExtra("url") || (stringExtra = intent.getStringExtra("url")) == null || stringExtra.length() == 0) {
            return;
        }
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM2 = this.f50479S0;
        if (manageSubscriptionsBaseVM2 != null) {
            manageSubscriptionsBaseVM2.setStudentVerificationTokens(Uri.parse(stringExtra));
        }
        ManageSubscriptionsBaseVM manageSubscriptionsBaseVM3 = this.f50479S0;
        if (((manageSubscriptionsBaseVM3 == null || (studentVerificationTokens = manageSubscriptionsBaseVM3.getStudentVerificationTokens()) == null) ? null : studentVerificationTokens.getQuery()) != null) {
            ManageSubscriptionsBaseVM manageSubscriptionsBaseVM4 = this.f50479S0;
            if ((manageSubscriptionsBaseVM4 != null ? manageSubscriptionsBaseVM4.getStudentOfferId() : null) == null || (manageSubscriptionsBaseVM = this.f50479S0) == null) {
                return;
            }
            String studentOfferId = manageSubscriptionsBaseVM.getStudentOfferId();
            C19981l.m26522d(studentOfferId);
            manageSubscriptionsBaseVM.onOfferClicked(this, studentOfferId);
        }
    }

    @Override // com.apple.android.music.common.activity.BaseActivity, android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        C19981l.m26525g(item, "item");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        if (isTaskRoot() || mo15640e0()) {
            return true;
        }
        if (getCallingActivity() != null) {
            setResult(-1);
        }
        finish();
        return true;
    }

    @Override // com.apple.android.music.common.activity.BaseActivity
    /* JADX INFO: renamed from: w0 */
    public final int mo15979w0() {
        return 0;
    }
}
