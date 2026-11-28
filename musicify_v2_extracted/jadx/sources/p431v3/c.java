package p431v3;

import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class c<Result> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Handler f77223e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile e f77225b = e.PENDING;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f77226c = new AtomicBoolean();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f77227d = new AtomicBoolean();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f77224a = new b(new a());

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Callable<Result> {
        public a() {
        }

        @Override // java.util.concurrent.Callable
        public final Result call() {
            c cVar = c.this;
            cVar.f77227d.set(true);
            try {
                Process.setThreadPriority(10);
                cVar.a();
                Binder.flushPendingCommands();
                cVar.d(null);
                return null;
            } catch (Throwable th2) {
                try {
                    cVar.f77226c.set(true);
                    throw th2;
                } catch (Throwable th3) {
                    cVar.d(null);
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b extends FutureTask<Result> {
        public b(a aVar) {
            super(aVar);
        }

        @Override // java.util.concurrent.FutureTask
        public final void done() {
            c cVar = c.this;
            AtomicBoolean atomicBoolean = cVar.f77227d;
            try {
                Result result = get();
                if (atomicBoolean.get()) {
                    return;
                }
                cVar.d(result);
            } catch (InterruptedException unused) {
            } catch (CancellationException unused2) {
                if (atomicBoolean.get()) {
                    return;
                }
                cVar.d(null);
            } catch (ExecutionException e10) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e10.getCause());
            } catch (Throwable th2) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th2);
            }
        }
    }

    /* JADX INFO: renamed from: v3.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class RunnableC0849c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f77230a;

        public RunnableC0849c(Object obj) {
            this.f77230a = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            c cVar = c.this;
            Object obj = this.f77230a;
            if (cVar.f77226c.get()) {
                cVar.b(obj);
            } else {
                cVar.c(obj);
            }
            cVar.f77225b = e.FINISHED;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77232a;

        static {
            int[] iArr = new int[e.values().length];
            f77232a = iArr;
            try {
                iArr[e.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f77232a[e.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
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

    public abstract void a();

    public final void d(Result result) {
        Handler handler;
        synchronized (c.class) {
            try {
                if (f77223e == null) {
                    f77223e = new Handler(Looper.getMainLooper());
                }
                handler = f77223e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        handler.post(new RunnableC0849c(result));
    }

    public void b(Result result) {
    }

    public void c(Result result) {
    }
}
