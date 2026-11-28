package p293O;

import ai.C8540q;
import ai.C8541r;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C8990H;
import androidx.fragment.app.C9008a;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.CollaboratorDetailsFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.ManageCollabViewModel;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.MainContentActivity;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.settings.fragment.AccountSettingsSubscriptionFragment;
import com.apple.android.music.utils.C15557f1;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amskit.webcontainers.IView;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p149Gj.C1710a;
import p170I.C2046C0;
import p262M9.C3671p;
import p298O4.C4390w;
import p419U0.C6543c;
import p438V0.InterfaceC6967M;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21233l;
import p850r9.C22937g;
import p984z0.InterfaceC25617r0;

/* JADX INFO: renamed from: O.g1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4214g1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14180a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f14181b;

    public /* synthetic */ C4214g1(Object obj, int i10) {
        this.f14180a = i10;
        this.f14181b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object objM11033a;
        Object obj2 = this.f14181b;
        switch (this.f14180a) {
            case 0:
                C4232m1 c4232m1 = (C4232m1) obj2;
                return new C6543c(c4232m1.m6388c(c4232m1.f14278k, ((C6543c) obj).f22019a, c4232m1.f14277j));
            case 1:
                Objects.toString((C22937g) obj);
                CollaboratorDetailsFragment collaboratorDetailsFragment = (CollaboratorDetailsFragment) obj2;
                ManageCollabViewModel manageCollabViewModelM15464d1 = collaboratorDetailsFragment.m15464d1();
                Bundle bundle = new Bundle();
                bundle.putBoolean("leaveCollab", true);
                manageCollabViewModelM15464d1.setResultBundle(bundle);
                ExtensionsKt.m19317w(collaboratorDetailsFragment);
                return Unit.f64582a;
            case 2:
                ((InterfaceC25617r0) obj2).mo31949f(((Integer) obj).intValue());
                return Unit.f64582a;
            case 3:
                Integer num = (Integer) obj;
                PlaylistFragment playlistFragment = (PlaylistFragment) obj2;
                View view = playlistFragment.f40104c;
                if (view == null) {
                    C19981l.m26531m("collaborationToolbarTooltipViewLayout");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                playlistFragment.getContext();
                marginLayoutParams.topMargin = C15557f1.m19400d(playlistFragment.requireContext()) + num.intValue();
                view.setLayoutParams(marginLayoutParams);
                return Unit.f64582a;
            case 4:
                InterfaceC20458A interfaceC20458A = (InterfaceC20458A) obj;
                int i10 = AlbumPageFragment.f40849k;
                ((InterfaceC21233l) obj2).invoke(interfaceC20458A != null ? C1710a.m2899m(interfaceC20458A).mo26996N(interfaceC20458A, true) : null);
                return Unit.f64582a;
            case 5:
                return BaseActivityFragment.onViewCreated$lambda$2((BaseActivityFragment) obj2, (Boolean) obj);
            case 6:
                if (C19981l.m26521c((Boolean) obj, Boolean.TRUE)) {
                    ((MainContentActivity) obj2).m15635Z();
                }
                return Unit.f64582a;
            case 7:
                Pair pair = (Pair) obj;
                Intent intent = (Intent) pair.component1();
                int iIntValue = ((Number) pair.component2()).intValue();
                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = (AccountSettingsSubscriptionFragment) obj2;
                if (iIntValue == 32) {
                    Bundle extras = intent.getExtras();
                    try {
                        objM11033a = C0953M.m1666g(accountSettingsSubscriptionFragment);
                    } catch (Throwable th2) {
                        objM11033a = C8541r.m11033a(th2);
                    }
                    boolean z10 = objM11033a instanceof C8540q.a;
                    Object obj3 = objM11033a;
                    if (z10) {
                        obj3 = null;
                    }
                    C4390w c4390w = (C4390w) obj3;
                    if (c4390w != null) {
                        accountSettingsSubscriptionFragment.showLoader(false);
                        C3671p.m5699p(c4390w, R.id.settings_manage_subscription, extras, null, null, 12);
                    } else {
                        ActivityC9033t activity = accountSettingsSubscriptionFragment.getActivity();
                        if (activity != null && !activity.m12337M().m12166Q()) {
                            accountSettingsSubscriptionFragment.showLoader(false);
                            View viewFindViewById = activity.findViewById(R.id.main_content);
                            if (viewFindViewById != null) {
                                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment2 = new AccountSettingsSubscriptionFragment();
                                accountSettingsSubscriptionFragment2.setArguments(extras);
                                C8990H c8990hM12337M = activity.m12337M();
                                c8990hM12337M.getClass();
                                C9008a c9008a = new C9008a(c8990hM12337M);
                                c9008a.m12269e(viewFindViewById.getId(), accountSettingsSubscriptionFragment2, null);
                                c9008a.m12267c("DetailFragment");
                                c9008a.m12297h(false);
                            }
                        }
                    }
                    break;
                } else {
                    ActivityC9033t activity2 = accountSettingsSubscriptionFragment.getActivity();
                    BaseActivity baseActivity = activity2 instanceof BaseActivity ? (BaseActivity) activity2 : null;
                    if (baseActivity != null) {
                        baseActivity.m15653s0(intent, iIntValue);
                    } else {
                        accountSettingsSubscriptionFragment.startActivity(intent);
                    }
                }
                return Unit.f64582a;
            case 8:
                return Boolean.valueOf(UIKitView.bringSubviewToFront$lambda$20((IView) obj2, (UIKitView) obj));
            default:
                ((InterfaceC6967M) obj).mo9354r(((Number) ((C2046C0.d) obj2).f6649h.getValue()).floatValue());
                return Unit.f64582a;
        }
    }
}
