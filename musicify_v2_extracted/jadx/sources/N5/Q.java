package N5;

import K.p1;
import U5.C2432f;
import Vb.C2590s;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import androidx.fragment.app.ActivityC2871t;
import androidx.work.impl.WorkDatabase_Impl;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.listennow.ListenNowFragment;
import com.apple.android.music.listennow.ListenNowFragment.c;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.profiles.CuratorLabelFragment;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.social.viewmodel.ProfileEditViewModel;
import com.apple.android.music.utils.C4153i;
import kotlin.Unit;
import p466x0.G0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Q implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12992b;

    public /* synthetic */ Q(Object obj, int i10) {
        this.f12991a = i10;
        this.f12992b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f12992b;
        switch (this.f12991a) {
            case 0:
                return new C2432f((WorkDatabase_Impl) obj);
            case 1:
                p1 p1Var = (p1) obj;
                return Boolean.valueOf(p1Var.f9763e.p() > 0 && p1Var.f9763e.p() != Integer.MAX_VALUE);
            case 2:
                return Float.valueOf(((C2590s) obj).f24052a);
            case 3:
                int i10 = LibraryComposeContentFragment.f44381U;
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj;
                libraryComposeContentFragment.scrollToTop();
                libraryComposeContentFragment.getLibraryViewModel().notifyModeChanged(false, false, false, true);
                return Unit.f62964a;
            case 4:
                BannerTargetLocation bannerTargetLocation = ListenNowFragment.f45070d0;
                return ((ListenNowFragment) obj).new c();
            case 5:
                ((CuratorLabelFragment) obj).reload();
                return Unit.f62964a;
            case 6:
                int i11 = AccountSettingsFragment.f49250U;
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) obj;
                ActivityC2871t activity = accountSettingsFragment.getActivity();
                BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                if (baseActivity != null) {
                    if (C4153i.v(baseActivity)) {
                        M9.p.p(E1.M.g(accountSettingsFragment), R.id.amplify_redeem_code_fragment, null, accountSettingsFragment.f49257b, null, 10);
                    } else {
                        Nj.K.k(baseActivity, null);
                    }
                }
                return Unit.f62964a;
            case 7:
                return ProfileEditViewModel.getImageAsByteArray$lambda$28$lambda$27((Uri) obj);
            case 8:
                Context context = (Context) obj;
                SharedPreferences sharedPreferences = context.getSharedPreferences(W4.f.a(context), 0);
                kotlin.jvm.internal.l.f(sharedPreferences, "getDefaultSharedPreferences(...)");
                return sharedPreferences;
            case 9:
                return new O1.f(O1.q.m(G0.f82516f, G0.f82517g, ((G0.b) obj).invoke()));
            default:
                int i12 = ReplayInAppFragment.f48404e;
                ((ReplayInAppFragment) obj).dismissAlertDialog();
                return Unit.f62964a;
        }
    }
}
