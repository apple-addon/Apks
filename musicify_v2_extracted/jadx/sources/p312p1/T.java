package p312p1;

import Nj.C;
import Nj.C1699g;
import Nj.Y;
import Uj.q;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p020ai.l;
import p020ai.t;
import p042bi.C3148l;
import p108ei.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T extends C {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final t f67837x = l.b(a.f67848a);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final b f67838y = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Choreographer f67839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f67840c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f67845h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f67846j;
    public final U l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f67841d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C3148l<Runnable> f67842e = new C3148l<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f67843f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f67844g = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f67847k = new c();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements p308oi.a<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f67848a = new a(0);

        @Override // p308oi.a
        public final e invoke() {
            Choreographer choreographer;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                choreographer = Choreographer.getInstance();
            } else {
                Xj.c cVar = Y.f13596a;
                choreographer = (Choreographer) C1699g.d(q.f22955a, new S(2, null));
            }
            T t9 = new T(choreographer, Handler.createAsync(Looper.getMainLooper()));
            return t9.plus(t9.l);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ThreadLocal<e> {
        @Override // java.lang.ThreadLocal
        public final e initialValue() {
            Choreographer choreographer = Choreographer.getInstance();
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                throw new IllegalStateException("no Looper on this thread");
            }
            T t9 = new T(choreographer, Handler.createAsync(looperMyLooper));
            return t9.plus(t9.l);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements Choreographer.FrameCallback, Runnable {
        public c() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j10) {
            T.this.f67840c.removeCallbacks(this);
            T.z0(T.this);
            T t9 = T.this;
            synchronized (t9.f67841d) {
                if (t9.f67846j) {
                    t9.f67846j = false;
                    ArrayList arrayList = t9.f67843f;
                    t9.f67843f = t9.f67844g;
                    t9.f67844g = arrayList;
                    int size = arrayList.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        ((Choreographer.FrameCallback) arrayList.get(i10)).doFrame(j10);
                    }
                    arrayList.clear();
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            T.z0(T.this);
            T t9 = T.this;
            synchronized (t9.f67841d) {
                try {
                    if (t9.f67843f.isEmpty()) {
                        t9.f67839b.removeFrameCallback(this);
                        t9.f67846j = false;
                    }
                    Unit unit = Unit.f62964a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public T(Choreographer choreographer, Handler handler) {
        this.f67839b = choreographer;
        this.f67840c = handler;
        this.l = new U(choreographer, this);
    }

    public static final void z0(T t9) {
        Runnable runnableRemoveFirst;
        boolean z10;
        do {
            synchronized (t9.f67841d) {
                C3148l<Runnable> c3148l = t9.f67842e;
                runnableRemoveFirst = c3148l.isEmpty() ? null : c3148l.removeFirst();
            }
            while (runnableRemoveFirst != null) {
                runnableRemoveFirst.run();
                synchronized (t9.f67841d) {
                    C3148l<Runnable> c3148l2 = t9.f67842e;
                    runnableRemoveFirst = c3148l2.isEmpty() ? null : c3148l2.removeFirst();
                }
            }
            synchronized (t9.f67841d) {
                if (t9.f67842e.isEmpty()) {
                    z10 = false;
                    t9.f67845h = false;
                } else {
                    z10 = true;
                }
            }
        } while (z10);
    }

    @Override // Nj.C
    public final void c0(e eVar, Runnable runnable) {
        synchronized (this.f67841d) {
            try {
                this.f67842e.addLast(runnable);
                if (!this.f67845h) {
                    this.f67845h = true;
                    this.f67840c.post(this.f67847k);
                    if (!this.f67846j) {
                        this.f67846j = true;
                        this.f67839b.postFrameCallback(this.f67847k);
                    }
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
