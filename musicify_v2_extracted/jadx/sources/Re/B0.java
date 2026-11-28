package Re;

import android.content.SharedPreferences;
import p283ne.C5538m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f17183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C2001x0 f17184e;

    public B0(C2001x0 c2001x0, long j10) {
        this.f17184e = c2001x0;
        C5538m.e("health_monitor");
        C5538m.b(j10 > 0);
        this.f17180a = "health_monitor:start";
        this.f17181b = "health_monitor:count";
        this.f17182c = "health_monitor:value";
        this.f17183d = j10;
    }

    public final void a() {
        C2001x0 c2001x0 = this.f17184e;
        c2001x0.g();
        c2001x0.f18141a.f17572H.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editorEdit = c2001x0.q().edit();
        editorEdit.remove(this.f17181b);
        editorEdit.remove(this.f17182c);
        editorEdit.putLong(this.f17180a, jCurrentTimeMillis);
        editorEdit.apply();
    }
}
