package com.google.android.gms.internal.play_billing;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import p195J3.C2495e;
import p196J4.C2802w1;
import p399T1.C6263a;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC17394Y<V> extends AbstractC17423e0<V> {
    /* JADX INFO: renamed from: c */
    public static Object m21998c(Object obj) throws ExecutionException {
        if (obj instanceof C17374T) {
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(((C17374T) obj).f55479b);
            throw cancellationException;
        }
        if (obj instanceof C17382V) {
            throw new ExecutionException(((C17382V) obj).f55488a);
        }
        if (obj == AbstractC17423e0.f55538d) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m21999f(Object obj) {
        return !(obj instanceof RunnableC17378U);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public static Object m22000g(InterfaceFutureC17478p0 interfaceFutureC17478p0) {
        Throwable thMo22004a;
        if (interfaceFutureC17478p0 instanceof InterfaceC17390X) {
            Object c17374t = ((AbstractC17394Y) interfaceFutureC17478p0).f55542a;
            if (c17374t instanceof C17374T) {
                C17374T c17374t2 = (C17374T) c17374t;
                if (c17374t2.f55478a) {
                    RuntimeException runtimeException = c17374t2.f55479b;
                    c17374t = runtimeException != null ? new C17374T(false, runtimeException) : C17374T.f55477d;
                }
            }
            Objects.requireNonNull(c17374t);
            return c17374t;
        }
        if ((interfaceFutureC17478p0 instanceof AbstractC17497t0) && (thMo22004a = ((AbstractC17497t0) interfaceFutureC17478p0).mo22004a()) != null) {
            return new C17382V(thMo22004a);
        }
        boolean zIsCancelled = interfaceFutureC17478p0.isCancelled();
        if ((!AbstractC17423e0.f55540f) && zIsCancelled) {
            C17374T c17374t3 = C17374T.f55477d;
            Objects.requireNonNull(c17374t3);
            return c17374t3;
        }
        try {
            Object objM22001h = m22001h(interfaceFutureC17478p0);
            if (zIsCancelled) {
                return new C17374T(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(interfaceFutureC17478p0))));
            }
            return objM22001h == null ? AbstractC17423e0.f55538d : objM22001h;
        } catch (Error | Exception e10) {
            return new C17382V(e10);
        } catch (CancellationException e11) {
            return !zIsCancelled ? new C17382V(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(interfaceFutureC17478p0)), e11)) : new C17374T(false, e11);
        } catch (ExecutionException e12) {
            return zIsCancelled ? new C17374T(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(interfaceFutureC17478p0)), e12)) : new C17382V(e12.getCause());
        }
    }

    /* JADX INFO: renamed from: h */
    public static Object m22001h(InterfaceFutureC17478p0 interfaceFutureC17478p0) throws ExecutionException {
        V v9;
        boolean z10 = false;
        while (true) {
            try {
                v9 = interfaceFutureC17478p0.get();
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

    /* JADX INFO: renamed from: j */
    public static void m22002j(AbstractC17394Y abstractC17394Y) {
        C17386W c17386w = null;
        while (true) {
            abstractC17394Y.getClass();
            for (C17418d0 c17418d0Mo22011b = AbstractC17423e0.f55541g.mo22011b(abstractC17394Y); c17418d0Mo22011b != null; c17418d0Mo22011b = c17418d0Mo22011b.f55536b) {
                Thread thread = c17418d0Mo22011b.f55535a;
                if (thread != null) {
                    c17418d0Mo22011b.f55535a = null;
                    LockSupport.unpark(thread);
                }
            }
            abstractC17394Y.mo22006e();
            C17386W c17386w2 = c17386w;
            C17386W c17386wMo22010a = AbstractC17423e0.f55541g.mo22010a(abstractC17394Y, C17386W.f55489d);
            C17386W c17386w3 = c17386w2;
            while (c17386wMo22010a != null) {
                C17386W c17386w4 = c17386wMo22010a.f55492c;
                c17386wMo22010a.f55492c = c17386w3;
                c17386w3 = c17386wMo22010a;
                c17386wMo22010a = c17386w4;
            }
            while (c17386w3 != null) {
                Runnable runnable = c17386w3.f55490a;
                C17386W c17386w5 = c17386w3.f55492c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof RunnableC17378U) {
                    RunnableC17378U runnableC17378U = (RunnableC17378U) runnable;
                    abstractC17394Y = runnableC17378U.f55482a;
                    if (abstractC17394Y.f55542a == runnableC17378U) {
                        if (AbstractC17423e0.f55541g.mo22015f(abstractC17394Y, runnableC17378U, m22000g(runnableC17378U.f55483b))) {
                            c17386w = c17386w5;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = c17386w3.f55491b;
                    Objects.requireNonNull(executor);
                    m22003k(runnable, executor);
                }
                c17386w3 = c17386w5;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m22003k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            AbstractC17423e0.f55539e.m22124a().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", C2802w1.m4655d("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC17497t0
    /* JADX INFO: renamed from: a */
    public final Throwable mo22004a() {
        if (!(this instanceof InterfaceC17390X)) {
            return null;
        }
        Object obj = this.f55542a;
        if (obj instanceof C17382V) {
            return ((C17382V) obj).f55488a;
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        C17374T c17374t;
        Object obj = this.f55542a;
        if (!(obj instanceof RunnableC17378U) && !(obj == null)) {
            return false;
        }
        if (AbstractC17423e0.f55540f) {
            c17374t = new C17374T(z10, new CancellationException("Future.cancel() was called."));
        } else {
            c17374t = z10 ? C17374T.f55476c : C17374T.f55477d;
            Objects.requireNonNull(c17374t);
        }
        boolean z11 = false;
        while (true) {
            if (AbstractC17423e0.f55541g.mo22015f(this, obj, c17374t)) {
                m22002j(this);
                if (obj instanceof RunnableC17378U) {
                    InterfaceFutureC17478p0<? extends V> interfaceFutureC17478p0 = ((RunnableC17378U) obj).f55483b;
                    if (interfaceFutureC17478p0 instanceof InterfaceC17390X) {
                        this = (AbstractC17394Y) interfaceFutureC17478p0;
                        obj = this.f55542a;
                        if ((obj == null) | (obj instanceof RunnableC17378U)) {
                            z11 = true;
                        }
                    } else {
                        interfaceFutureC17478p0.cancel(z10);
                    }
                }
                return true;
            }
            obj = this.f55542a;
            if (m21999f(obj)) {
                return z11;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public String mo22005d() {
        throw null;
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f55542a;
        if ((obj2 != null) && m21999f(obj2)) {
            return m21998c(obj2);
        }
        C17418d0 c17418d0 = this.f55544c;
        C17418d0 c17418d1 = C17418d0.f55534c;
        if (c17418d0 != c17418d1) {
            C17418d0 c17418d2 = new C17418d0();
            do {
                AbstractC17398Z abstractC17398Z = AbstractC17423e0.f55541g;
                abstractC17398Z.mo22012c(c17418d2, c17418d0);
                if (abstractC17398Z.mo22016g(this, c17418d0, c17418d2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            m22049b(c17418d2);
                            throw new InterruptedException();
                        }
                        obj = this.f55542a;
                    } while (!((obj != null) & m21999f(obj)));
                    return m21998c(obj);
                }
                c17418d0 = this.f55544c;
            } while (c17418d0 != c17418d1);
        }
        Object obj3 = this.f55542a;
        Objects.requireNonNull(obj3);
        return m21998c(obj3);
    }

    /* JADX INFO: renamed from: i */
    public final void m22007i(StringBuilder sb2) {
        try {
            Object objM22001h = m22001h(this);
            sb2.append("SUCCESS, result=[");
            if (objM22001h == null) {
                sb2.append("null");
            } else if (objM22001h == this) {
                sb2.append("this future");
            } else {
                sb2.append(objM22001h.getClass().getName());
                sb2.append("@");
                sb2.append(Integer.toHexString(System.identityHashCode(objM22001h)));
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
        return this.f55542a instanceof C17374T;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f55542a;
        return (obj != null) & m21999f(obj);
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC17478p0
    /* JADX INFO: renamed from: p */
    public final void mo22008p(Runnable runnable, Executor executor) {
        C17386W c17386w;
        if (executor == null) {
            throw new NullPointerException("Executor was null.");
        }
        if (!isDone() && (c17386w = this.f55543b) != C17386W.f55489d) {
            C17386W c17386w2 = new C17386W(runnable, executor);
            do {
                c17386w2.f55492c = c17386w;
                if (AbstractC17423e0.f55541g.mo22014e(this, c17386w, c17386w2)) {
                    return;
                } else {
                    c17386w = this.f55543b;
                }
            } while (c17386w != C17386W.f55489d);
        }
        m22003k(runnable, executor);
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
        if (this.f55542a instanceof C17374T) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            m22007i(sb2);
        } else {
            int length = sb2.length();
            sb2.append("PENDING");
            Object obj = this.f55542a;
            if (obj instanceof RunnableC17378U) {
                sb2.append(", setFuture=[");
                InterfaceFutureC17478p0<? extends V> interfaceFutureC17478p0 = ((RunnableC17378U) obj).f55483b;
                try {
                    if (interfaceFutureC17478p0 == this) {
                        sb2.append("this future");
                    } else {
                        sb2.append(interfaceFutureC17478p0);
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
                    strConcat = mo22005d();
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
                    C6263a.m8587a(sb2, ", info=[", strConcat, "]");
                }
            }
            if (isDone()) {
                sb2.delete(length, sb2.length());
                m22007i(sb2);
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
            Object obj = this.f55542a;
            if ((obj != null) & m21999f(obj)) {
                return m21998c(obj);
            }
            long j12 = 0;
            long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                C17418d0 c17418d0 = this.f55544c;
                C17418d0 c17418d1 = C17418d0.f55534c;
                if (c17418d0 != c17418d1) {
                    C17418d0 c17418d2 = new C17418d0();
                    while (true) {
                        AbstractC17398Z abstractC17398Z = AbstractC17423e0.f55541g;
                        abstractC17398Z.mo22012c(c17418d2, c17418d0);
                        if (abstractC17398Z.mo22016g(this, c17418d0, c17418d2)) {
                            j11 = j12;
                            do {
                                LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f55542a;
                                    if ((obj2 != null) & m21999f(obj2)) {
                                        return m21998c(obj2);
                                    }
                                    nanos = jNanoTime - System.nanoTime();
                                } else {
                                    m22049b(c17418d2);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            m22049b(c17418d2);
                            break;
                        }
                        long j13 = j12;
                        c17418d0 = this.f55544c;
                        if (c17418d0 != c17418d1) {
                            j12 = j13;
                        }
                    }
                }
                Object obj3 = this.f55542a;
                Objects.requireNonNull(obj3);
                return m21998c(obj3);
            }
            j11 = 0;
            while (nanos > j11) {
                Object obj4 = this.f55542a;
                if ((obj4 != null) & m21999f(obj4)) {
                    return m21998c(obj4);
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
                boolean z10 = jConvert == j11 || nanos2 > 1000;
                if (jConvert > j11) {
                    String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                    if (z10) {
                        strConcat3 = strConcat3.concat(",");
                    }
                    strConcat2 = strConcat3.concat(" ");
                }
                if (z10) {
                    strConcat2 = strConcat2 + nanos2 + " nanoseconds ";
                }
                strConcat = strConcat2.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(strConcat.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(C2495e.m3980a(strConcat, " for ", string));
        }
        throw new InterruptedException();
    }

    /* JADX INFO: renamed from: e */
    public void mo22006e() {
    }
}
