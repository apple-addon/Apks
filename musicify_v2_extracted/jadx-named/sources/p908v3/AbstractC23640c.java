package p908v3;

import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: v3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC23640c<Result> {

    /* JADX INFO: renamed from: e */
    public static Handler f78979e;

    /* JADX INFO: renamed from: b */
    public volatile e f78981b = e.PENDING;

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f78982c = new AtomicBoolean();

    /* JADX INFO: renamed from: d */
    public final AtomicBoolean f78983d = new AtomicBoolean();

    /* JADX INFO: renamed from: a */
    public final b f78980a = new b(new a());

    /* JADX INFO: renamed from: v3.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Callable<Result> {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        public final Result call() {
            AbstractC23640c abstractC23640c = AbstractC23640c.this;
            abstractC23640c.f78983d.set(true);
            try {
                Process.setThreadPriority(10);
                abstractC23640c.mo29983a();
                Binder.flushPendingCommands();
                abstractC23640c.m29987d(null);
                return null;
            } catch (Throwable th2) {
                try {
                    abstractC23640c.f78982c.set(true);
                    throw th2;
                } catch (Throwable th3) {
                    abstractC23640c.m29987d(null);
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: v3.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends FutureTask<Result> {
        public b(a aVar) {
            super(aVar);
        }

        @Override // java.util.concurrent.FutureTask
        public final void done() {
            AbstractC23640c abstractC23640c = AbstractC23640c.this;
            AtomicBoolean atomicBoolean = abstractC23640c.f78983d;
            try {
                Result result = get();
                if (atomicBoolean.get()) {
                    return;
                }
                abstractC23640c.m29987d(result);
            } catch (InterruptedException unused) {
            } catch (CancellationException unused2) {
                if (atomicBoolean.get()) {
                    return;
                }
                abstractC23640c.m29987d(null);
            } catch (ExecutionException e10) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e10.getCause());
            } catch (Throwable th2) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th2);
            }
        }
    }

    /* JADX INFO: renamed from: v3.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f78986a;

        public c(Object obj) {
            this.f78986a = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            AbstractC23640c abstractC23640c = AbstractC23640c.this;
            Object obj = this.f78986a;
            if (abstractC23640c.f78982c.get()) {
                abstractC23640c.mo29984b(obj);
            } else {
                abstractC23640c.mo29985c(obj);
            }
            abstractC23640c.f78981b = e.FINISHED;
        }
    }

    /* JADX INFO: renamed from: v3.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f78988a;

        static {
            int[] iArr = new int[e.values().length];
            f78988a = iArr;
            try {
                iArr[e.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f78988a[e.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: v3.c$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e {
        private static final /* synthetic */ e[] $VALUES;
        public static final e FINISHED;
        public static final e PENDING;
        public static final e RUNNING;

        static {
            e eVar = new e("PENDING", 0);
            PENDING = eVar;
            e eVar2 = new e("RUNNING", 1);
            RUNNING = eVar2;
            e eVar3 = new e("FINISHED", 2);
            FINISHED = eVar3;
            $VALUES = new e[]{eVar, eVar2, eVar3};
        }

        public e() {
            throw null;
        }

        public static e valueOf(String str) {
            return (e) Enum.valueOf(e.class, str);
        }

        public static e[] values() {
            return (e[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo29983a();

    /* JADX INFO: renamed from: d */
    public final void m29987d(Result result) {
        Handler handler;
        synchronized (AbstractC23640c.class) {
            try {
                if (f78979e == null) {
                    f78979e = new Handler(Looper.getMainLooper());
                }
                handler = f78979e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        handler.post(new c(result));
    }

    /* JADX INFO: renamed from: b */
    public void mo29984b(Result result) {
    }

    /* JADX INFO: renamed from: c */
    public void mo29985c(Result result) {
    }
}
