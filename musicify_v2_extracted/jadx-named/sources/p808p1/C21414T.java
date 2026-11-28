package p808p1;

import ai.C8535l;
import ai.C8543t;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import bi.C10073l;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p292Nj.AbstractC4044C;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: p1.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21414T extends AbstractC4044C {

    /* JADX INFO: renamed from: x */
    public static final C8543t f69521x = C8535l.m11031b(a.f69533a);

    /* JADX INFO: renamed from: y */
    public static final b f69522y = new b();

    /* JADX INFO: renamed from: b */
    public final Choreographer f69523b;

    /* JADX INFO: renamed from: c */
    public final Handler f69524c;

    /* JADX INFO: renamed from: h */
    public boolean f69529h;

    /* JADX INFO: renamed from: j */
    public boolean f69530j;

    /* JADX INFO: renamed from: l */
    public final C21416U f69532l;

    /* JADX INFO: renamed from: d */
    public final Object f69525d = new Object();

    /* JADX INFO: renamed from: e */
    public final C10073l<Runnable> f69526e = new C10073l<>();

    /* JADX INFO: renamed from: f */
    public ArrayList f69527f = new ArrayList();

    /* JADX INFO: renamed from: g */
    public ArrayList f69528g = new ArrayList();

    /* JADX INFO: renamed from: k */
    public final c f69531k = new c();

    /* JADX INFO: renamed from: p1.T$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<InterfaceC18310e> {

        /* JADX INFO: renamed from: a */
        public static final a f69533a = new a(0);

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC18310e invoke() {
            Choreographer choreographer;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                choreographer = Choreographer.getInstance();
            } else {
                C7858c c7858c = C4087Y.f13770a;
                choreographer = (Choreographer) C4101g.m6222d(C6890q.f23247a, new C21412S(2, null));
            }
            C21414T c21414t = new C21414T(choreographer, Handler.createAsync(Looper.getMainLooper()));
            return c21414t.plus(c21414t.f69532l);
        }
    }

    /* JADX INFO: renamed from: p1.T$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends ThreadLocal<InterfaceC18310e> {
        @Override // java.lang.ThreadLocal
        public final InterfaceC18310e initialValue() {
            Choreographer choreographer = Choreographer.getInstance();
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                throw new IllegalStateException("no Looper on this thread");
            }
            C21414T c21414t = new C21414T(choreographer, Handler.createAsync(looperMyLooper));
            return c21414t.plus(c21414t.f69532l);
        }
    }

    /* JADX INFO: renamed from: p1.T$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements Choreographer.FrameCallback, Runnable {
        public c() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j10) {
            C21414T.this.f69524c.removeCallbacks(this);
            C21414T.m28157z0(C21414T.this);
            C21414T c21414t = C21414T.this;
            synchronized (c21414t.f69525d) {
                if (c21414t.f69530j) {
                    c21414t.f69530j = false;
                    ArrayList arrayList = c21414t.f69527f;
                    c21414t.f69527f = c21414t.f69528g;
                    c21414t.f69528g = arrayList;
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
            C21414T.m28157z0(C21414T.this);
            C21414T c21414t = C21414T.this;
            synchronized (c21414t.f69525d) {
                try {
                    if (c21414t.f69527f.isEmpty()) {
                        c21414t.f69523b.removeFrameCallback(this);
                        c21414t.f69530j = false;
                    }
                    Unit unit = Unit.f64582a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public C21414T(Choreographer choreographer, Handler handler) {
        this.f69523b = choreographer;
        this.f69524c = handler;
        this.f69532l = new C21416U(choreographer, this);
    }

    /* JADX INFO: renamed from: z0 */
    public static final void m28157z0(C21414T c21414t) {
        Runnable runnableRemoveFirst;
        boolean z10;
        do {
            synchronized (c21414t.f69525d) {
                C10073l<Runnable> c10073l = c21414t.f69526e;
                runnableRemoveFirst = c10073l.isEmpty() ? null : c10073l.removeFirst();
            }
            while (runnableRemoveFirst != null) {
                runnableRemoveFirst.run();
                synchronized (c21414t.f69525d) {
                    C10073l<Runnable> c10073l2 = c21414t.f69526e;
                    runnableRemoveFirst = c10073l2.isEmpty() ? null : c10073l2.removeFirst();
                }
            }
            synchronized (c21414t.f69525d) {
                if (c21414t.f69526e.isEmpty()) {
                    z10 = false;
                    c21414t.f69529h = false;
                } else {
                    z10 = true;
                }
            }
        } while (z10);
    }

    @Override // p292Nj.AbstractC4044C
    /* JADX INFO: renamed from: c0 */
    public final void mo6124c0(InterfaceC18310e interfaceC18310e, Runnable runnable) {
        synchronized (this.f69525d) {
            try {
                this.f69526e.addLast(runnable);
                if (!this.f69529h) {
                    this.f69529h = true;
                    this.f69524c.post(this.f69531k);
                    if (!this.f69530j) {
                        this.f69530j = true;
                        this.f69523b.postFrameCallback(this.f69531k);
                    }
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
