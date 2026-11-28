package androidx.preference;

import android.os.Handler;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: renamed from: androidx.preference.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9372d implements Preference.InterfaceC9359d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PreferenceGroup f33522a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C9371c f33523b;

    public C9372d(C9371c c9371c, PreferenceGroup preferenceGroup) {
        this.f33523b = c9371c;
        this.f33522a = preferenceGroup;
    }

    @Override // androidx.preference.Preference.InterfaceC9359d
    /* JADX INFO: renamed from: a */
    public final boolean mo13251a(Preference preference) {
        this.f33522a.f33456u0 = Log.LOG_LEVEL_OFF;
        C9371c c9371c = this.f33523b;
        Handler handler = c9371c.f33516h;
        C9371c.a aVar = c9371c.f33517i;
        handler.removeCallbacks(aVar);
        handler.post(aVar);
        return true;
    }
}
