package p225Kc;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p315P0.C4569o;

/* JADX INFO: renamed from: Kc.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3262c {

    /* JADX INFO: renamed from: a */
    public final ExecutorService f10884a;

    /* JADX INFO: renamed from: b */
    public final HashMap f10885b;

    /* JADX INFO: renamed from: c */
    public final ReferenceQueue<C3275p<?>> f10886c;

    /* JADX INFO: renamed from: d */
    public C3272m f10887d;

    /* JADX INFO: renamed from: Kc.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends WeakReference<C3275p<?>> {

        /* JADX INFO: renamed from: a */
        public final C3274o f10888a;

        /* JADX INFO: renamed from: b */
        public final boolean f10889b;

        /* JADX INFO: renamed from: c */
        public InterfaceC3281v<?> f10890c;

        public a(C3274o c3274o, C3275p c3275p, ReferenceQueue referenceQueue) {
            super(c3275p, referenceQueue);
            C4569o.m6867h(c3274o, "Argument must not be null");
            this.f10888a = c3274o;
            boolean z10 = c3275p.f11038a;
            this.f10890c = null;
            this.f10889b = z10;
        }
    }

    public C3262c() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactoryC3260a());
        this.f10885b = new HashMap();
        this.f10886c = new ReferenceQueue<>();
        this.f10884a = executorServiceNewSingleThreadExecutor;
        executorServiceNewSingleThreadExecutor.execute(new RunnableC3261b(this));
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m5118a(C3274o c3274o, C3275p c3275p) {
        a aVar = (a) this.f10885b.put(c3274o, new a(c3274o, c3275p, this.f10886c));
        if (aVar != null) {
            aVar.f10890c = null;
            aVar.clear();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5119b(a aVar) {
        InterfaceC3281v<?> interfaceC3281v;
        synchronized (this) {
            this.f10885b.remove(aVar.f10888a);
            if (aVar.f10889b && (interfaceC3281v = aVar.f10890c) != null) {
                this.f10887d.m5150d(aVar.f10888a, new C3275p(interfaceC3281v, true, false, aVar.f10888a, this.f10887d));
            }
        }
    }
}
