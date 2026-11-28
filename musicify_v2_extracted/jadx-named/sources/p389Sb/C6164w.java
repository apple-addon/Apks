package p389Sb;

import android.view.MenuItem;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9141K;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.AbstractC20644s;
import p108F.C1185L;
import p253M0.AbstractC3591x;
import p295O1.C4298l;
import p757m1.AbstractC20556y0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Sb.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6164w implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20780a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20781b;

    public /* synthetic */ C6164w(Object obj, int i10) {
        this.f20780a = i10;
        this.f20781b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f20781b;
        switch (this.f20780a) {
            case 0:
                ((InterfaceC21233l) obj2).invoke(Integer.valueOf((int) (((C4298l) obj).f14589a & 4294967295L)));
                return Unit.f64582a;
            case 1:
                CustomTextView.C12051c c12051c = CustomTextView.f43435T;
                ((CustomTextView) obj2).m16117i();
                return Unit.f64582a;
            case 2:
                return Boolean.valueOf(LibraryRecyclerContentFragment.m16626v1((LibraryRecyclerContentFragment) obj2, (MenuItem) obj));
            case 3:
                final String offerId = (String) obj;
                int i10 = AccountSettingsSubscriptionFragment.f50647h;
                C19981l.m26525g(offerId, "offerId");
                final AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = (AccountSettingsSubscriptionFragment) obj2;
                final ManageSubscriptionsBaseVM manageSubscriptionsBaseVM = accountSettingsSubscriptionFragment.f50649b;
                if (manageSubscriptionsBaseVM != null) {
                    if (manageSubscriptionsBaseVM.isReady()) {
                        ActivityC9033t activityC9033tRequireActivity = accountSettingsSubscriptionFragment.requireActivity();
                        C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
                        manageSubscriptionsBaseVM.onOfferClicked(activityC9033tRequireActivity, offerId);
                    } else {
                        final AbstractC9138H<Boolean> isReadyLiveData = manageSubscriptionsBaseVM.getIsReadyLiveData();
                        isReadyLiveData.observe(accountSettingsSubscriptionFragment.getViewLifecycleOwner(), new InterfaceC9141K<Boolean>() { // from class: com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$onOfferClicked$1$1
                            @Override // androidx.lifecycle.InterfaceC9141K
                            public /* bridge */ /* synthetic */ void onChanged(Boolean bool) {
                                onChanged(bool.booleanValue());
                            }

                            public void onChanged(boolean value) {
                                if (value) {
                                    isReadyLiveData.removeObserver(this);
                                    ManageSubscriptionsBaseVM manageSubscriptionsBaseVM2 = manageSubscriptionsBaseVM;
                                    ActivityC9033t activityC9033tRequireActivity2 = accountSettingsSubscriptionFragment.requireActivity();
                                    C19981l.m26524f(activityC9033tRequireActivity2, "requireActivity(...)");
                                    manageSubscriptionsBaseVM2.onOfferClicked(activityC9033tRequireActivity2, offerId);
                                }
                            }
                        });
                        manageSubscriptionsBaseVM.restartService();
                    }
                }
                return Unit.f64582a;
            case 4:
                ((AbstractC20644s) obj2).mo27211i1().setUseDeviceTheme(((Boolean) obj).booleanValue());
                return Unit.f64582a;
            case 5:
                ((AbstractC20556y0.a) obj).m27094h((AbstractC20556y0) obj2, 0, 0, 0.0f);
                return Unit.f64582a;
            default:
                if (obj instanceof AbstractC3591x) {
                    ((AbstractC3591x) obj).m5576j(4);
                }
                ((C1185L) obj2).m2047d(obj);
                return Unit.f64582a;
        }
    }
}
