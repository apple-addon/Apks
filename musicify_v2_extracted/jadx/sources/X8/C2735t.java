package X8;

import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.C2853a;
import com.apple.android.music.R;
import com.apple.android.music.common.views.MenuItemC3531b0;
import com.apple.android.music.groupings.EditorialGroupingPageViewModel;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.pushnotifications.fragment.NotificationsUpsellFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatusFamily;
import kotlin.Unit;
import p202ja.a1;

/* JADX INFO: renamed from: X8.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2735t implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f26082b;

    public /* synthetic */ C2735t(Object obj, int i10) {
        this.f26081a = i10;
        this.f26082b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f26082b;
        switch (this.f26081a) {
            case 0:
                return EditorialGroupingPageViewModel.internalGroupingsLiveResult_delegate$lambda$3((EditorialGroupingPageViewModel) obj);
            case 1:
                return Long.valueOf(((p311p0.Z) obj).a());
            case 2:
                int i10 = LibraryComposeContentFragment.f44381U;
                ((LibraryComposeContentFragment) obj).onOptionsItemSelected(new MenuItemC3531b0(R.id.new_playlist));
                return Unit.f62964a;
            case 3:
                return ((NotificationsUpsellFragment) obj).getViewModelFactory();
            case 4:
                int i11 = AccountSettingsFragment.f49250U;
                SubscriptionStatusFamily subscriptionStatusFamilyE = a1.e();
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) obj;
                M9.p.p(E1.M.g(accountSettingsFragment), (subscriptionStatusFamilyE == null || !subscriptionStatusFamilyE.getHasFamily()) ? R.id.family_setup_fragment : R.id.family_info_fragment, null, accountSettingsFragment.f49257b, null, 10);
                return Unit.f62964a;
            case 5:
                float f10 = SocialEditProfileOptionsFragment.f50041g;
                SocialEditProfileOptionsFragment.h1((SocialEditProfileOptionsFragment) obj, null, Uri.EMPTY, 1);
                return Unit.f62964a;
            case 6:
                p439vc.h hVar = (p439vc.h) obj;
                if (!hVar.getParentFragmentManager().Q()) {
                    p263mc.J j10 = new p263mc.J();
                    Bundle arguments = hVar.getArguments();
                    j10.setArguments(arguments != null ? new Bundle(arguments) : new Bundle());
                    androidx.fragment.app.G parentFragmentManager = hVar.getParentFragmentManager();
                    parentFragmentManager.getClass();
                    C2853a c2853a = new C2853a(parentFragmentManager);
                    c2853a.l(hVar);
                    c2853a.d(R.id.appwidget_fragment_container, j10, null, 1);
                    c2853a.c(hVar.getTag());
                    c2853a.h(false);
                }
                return Unit.f62964a;
            default:
                ((z9.h.a) obj).dispose();
                return Unit.f62964a;
        }
    }
}
