package p032Ba;

import android.media.AudioManager;
import com.apple.android.music.R;
import com.apple.android.music.player2.FullScreenVideoActivity;
import com.apple.android.music.radio2.RadioViewModel;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.google.android.exoplayer2.util.MimeTypes;
import dk.AbstractC18182j;
import dk.C18180h;
import dk.InterfaceC18177e;
import fk.C18536Z;
import java.io.File;
import kotlin.Unit;
import la.C20215a;
import p064Ck.C0720v;
import p089E1.C0953M;
import p135G5.C1551g;
import p204Jc.C2859a;
import p212K.C2994a1;
import p212K.C3048s1;
import p212K.InterfaceC2989Y0;
import p215K2.InterfaceC3125i;
import p262M9.C3671p;
import p296O2.AbstractC4310e;
import p389Sb.C5948S0;
import p418U.C6509L;
import p520Z2.C8128j0;
import p740l0.C20101t;
import p786o1.C21004i;
import p803oi.InterfaceC21222a;
import p920w0.InterfaceC23960N4;
import p984z0.C25532J;

/* JADX INFO: renamed from: Ba.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0287J implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1010a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1011b;

    public /* synthetic */ C0287J(Object obj, int i10) {
        this.f1010a = i10;
        this.f1011b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        InterfaceC3125i<AbstractC4310e> interfaceC3125i;
        switch (this.f1010a) {
            case 0:
                return Integer.valueOf(((C6509L) this.f1011b).m8757h());
            case 1:
                return Boolean.valueOf(C1551g.m2659e((C1551g) this.f1011b));
            case 2:
                C25532J c25532j = C2994a1.f9689a;
                C3048s1 c3048s1 = (C3048s1) this.f1011b;
                InterfaceC2989Y0 interfaceC2989Y0 = (InterfaceC2989Y0) C21004i.m27763a(c3048s1, c25532j);
                c3048s1.f9908c0 = interfaceC2989Y0;
                c3048s1.f9909d0 = interfaceC2989Y0 != null ? interfaceC2989Y0.mo4814a() : null;
                return Unit.f64582a;
            case 3:
                ((C5948S0) this.f1011b).m8362d();
                return Unit.f64582a;
            case 4:
                C8128j0 c8128j0 = (C8128j0) this.f1011b;
                c8128j0.getClass();
                synchronized (C8128j0.f28170d) {
                    try {
                        interfaceC3125i = C8128j0.f28172f;
                        if (interfaceC3125i == null) {
                            File fileM4706d = C2859a.m4706d(c8128j0.f28174a, "GlanceAppWidgetManager");
                            File file = fileM4706d.exists() ? fileM4706d : null;
                            if (file != null) {
                                file.delete();
                            }
                            interfaceC3125i = (InterfaceC3125i) C8128j0.f28171e.m5777a(c8128j0.f28174a, C8128j0.a.f28177a[0]);
                            C8128j0.f28172f = interfaceC3125i;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return interfaceC3125i;
            case 5:
                FullScreenVideoActivity fullScreenVideoActivity = (FullScreenVideoActivity) this.f1011b;
                Object systemService = fullScreenVideoActivity.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
                AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
                if (audioManager != null) {
                    audioManager.adjustStreamVolume(3, 101, 1);
                    fullScreenVideoActivity.m17533T(audioManager);
                }
                fullScreenVideoActivity.m17534U().resetFadePlayerControlsJob();
                return Unit.f64582a;
            case 6:
                return RadioViewModel.mInternalGroupingsLiveResult_delegate$lambda$6((RadioViewModel) this.f1011b);
            case 7:
                int i10 = SettingsFragment.f50859Y;
                SettingsFragment settingsFragment = (SettingsFragment) this.f1011b;
                C3671p.m5699p(C0953M.m1666g(settingsFragment), R.id.settings_crossfade, null, settingsFragment.f50872d, null, 10);
                return Unit.f64582a;
            case 8:
                return C18180h.m24206c("kotlin.Unit", AbstractC18182j.d.f58491a, new InterfaceC18177e[0], new C0720v((C18536Z) this.f1011b, 7));
            case 9:
                ((InterfaceC21222a) this.f1011b).invoke();
                return Unit.f64582a;
            case 10:
                ((C20101t) this.f1011b).f64997Y.m28112d(true);
                return Boolean.TRUE;
            case 11:
                return C20215a.m26706e((C20215a) this.f1011b);
            default:
                ((InterfaceC23960N4) this.f1011b).dismiss();
                return Boolean.TRUE;
        }
    }
}
