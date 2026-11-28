package p567b9;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import bi.C10055G;
import com.apple.android.music.R;
import com.apple.android.music.common.C11954v0;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationNameFragment;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider;
import com.apple.android.music.player.C13641a;
import com.apple.android.music.profiles.GenericProfileFragment;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment;
import com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController;
import com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity;
import com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.stores.UserProfileStore;
import com.apple.android.music.utils.C15504K0;
import com.apple.android.music.utils.C15557f1;
import com.google.android.material.tabs.C17681c;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p419U0.C6543c;
import p731k8.C19797h;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.C25549S;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: b9.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9892m implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36090a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f36091b;

    public /* synthetic */ C9892m(Object obj, int i10) {
        this.f36090a = i10;
        this.f36091b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f36091b;
        switch (this.f36090a) {
            case 0:
                String it = (String) obj;
                C19981l.m26525g(it, "it");
                int i10 = ChildAccountCreationNameFragment.f44553e;
                ((InterfaceC25623t0) obj2).setValue(it);
                return Unit.f64582a;
            case 1:
                C17681c c17681c = (C17681c) obj2;
                if (!c17681c.f56650g) {
                    c17681c.m22534a();
                }
                return Unit.f64582a;
            case 2:
                return ((ItemListPlaybackQueueItemProvider) obj2).lambda$listenForEntityChangeNotifications$0((C11954v0) obj);
            case 3:
                Integer num = (Integer) obj;
                GenericProfileFragment genericProfileFragment = (GenericProfileFragment) obj2;
                View view = genericProfileFragment.f48899d;
                if (view == null) {
                    C19981l.m26531m("classicalPrestoTooltipViewLayout");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = C15557f1.m19400d(genericProfileFragment.requireContext()) + num.intValue();
                view.setLayoutParams(marginLayoutParams);
                return Unit.f64582a;
            case 4:
                C13641a c13641a = (C13641a) obj;
                SearchResultsEpoxyController searchResultsEpoxyController = ((Search2ResultsPageFragment) obj2).f50275i0;
                if (searchResultsEpoxyController != null) {
                    C19981l.m26522d(c13641a);
                    searchResultsEpoxyController.setPlaybackState(c13641a);
                }
                return Unit.f64582a;
            case 5:
                C15504K0 c15504k0 = (C15504K0) obj;
                int i11 = AccountSettingsSubscriptionActivity.f50478U0;
                AccountSettingsSubscriptionActivity accountSettingsSubscriptionActivity = (AccountSettingsSubscriptionActivity) obj2;
                accountSettingsSubscriptionActivity.m15649o0(true);
                C19981l.m26522d(c15504k0);
                accountSettingsSubscriptionActivity.m15658W(c15504k0);
                return Unit.f64582a;
            case 6:
                Integer num2 = (Integer) obj;
                int iIntValue = num2.intValue();
                int i12 = SDKLinkedAppsSettingsFragment.f50851b;
                Context context = ((SDKLinkedAppsSettingsFragment) obj2).getContext();
                if (context == null) {
                    return Unit.f64582a;
                }
                Toast.makeText(context, context.getResources().getQuantityString(R.plurals.revoke_permissions_selected_apps_feedback, iIntValue, num2), 0).show();
                return Unit.f64582a;
            case 7:
                return Boolean.valueOf(UserProfileStore.addProfile$lambda$6$lambda$5((UserProfile) obj2, (UserProfile) obj));
            case 8:
                C25549S DisposableEffect = (C25549S) obj;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                C13332c.m16938i(obj2, C10055G.m14318o(new Pair("name", "Artist Upcoming Concerts")));
                return new C19797h();
            default:
                return (C6543c) ((InterfaceC21222a) obj2).invoke();
        }
    }
}
