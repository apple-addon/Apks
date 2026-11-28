package p279N5;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import androidx.fragment.app.ActivityC9033t;
import androidx.work.impl.WorkDatabase_Impl;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.listennow.ListenNowFragment;
import com.apple.android.music.listennow.ListenNowFragment.C13124c;
import com.apple.android.music.model.notifications.BannerTargetLocation;
import com.apple.android.music.profiles.CuratorLabelFragment;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.social.viewmodel.ProfileEditViewModel;
import com.apple.android.music.utils.C15564i;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p212K.C3039p1;
import p262M9.C3671p;
import p292Nj.C4060K;
import p295O1.C4292f;
import p295O1.C4303q;
import p424U5.C6645f;
import p449Vb.C7157s;
import p462W4.C7413f;
import p803oi.InterfaceC21222a;
import p941x0.C24777G0;

/* JADX INFO: renamed from: N5.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3862Q implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13154a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f13155b;

    public /* synthetic */ C3862Q(Object obj, int i10) {
        this.f13154a = i10;
        this.f13155b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f13155b;
        switch (this.f13154a) {
            case 0:
                return new C6645f((WorkDatabase_Impl) obj);
            case 1:
                C3039p1 c3039p1 = (C3039p1) obj;
                return Boolean.valueOf(c3039p1.f9875e.mo31950p() > 0 && c3039p1.f9875e.mo31950p() != Integer.MAX_VALUE);
            case 2:
                return Float.valueOf(((C7157s) obj).f24368a);
            case 3:
                int i10 = LibraryComposeContentFragment.f45610U;
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj;
                libraryComposeContentFragment.scrollToTop();
                libraryComposeContentFragment.getLibraryViewModel().notifyModeChanged(false, false, false, true);
                return Unit.f64582a;
            case 4:
                BannerTargetLocation bannerTargetLocation = ListenNowFragment.f46303d0;
                return ((ListenNowFragment) obj).new C13124c();
            case 5:
                ((CuratorLabelFragment) obj).reload();
                return Unit.f64582a;
            case 6:
                int i11 = AccountSettingsFragment.f50618U;
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) obj;
                ActivityC9033t activity = accountSettingsFragment.getActivity();
                BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                if (baseActivity != null) {
                    if (C15564i.m19439v(baseActivity)) {
                        C3671p.m5699p(C0953M.m1666g(accountSettingsFragment), R.id.amplify_redeem_code_fragment, null, accountSettingsFragment.f50625b, null, 10);
                    } else {
                        C4060K.m6159k(baseActivity, null);
                    }
                }
                return Unit.f64582a;
            case 7:
                return ProfileEditViewModel.getImageAsByteArray$lambda$28$lambda$27((Uri) obj);
            case 8:
                Context context = (Context) obj;
                SharedPreferences sharedPreferences = context.getSharedPreferences(C7413f.m9853a(context), 0);
                C19981l.m26524f(sharedPreferences, "getDefaultSharedPreferences(...)");
                return sharedPreferences;
            case 9:
                return new C4292f(C4303q.m6514m(C24777G0.f84361f, C24777G0.f84362g, ((C24777G0.b) obj).invoke()));
            default:
                int i12 = ReplayInAppFragment.f49762e;
                ((ReplayInAppFragment) obj).dismissAlertDialog();
                return Unit.f64582a;
        }
    }
}
