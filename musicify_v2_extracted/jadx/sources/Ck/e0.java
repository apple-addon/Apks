package Ck;

import K.k1;
import Nj.C1699g;
import O.C1768p;
import android.content.Context;
import android.content.Intent;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.StaticHtmlActivity;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.LibraryComposeContentFragment;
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
import l0.b1.b;
import p024b0.T1;
import p233l0.b1;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2316b;

    public /* synthetic */ e0(Object obj, int i10) {
        this.f2315a = i10;
        this.f2316b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        int i10 = 1;
        Object obj = this.f2316b;
        switch (this.f2315a) {
            case 0:
                return ((U.L) obj).j().a();
            case 1:
                C1768p c1768p = (C1768p) obj;
                return new Pair(c1768p.c(), c1768p.f14168i.getValue());
            case 2:
                P8.a aVar = (P8.a) obj;
                return new Q8.a(aVar.f15324a, aVar.f15325b);
            case 3:
                ((p308oi.a) obj).invoke();
                return Unit.f62964a;
            case 4:
                T1 t9 = (T1) obj;
                return Boolean.valueOf(t9 != null ? ((Boolean) new k1(t9, i10).invoke()).booleanValue() : false);
            case 5:
                int i11 = LibraryComposeContentFragment.f44381U;
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj;
                libraryComposeContentFragment.getLibraryViewModel().updatePullToRefreshState(true);
                boolean zCanLoadContent = libraryComposeContentFragment.canLoadContent();
                MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                MediaLibrary.MediaLibraryState mediaLibraryState = mediaLibraryD0 != null ? ((com.apple.android.medialibrary.library.a) mediaLibraryD0).f37779h : null;
                Objects.toString(mediaLibraryState);
                if (mediaLibraryState != MediaLibrary.MediaLibraryState.INITIALIZED && mediaLibraryState != MediaLibrary.MediaLibraryState.ERROR) {
                    i10 = 0;
                }
                if (!zCanLoadContent || i10 == 0) {
                    libraryComposeContentFragment.getLibraryViewModel().updatePullToRefreshState(false);
                } else {
                    libraryComposeContentFragment.E1();
                }
                return Unit.f62964a;
            case 6:
                int i12 = InternalDebugSettingsFragment.f49374l0;
                InternalDebugSettingsViewModel internalDebugSettingsViewModelV1 = ((InternalDebugSettingsFragment) obj).v1();
                Sa.H h3 = Sa.H.JINGLE_IP;
                p202ja.B b10 = p202ja.B.f60375a;
                internalDebugSettingsViewModelV1.showTextInputDialog(h3, (String) p202ja.B.b().d(p202ja.B.f60386m, ""));
                return Unit.f62964a;
            case 7:
                float f10 = SocialEditProfileOptionsFragment.f50041g;
                ((InterfaceC7000t0) obj).setValue(Boolean.FALSE);
                return Unit.f62964a;
            case 8:
                ProfileSetupStepFragment profileSetupStepFragment = (ProfileSetupStepFragment) obj;
                com.apple.android.music.metrics.b.v(profileSetupStepFragment.requireContext(), ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "GetGDPRDetailsLink", null);
                Intent intent = new Intent(profileSetupStepFragment.requireContext(), (Class<?>) StaticHtmlActivity.class);
                intent.putExtra(profileSetupStepFragment.getString(R.string.INTENT_KEY_SETTINGS_DETAILPAGE_TYPE), profileSetupStepFragment.getString(R.string.INTENT_KEY_SETTINGS_DETAILPAGE_TYPE_PRIVACY));
                intent.putExtra("startEnterTransition", R.anim.activity_fade_in);
                intent.putExtra("startExitTransition", R.anim.activity_hold);
                intent.putExtra("finishEnterTransition", R.anim.activity_hold);
                intent.putExtra("finishExitTransition", R.anim.activity_fade_out);
                profileSetupStepFragment.startActivity(intent);
                return Unit.f62964a;
            case 9:
                b1 b1Var = (b1) obj;
                C1699g.c(b1Var.f2(), null, null, b1Var.new b(null), 3);
                return Boolean.TRUE;
            case 10:
                int i13 = ArtistFragment.f47871f;
                ArtistFragment artistFragment = (ArtistFragment) obj;
                Context context = artistFragment.getContext();
                if (context == null) {
                    return Unit.f62964a;
                }
                String strU1 = artistFragment.u1();
                if (strU1 == null) {
                    return Unit.f62964a;
                }
                ((p220k7.d) artistFragment.f47872a.getValue()).e(context, strU1, p220k7.c.BUTTON);
                return Unit.f62964a;
            case 11:
                com.apple.android.music.metrics.c.i((ArtistInfoFragment) obj, null);
                return Unit.f62964a;
            case 12:
                int i14 = RadioFragment.f48273c;
                return new p300oa.f(new I.Q((RadioFragment) obj, 13));
            default:
                ((p308oi.l) obj).invoke("");
                return Unit.f62964a;
        }
    }
}
