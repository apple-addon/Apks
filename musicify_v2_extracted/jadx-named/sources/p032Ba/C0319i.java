package p032Ba;

import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.AlbumFragment;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.views.C12101Q;
import com.apple.android.music.common.views.MenuItemC12124b0;
import com.apple.android.music.data.emoji.p584db.EmojiDatabase_Impl;
import com.apple.android.music.replayinapp.MilestoneFullScreenFragment;
import com.apple.android.music.settings2.fragment.RestrictionsSettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import com.apple.android.music.utils.C15504K0;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p508Yb.AbstractC7972f;
import p740l0.C20052b1;
import p756m0.C20448q;
import p756m0.EnumC20431L;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ba.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0319i implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1116a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1117b;

    public /* synthetic */ C0319i(Object obj, int i10) {
        this.f1116a = i10;
        this.f1117b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f1117b;
        switch (this.f1116a) {
            case 0:
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) obj;
                interfaceC25623t0.setValue(Boolean.valueOf(!((Boolean) interfaceC25623t0.getValue()).booleanValue()));
                return Unit.f64582a;
            case 1:
                return BaseCollectionViewModel.result_delegate$lambda$5((BaseCollectionViewModel) obj);
            case 2:
                ((AlbumFragment) obj).onOptionsItemSelected(new MenuItemC12124b0(R.id.action_more));
                return Unit.f64582a;
            case 3:
                ComponentCallbacksC9028o componentCallbacksC9028oRequireParentFragment = ((C12101Q) obj).requireParentFragment().requireParentFragment();
                C19981l.m26524f(componentCallbacksC9028oRequireParentFragment, "requireParentFragment(...)");
                return componentCallbacksC9028oRequireParentFragment;
            case 4:
                return EmojiDatabase_Impl._emojiGroupDao$lambda$0((EmojiDatabase_Impl) obj);
            case 5:
                int i10 = RestrictionsSettingsFragment.f50837e;
                ActivityC9033t activity = ((RestrictionsSettingsFragment) obj).getActivity();
                BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
                if (baseActivity != null) {
                    baseActivity.mo15651q0(new C15504K0("korAgeVerificationUrl"));
                }
                return Unit.f64582a;
            case 6:
                int i11 = SocialProfileFragment.f51437g;
                SocialProfileFragment socialProfileFragment = (SocialProfileFragment) obj;
                AbstractC7972f.dismissModalBottomSheet$default(socialProfileFragment, null, 1, null);
                socialProfileFragment.m19142t1().unblockProfile();
                return Unit.f64582a;
            case 7:
                return C0001b.m5e("loadUserProfile() failed: ", ((IllegalStateException) obj).getMessage());
            case 8:
                ((C20052b1) obj).f64776U.m26981w(EnumC20431L.Selection);
                return Unit.f64582a;
            case 9:
                return ((C20448q) obj).f66388a.m26627d();
            default:
                int i12 = MilestoneFullScreenFragment.f49743c;
                ((MilestoneFullScreenFragment) obj).dismissAlertDialog();
                return Unit.f64582a;
        }
    }
}
