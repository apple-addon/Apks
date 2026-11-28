package p064Ck;

import android.content.Context;
import android.content.Intent;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.StaticHtmlActivity;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.profiles2.ArtistFragment;
import com.apple.android.music.profiles2.ArtistInfoFragment;
import com.apple.android.music.radio3.RadioFragment;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import com.apple.android.music.social.fragments.SocialEditProfileOptionsFragment;
import com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import p170I.C2073Q;
import p212K.C3024k1;
import p292Nj.C4101g;
import p293O.C4239p;
import p323P8.C4588a;
import p344Q8.C4756a;
import p388Sa.EnumC5771H;
import p418U.C6509L;
import p558b0.C9639T1;
import p712ja.C19367B;
import p730k7.EnumC19685c;
import p730k7.InterfaceC19686d;
import p740l0.C20052b1;
import p740l0.C20052b1.b;
import p795oa.C21150f;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ck.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0687e0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2314a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2315b;

    public /* synthetic */ C0687e0(Object obj, int i10) {
        this.f2314a = i10;
        this.f2315b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        int i10 = 1;
        Object obj = this.f2315b;
        switch (this.f2314a) {
            case 0:
                return ((C6509L) obj).m8759j().mo8794a();
            case 1:
                C4239p c4239p = (C4239p) obj;
                return new Pair(c4239p.m6414c(), c4239p.f14347i.getValue());
            case 2:
                C4588a c4588a = (C4588a) obj;
                return new C4756a(c4588a.f15513a, c4588a.f15514b);
            case 3:
                ((InterfaceC21222a) obj).invoke();
                return Unit.f64582a;
            case 4:
                C9639T1 c9639t1 = (C9639T1) obj;
                return Boolean.valueOf(c9639t1 != null ? ((Boolean) new C3024k1(c9639t1, i10).invoke()).booleanValue() : false);
            case 5:
                int i11 = LibraryComposeContentFragment.f45610U;
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj;
                libraryComposeContentFragment.getLibraryViewModel().updatePullToRefreshState(true);
                boolean zCanLoadContent = libraryComposeContentFragment.canLoadContent();
                MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                MediaLibrary.MediaLibraryState mediaLibraryState = mediaLibraryM15114d0 != null ? ((C10503a) mediaLibraryM15114d0).f38372h : null;
                Objects.toString(mediaLibraryState);
                if (mediaLibraryState != MediaLibrary.MediaLibraryState.INITIALIZED && mediaLibraryState != MediaLibrary.MediaLibraryState.ERROR) {
                    i10 = 0;
                }
                if (!zCanLoadContent || i10 == 0) {
                    libraryComposeContentFragment.getLibraryViewModel().updatePullToRefreshState(false);
                } else {
                    libraryComposeContentFragment.m16650E1();
                }
                return Unit.f64582a;
            case 6:
                int i12 = InternalDebugSettingsFragment.f50743l0;
                InternalDebugSettingsViewModel internalDebugSettingsViewModelM19002v1 = ((InternalDebugSettingsFragment) obj).m19002v1();
                EnumC5771H enumC5771H = EnumC5771H.JINGLE_IP;
                C19367B c19367b = C19367B.f61946a;
                internalDebugSettingsViewModelM19002v1.showTextInputDialog(enumC5771H, (String) C19367B.m25674b().m25679d(C19367B.f61958m, ""));
                return Unit.f64582a;
            case 7:
                float f10 = SocialEditProfileOptionsFragment.f51412g;
                ((InterfaceC25623t0) obj).setValue(Boolean.FALSE);
                return Unit.f64582a;
            case 8:
                ProfileSetupStepFragment profileSetupStepFragment = (ProfileSetupStepFragment) obj;
                EnumC13331b.m16923v(profileSetupStepFragment.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "GetGDPRDetailsLink", null);
                Intent intent = new Intent(profileSetupStepFragment.requireContext(), (Class<?>) StaticHtmlActivity.class);
                intent.putExtra(profileSetupStepFragment.getString(R.string.INTENT_KEY_SETTINGS_DETAILPAGE_TYPE), profileSetupStepFragment.getString(R.string.INTENT_KEY_SETTINGS_DETAILPAGE_TYPE_PRIVACY));
                intent.putExtra("startEnterTransition", R.anim.activity_fade_in);
                intent.putExtra("startExitTransition", R.anim.activity_hold);
                intent.putExtra("finishEnterTransition", R.anim.activity_hold);
                intent.putExtra("finishExitTransition", R.anim.activity_fade_out);
                profileSetupStepFragment.startActivity(intent);
                return Unit.f64582a;
            case 9:
                C20052b1 c20052b1 = (C20052b1) obj;
                C4101g.m6221c(c20052b1.m6437f2(), null, null, c20052b1.new b(null), 3);
                return Boolean.TRUE;
            case 10:
                int i13 = ArtistFragment.f49161f;
                ArtistFragment artistFragment = (ArtistFragment) obj;
                Context context = artistFragment.getContext();
                if (context == null) {
                    return Unit.f64582a;
                }
                String strM17635u1 = artistFragment.m17635u1();
                if (strM17635u1 == null) {
                    return Unit.f64582a;
                }
                ((InterfaceC19686d) artistFragment.f49162a.getValue()).mo26272e(context, strM17635u1, EnumC19685c.BUTTON);
                return Unit.f64582a;
            case 11:
                C13332c.m16938i((ArtistInfoFragment) obj, null);
                return Unit.f64582a;
            case 12:
                int i14 = RadioFragment.f49574c;
                return new C21150f(new C2073Q((RadioFragment) obj, 13));
            default:
                ((InterfaceC21233l) obj).invoke("");
                return Unit.f64582a;
        }
    }
}
