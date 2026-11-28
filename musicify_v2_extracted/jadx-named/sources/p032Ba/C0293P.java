package p032Ba;

import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.common.views.MenuItemC12124b0;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.android.music.playback.controller.MediaPlayerController;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import com.apple.android.music.settings2.fragment.AudioQualitySettingsFragment;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.apple.android.music.settings2.model.EnumC15099a;
import com.apple.mediaservices.amskit.idms.IdMSBagService;
import java.util.Iterator;
import kotlin.Unit;
import p089E1.C0953M;
import p262M9.C3671p;
import p507Y9.C7955f;
import p617e7.C18245a;
import p756m0.C20448q;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Ba.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0293P implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1024a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1025b;

    public /* synthetic */ C0293P(Object obj, int i10) {
        this.f1024a = i10;
        this.f1025b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f1025b;
        switch (this.f1024a) {
            case 0:
                C3671p.m5687d((Context) obj, R.id.action_internal_debug_settings, null, 6);
                return Unit.f64582a;
            case 1:
                C7955f c7955f = (C7955f) obj;
                c7955f.f27189e.restoreState();
                c7955f.f27187c.size();
                Iterator it = c7955f.f27187c.iterator();
                while (it.hasNext()) {
                    ((MediaPlayerController.Listener) it.next()).onPlayerStateRestored(c7955f);
                }
                return Unit.f64582a;
            case 2:
                return ((C20448q) obj).m26968j(false);
            case 3:
                ((InterfaceC21233l) obj).invoke(Boolean.TRUE);
                return Unit.f64582a;
            case 4:
                ((LibraryDetailsPageFragment) obj).onOptionsItemSelected(new MenuItemC12124b0(R.id.new_playlist));
                return Unit.f64582a;
            case 5:
                return BaseProfileEpoxyController.profilePageViewController_delegate$lambda$0((BaseProfileEpoxyController) obj);
            case 6:
                int i10 = AudioQualitySettingsFragment.f50690f;
                ((AudioQualitySettingsFragment) obj).m18997s1(EnumC15099a.DOWNLOAD);
                return Unit.f64582a;
            case 7:
                int i11 = SettingsFragment.f50859Y;
                SettingsFragment settingsFragment = (SettingsFragment) obj;
                C3671p.m5699p(C0953M.m1666g(settingsFragment), R.id.settings_diagnostics, null, settingsFragment.f50872d, null, 10);
                return Unit.f64582a;
            default:
                ((C18245a) obj).getClass();
                return IdMSBagService.Environment.Production;
        }
    }
}
