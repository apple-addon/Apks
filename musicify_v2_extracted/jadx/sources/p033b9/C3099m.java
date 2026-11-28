package p033b9;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import com.apple.android.music.R;
import com.apple.android.music.common.v0;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationNameFragment;
import com.apple.android.music.playback.queue.ItemListPlaybackQueueItemProvider;
import com.apple.android.music.player.C3882a;
import com.apple.android.music.profiles.GenericProfileFragment;
import com.apple.android.music.search.fragments.viewpager.Search2ResultsPageFragment;
import com.apple.android.music.search.fragments.viewpager.SearchResultsEpoxyController;
import com.apple.android.music.settings.activity.AccountSettingsSubscriptionActivity;
import com.apple.android.music.settings2.fragment.SDKLinkedAppsSettingsFragment;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.stores.UserProfileStore;
import com.apple.android.music.utils.K0;
import com.apple.android.music.utils.f1;
import com.google.android.material.tabs.c;
import kotlin.Pair;
import kotlin.Unit;
import p042bi.G;
import p221k8.C5191h;
import p308oi.a;
import p308oi.l;
import p506z0.InterfaceC7000t0;
import p506z0.S;

/* JADX INFO: renamed from: b9.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3099m implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35544b;

    public /* synthetic */ C3099m(Object obj, int i10) {
        this.f35543a = i10;
        this.f35544b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f35544b;
        switch (this.f35543a) {
            case 0:
                String it = (String) obj;
                kotlin.jvm.internal.l.g(it, "it");
                int i10 = ChildAccountCreationNameFragment.f43335e;
                ((InterfaceC7000t0) obj2).setValue(it);
                return Unit.f62964a;
            case 1:
                c cVar = (c) obj2;
                if (!cVar.f55180g) {
                    cVar.a();
                }
                return Unit.f62964a;
            case 2:
                return ((ItemListPlaybackQueueItemProvider) obj2).lambda$listenForEntityChangeNotifications$0((v0) obj);
            case 3:
                Integer num = (Integer) obj;
                GenericProfileFragment genericProfileFragment = (GenericProfileFragment) obj2;
                View view = genericProfileFragment.f47612d;
                if (view == null) {
                    kotlin.jvm.internal.l.m("classicalPrestoTooltipViewLayout");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = f1.d(genericProfileFragment.requireContext()) + num.intValue();
                view.setLayoutParams(marginLayoutParams);
                return Unit.f62964a;
            case 4:
                C3882a c3882a = (C3882a) obj;
                SearchResultsEpoxyController searchResultsEpoxyController = ((Search2ResultsPageFragment) obj2).f48910i0;
                if (searchResultsEpoxyController != null) {
                    kotlin.jvm.internal.l.d(c3882a);
                    searchResultsEpoxyController.setPlaybackState(c3882a);
                }
                return Unit.f62964a;
            case 5:
                K0 k10 = (K0) obj;
                int i11 = AccountSettingsSubscriptionActivity.f49111U0;
                AccountSettingsSubscriptionActivity accountSettingsSubscriptionActivity = (AccountSettingsSubscriptionActivity) obj2;
                accountSettingsSubscriptionActivity.o0(true);
                kotlin.jvm.internal.l.d(k10);
                accountSettingsSubscriptionActivity.W(k10);
                return Unit.f62964a;
            case 6:
                Integer num2 = (Integer) obj;
                int iIntValue = num2.intValue();
                int i12 = SDKLinkedAppsSettingsFragment.f49481b;
                Context context = ((SDKLinkedAppsSettingsFragment) obj2).getContext();
                if (context == null) {
                    return Unit.f62964a;
                }
                Toast.makeText(context, context.getResources().getQuantityString(R.plurals.revoke_permissions_selected_apps_feedback, iIntValue, num2), 0).show();
                return Unit.f62964a;
            case 7:
                return Boolean.valueOf(UserProfileStore.addProfile$lambda$6$lambda$5((UserProfile) obj2, (UserProfile) obj));
            case 8:
                S DisposableEffect = (S) obj;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                com.apple.android.music.metrics.c.i(obj2, G.o(new Pair("name", "Artist Upcoming Concerts")));
                return new C5191h();
            default:
                return (U0.c) ((a) obj2).invoke();
        }
    }
}
