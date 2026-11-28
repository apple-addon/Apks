package Kc;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f10762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f10763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ReferenceQueue<p<?>> f10764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f10765d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends WeakReference<p<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final o f10766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f10767b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public v<?> f10768c;

        public a(o oVar, p pVar, ReferenceQueue referenceQueue) {
            super(pVar, referenceQueue);
            P0.o.h(oVar, "Argument must not be null");
            this.f10766a = oVar;
            boolean z10 = pVar.f10913a;
            this.f10768c = null;
            this.f10767b = z10;
        }
    }

    public c() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC1627a());
        this.f10763b = new HashMap();
        this.f10764c = new ReferenceQueue<>();
        this.f10762a = executorServiceNewSingleThreadExecutor;
        executorServiceNewSingleThreadExecutor.execute(new b(this));
    }

    public final synchronized void a(o oVar, p pVar) {
        a aVar = (a) this.f10763b.put(oVar, new a(oVar, pVar, this.f10764c));
        if (aVar != null) {
            aVar.f10768c = null;
            aVar.clear();
        }
    }

    public final void b(a aVar) {
        v<?> vVar;
        synchronized (this) {
            this.f10763b.remove(aVar.f10766a);
            if (aVar.f10767b && (vVar = aVar.f10768c) != null) {
                this.f10765d.d(aVar.f10766a, new p(vVar, true, false, aVar.f10766a, this.f10765d));
            }
        }
    }
}
