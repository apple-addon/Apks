package p299O5;

import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C19981l;
import p174I3.RunnableC2205Z;
import p196J4.C2746n;
import p279N5.C3868X;
import p279N5.C3908v;

/* JADX INFO: renamed from: O5.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4397d {

    /* JADX INFO: renamed from: a */
    public final C2746n f14961a;

    /* JADX INFO: renamed from: b */
    public final C3868X f14962b;

    /* JADX INFO: renamed from: c */
    public final long f14963c;

    /* JADX INFO: renamed from: d */
    public final Object f14964d;

    /* JADX INFO: renamed from: e */
    public final LinkedHashMap f14965e;

    public C4397d(C2746n runnableScheduler, C3868X c3868x) {
        C19981l.m26525g(runnableScheduler, "runnableScheduler");
        long millis = TimeUnit.MINUTES.toMillis(90L);
        this.f14961a = runnableScheduler;
        this.f14962b = c3868x;
        this.f14963c = millis;
        this.f14964d = new Object();
        this.f14965e = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: a */
    public final void m6727a(C3908v token) {
        Runnable runnable;
        C19981l.m26525g(token, "token");
        synchronized (this.f14964d) {
            runnable = (Runnable) this.f14965e.remove(token);
        }
        if (runnable != null) {
            this.f14961a.m4519a(runnable);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m6728b(C3908v token) {
        C19981l.m26525g(token, "token");
        RunnableC2205Z runnableC2205Z = new RunnableC2205Z(this, 2, token);
        synchronized (this.f14964d) {
        }
        this.f14961a.m4520b(runnableC2205Z, this.f14963c);
    }
}
