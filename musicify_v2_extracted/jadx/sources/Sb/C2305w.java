package Sb;

import android.view.MenuItem;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment;
import kotlin.Unit;
import p263mc.AbstractC5499s;

/* JADX INFO: renamed from: Sb.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2305w implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20519b;

    public /* synthetic */ C2305w(Object obj, int i10) {
        this.f20518a = i10;
        this.f20519b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f20519b;
        switch (this.f20518a) {
            case 0:
                ((p308oi.l) obj2).invoke(Integer.valueOf((int) (((O1.l) obj).f14406a & 4294967295L)));
                return Unit.f62964a;
            case 1:
                CustomTextView.c cVar = CustomTextView.f42238T;
                ((CustomTextView) obj2).i();
                return Unit.f62964a;
            case 2:
                return Boolean.valueOf(LibraryRecyclerContentFragment.v1((LibraryRecyclerContentFragment) obj2, (MenuItem) obj));
            case 3:
                final String offerId = (String) obj;
                int i10 = AccountSettingsSubscriptionFragment.f49278h;
                kotlin.jvm.internal.l.g(offerId, "offerId");
                final AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = (AccountSettingsSubscriptionFragment) obj2;
                final ManageSubscriptionsBaseVM manageSubscriptionsBaseVM = accountSettingsSubscriptionFragment.f49280b;
                if (manageSubscriptionsBaseVM != null) {
                    if (manageSubscriptionsBaseVM.isReady()) {
                        ActivityC2871t activityC2871tRequireActivity = accountSettingsSubscriptionFragment.requireActivity();
                        kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
                        manageSubscriptionsBaseVM.onOfferClicked(activityC2871tRequireActivity, offerId);
                    } else {
                        final androidx.lifecycle.H<Boolean> isReadyLiveData = manageSubscriptionsBaseVM.getIsReadyLiveData();
                        isReadyLiveData.observe(accountSettingsSubscriptionFragment.getViewLifecycleOwner(), new androidx.lifecycle.K<Boolean>() { // from class: com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment$onOfferClicked$1$1
                            @Override // androidx.lifecycle.K
                            public /* bridge */ /* synthetic */ void onChanged(Boolean bool) {
                                onChanged(bool.booleanValue());
                            }

                            public void onChanged(boolean value) {
                                if (value) {
                                    isReadyLiveData.removeObserver(this);
                                    ManageSubscriptionsBaseVM manageSubscriptionsBaseVM2 = manageSubscriptionsBaseVM;
                                    ActivityC2871t activityC2871tRequireActivity2 = accountSettingsSubscriptionFragment.requireActivity();
                                    kotlin.jvm.internal.l.f(activityC2871tRequireActivity2, "requireActivity(...)");
                                    manageSubscriptionsBaseVM2.onOfferClicked(activityC2871tRequireActivity2, offerId);
                                }
                            }
                        });
                        manageSubscriptionsBaseVM.restartService();
                    }
                }
                return Unit.f62964a;
            case 4:
                ((AbstractC5499s) obj2).i1().setUseDeviceTheme(((Boolean) obj).booleanValue());
                return Unit.f62964a;
            case 5:
                ((m1.y0.a) obj).h((p252m1.y0) obj2, 0, 0, 0.0f);
                return Unit.f62964a;
            default:
                if (obj instanceof M0.x) {
                    ((M0.x) obj).j(4);
                }
                ((F.L) obj2).d(obj);
                return Unit.f62964a;
        }
    }
}
