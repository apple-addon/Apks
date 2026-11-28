package com.apple.android.music.player;

import android.os.Bundle;
import androidx.fragment.app.ActivityC9033t;
import com.apple.android.music.R;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.library.fragments.C12724M;
import com.apple.android.music.p586ui.modal.C15412a;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment;
import com.apple.android.music.utils.C15502J0;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.C20613J;
import mc.C20641p;
import p116F7.C1329l;
import p151H0.C1852h;
import p418U.InterfaceC6502E;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.player.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13881s implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48342a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f48343b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f48344c;

    public /* synthetic */ C13881s(Object obj, int i10, Object obj2) {
        this.f48342a = i10;
        this.f48343b = obj;
        this.f48344c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        boolean z10 = false;
        Object obj2 = this.f48344c;
        Object obj3 = this.f48343b;
        int i10 = 1;
        switch (this.f48342a) {
            case 0:
                PlayerLyricsViewModel.C13896e c13896e = (PlayerLyricsViewModel.C13896e) obj;
                if (c13896e != null && !c13896e.f48408h) {
                    if (c13896e.f48401a == ((C13583A) obj3).mo17164F(((C13583A.a) obj2).m13514c(), true)) {
                        z10 = true;
                    }
                }
                return Boolean.valueOf(z10);
            case 1:
                Pair pair = (Pair) obj;
                int i11 = AccountSettingsSubscriptionFragment.f50647h;
                int iIntValue = ((Number) pair.component1()).intValue();
                Bundle bundle = (Bundle) pair.component2();
                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = (AccountSettingsSubscriptionFragment) obj3;
                ManageSubscriptionsBaseVM manageSubscriptionsBaseVM = (ManageSubscriptionsBaseVM) obj2;
                if (manageSubscriptionsBaseVM != accountSettingsSubscriptionFragment.f50649b) {
                    return Unit.f64582a;
                }
                if (iIntValue == 2) {
                    manageSubscriptionsBaseVM.loadSubscriptionData();
                } else if (iIntValue != 3) {
                    switch (iIntValue) {
                        case 103:
                            accountSettingsSubscriptionFragment.m18985s1().setLoading(true);
                            break;
                        case 104:
                            accountSettingsSubscriptionFragment.m18985s1().setLoading(false);
                            break;
                        case 105:
                            accountSettingsSubscriptionFragment.m18985s1().setLoading(false);
                            if (bundle != null) {
                                String string = bundle.getString("dialog_title");
                                if (string == null) {
                                    string = accountSettingsSubscriptionFragment.getString(R.string.library_error_common_title);
                                    C19981l.m26524f(string, "getString(...)");
                                }
                                accountSettingsSubscriptionFragment.showAlertDialog(new C15412a(string, bundle.getString("dialog_message"), new C1329l(accountSettingsSubscriptionFragment, 8)));
                            }
                            break;
                    }
                } else {
                    ActivityC9033t activity = accountSettingsSubscriptionFragment.getActivity();
                    BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                    if (baseActivity != null) {
                        new C15502J0();
                        baseActivity.m15653s0(C15502J0.m19361e(baseActivity, "student", "offers", null, null, null), 1001);
                    }
                }
                return Unit.f64582a;
            default:
                InterfaceC6502E LazyColumn = (InterfaceC6502E) obj;
                C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                InterfaceC6502E.m8744f(LazyColumn, null, C20641p.f67060a, 3);
                List list = (List) obj3;
                LazyColumn.mo8745b(list.size(), new C20613J.b(new C12724M(i10), list), new C20613J.c(list), new C1852h(2039820996, new C20613J.d(list, list, (C20613J) obj2), true));
                return Unit.f64582a;
        }
    }
}
