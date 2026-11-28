package p195J3;

import android.content.Context;
import android.view.View;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.settings.fragment.C14809p;
import com.apple.android.music.settings2.model.SettingsViewModel;
import com.google.android.gms.internal.cast.AbstractC16894v6;
import java.lang.reflect.Constructor;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0876h;
import p262M9.C3671p;
import p521Z3.C8197k;
import p521Z3.InterfaceC8200n;
import p658gc.C18715d;

/* JADX INFO: renamed from: J3.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2525t implements C0549w.a, C8197k.a.InterfaceC26078a, InterfaceC0876h, C14809p.a {
    /* JADX INFO: renamed from: c */
    public static int m4032c(int i10, int i11, int i12) {
        return AbstractC16894v6.m20712b(i10) + i11 + i12;
    }

    /* JADX INFO: renamed from: d */
    public static String m4033d(SettingsViewModel settingsViewModel, int i10, String str) {
        String string = settingsViewModel.getApplication().getApplicationContext().getString(i10);
        C19981l.m26524f(string, str);
        return string;
    }

    @Override // p521Z3.C8197k.a.InterfaceC26078a
    /* JADX INFO: renamed from: a */
    public Constructor mo4030a() {
        return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(InterfaceC8200n.class).getConstructor(new Class[0]);
    }

    @Override // com.apple.android.music.settings.fragment.C14809p.a
    /* JADX INFO: renamed from: b */
    public void mo4034b(View view, boolean z10) {
        if (z10) {
            Context context = view.getContext();
            C19981l.m26524f(context, "getContext(...)");
            C3671p.m5687d(context, R.id.action_settings, null, 6);
        }
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }

    @Override // p083Dh.InterfaceC0876h
    public boolean test(Object obj) {
        C18715d c18715dM24829d = C18715d.m24829d();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        c18715dM24829d.getClass();
        if (!C18715d.m24831f(contextM15193a)) {
            return false;
        }
        if (MediaPlaybackPreferences.getInstance().getUseCellularData(AppleMusicApplication.C10541a.m15193a())) {
            return true;
        }
        C18715d.m24829d().getClass();
        return C18715d.m24832g();
    }
}
