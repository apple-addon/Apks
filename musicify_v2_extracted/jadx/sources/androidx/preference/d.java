package androidx.preference;

import android.os.Handler;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Preference.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PreferenceGroup f33021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f33022b;

    public d(c cVar, PreferenceGroup preferenceGroup) {
        this.f33022b = cVar;
        this.f33021a = preferenceGroup;
    }

    @Override // androidx.preference.Preference.d
    public final boolean a(Preference preference) {
        this.f33021a.f32955u0 = Log.LOG_LEVEL_OFF;
        c cVar = this.f33022b;
        Handler handler = cVar.f33015h;
        c.a aVar = cVar.f33016i;
        handler.removeCallbacks(aVar);
        handler.post(aVar);
        return true;
    }
}
