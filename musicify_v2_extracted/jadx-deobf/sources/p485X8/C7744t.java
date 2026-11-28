package p485X8;

import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.AbstractC8989G;
import androidx.fragment.app.C9008a;
import com.apple.android.music.R;
import com.apple.android.music.common.views.MenuItemC12124b0;
import com.apple.android.music.groupings.EditorialGroupingPageViewModel;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily;
import kotlin.Unit;
import mc.C20613J;
import p089E1.C0953M;
import p262M9.C3671p;
import p712ja.C19418a1;
import p803oi.InterfaceC21222a;
import p807p0.InterfaceC21321Z;
import p993z9.C25770h;
import vc.C23729h;

/* JADX INFO: renamed from: X8.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C7744t implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f26430a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f26431b;

    public /* synthetic */ C7744t(Object obj, int i10) {
        this.f26430a = i10;
        this.f26431b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f26431b;
        switch (this.f26430a) {
            case 0:
                return EditorialGroupingPageViewModel.internalGroupingsLiveResult_delegate$lambda$3((EditorialGroupingPageViewModel) obj);
            case 1:
                return Long.valueOf(((InterfaceC21321Z) obj).m28073a());
            case 2:
                int i10 = LibraryComposeContentFragment.f45610U;
                ((LibraryComposeContentFragment) obj).onOptionsItemSelected(new MenuItemC12124b0(R.id.new_playlist));
                return Unit.f64582a;
            case 3:
                return ((NotificationsUpsellFragment) obj).getViewModelFactory();
            case 4:
                int i11 = AccountSettingsFragment.f50618U;
                SubscriptionStatusFamily subscriptionStatusFamilyM25764e = C19418a1.m25764e();
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) obj;
                C3671p.m5699p(C0953M.m1666g(accountSettingsFragment), (subscriptionStatusFamilyM25764e == null || !subscriptionStatusFamilyM25764e.getHasFamily()) ? R.id.family_setup_fragment : R.id.family_info_fragment, null, accountSettingsFragment.f50625b, null, 10);
                return Unit.f64582a;
            case 5:
                float f10 = SocialEditProfileOptionsFragment.f51412g;
                SocialEditProfileOptionsFragment.m19137h1((SocialEditProfileOptionsFragment) obj, null, Uri.EMPTY, 1);
                return Unit.f64582a;
            case 6:
                C23729h c23729h = (C23729h) obj;
                if (!c23729h.getParentFragmentManager().m12166Q()) {
                    C20613J c20613j = new C20613J();
                    Bundle arguments = c23729h.getArguments();
                    c20613j.setArguments(arguments != null ? new Bundle(arguments) : new Bundle());
                    AbstractC8989G parentFragmentManager = c23729h.getParentFragmentManager();
                    parentFragmentManager.getClass();
                    C9008a c9008a = new C9008a(parentFragmentManager);
                    c9008a.m12301l(c23729h);
                    c9008a.mo12268d(R.id.appwidget_fragment_container, c20613j, null, 1);
                    c9008a.m12267c(c23729h.getTag());
                    c9008a.m12297h(false);
                }
                return Unit.f64582a;
            default:
                ((C25770h.a) obj).dispose();
                return Unit.f64582a;
        }
    }
}
