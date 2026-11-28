package p371Re;

import android.content.SharedPreferences;
import ne.C20856m;

/* JADX INFO: renamed from: Re.B0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5119B0 {

    /* JADX INFO: renamed from: a */
    public final String f17399a;

    /* JADX INFO: renamed from: b */
    public final String f17400b;

    /* JADX INFO: renamed from: c */
    public final String f17401c;

    /* JADX INFO: renamed from: d */
    public final long f17402d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C5381x0 f17403e;

    public C5119B0(C5381x0 c5381x0, long j10) {
        this.f17403e = c5381x0;
        C20856m.m27424e("health_monitor");
        C20856m.m27421b(j10 > 0);
        this.f17399a = "health_monitor:start";
        this.f17400b = "health_monitor:count";
        this.f17401c = "health_monitor:value";
        this.f17402d = j10;
    }

    /* JADX INFO: renamed from: a */
    public final void m7416a() {
        C5381x0 c5381x0 = this.f17403e;
        c5381x0.mo7517g();
        c5381x0.f18376a.f17800H.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editorEdit = c5381x0.m7989q().edit();
        editorEdit.remove(this.f17400b);
        editorEdit.remove(this.f17401c);
        editorEdit.putLong(this.f17399a, jCurrentTimeMillis);
        editorEdit.apply();
    }
}
