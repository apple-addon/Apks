package Ba;

import Ck.C1036v;
import K.Y0;
import K.a1;
import K.s1;
import K2.InterfaceC1581i;
import Sb.S0;
import Z2.C2761j0;
import android.media.AudioManager;
import com.apple.android.music.R;
import com.apple.android.music.player2.FullScreenVideoActivity;
import com.apple.android.music.radio2.RadioViewModel;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.File;
import kotlin.Unit;
import p233l0.C5305t;
import p242la.C5319a;
import p291o1.C5567i;
import p446w0.N4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class J implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1029b;

    public /* synthetic */ J(Object obj, int i10) {
        this.f1028a = i10;
        this.f1029b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        InterfaceC1581i<O2.e> interfaceC1581i;
        switch (this.f1028a) {
            case 0:
                return Integer.valueOf(((U.L) this.f1029b).h());
            case 1:
                return Boolean.valueOf(G5.g.e((G5.g) this.f1029b));
            case 2:
                p506z0.J j10 = a1.f9577a;
                s1 s1Var = (s1) this.f1029b;
                Y0 y10 = (Y0) C5567i.a(s1Var, j10);
                s1Var.f9796c0 = y10;
                s1Var.f9797d0 = y10 != null ? y10.a() : null;
                return Unit.f62964a;
            case 3:
                ((S0) this.f1029b).d();
                return Unit.f62964a;
            case 4:
                C2761j0 c2761j0 = (C2761j0) this.f1029b;
                c2761j0.getClass();
                synchronized (C2761j0.f27778d) {
                    try {
                        interfaceC1581i = C2761j0.f27780f;
                        if (interfaceC1581i == null) {
                            File fileD = Jc.a.d(c2761j0.f27782a, "GlanceAppWidgetManager");
                            File file = fileD.exists() ? fileD : null;
                            if (file != null) {
                                file.delete();
                            }
                            interfaceC1581i = (InterfaceC1581i) C2761j0.f27779e.a(c2761j0.f27782a, C2761j0.a.f27785a[0]);
                            C2761j0.f27780f = interfaceC1581i;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return interfaceC1581i;
            case 5:
                FullScreenVideoActivity fullScreenVideoActivity = (FullScreenVideoActivity) this.f1029b;
                Object systemService = fullScreenVideoActivity.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
                AudioManager audioManager = systemService instanceof AudioManager ? (AudioManager) systemService : null;
                if (audioManager != null) {
                    audioManager.adjustStreamVolume(3, 101, 1);
                    fullScreenVideoActivity.T(audioManager);
                }
                fullScreenVideoActivity.U().resetFadePlayerControlsJob();
                return Unit.f62964a;
            case 6:
                return RadioViewModel.mInternalGroupingsLiveResult_delegate$lambda$6((RadioViewModel) this.f1029b);
            case 7:
                int i10 = SettingsFragment.f49489Y;
                SettingsFragment settingsFragment = (SettingsFragment) this.f1029b;
                M9.p.p(E1.M.g(settingsFragment), R.id.settings_crossfade, null, settingsFragment.f49502d, null, 10);
                return Unit.f62964a;
            case 8:
                return p088dk.h.c("kotlin.Unit", dk.j.d.f56979a, new p088dk.e[0], new C1036v((fk.Z) this.f1029b, 7));
            case 9:
                ((p308oi.a) this.f1029b).invoke();
                return Unit.f62964a;
            case 10:
                ((C5305t) this.f1029b).f63374Y.d(true);
                return Boolean.TRUE;
            case 11:
                return C5319a.e((C5319a) this.f1029b);
            default:
                ((N4) this.f1029b).dismiss();
                return Boolean.TRUE;
        }
    }
}
