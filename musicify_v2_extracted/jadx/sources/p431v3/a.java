package p431v3;

import android.os.AsyncTask;
import android.os.SystemClock;
import androidx.loader.app.LoaderManagerImpl;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import p016ae.f;
import p227ke.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<D> extends b<D> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Executor f77213g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile a<D>.RunnableC0848a f77214h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile a<D>.RunnableC0848a f77215i;

    /* JADX INFO: renamed from: v3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public final class RunnableC0848a extends c<D> implements Runnable {
        public RunnableC0848a() {
        }

        @Override // p431v3.c
        public final void a() {
            f fVar = (f) a.this;
            Iterator it = fVar.f29064k.iterator();
            if (it.hasNext()) {
                ((g) it.next()).getClass();
                throw new UnsupportedOperationException();
            }
            try {
                fVar.f29063j.tryAcquire(0, 5L, TimeUnit.SECONDS);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }

        @Override // p431v3.c
        public final void b(D d10) {
            a aVar = a.this;
            if (aVar.f77215i == this) {
                SystemClock.uptimeMillis();
                aVar.f77215i = null;
                aVar.b();
            }
        }

        @Override // p431v3.c
        public final void c(D d10) {
            a aVar = a.this;
            if (aVar.f77214h != this) {
                if (aVar.f77215i == this) {
                    SystemClock.uptimeMillis();
                    aVar.f77215i = null;
                    aVar.b();
                    return;
                }
                return;
            }
            if (aVar.f77220d) {
                return;
            }
            SystemClock.uptimeMillis();
            aVar.f77214h = null;
            LoaderManagerImpl.LoaderInfo loaderInfo = aVar.f77218b;
            if (loaderInfo != null) {
                loaderInfo.onLoadComplete(aVar, d10);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.this.b();
        }
    }

    public final void b() {
        if (this.f77215i != null || this.f77214h == null) {
            return;
        }
        this.f77214h.getClass();
        if (this.f77213g == null) {
            this.f77213g = AsyncTask.THREAD_POOL_EXECUTOR;
        }
        a<D>.RunnableC0848a runnableC0848a = this.f77214h;
        Executor executor = this.f77213g;
        if (runnableC0848a.f77225b == c.e.PENDING) {
            runnableC0848a.f77225b = c.e.RUNNING;
            executor.execute(runnableC0848a.f77224a);
            return;
        }
        int i10 = c.d.f77232a[runnableC0848a.f77225b.ordinal()];
        if (i10 == 1) {
            throw new IllegalStateException("Cannot execute task: the task is already running.");
        }
        if (i10 == 2) {
            throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
        throw new IllegalStateException("We should never reach this state");
    }
}
