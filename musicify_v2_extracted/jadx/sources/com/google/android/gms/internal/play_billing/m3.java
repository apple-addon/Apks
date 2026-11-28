package com.google.android.gms.internal.play_billing;

import J3.C1334e;
import J4.C1480w1;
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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class m3 implements InterfaceFutureC4801p0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f54138d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Logger f54139e = Logger.getLogger(m3.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AbstractC4773i0 f54140f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f54141g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile Object f54142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile C4841z1 f54143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile l3 f54144c;

    static {
        AbstractC4773i0 a3Var;
        try {
            a3Var = new C4791m2(AtomicReferenceFieldUpdater.newUpdater(l3.class, Thread.class, CarrierLinkQueryParameters.ADAM_ID), AtomicReferenceFieldUpdater.newUpdater(l3.class, l3.class, "b"), AtomicReferenceFieldUpdater.newUpdater(m3.class, l3.class, "c"), AtomicReferenceFieldUpdater.newUpdater(m3.class, C4841z1.class, "b"), AtomicReferenceFieldUpdater.newUpdater(m3.class, Object.class, CarrierLinkQueryParameters.ADAM_ID));
            th = null;
        } catch (Throwable th2) {
            th = th2;
            a3Var = new a3();
        }
        Throwable th3 = th;
        f54140f = a3Var;
        if (th3 != null) {
            f54139e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th3);
        }
        f54141g = new Object();
    }

    public static void b(m3 m3Var) {
        l3 l3Var;
        AbstractC4773i0 abstractC4773i0;
        C4841z1 c4841z1;
        do {
            l3Var = m3Var.f54144c;
            abstractC4773i0 = f54140f;
        } while (!abstractC4773i0.e(m3Var, l3Var, l3.f54128c));
        while (l3Var != null) {
            Thread thread = l3Var.f54129a;
            if (thread != null) {
                l3Var.f54129a = null;
                LockSupport.unpark(thread);
            }
            l3Var = l3Var.f54130b;
        }
        do {
            c4841z1 = m3Var.f54143b;
        } while (!abstractC4773i0.c(m3Var, c4841z1, C4841z1.f54183d));
        C4841z1 c4841z2 = null;
        while (c4841z1 != null) {
            C4841z1 c4841z3 = c4841z1.f54186c;
            c4841z1.f54186c = c4841z2;
            c4841z2 = c4841z1;
            c4841z1 = c4841z3;
        }
        while (c4841z2 != null) {
            Runnable runnable = c4841z2.f54184a;
            C4841z1 c4841z4 = c4841z2.f54186c;
            if (runnable instanceof G2) {
                ((G2) runnable).getClass();
                throw null;
            }
            d(runnable, c4841z2.f54185b);
            c4841z2 = c4841z4;
        }
    }

    public static void d(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f54139e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", C1480w1.d("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e10);
        }
    }

    public static final Object f(Object obj) throws ExecutionException {
        if (obj instanceof C4820u0) {
            CancellationException cancellationException = ((C4820u0) obj).f54173a;
            CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
            cancellationException2.initCause(cancellationException);
            throw cancellationException2;
        }
        if (obj instanceof C4742a1) {
            throw new ExecutionException(((C4742a1) obj).f54076a);
        }
        if (obj == f54141g) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String a() {
        Object obj = this.f54142a;
        if (obj instanceof G2) {
            ((G2) obj).getClass();
            return "setFuture=[null]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void c(StringBuilder sb2) {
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
        C4820u0 c4820u0;
        Object obj = this.f54142a;
        if ((obj instanceof G2) | (obj == null)) {
            if (f54138d) {
                c4820u0 = new C4820u0(new CancellationException("Future.cancel() was called."));
            } else {
                c4820u0 = z10 ? C4820u0.f54171b : C4820u0.f54172c;
            }
            while (!f54140f.d(this, obj, c4820u0)) {
                obj = this.f54142a;
                if (!(obj instanceof G2)) {
                }
            }
            b(this);
            if (!(obj instanceof G2)) {
                return true;
            }
            ((G2) obj).getClass();
            throw null;
        }
        return false;
    }

    public final void e(l3 l3Var) {
        l3Var.f54129a = null;
        while (true) {
            l3 l3Var2 = this.f54144c;
            if (l3Var2 != l3.f54128c) {
                l3 l3Var3 = null;
                while (l3Var2 != null) {
                    l3 l3Var4 = l3Var2.f54130b;
                    if (l3Var2.f54129a != null) {
                        l3Var3 = l3Var2;
                    } else if (l3Var3 != null) {
                        l3Var3.f54130b = l3Var4;
                        if (l3Var3.f54129a == null) {
                        }
                    } else if (!f54140f.e(this, l3Var2, l3Var4)) {
                    }
                    l3Var2 = l3Var4;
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
        Object obj2 = this.f54142a;
        if ((obj2 != null) && (!(obj2 instanceof G2))) {
            return f(obj2);
        }
        l3 l3Var = this.f54144c;
        l3 l3Var2 = l3.f54128c;
        if (l3Var != l3Var2) {
            l3 l3Var3 = new l3();
            do {
                AbstractC4773i0 abstractC4773i0 = f54140f;
                abstractC4773i0.a(l3Var3, l3Var);
                if (abstractC4773i0.e(this, l3Var, l3Var3)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            e(l3Var3);
                            throw new InterruptedException();
                        }
                        obj = this.f54142a;
                    } while (!((obj != null) & (!(obj instanceof G2))));
                    return f(obj);
                }
                l3Var = this.f54144c;
            } while (l3Var != l3Var2);
        }
        return f(this.f54142a);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f54142a instanceof C4820u0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f54142a;
        return (obj != null) & (!(obj instanceof G2));
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceFutureC4801p0
    public final void p(Runnable runnable, Executor executor) {
        executor.getClass();
        C4841z1 c4841z1 = this.f54143b;
        C4841z1 c4841z2 = C4841z1.f54183d;
        if (c4841z1 != c4841z2) {
            C4841z1 c4841z3 = new C4841z1(runnable, executor);
            do {
                c4841z3.f54186c = c4841z1;
                if (f54140f.c(this, c4841z1, c4841z3)) {
                    return;
                } else {
                    c4841z1 = this.f54143b;
                }
            } while (c4841z1 != c4841z2);
        }
        d(runnable, executor);
    }

    public final String toString() {
        String strConcat;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (this.f54142a instanceof C4820u0) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            c(sb2);
        } else {
            try {
                strConcat = a();
            } catch (RuntimeException e10) {
                strConcat = "Exception thrown from implementation: ".concat(String.valueOf(e10.getClass()));
            }
            if (strConcat != null && !strConcat.isEmpty()) {
                T1.a.a(sb2, "PENDING, info=[", strConcat, "]");
            } else if (isDone()) {
                c(sb2);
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
            Object obj = this.f54142a;
            if ((obj != null) & (!(obj instanceof G2))) {
                return f(obj);
            }
            long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                l3 l3Var = this.f54144c;
                l3 l3Var2 = l3.f54128c;
                if (l3Var != l3Var2) {
                    l3 l3Var3 = new l3();
                    z10 = true;
                    while (true) {
                        AbstractC4773i0 abstractC4773i0 = f54140f;
                        abstractC4773i0.a(l3Var3, l3Var);
                        if (abstractC4773i0.e(this, l3Var, l3Var3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f54142a;
                                    if ((obj2 != null) & (!(obj2 instanceof G2))) {
                                        return f(obj2);
                                    }
                                    nanos = jNanoTime - System.nanoTime();
                                } else {
                                    e(l3Var3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            e(l3Var3);
                            break;
                        }
                        l3Var = this.f54144c;
                        if (l3Var == l3Var2) {
                        }
                    }
                }
                return f(this.f54142a);
            }
            z10 = true;
            while (nanos > 0) {
                Object obj3 = this.f54142a;
                if ((obj3 != null ? z10 : false) & (!(obj3 instanceof G2))) {
                    return f(obj3);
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
            throw new TimeoutException(C1334e.a(strConcat, " for ", string));
        }
        throw new InterruptedException();
    }
}
