package com.apple.android.music.player;

import android.os.Bundle;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.R;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment;
import com.apple.android.music.ui.modal.C4086a;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import p263mc.C5497p;

/* JADX INFO: renamed from: com.apple.android.music.player.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3964s implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f47065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f47066c;

    public /* synthetic */ C3964s(Object obj, int i10, Object obj2) {
        this.f47064a = i10;
        this.f47065b = obj;
        this.f47066c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        boolean z10 = false;
        Object obj2 = this.f47066c;
        Object obj3 = this.f47065b;
        int i10 = 1;
        switch (this.f47064a) {
            case 0:
                PlayerLyricsViewModel.e eVar = (PlayerLyricsViewModel.e) obj;
                if (eVar != null && !eVar.f47130h) {
                    if (eVar.f47123a == ((A) obj3).F(((A.a) obj2).c(), true)) {
                        z10 = true;
                    }
                }
                return Boolean.valueOf(z10);
            case 1:
                Pair pair = (Pair) obj;
                int i11 = AccountSettingsSubscriptionFragment.f49278h;
                int iIntValue = ((Number) pair.component1()).intValue();
                Bundle bundle = (Bundle) pair.component2();
                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = (AccountSettingsSubscriptionFragment) obj3;
                ManageSubscriptionsBaseVM manageSubscriptionsBaseVM = (ManageSubscriptionsBaseVM) obj2;
                if (manageSubscriptionsBaseVM != accountSettingsSubscriptionFragment.f49280b) {
                    return Unit.f62964a;
                }
                if (iIntValue == 2) {
                    manageSubscriptionsBaseVM.loadSubscriptionData();
                } else if (iIntValue != 3) {
                    switch (iIntValue) {
                        case 103:
                            accountSettingsSubscriptionFragment.s1().setLoading(true);
                            break;
                        case 104:
                            accountSettingsSubscriptionFragment.s1().setLoading(false);
                            break;
                        case 105:
                            accountSettingsSubscriptionFragment.s1().setLoading(false);
                            if (bundle != null) {
                                String string = bundle.getString("dialog_title");
                                if (string == null) {
                                    string = accountSettingsSubscriptionFragment.getString(R.string.library_error_common_title);
                                    kotlin.jvm.internal.l.f(string, "getString(...)");
                                }
                                accountSettingsSubscriptionFragment.showAlertDialog(new C4086a(string, bundle.getString("dialog_message"), new F7.l(accountSettingsSubscriptionFragment, 8)));
                            }
                            break;
                    }
                } else {
                    ActivityC2871t activity = accountSettingsSubscriptionFragment.getActivity();
                    BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                    if (baseActivity != null) {
                        new com.apple.android.music.utils.J0();
                        baseActivity.s0(com.apple.android.music.utils.J0.e(baseActivity, "student", "offers", null, null, null), 1001);
                    }
                }
                return Unit.f62964a;
            default:
                U.E LazyColumn = (U.E) obj;
                kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                U.E.f(LazyColumn, null, C5497p.f65406a, 3);
                List list = (List) obj3;
                LazyColumn.b(list.size(), new mc.J.b(new com.apple.android.music.library.fragments.M(i10), list), new mc.J.c(list), new H0.h(2039820996, new mc.J.d(list, list, (p263mc.J) obj2), true));
                return Unit.f62964a;
        }
    }
}
