package Ba;

import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.common.views.MenuItemC3531b0;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import com.apple.android.music.settings2.fragment.AudioQualitySettingsFragment;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.apple.mediaservices.amskit.idms.IdMSBagService;
import java.util.Iterator;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class P implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1043b;

    public /* synthetic */ P(Object obj, int i10) {
        this.f1042a = i10;
        this.f1043b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f1043b;
        switch (this.f1042a) {
            case 0:
                M9.p.d((Context) obj, R.id.action_internal_debug_settings, null, 6);
                return Unit.f62964a;
            case 1:
                Y9.f fVar = (Y9.f) obj;
                fVar.f26824e.restoreState();
                fVar.f26822c.size();
                Iterator it = fVar.f26822c.iterator();
                while (it.hasNext()) {
                    ((MediaPlayerController.Listener) it.next()).onPlayerStateRestored(fVar);
                }
                return Unit.f62964a;
            case 2:
                return ((p251m0.q) obj).j(false);
            case 3:
                ((p308oi.l) obj).invoke(Boolean.TRUE);
                return Unit.f62964a;
            case 4:
                ((LibraryDetailsPageFragment) obj).onOptionsItemSelected(new MenuItemC3531b0(R.id.new_playlist));
                return Unit.f62964a;
            case 5:
                return BaseProfileEpoxyController.profilePageViewController_delegate$lambda$0((BaseProfileEpoxyController) obj);
            case 6:
                int i10 = AudioQualitySettingsFragment.f49321f;
                ((AudioQualitySettingsFragment) obj).s1(com.apple.android.music.settings2.model.a.DOWNLOAD);
                return Unit.f62964a;
            case 7:
                int i11 = SettingsFragment.f49489Y;
                SettingsFragment settingsFragment = (SettingsFragment) obj;
                M9.p.p(E1.M.g(settingsFragment), R.id.settings_diagnostics, null, settingsFragment.f49502d, null, 10);
                return Unit.f62964a;
            default:
                ((p097e7.a) obj).getClass();
                return IdMSBagService.Environment.Production;
        }
    }
}
