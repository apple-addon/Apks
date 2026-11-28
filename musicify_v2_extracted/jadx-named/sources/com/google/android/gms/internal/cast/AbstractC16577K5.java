package com.google.android.gms.internal.cast;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import p118F9.C1365k;
import p174I3.C2212d;
import p195J3.C2446B;
import p399T1.C6263a;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.K5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC16577K5<V> extends AbstractC16648T5<V> {
    /* JADX INFO: renamed from: e */
    public static Object m20406e(Object obj) throws ExecutionException {
        if (obj instanceof C16537F5) {
            RuntimeException runtimeException = ((C16537F5) obj).f54341b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof C16553H5) {
            throw new ExecutionException(((C16553H5) obj).f54356a);
        }
        if (obj == AbstractC16648T5.f54428e) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m20407g(Object obj) {
        return !(obj instanceof RunnableC16545G5);
    }

    /* JADX INFO: renamed from: r */
    public static Object m20408r(AbstractC16577K5 abstractC16577K5) throws ExecutionException {
        Object obj;
        boolean z10 = false;
        while (true) {
            try {
                obj = abstractC16577K5.get();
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
        return obj;
    }

    /* JADX INFO: renamed from: s */
    public static void m20409s(AbstractC16577K5 abstractC16577K5) {
        abstractC16577K5.getClass();
        for (C16640S5 c16640s5Mo20430e = AbstractC16648T5.f54431h.mo20430e(abstractC16577K5); c16640s5Mo20430e != null; c16640s5Mo20430e = c16640s5Mo20430e.f54424b) {
            Thread thread = c16640s5Mo20430e.f54423a;
            if (thread != null) {
                c16640s5Mo20430e.f54423a = null;
                LockSupport.unpark(thread);
            }
        }
        abstractC16577K5.mo20411n();
        C16561I5 c16561i5Mo20431f = AbstractC16648T5.f54431h.mo20431f(abstractC16577K5, C16561I5.f54364d);
        C16561I5 c16561i5 = null;
        while (c16561i5Mo20431f != null) {
            C16561I5 c16561i6 = c16561i5Mo20431f.f54367c;
            c16561i5Mo20431f.f54367c = c16561i5;
            c16561i5 = c16561i5Mo20431f;
            c16561i5Mo20431f = c16561i6;
        }
        while (c16561i5 != null) {
            Runnable runnable = c16561i5.f54365a;
            C16561I5 c16561i7 = c16561i5.f54367c;
            Objects.requireNonNull(runnable);
            if (runnable instanceof RunnableC16545G5) {
                throw null;
            }
            Executor executor = c16561i5.f54366b;
            Objects.requireNonNull(executor);
            m20410u(runnable, executor);
            c16561i5 = c16561i7;
        }
    }

    /* JADX INFO: renamed from: u */
    public static void m20410u(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            Logger loggerM20488a = AbstractC16648T5.f54429f.m20488a();
            Level level = Level.SEVERE;
            String strValueOf = String.valueOf(runnable);
            String strValueOf2 = String.valueOf(executor);
            loggerM20488a.logp(level, "com.google.common.util.concurrent.AbstractFuture", "executeListener", C2212d.m3578e(new StringBuilder(strValueOf.length() + 57 + strValueOf2.length()), "RuntimeException while executing runnable ", strValueOf, " with executor ", strValueOf2), (Throwable) e10);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        C16537F5 c16537f5;
        Object obj = this.f54432b;
        if ((obj instanceof RunnableC16545G5) | (obj == null)) {
            if (AbstractC16648T5.f54430g) {
                c16537f5 = new C16537F5(z10, new CancellationException("Future.cancel() was called."));
            } else {
                c16537f5 = z10 ? C16537F5.f54338c : C16537F5.f54339d;
                Objects.requireNonNull(c16537f5);
            }
            while (!AbstractC16648T5.f54431h.mo20432g(this, obj, c16537f5)) {
                obj = this.f54432b;
                if (m20407g(obj)) {
                }
            }
            m20409s(this);
            if (!(obj instanceof RunnableC16545G5)) {
                return true;
            }
            ((RunnableC16545G5) obj).getClass();
            throw null;
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws ExecutionException, InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f54432b;
        if ((obj2 != null) && m20407g(obj2)) {
            return m20406e(obj2);
        }
        C16640S5 c16640s5 = this.f54434d;
        C16640S5 c16640s6 = C16640S5.f54422c;
        if (c16640s5 != c16640s6) {
            C16640S5 c16640s7 = new C16640S5();
            do {
                AbstractC16585L5 abstractC16585L5 = AbstractC16648T5.f54431h;
                abstractC16585L5.mo20427b(c16640s7, c16640s5);
                if (abstractC16585L5.mo20428c(this, c16640s5, c16640s7)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            m20457a(c16640s7);
                            throw new InterruptedException();
                        }
                        obj = this.f54432b;
                    } while (!((obj != null) & m20407g(obj)));
                    return m20406e(obj);
                }
                c16640s5 = this.f54434d;
            } while (c16640s5 != c16640s6);
        }
        Object obj3 = this.f54432b;
        Objects.requireNonNull(obj3);
        return m20406e(obj3);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f54432b instanceof C16537F5;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f54432b;
        return (obj != null) & m20407g(obj);
    }

    @Override // p533Zf.InterfaceFutureC8297q
    /* JADX INFO: renamed from: o */
    public final void mo8594o(Runnable runnable, Executor executor) {
        C16561I5 c16561i5;
        C16667W0.m20462a(executor, "Executor was null.");
        if (!isDone() && (c16561i5 = this.f54433c) != C16561I5.f54364d) {
            C16561I5 c16561i6 = new C16561I5(runnable, executor);
            do {
                c16561i6.f54367c = c16561i5;
                if (AbstractC16648T5.f54431h.mo20429d(this, c16561i5, c16561i6)) {
                    return;
                } else {
                    c16561i5 = this.f54433c;
                }
            } while (c16561i5 != C16561I5.f54364d);
        }
        m20410u(runnable, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q */
    public String mo20412q() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        long delay = ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS);
        StringBuilder sb2 = new StringBuilder(String.valueOf(delay).length() + 21);
        sb2.append("remaining delay=[");
        sb2.append(delay);
        sb2.append(" ms]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: t */
    public final void m20413t(StringBuilder sb2) {
        try {
            Object objM20408r = m20408r(this);
            sb2.append("SUCCESS, result=[");
            if (objM20408r == null) {
                sb2.append("null");
            } else if (objM20408r == this) {
                sb2.append("this future");
            } else {
                sb2.append(objM20408r.getClass().getName());
                sb2.append("@");
                sb2.append(Integer.toHexString(System.identityHashCode(objM20408r)));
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

    @Override // com.google.android.gms.internal.cast.AbstractC16709b1
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb2.append(getClass().getSimpleName());
        } else {
            sb2.append(getClass().getName());
        }
        sb2.append('@');
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[status=");
        if (this.f54432b instanceof C16537F5) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            m20413t(sb2);
        } else {
            int length = sb2.length();
            sb2.append("PENDING");
            Object obj = this.f54432b;
            String strConcat = null;
            if (obj instanceof RunnableC16545G5) {
                sb2.append(", setFuture=[");
                ((RunnableC16545G5) obj).getClass();
                try {
                    sb2.append((Object) null);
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
                    String strMo20412q = mo20412q();
                    if (strMo20412q != null && !strMo20412q.isEmpty()) {
                        strConcat = strMo20412q;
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
                m20413t(sb2);
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long j11;
        boolean z10;
        long nanos = timeUnit.toNanos(j10);
        if (!Thread.interrupted()) {
            Object obj = this.f54432b;
            if ((obj != null) & m20407g(obj)) {
                return m20406e(obj);
            }
            long j12 = 0;
            long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                C16640S5 c16640s5 = this.f54434d;
                C16640S5 c16640s6 = C16640S5.f54422c;
                if (c16640s5 != c16640s6) {
                    C16640S5 c16640s7 = new C16640S5();
                    z10 = true;
                    while (true) {
                        AbstractC16585L5 abstractC16585L5 = AbstractC16648T5.f54431h;
                        abstractC16585L5.mo20427b(c16640s7, c16640s5);
                        if (abstractC16585L5.mo20428c(this, c16640s5, c16640s7)) {
                            j11 = j12;
                            do {
                                LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f54432b;
                                    if ((obj2 != null) & m20407g(obj2)) {
                                        return m20406e(obj2);
                                    }
                                    nanos = jNanoTime - System.nanoTime();
                                } else {
                                    m20457a(c16640s7);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            m20457a(c16640s7);
                            break;
                        }
                        long j13 = j12;
                        c16640s5 = this.f54434d;
                        if (c16640s5 != c16640s6) {
                            j12 = j13;
                        }
                    }
                }
                Object obj3 = this.f54432b;
                Objects.requireNonNull(obj3);
                return m20406e(obj3);
            }
            j11 = 0;
            z10 = true;
            while (nanos > j11) {
                Object obj4 = this.f54432b;
                if ((obj4 != null ? z10 : false) & m20407g(obj4)) {
                    return m20406e(obj4);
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
            String lowerCase2 = timeUnit.toString().toLowerCase(locale);
            StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 8 + String.valueOf(lowerCase2).length());
            C2446B.m3849c(sb2, "Waited ", j10, " ");
            sb2.append(lowerCase2);
            String string3 = sb2.toString();
            if (nanos + 1000 < j11) {
                String strConcat = string3.concat(" (plus ");
                long j14 = -nanos;
                long jConvert = timeUnit.convert(j14, TimeUnit.NANOSECONDS);
                long nanos2 = j14 - timeUnit.toNanos(jConvert);
                boolean z11 = (jConvert == j11 || nanos2 > 1000) ? z10 : false;
                if (jConvert > j11) {
                    StringBuilder sb3 = new StringBuilder(String.valueOf(jConvert).length() + strConcat.length() + 1 + String.valueOf(lowerCase).length());
                    C2446B.m3849c(sb3, strConcat, jConvert, " ");
                    sb3.append(lowerCase);
                    String string4 = sb3.toString();
                    if (z11) {
                        string4 = string4.concat(",");
                    }
                    strConcat = string4.concat(" ");
                }
                if (z11) {
                    StringBuilder sb4 = new StringBuilder(String.valueOf(nanos2).length() + strConcat.length() + 13);
                    sb4.append(strConcat);
                    sb4.append(nanos2);
                    sb4.append(" nanoseconds ");
                    strConcat = sb4.toString();
                }
                string3 = strConcat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(string3.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(C1365k.m2299c(new StringBuilder(string3.length() + 5 + String.valueOf(string).length()), string3, " for ", string));
        }
        throw new InterruptedException();
    }

    /* JADX INFO: renamed from: n */
    public void mo20411n() {
    }
}
