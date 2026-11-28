package p311Oh;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p017Ah.InterfaceC0136b;
import p017Ah.InterfaceC0137c;
import p134G4.C1505A;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Oh.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC4515l extends AtomicReferenceArray<Object> implements Runnable, Callable<Object>, InterfaceC0136b {

    /* JADX INFO: renamed from: c */
    public static final Object f15321c = new Object();

    /* JADX INFO: renamed from: d */
    public static final Object f15322d = new Object();

    /* JADX INFO: renamed from: e */
    public static final Object f15323e = new Object();

    /* JADX INFO: renamed from: f */
    public static final Object f15324f = new Object();
    private static final long serialVersionUID = -6120223772001106981L;

    /* JADX INFO: renamed from: a */
    public final Runnable f15325a;

    /* JADX INFO: renamed from: b */
    public final boolean f15326b;

    public RunnableC4515l(Runnable runnable, InterfaceC0137c interfaceC0137c, boolean z10) {
        super(3);
        this.f15325a = runnable;
        this.f15326b = z10;
        lazySet(0, interfaceC0137c);
    }

    /* JADX INFO: renamed from: a */
    public final void m6842a(Future<?> future) {
        Object obj;
        do {
            obj = get(1);
            if (obj == f15324f) {
                return;
            }
            if (obj == f15322d) {
                future.cancel(false);
                return;
            } else if (obj == f15323e) {
                future.cancel(this.f15326b);
                return;
            }
        } while (!compareAndSet(1, obj, future));
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        run();
        return null;
    }

    @Override // p017Ah.InterfaceC0136b
    public final void dispose() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        while (true) {
            Object obj6 = get(1);
            obj = f15324f;
            if (obj6 == obj || obj6 == (obj4 = f15322d) || obj6 == (obj5 = f15323e)) {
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
                ((Future) obj6).cancel(z10 && this.f15326b);
                break;
            }
        }
        do {
            obj2 = get(0);
            if (obj2 == obj || obj2 == (obj3 = f15321c) || obj2 == null) {
                return;
            }
        } while (!compareAndSet(0, obj2, obj3));
        ((InterfaceC0137c) obj2).mo315b(this);
    }

    @Override // p017Ah.InterfaceC0136b
    /* JADX INFO: renamed from: e */
    public final boolean mo318e() {
        Object obj = get(0);
        return obj == f15321c || obj == f15324f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Object obj2;
        Object obj3 = f15323e;
        Object obj4 = f15322d;
        Object obj5 = f15321c;
        Object obj6 = f15324f;
        lazySet(2, Thread.currentThread());
        try {
            this.f15325a.run();
            Object obj7 = get(0);
            if (obj7 != obj5 && compareAndSet(0, obj7, obj6) && obj7 != null) {
                ((InterfaceC0137c) obj7).mo315b(this);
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
                C7220a.m9702a(th2);
                throw th2;
            } catch (Throwable th3) {
                Object obj8 = get(0);
                if (obj8 != obj5 && compareAndSet(0, obj8, obj6) && obj8 != null) {
                    ((InterfaceC0137c) obj8).mo315b(this);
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
        String strM2595b;
        Object obj = get(1);
        if (obj == f15324f) {
            strM2595b = "Finished";
        } else if (obj == f15322d) {
            strM2595b = "Disposed(Sync)";
        } else if (obj == f15323e) {
            strM2595b = "Disposed(Async)";
        } else {
            Object obj2 = get(2);
            strM2595b = obj2 == null ? "Waiting" : C1505A.m2595b(obj2, "Running on ");
        }
        return RunnableC4515l.class.getSimpleName() + "[" + strM2595b + "]";
    }
}
