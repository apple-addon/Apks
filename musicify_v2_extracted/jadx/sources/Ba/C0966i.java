package Ba;

import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.AlbumFragment;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.views.MenuItemC3531b0;
import com.apple.android.music.data.emoji.db.EmojiDatabase_Impl;
import com.apple.android.music.replayinapp.MilestoneFullScreenFragment;
import com.apple.android.music.settings2.fragment.RestrictionsSettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import com.apple.android.music.utils.K0;
import kotlin.Unit;
import p233l0.b1;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Ba.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0966i implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1135b;

    public /* synthetic */ C0966i(Object obj, int i10) {
        this.f1134a = i10;
        this.f1135b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f1135b;
        switch (this.f1134a) {
            case 0:
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) obj;
                interfaceC7000t0.setValue(Boolean.valueOf(!((Boolean) interfaceC7000t0.getValue()).booleanValue()));
                return Unit.f62964a;
            case 1:
                return BaseCollectionViewModel.result_delegate$lambda$5((BaseCollectionViewModel) obj);
            case 2:
                ((AlbumFragment) obj).onOptionsItemSelected(new MenuItemC3531b0(R.id.action_more));
                return Unit.f62964a;
            case 3:
                ComponentCallbacksC2867o componentCallbacksC2867oRequireParentFragment = ((com.apple.android.music.common.views.Q) obj).requireParentFragment().requireParentFragment();
                kotlin.jvm.internal.l.f(componentCallbacksC2867oRequireParentFragment, "requireParentFragment(...)");
                return componentCallbacksC2867oRequireParentFragment;
            case 4:
                return EmojiDatabase_Impl._emojiGroupDao$lambda$0((EmojiDatabase_Impl) obj);
            case 5:
                int i10 = RestrictionsSettingsFragment.f49467e;
                ActivityC2871t activity = ((RestrictionsSettingsFragment) obj).getActivity();
                BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                if (baseActivity != null) {
                    baseActivity.q0(new K0("korAgeVerificationUrl"));
                }
                return Unit.f62964a;
            case 6:
                int i11 = SocialProfileFragment.f50066g;
                SocialProfileFragment socialProfileFragment = (SocialProfileFragment) obj;
                Yb.f.dismissModalBottomSheet$default(socialProfileFragment, null, 1, null);
                socialProfileFragment.t1().unblockProfile();
                return Unit.f62964a;
            case 7:
                return A.b.e("loadUserProfile() failed: ", ((IllegalStateException) obj).getMessage());
            case 8:
                ((b1) obj).f63155U.w(p251m0.L.Selection);
                return Unit.f62964a;
            case 9:
                return ((p251m0.q) obj).f64740a.d();
            default:
                int i12 = MilestoneFullScreenFragment.f48385c;
                ((MilestoneFullScreenFragment) obj).dismissAlertDialog();
                return Unit.f62964a;
        }
    }
}
