package J3;

import C3.C1004w;
import Z3.C2803k;
import Z3.InterfaceC2806n;
import android.content.Context;
import android.view.View;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.settings2.model.SettingsViewModel;
import com.google.android.gms.internal.cast.AbstractC4526v6;
import java.lang.reflect.Constructor;

/* JADX INFO: renamed from: J3.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1362t implements C1004w.a, C2803k.a.InterfaceC0312a, Dh.h, com.apple.android.music.settings.fragment.p.a {
    public static int c(int i10, int i11, int i12) {
        return AbstractC4526v6.b(i10) + i11 + i12;
    }

    public static String d(SettingsViewModel settingsViewModel, int i10, String str) {
        String string = settingsViewModel.getApplication().getApplicationContext().getString(i10);
        kotlin.jvm.internal.l.f(string, str);
        return string;
    }

    @Override // Z3.C2803k.a.InterfaceC0312a
    public Constructor a() {
        return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(InterfaceC2806n.class).getConstructor(new Class[0]);
    }

    @Override // com.apple.android.music.settings.fragment.p.a
    public void b(View view, boolean z10) {
        if (z10) {
            Context context = view.getContext();
            kotlin.jvm.internal.l.f(context, "getContext(...)");
            M9.p.d(context, R.id.action_settings, null, 6);
        }
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }

    @Override // Dh.h
    public boolean test(Object obj) {
        p144gc.d dVarD = p144gc.d.d();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        dVarD.getClass();
        if (!p144gc.d.f(contextA)) {
            return false;
        }
        if (MediaPlaybackPreferences.getInstance().getUseCellularData(AppleMusicApplication.a.a())) {
            return true;
        }
        p144gc.d.d().getClass();
        return p144gc.d.g();
    }
}
