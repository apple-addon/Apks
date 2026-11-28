package p935wg;

import android.util.Log;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.C19981l;
import p452Ve.C7204n;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: wg.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24705i {

    /* JADX INFO: renamed from: d */
    public static final a f84181d = new a();

    /* JADX INFO: renamed from: a */
    public final ExecutorC24698b f84182a;

    /* JADX INFO: renamed from: b */
    public final ExecutorC24698b f84183b;

    /* JADX INFO: renamed from: c */
    public final ExecutorC24698b f84184c;

    /* JADX INFO: renamed from: wg.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static void m30705a(InterfaceC21222a interfaceC21222a, InterfaceC21222a interfaceC21222a2) {
            if (((Boolean) interfaceC21222a.invoke()).booleanValue()) {
                return;
            }
            Log.isLoggable("FirebaseCrashlytics", 3);
            a aVar = C24705i.f84181d;
        }

        /* JADX INFO: renamed from: b */
        public static String m30706b() {
            return Thread.currentThread().getName();
        }
    }

    public C24705i(ExecutorService backgroundExecutorService, ExecutorService blockingExecutorService) {
        C19981l.m26525g(backgroundExecutorService, "backgroundExecutorService");
        C19981l.m26525g(blockingExecutorService, "blockingExecutorService");
        this.f84182a = new ExecutorC24698b(backgroundExecutorService);
        this.f84183b = new ExecutorC24698b(backgroundExecutorService);
        C7204n.m9693e(null);
        this.f84184c = new ExecutorC24698b(blockingExecutorService);
    }

    /* JADX INFO: renamed from: a */
    public static final void m30704a() {
        a aVar = f84181d;
        aVar.getClass();
        a.m30705a(new C24699c(0, aVar, a.class, "isBackgroundThread", "isBackgroundThread()Z", 0), C24700d.f84178a);
    }
}
