package O;

import Gj.C1149a;
import O4.C1812w;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.C2853a;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.CollaboratorDetailsFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.MainContentActivity;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amskit.webcontainers.IView;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import p506z0.InterfaceC6996r0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14005b;

    public /* synthetic */ g1(Object obj, int i10) {
        this.f14004a = i10;
        this.f14005b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object objA;
        Object obj2 = this.f14005b;
        switch (this.f14004a) {
            case 0:
                m1 m1Var = (m1) obj2;
                return new U0.c(m1Var.c(m1Var.f14100k, ((U0.c) obj).f21743a, m1Var.f14099j));
            case 1:
                Objects.toString((p359r9.g) obj);
                CollaboratorDetailsFragment collaboratorDetailsFragment = (CollaboratorDetailsFragment) obj2;
                ManageCollabViewModel manageCollabViewModelD1 = collaboratorDetailsFragment.d1();
                Bundle bundle = new Bundle();
                bundle.putBoolean("leaveCollab", true);
                manageCollabViewModelD1.setResultBundle(bundle);
                ExtensionsKt.w(collaboratorDetailsFragment);
                return Unit.f62964a;
            case 2:
                ((InterfaceC6996r0) obj2).f(((Integer) obj).intValue());
                return Unit.f62964a;
            case 3:
                Integer num = (Integer) obj;
                PlaylistFragment playlistFragment = (PlaylistFragment) obj2;
                View view = playlistFragment.f38932c;
                if (view == null) {
                    kotlin.jvm.internal.l.m("collaborationToolbarTooltipViewLayout");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                playlistFragment.getContext();
                marginLayoutParams.topMargin = com.apple.android.music.utils.f1.d(playlistFragment.requireContext()) + num.intValue();
                view.setLayoutParams(marginLayoutParams);
                return Unit.f62964a;
            case 4:
                p252m1.A a10 = (p252m1.A) obj;
                int i10 = AlbumPageFragment.f39671k;
                ((p308oi.l) obj2).invoke(a10 != null ? C1149a.m(a10).N(a10, true) : null);
                return Unit.f62964a;
            case 5:
                return BaseActivityFragment.onViewCreated$lambda$2((BaseActivityFragment) obj2, (Boolean) obj);
            case 6:
                if (kotlin.jvm.internal.l.c((Boolean) obj, Boolean.TRUE)) {
                    ((MainContentActivity) obj2).Z();
                }
                return Unit.f62964a;
            case 7:
                Pair pair = (Pair) obj;
                Intent intent = (Intent) pair.component1();
                int iIntValue = ((Number) pair.component2()).intValue();
                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = (AccountSettingsSubscriptionFragment) obj2;
                if (iIntValue == 32) {
                    Bundle extras = intent.getExtras();
                    try {
                        objA = E1.M.g(accountSettingsSubscriptionFragment);
                    } catch (Throwable th2) {
                        objA = p020ai.r.a(th2);
                    }
                    boolean z10 = objA instanceof ai.q.a;
                    Object obj3 = objA;
                    if (z10) {
                        obj3 = null;
                    }
                    C1812w c1812w = (C1812w) obj3;
                    if (c1812w != null) {
                        accountSettingsSubscriptionFragment.showLoader(false);
                        M9.p.p(c1812w, R.id.settings_manage_subscription, extras, null, null, 12);
                    } else {
                        ActivityC2871t activity = accountSettingsSubscriptionFragment.getActivity();
                        if (activity != null && !activity.M().Q()) {
                            accountSettingsSubscriptionFragment.showLoader(false);
                            View viewFindViewById = activity.findViewById(R.id.main_content);
                            if (viewFindViewById != null) {
                                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment2 = new AccountSettingsSubscriptionFragment();
                                accountSettingsSubscriptionFragment2.setArguments(extras);
                                androidx.fragment.app.H hM = activity.M();
                                hM.getClass();
                                C2853a c2853a = new C2853a(hM);
                                c2853a.e(viewFindViewById.getId(), accountSettingsSubscriptionFragment2, null);
                                c2853a.c("DetailFragment");
                                c2853a.h(false);
                            }
                        }
                    }
                    break;
                } else {
                    ActivityC2871t activity2 = accountSettingsSubscriptionFragment.getActivity();
                    BaseActivity baseActivity = activity2 instanceof BaseActivity ? (BaseActivity) activity2 : null;
                    if (baseActivity != null) {
                        baseActivity.s0(intent, iIntValue);
                    } else {
                        accountSettingsSubscriptionFragment.startActivity(intent);
                    }
                }
                return Unit.f62964a;
            case 8:
                return Boolean.valueOf(UIKitView.bringSubviewToFront$lambda$20((IView) obj2, (UIKitView) obj));
            default:
                ((V0.M) obj).r(((Number) ((I.C0.d) obj2).f6585h.getValue()).floatValue());
                return Unit.f62964a;
        }
    }
}
