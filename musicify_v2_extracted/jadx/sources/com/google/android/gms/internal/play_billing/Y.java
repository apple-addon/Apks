package com.google.android.gms.internal.play_billing;

import J3.C1334e;
import J4.C1480w1;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class Y<V> extends AbstractC4757e0<V> {
    public static Object c(Object obj) throws ExecutionException {
        if (obj instanceof T) {
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(((T) obj).f54034b);
            throw cancellationException;
        }
        if (obj instanceof V) {
            throw new ExecutionException(((V) obj).f54043a);
        }
        if (obj == AbstractC4757e0.f54093d) {
            return null;
        }
        return obj;
    }

    public static boolean f(Object obj) {
        return !(obj instanceof U);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object g(InterfaceFutureC4801p0 interfaceFutureC4801p0) {
        Throwable thA;
        if (interfaceFutureC4801p0 instanceof X) {
            Object t9 = ((Y) interfaceFutureC4801p0).f54097a;
            if (t9 instanceof T) {
                T t10 = (T) t9;
                if (t10.f54033a) {
                    RuntimeException runtimeException = t10.f54034b;
                    t9 = runtimeException != null ? new T(false, runtimeException) : T.f54032d;
                }
            }
            Objects.requireNonNull(t9);
            return t9;
        }
        if ((interfaceFutureC4801p0 instanceof AbstractC4816t0) && (thA = ((AbstractC4816t0) interfaceFutureC4801p0).a()) != null) {
            return new V(thA);
        }
        boolean zIsCancelled = interfaceFutureC4801p0.isCancelled();
        if ((!AbstractC4757e0.f54095f) && zIsCancelled) {
            T t11 = T.f54032d;
            Objects.requireNonNull(t11);
            return t11;
        }
        try {
            Object objH = h(interfaceFutureC4801p0);
            if (zIsCancelled) {
                return new T(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(interfaceFutureC4801p0))));
            }
            return objH == null ? AbstractC4757e0.f54093d : objH;
        } catch (Error | Exception e10) {
            return new V(e10);
        } catch (CancellationException e11) {
            return !zIsCancelled ? new V(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(interfaceFutureC4801p0)), e11)) : new T(false, e11);
        } catch (ExecutionException e12) {
            return zIsCancelled ? new T(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(interfaceFutureC4801p0)), e12)) : new V(e12.getCause());
        }
    }

    public static Object h(InterfaceFutureC4801p0 interfaceFutureC4801p0) throws ExecutionException {
        V v9;
        boolean z10 = false;
        while (true) {
            try {
                v9 = interfaceFutureC4801p0.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th2) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th2;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return v9;
    }

    public static void j(Y y10) {
        W w = null;
        while (true) {
            y10.getClass();
            for (C4753d0 c4753d0B = AbstractC4757e0.f54096g.b(y10); c4753d0B != null; c4753d0B = c4753d0B.f54091b) {
                Thread thread = c4753d0B.f54090a;
                if (thread != null) {
                    c4753d0B.f54090a = null;
                    LockSupport.unpark(thread);
                }
            }
            y10.e();
            W w10 = w;
            W wA = AbstractC4757e0.f54096g.a(y10, W.f54044d);
            W w11 = w10;
            while (wA != null) {
                W w12 = wA.f54047c;
                wA.f54047c = w11;
                w11 = wA;
                wA = w12;
            }
            while (w11 != null) {
                Runnable runnable = w11.f54045a;
                W w13 = w11.f54047c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof U) {
                    U u9 = (U) runnable;
                    y10 = u9.f54037a;
                    if (y10.f54097a == u9) {
                        if (AbstractC4757e0.f54096g.f(y10, u9, g(u9.f54038b))) {
                            w = w13;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = w11.f54046b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                w11 = w13;
            }
            return;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            AbstractC4757e0.f54094e.a().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", C1480w1.d("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC4816t0
    public final Throwable a() {
        if (!(this instanceof X)) {
            return null;
        }
        Object obj = this.f54097a;
        if (obj instanceof V) {
            return ((V) obj).f54043a;
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        T t9;
        Object obj = this.f54097a;
        if (!(obj instanceof U) && !(obj == null)) {
            return false;
        }
        if (AbstractC4757e0.f54095f) {
            t9 = new T(z10, new CancellationException("Future.cancel() was called."));
        } else {
            t9 = z10 ? T.f54031c : T.f54032d;
            Objects.requireNonNull(t9);
        }
        boolean z11 = false;
        while (true) {
            if (AbstractC4757e0.f54096g.f(this, obj, t9)) {
                j(this);
                if (obj instanceof U) {
                    InterfaceFutureC4801p0<? extends V> interfaceFutureC4801p0 = ((U) obj).f54038b;
                    if (interfaceFutureC4801p0 instanceof X) {
                        this = (Y) interfaceFutureC4801p0;
                        obj = this.f54097a;
                        if ((obj == null) | (obj instanceof U)) {
                            z11 = true;
                        }
                    } else {
                        interfaceFutureC4801p0.cancel(z10);
                    }
                }
                return true;
            }
            obj = this.f54097a;
            if (f(obj)) {
                return z11;
            }
        }
    }

    public String d() {
        throw null;
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f54097a;
        if ((obj2 != null) && f(obj2)) {
            return c(obj2);
        }
        C4753d0 c4753d0 = this.f54099c;
        C4753d0 c4753d1 = C4753d0.f54089c;
        if (c4753d0 != c4753d1) {
            C4753d0 c4753d2 = new C4753d0();
            do {
                Z z10 = AbstractC4757e0.f54096g;
                z10.c(c4753d2, c4753d0);
                if (z10.g(this, c4753d0, c4753d2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            b(c4753d2);
                            throw new InterruptedException();
                        }
                        obj = this.f54097a;
                    } while (!((obj != null) & f(obj)));
                    return c(obj);
                }
                c4753d0 = this.f54099c;
            } while (c4753d0 != c4753d1);
        }
        Object obj3 = this.f54097a;
        Objects.requireNonNull(obj3);
        return c(obj3);
    }

    public final void i(StringBuilder sb2) {
        try {
            Object objH = h(this);
            sb2.append("SUCCESS, result=[");
            if (objH == null) {
                sb2.append("null");
            } else if (objH == this) {
                sb2.append("this future");
            } else {
                sb2.append(objH.getClass().getName());
                sb2.append("@");
                sb2.append(Integer.toHexString(System.identityHashCode(objH)));
            }
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (ExecutionException e10) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e10.getCause());
            sb2.append("]");
        } catch (Exception e11) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e11.getClass());
            sb2.append(" thrown from get()]");
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f54097a instanceof T;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f54097a;
        return (obj != null) & f(obj);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC4801p0
    public final void p(Runnable runnable, Executor executor) {
        W w;
        if (executor == null) {
            throw new NullPointerException("Executor was null.");
        }
        if (!isDone() && (w = this.f54098b) != W.f54044d) {
            W w10 = new W(runnable, executor);
            do {
                w10.f54047c = w;
                if (AbstractC4757e0.f54096g.e(this, w, w10)) {
                    return;
                } else {
                    w = this.f54098b;
                }
            } while (w != W.f54044d);
        }
        k(runnable, executor);
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb2 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb2.append(getClass().getSimpleName());
        } else {
            sb2.append(getClass().getName());
        }
        sb2.append('@');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[status=");
        if (this.f54097a instanceof T) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            i(sb2);
        } else {
            int length = sb2.length();
            sb2.append("PENDING");
            Object obj = this.f54097a;
            if (obj instanceof U) {
                sb2.append(", setFuture=[");
                InterfaceFutureC4801p0<? extends V> interfaceFutureC4801p0 = ((U) obj).f54038b;
                try {
                    if (interfaceFutureC4801p0 == this) {
                        sb2.append("this future");
                    } else {
                        sb2.append(interfaceFutureC4801p0);
                    }
                } catch (Throwable th2) {
                    if ((th2 instanceof Error) && !(th2 instanceof StackOverflowError)) {
                        throw th2;
                    }
                    sb2.append("Exception thrown from implementation: ");
                    sb2.append(th2.getClass());
                }
                sb2.append("]");
            } else {
                try {
                    strConcat = d();
                    if (strConcat == null || strConcat.isEmpty()) {
                        strConcat = null;
                    }
                } catch (Throwable th3) {
                    if ((th3 instanceof Error) && !(th3 instanceof StackOverflowError)) {
                        throw th3;
                    }
                    strConcat = "Exception thrown from implementation: ".concat(String.valueOf(th3.getClass()));
                }
                if (strConcat != null) {
                    T1.a.a(sb2, ", info=[", strConcat, "]");
                }
            }
            if (isDone()) {
                sb2.delete(length, sb2.length());
                i(sb2);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long j11;
        long nanos = timeUnit.toNanos(j10);
        if (!Thread.interrupted()) {
            Object obj = this.f54097a;
            if ((obj != null) & f(obj)) {
                return c(obj);
            }
            long j12 = 0;
            long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                C4753d0 c4753d0 = this.f54099c;
                C4753d0 c4753d1 = C4753d0.f54089c;
                if (c4753d0 != c4753d1) {
                    C4753d0 c4753d2 = new C4753d0();
                    while (true) {
                        Z z10 = AbstractC4757e0.f54096g;
                        z10.c(c4753d2, c4753d0);
                        if (z10.g(this, c4753d0, c4753d2)) {
                            j11 = j12;
                            do {
                                LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f54097a;
                                    if ((obj2 != null) & f(obj2)) {
                                        return c(obj2);
                                    }
                                    nanos = jNanoTime - System.nanoTime();
                                } else {
                                    b(c4753d2);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            b(c4753d2);
                            break;
                        }
                        long j13 = j12;
                        c4753d0 = this.f54099c;
                        if (c4753d0 != c4753d1) {
                            j12 = j13;
                        }
                    }
                }
                Object obj3 = this.f54097a;
                Objects.requireNonNull(obj3);
                return c(obj3);
            }
            j11 = 0;
            while (nanos > j11) {
                Object obj4 = this.f54097a;
                if ((obj4 != null) & f(obj4)) {
                    return c(obj4);
                }
                if (!Thread.interrupted()) {
                    nanos = jNanoTime - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String string = toString();
            String string2 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = string2.toLowerCase(locale);
            String strConcat = "Waited " + j10 + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < j11) {
                String strConcat2 = strConcat.concat(" (plus ");
                long j14 = -nanos;
                long jConvert = timeUnit.convert(j14, TimeUnit.NANOSECONDS);
                long nanos2 = j14 - timeUnit.toNanos(jConvert);
                boolean z11 = jConvert == j11 || nanos2 > 1000;
                if (jConvert > j11) {
                    String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                    if (z11) {
                        strConcat3 = strConcat3.concat(",");
                    }
                    strConcat2 = strConcat3.concat(" ");
                }
                if (z11) {
                    strConcat2 = strConcat2 + nanos2 + " nanoseconds ";
                }
                strConcat = strConcat2.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(strConcat.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(C1334e.a(strConcat, " for ", string));
        }
        throw new InterruptedException();
    }

    public void e() {
    }
}
