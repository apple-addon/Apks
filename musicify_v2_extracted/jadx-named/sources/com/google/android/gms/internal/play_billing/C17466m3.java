package com.google.android.gms.internal.play_billing;

import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import p195J3.C2495e;
import p196J4.C2802w1;
import p399T1.C6263a;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.m3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C17466m3 implements InterfaceFutureC17478p0 {

    /* JADX INFO: renamed from: d */
    public static final boolean f55583d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e */
    public static final Logger f55584e = Logger.getLogger(C17466m3.class.getName());

    /* JADX INFO: renamed from: f */
    public static final AbstractC17443i0 f55585f;

    /* JADX INFO: renamed from: g */
    public static final Object f55586g;

    /* JADX INFO: renamed from: a */
    public volatile Object f55587a;

    /* JADX INFO: renamed from: b */
    public volatile C17522z1 f55588b;

    /* JADX INFO: renamed from: c */
    public volatile C17461l3 f55589c;

    static {
        AbstractC17443i0 c17406a3;
        try {
            c17406a3 = new C17465m2(AtomicReferenceFieldUpdater.newUpdater(C17461l3.class, Thread.class, CarrierLinkQueryParameters.ADAM_ID), AtomicReferenceFieldUpdater.newUpdater(C17461l3.class, C17461l3.class, "b"), AtomicReferenceFieldUpdater.newUpdater(C17466m3.class, C17461l3.class, "c"), AtomicReferenceFieldUpdater.newUpdater(C17466m3.class, C17522z1.class, "b"), AtomicReferenceFieldUpdater.newUpdater(C17466m3.class, Object.class, CarrierLinkQueryParameters.ADAM_ID));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            c17406a3 = new C17406a3();
        }
        Throwable th3 = th;
        f55585f = c17406a3;
        if (th3 != null) {
            f55584e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th3);
        }
        f55586g = new Object();
    }

    /* JADX INFO: renamed from: b */
    public static void m22116b(C17466m3 c17466m3) {
        C17461l3 c17461l3;
        AbstractC17443i0 abstractC17443i0;
        C17522z1 c17522z1;
        do {
            c17461l3 = c17466m3.f55589c;
            abstractC17443i0 = f55585f;
        } while (!abstractC17443i0.mo22031e(c17466m3, c17461l3, C17461l3.f55573c));
        while (c17461l3 != null) {
            Thread thread = c17461l3.f55574a;
            if (thread != null) {
                c17461l3.f55574a = null;
                LockSupport.unpark(thread);
            }
            c17461l3 = c17461l3.f55575b;
        }
        do {
            c17522z1 = c17466m3.f55588b;
        } while (!abstractC17443i0.mo22029c(c17466m3, c17522z1, C17522z1.f55628d));
        C17522z1 c17522z2 = null;
        while (c17522z1 != null) {
            C17522z1 c17522z3 = c17522z1.f55631c;
            c17522z1.f55631c = c17522z2;
            c17522z2 = c17522z1;
            c17522z1 = c17522z3;
        }
        while (c17522z2 != null) {
            Runnable runnable = c17522z2.f55629a;
            C17522z1 c17522z4 = c17522z2.f55631c;
            if (runnable instanceof RunnableC17326G2) {
                ((RunnableC17326G2) runnable).getClass();
                throw null;
            }
            m22117d(runnable, c17522z2.f55630b);
            c17522z2 = c17522z4;
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m22117d(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f55584e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", C2802w1.m4655d("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e10);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final Object m22118f(Object obj) throws ExecutionException {
        if (obj instanceof C17501u0) {
            CancellationException cancellationException = ((C17501u0) obj).f55618a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof C17404a1) {
            throw new ExecutionException(((C17404a1) obj).f55521a);
        }
        if (obj == f55586g) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public String mo22119a() {
        Object obj = this.f55587a;
        if (obj instanceof RunnableC17326G2) {
            ((RunnableC17326G2) obj).getClass();
            return "setFuture=[null]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    /* JADX INFO: renamed from: c */
    public final void m22120c(StringBuilder sb2) {
        Object obj;
        boolean z10 = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z10 = true;
                } catch (Throwable th2) {
                    if (z10) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            } catch (CancellationException unused2) {
                sb2.append("CANCELLED");
                return;
            } catch (RuntimeException e10) {
                sb2.append("UNKNOWN, cause=[");
                sb2.append(e10.getClass());
                sb2.append(" thrown from get()]");
                return;
            } catch (ExecutionException e11) {
                sb2.append("FAILURE, cause=[");
                sb2.append(e11.getCause());
                sb2.append("]");
                return;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        sb2.append("SUCCESS, result=[");
        sb2.append(obj == this ? "this future" : String.valueOf(obj));
        sb2.append("]");
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        C17501u0 c17501u0;
        Object obj = this.f55587a;
        if ((obj instanceof RunnableC17326G2) | (obj == null)) {
            if (f55583d) {
                c17501u0 = new C17501u0(new CancellationException("Future.cancel() was called."));
            } else {
                c17501u0 = z10 ? C17501u0.f55616b : C17501u0.f55617c;
            }
            while (!f55585f.mo22030d(this, obj, c17501u0)) {
                obj = this.f55587a;
                if (!(obj instanceof RunnableC17326G2)) {
                }
            }
            m22116b(this);
            if (!(obj instanceof RunnableC17326G2)) {
                return true;
            }
            ((RunnableC17326G2) obj).getClass();
            throw null;
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final void m22121e(C17461l3 c17461l3) {
        c17461l3.f55574a = null;
        while (true) {
            C17461l3 c17461l4 = this.f55589c;
            if (c17461l4 != C17461l3.f55573c) {
                C17461l3 c17461l5 = null;
                while (c17461l4 != null) {
                    C17461l3 c17461l6 = c17461l4.f55575b;
                    if (c17461l4.f55574a != null) {
                        c17461l5 = c17461l4;
                    } else if (c17461l5 != null) {
                        c17461l5.f55575b = c17461l6;
                        if (c17461l5.f55574a == null) {
                        }
                    } else if (!f55585f.mo22031e(this, c17461l4, c17461l6)) {
                    }
                    c17461l4 = c17461l6;
                }
                return;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f55587a;
        if ((obj2 != null) && (!(obj2 instanceof RunnableC17326G2))) {
            return m22118f(obj2);
        }
        C17461l3 c17461l3 = this.f55589c;
        C17461l3 c17461l4 = C17461l3.f55573c;
        if (c17461l3 != c17461l4) {
            C17461l3 c17461l5 = new C17461l3();
            do {
                AbstractC17443i0 abstractC17443i0 = f55585f;
                abstractC17443i0.mo22027a(c17461l5, c17461l3);
                if (abstractC17443i0.mo22031e(this, c17461l3, c17461l5)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            m22121e(c17461l5);
                            throw new InterruptedException();
                        }
                        obj = this.f55587a;
                    } while (!((obj != null) & (!(obj instanceof RunnableC17326G2))));
                    return m22118f(obj);
                }
                c17461l3 = this.f55589c;
            } while (c17461l3 != c17461l4);
        }
        return m22118f(this.f55587a);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f55587a instanceof C17501u0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f55587a;
        return (obj != null) & (!(obj instanceof RunnableC17326G2));
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC17478p0
    /* JADX INFO: renamed from: p */
    public final void mo22008p(Runnable runnable, Executor executor) {
        executor.getClass();
        C17522z1 c17522z1 = this.f55588b;
        C17522z1 c17522z2 = C17522z1.f55628d;
        if (c17522z1 != c17522z2) {
            C17522z1 c17522z3 = new C17522z1(runnable, executor);
            do {
                c17522z3.f55631c = c17522z1;
                if (f55585f.mo22029c(this, c17522z1, c17522z3)) {
                    return;
                } else {
                    c17522z1 = this.f55588b;
                }
            } while (c17522z1 != c17522z2);
        }
        m22117d(runnable, executor);
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (this.f55587a instanceof C17501u0) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            m22120c(sb2);
        } else {
            try {
                strConcat = mo22119a();
            } catch (RuntimeException e10) {
                strConcat = "Exception thrown from implementation: ".concat(String.valueOf(e10.getClass()));
            }
            if (strConcat != null && !strConcat.isEmpty()) {
                C6263a.m8587a(sb2, "PENDING, info=[", strConcat, "]");
            } else if (isDone()) {
                m22120c(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        boolean z10;
        long nanos = timeUnit.toNanos(j10);
        if (!Thread.interrupted()) {
            Object obj = this.f55587a;
            if ((obj != null) & (!(obj instanceof RunnableC17326G2))) {
                return m22118f(obj);
            }
            long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                C17461l3 c17461l3 = this.f55589c;
                C17461l3 c17461l4 = C17461l3.f55573c;
                if (c17461l3 != c17461l4) {
                    C17461l3 c17461l5 = new C17461l3();
                    z10 = true;
                    while (true) {
                        AbstractC17443i0 abstractC17443i0 = f55585f;
                        abstractC17443i0.mo22027a(c17461l5, c17461l3);
                        if (abstractC17443i0.mo22031e(this, c17461l3, c17461l5)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f55587a;
                                    if ((obj2 != null) & (!(obj2 instanceof RunnableC17326G2))) {
                                        return m22118f(obj2);
                                    }
                                    nanos = jNanoTime - System.nanoTime();
                                } else {
                                    m22121e(c17461l5);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            m22121e(c17461l5);
                            break;
                        }
                        c17461l3 = this.f55589c;
                        if (c17461l3 == c17461l4) {
                        }
                    }
                }
                return m22118f(this.f55587a);
            }
            z10 = true;
            while (nanos > 0) {
                Object obj3 = this.f55587a;
                if ((obj3 != null ? z10 : false) & (!(obj3 instanceof RunnableC17326G2))) {
                    return m22118f(obj3);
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
            if (nanos + 1000 < 0) {
                String strConcat2 = strConcat.concat(" (plus ");
                long j11 = -nanos;
                long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
                long nanos2 = j11 - timeUnit.toNanos(jConvert);
                if (jConvert != 0 && nanos2 <= 1000) {
                    z10 = false;
                }
                if (jConvert > 0) {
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
}
