package vg;

import android.util.Log;
import java.util.Map;
import p957xg.C25122c;

/* JADX INFO: renamed from: vg.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC23804w implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23807z f79621a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Throwable f79622b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Map f79623c;

    public /* synthetic */ RunnableC23804w(C23807z c23807z, Throwable th2, Map map) {
        this.f79621a = c23807z;
        this.f79622b = th2;
        this.f79623c = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C23802u c23802u = this.f79621a.f79635h;
        Thread threadCurrentThread = Thread.currentThread();
        c23802u.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C23766D c23766d = c23802u.f79613n;
        if (c23766d == null || !c23766d.f79518e.get()) {
            long j10 = jCurrentTimeMillis / 1000;
            String strM30165e = c23802u.m30165e();
            if (strM30165e == null) {
                return;
            }
            C25122c c25122c = new C25122c(strM30165e, j10, this.f79623c);
            C23780S c23780s = c23802u.f79612m;
            c23780s.getClass();
            Log.isLoggable("FirebaseCrashlytics", 2);
            c23780s.m30143e(this.f79622b, threadCurrentThread, "error", c25122c, false);
        }
    }
}
