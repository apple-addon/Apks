package p908v3;

import ae.C8496f;
import android.os.AsyncTask;
import android.os.SystemClock;
import androidx.loader.app.LoaderManagerImpl;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import ke.AbstractC19926g;

/* JADX INFO: renamed from: v3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC23638a<D> extends C23639b<D> {

    /* JADX INFO: renamed from: g */
    public Executor f78969g;

    /* JADX INFO: renamed from: h */
    public volatile AbstractC23638a<D>.a f78970h;

    /* JADX INFO: renamed from: i */
    public volatile AbstractC23638a<D>.a f78971i;

    /* JADX INFO: renamed from: v3.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends AbstractC23640c<D> implements Runnable {
        public a() {
        }

        @Override // p908v3.AbstractC23640c
        /* JADX INFO: renamed from: a */
        public final void mo29983a() {
            C8496f c8496f = (C8496f) AbstractC23638a.this;
            Iterator it = c8496f.f29478k.iterator();
            if (it.hasNext()) {
                ((AbstractC19926g) it.next()).getClass();
                throw new UnsupportedOperationException();
            }
            try {
                c8496f.f29477j.tryAcquire(0, 5L, TimeUnit.SECONDS);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }

        @Override // p908v3.AbstractC23640c
        /* JADX INFO: renamed from: b */
        public final void mo29984b(D d10) {
            AbstractC23638a abstractC23638a = AbstractC23638a.this;
            if (abstractC23638a.f78971i == this) {
                SystemClock.uptimeMillis();
                abstractC23638a.f78971i = null;
                abstractC23638a.m29982b();
            }
        }

        @Override // p908v3.AbstractC23640c
        /* JADX INFO: renamed from: c */
        public final void mo29985c(D d10) {
            AbstractC23638a abstractC23638a = AbstractC23638a.this;
            if (abstractC23638a.f78970h != this) {
                if (abstractC23638a.f78971i == this) {
                    SystemClock.uptimeMillis();
                    abstractC23638a.f78971i = null;
                    abstractC23638a.m29982b();
                    return;
                }
                return;
            }
            if (abstractC23638a.f78976d) {
                return;
            }
            SystemClock.uptimeMillis();
            abstractC23638a.f78970h = null;
            LoaderManagerImpl.LoaderInfo loaderInfo = abstractC23638a.f78974b;
            if (loaderInfo != null) {
                loaderInfo.onLoadComplete(abstractC23638a, d10);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            AbstractC23638a.this.m29982b();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m29982b() {
        if (this.f78971i != null || this.f78970h == null) {
            return;
        }
        this.f78970h.getClass();
        if (this.f78969g == null) {
            this.f78969g = AsyncTask.THREAD_POOL_EXECUTOR;
        }
        AbstractC23638a<D>.a aVar = this.f78970h;
        Executor executor = this.f78969g;
        if (aVar.f78981b == AbstractC23640c.e.PENDING) {
            aVar.f78981b = AbstractC23640c.e.RUNNING;
            executor.execute(aVar.f78980a);
            return;
        }
        int i10 = AbstractC23640c.d.f78988a[aVar.f78981b.ordinal()];
        if (i10 == 1) {
            throw new IllegalStateException("Cannot execute task: the task is already running.");
        }
        if (i10 == 2) {
            throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
        throw new IllegalStateException("We should never reach this state");
    }
}
