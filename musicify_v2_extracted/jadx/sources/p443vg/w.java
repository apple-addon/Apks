package p443vg;

import android.util.Log;
import java.util.Map;
import p481xg.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f77858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Throwable f77859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f77860c;

    public /* synthetic */ w(z zVar, Throwable th2, Map map) {
        this.f77858a = zVar;
        this.f77859b = th2;
        this.f77860c = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u uVar = this.f77858a.f77872h;
        Thread threadCurrentThread = Thread.currentThread();
        uVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        D d10 = uVar.f77850n;
        if (d10 == null || !d10.f77756e.get()) {
            long j10 = jCurrentTimeMillis / 1000;
            String strE = uVar.e();
            if (strE == null) {
                return;
            }
            c cVar = new c(strE, j10, this.f77860c);
            S s10 = uVar.f77849m;
            s10.getClass();
            Log.isLoggable("FirebaseCrashlytics", 2);
            s10.e(this.f77859b, threadCurrentThread, "error", cVar, false);
        }
    }
}
