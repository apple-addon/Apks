package O5;

import I3.Z;
import J4.C1434n;
import N5.C1670v;
import N5.X;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1434n f14772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X f14773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f14774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f14775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f14776e;

    public d(C1434n runnableScheduler, X x10) {
        l.g(runnableScheduler, "runnableScheduler");
        long millis = TimeUnit.MINUTES.toMillis(90L);
        this.f14772a = runnableScheduler;
        this.f14773b = x10;
        this.f14774c = millis;
        this.f14775d = new Object();
        this.f14776e = new LinkedHashMap();
    }

    public final void a(C1670v token) {
        Runnable runnable;
        l.g(token, "token");
        synchronized (this.f14775d) {
            runnable = (Runnable) this.f14776e.remove(token);
        }
        if (runnable != null) {
            this.f14772a.a(runnable);
        }
    }

    public final void b(C1670v token) {
        l.g(token, "token");
        Z z10 = new Z(this, 2, token);
        synchronized (this.f14775d) {
        }
        this.f14772a.b(z10, this.f14774c);
    }
}
