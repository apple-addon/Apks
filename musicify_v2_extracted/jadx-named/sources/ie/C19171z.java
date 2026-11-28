package ie;

import android.content.Context;
import android.util.Log;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import p452Ve.C7190F;
import p884te.ThreadFactoryC23327b;

/* JADX INFO: renamed from: ie.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19171z {

    /* JADX INFO: renamed from: e */
    public static C19171z f61403e;

    /* JADX INFO: renamed from: a */
    public final Context f61404a;

    /* JADX INFO: renamed from: b */
    public final ScheduledExecutorService f61405b;

    /* JADX INFO: renamed from: c */
    public ServiceConnectionC19165t f61406c = new ServiceConnectionC19165t(this);

    /* JADX INFO: renamed from: d */
    public int f61407d = 1;

    public C19171z(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f61405b = scheduledExecutorService;
        this.f61404a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C19171z m25392a(Context context) {
        try {
            if (f61403e == null) {
                f61403e = new C19171z(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new ThreadFactoryC23327b("MessengerIpcClient"))));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f61403e;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized C7190F m25393b(AbstractC19168w abstractC19168w) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                "Queueing ".concat(abstractC19168w.toString());
            }
            if (!this.f61406c.m25388d(abstractC19168w)) {
                ServiceConnectionC19165t serviceConnectionC19165t = new ServiceConnectionC19165t(this);
                this.f61406c = serviceConnectionC19165t;
                serviceConnectionC19165t.m25388d(abstractC19168w);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return abstractC19168w.f61400b.f24506a;
    }
}
