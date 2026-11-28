package p186ie;

import Ve.F;
import android.content.Context;
import android.util.Log;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import p403te.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static z f59835e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f59836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f59837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public t f59838c = new t(this);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f59839d = 1;

    public z(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f59837b = scheduledExecutorService;
        this.f59836a = context.getApplicationContext();
    }

    public static synchronized z a(Context context) {
        try {
            if (f59835e == null) {
                f59835e = new z(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new b("MessengerIpcClient"))));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f59835e;
    }

    public final synchronized F b(w wVar) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                "Queueing ".concat(wVar.toString());
            }
            if (!this.f59838c.d(wVar)) {
                t tVar = new t(this);
                this.f59838c = tVar;
                tVar.d(wVar);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return wVar.f59832b.f24187a;
    }
}
