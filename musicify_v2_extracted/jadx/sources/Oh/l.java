package Oh;

import G4.A;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends AtomicReferenceArray<Object> implements Runnable, Callable<Object>, Ah.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f15132c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f15133d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f15134e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f15135f = new Object();
    private static final long serialVersionUID = -6120223772001106981L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f15136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f15137b;

    public l(Runnable runnable, Ah.c cVar, boolean z10) {
        super(3);
        this.f15136a = runnable;
        this.f15137b = z10;
        lazySet(0, cVar);
    }

    public final void a(Future<?> future) {
        Object obj;
        do {
            obj = get(1);
            if (obj == f15135f) {
                return;
            }
            if (obj == f15133d) {
                future.cancel(false);
                return;
            } else if (obj == f15134e) {
                future.cancel(this.f15137b);
                return;
            }
        } while (!compareAndSet(1, obj, future));
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        run();
        return null;
    }

    @Override // Ah.b
    public final void dispose() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        while (true) {
            Object obj6 = get(1);
            obj = f15135f;
            if (obj6 == obj || obj6 == (obj4 = f15133d) || obj6 == (obj5 = f15134e)) {
                break;
            }
            boolean z10 = get(2) != Thread.currentThread();
            if (z10) {
                obj4 = obj5;
            }
            if (compareAndSet(1, obj6, obj4)) {
                if (obj6 == null) {
                    break;
                }
                ((Future) obj6).cancel(z10 && this.f15137b);
                break;
            }
        }
        do {
            obj2 = get(0);
            if (obj2 == obj || obj2 == (obj3 = f15132c) || obj2 == null) {
                return;
            }
        } while (!compareAndSet(0, obj2, obj3));
        ((Ah.c) obj2).b(this);
    }

    @Override // Ah.b
    public final boolean e() {
        Object obj = get(0);
        return obj == f15132c || obj == f15135f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Object obj2;
        Object obj3 = f15134e;
        Object obj4 = f15133d;
        Object obj5 = f15132c;
        Object obj6 = f15135f;
        lazySet(2, Thread.currentThread());
        try {
            this.f15136a.run();
            Object obj7 = get(0);
            if (obj7 != obj5 && compareAndSet(0, obj7, obj6) && obj7 != null) {
                ((Ah.c) obj7).b(this);
            }
            do {
                obj2 = get(1);
                if (obj2 == obj4 || obj2 == obj3) {
                    break;
                }
            } while (!compareAndSet(1, obj2, obj6));
            lazySet(2, null);
        } catch (Throwable th2) {
            try {
                Vh.a.a(th2);
                throw th2;
            } catch (Throwable th3) {
                Object obj8 = get(0);
                if (obj8 != obj5 && compareAndSet(0, obj8, obj6) && obj8 != null) {
                    ((Ah.c) obj8).b(this);
                }
                do {
                    obj = get(1);
                    if (obj == obj4 || obj == obj3) {
                        break;
                    }
                } while (!compareAndSet(1, obj, obj6));
                lazySet(2, null);
                throw th3;
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReferenceArray
    public final String toString() {
        String strB;
        Object obj = get(1);
        if (obj == f15135f) {
            strB = "Finished";
        } else if (obj == f15133d) {
            strB = "Disposed(Sync)";
        } else if (obj == f15134e) {
            strB = "Disposed(Async)";
        } else {
            Object obj2 = get(2);
            strB = obj2 == null ? "Waiting" : A.b(obj2, "Running on ");
        }
        return l.class.getSimpleName() + "[" + strB + "]";
    }
}
