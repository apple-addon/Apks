package p462wg;

import Ve.n;
import android.util.Log;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f82337d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f82338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f82339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f82340c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static void a(p308oi.a aVar, p308oi.a aVar2) {
            if (((Boolean) aVar.invoke()).booleanValue()) {
                return;
            }
            Log.isLoggable("FirebaseCrashlytics", 3);
            a aVar3 = i.f82337d;
        }

        public static String b() {
            return Thread.currentThread().getName();
        }
    }

    public i(ExecutorService backgroundExecutorService, ExecutorService blockingExecutorService) {
        l.g(backgroundExecutorService, "backgroundExecutorService");
        l.g(blockingExecutorService, "blockingExecutorService");
        this.f82338a = new b(backgroundExecutorService);
        this.f82339b = new b(backgroundExecutorService);
        n.e(null);
        this.f82340c = new b(blockingExecutorService);
    }

    public static final void a() {
        a aVar = f82337d;
        aVar.getClass();
        a.a(new c(0, aVar, a.class, "isBackgroundThread", "isBackgroundThread()Z", 0), d.f82334a);
    }
}
