package com.google.android.gms.internal.cast;

import I3.C1283d;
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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class K5<V> extends T5<V> {
    public static Object e(Object obj) throws ExecutionException {
        if (obj instanceof F5) {
            RuntimeException runtimeException = ((F5) obj).f52905b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(runtimeException);
            throw cancellationException;
        }
        if (obj instanceof H5) {
            throw new ExecutionException(((H5) obj).f52920a);
        }
        if (obj == T5.f52992e) {
            return null;
        }
        return obj;
    }

    public static boolean g(Object obj) {
        return !(obj instanceof G5);
    }

    public static Object r(K5 k10) throws ExecutionException {
        Object obj;
        boolean z10 = false;
        while (true) {
            try {
                obj = k10.get();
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

    public static void s(K5 k10) {
        k10.getClass();
        for (S5 s5E = T5.f52995h.e(k10); s5E != null; s5E = s5E.f52988b) {
            Thread thread = s5E.f52987a;
            if (thread != null) {
                s5E.f52987a = null;
                LockSupport.unpark(thread);
            }
        }
        k10.n();
        I5 i5F = T5.f52995h.f(k10, I5.f52928d);
        I5 i10 = null;
        while (i5F != null) {
            I5 i11 = i5F.f52931c;
            i5F.f52931c = i10;
            i10 = i5F;
            i5F = i11;
        }
        while (i10 != null) {
            Runnable runnable = i10.f52929a;
            I5 i12 = i10.f52931c;
            Objects.requireNonNull(runnable);
            if (runnable instanceof G5) {
                throw null;
            }
            Executor executor = i10.f52930b;
            Objects.requireNonNull(executor);
            u(runnable, executor);
            i10 = i12;
        }
    }

    public static void u(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e10) {
            Logger loggerA = T5.f52993f.a();
            Level level = Level.SEVERE;
            String strValueOf = String.valueOf(runnable);
            String strValueOf2 = String.valueOf(executor);
            loggerA.logp(level, "com.google.common.util.concurrent.AbstractFuture", "executeListener", C1283d.e(new StringBuilder(strValueOf.length() + 57 + strValueOf2.length()), "RuntimeException while executing runnable ", strValueOf, " with executor ", strValueOf2), (Throwable) e10);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        F5 f10;
        Object obj = this.f52996b;
        if ((obj instanceof G5) | (obj == null)) {
            if (T5.f52994g) {
                f10 = new F5(z10, new CancellationException("Future.cancel() was called."));
            } else {
                f10 = z10 ? F5.f52902c : F5.f52903d;
                Objects.requireNonNull(f10);
            }
            while (!T5.f52995h.g(this, obj, f10)) {
                obj = this.f52996b;
                if (g(obj)) {
                }
            }
            s(this);
            if (!(obj instanceof G5)) {
                return true;
            }
            ((G5) obj).getClass();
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
        Object obj2 = this.f52996b;
        if ((obj2 != null) && g(obj2)) {
            return e(obj2);
        }
        S5 s10 = this.f52998d;
        S5 s11 = S5.f52986c;
        if (s10 != s11) {
            S5 s12 = new S5();
            do {
                L5 l10 = T5.f52995h;
                l10.b(s12, s10);
                if (l10.c(this, s10, s12)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            a(s12);
                            throw new InterruptedException();
                        }
                        obj = this.f52996b;
                    } while (!((obj != null) & g(obj)));
                    return e(obj);
                }
                s10 = this.f52998d;
            } while (s10 != s11);
        }
        Object obj3 = this.f52996b;
        Objects.requireNonNull(obj3);
        return e(obj3);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f52996b instanceof F5;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f52996b;
        return (obj != null) & g(obj);
    }

    @Override // Zf.q
    public final void o(Runnable runnable, Executor executor) {
        I5 i10;
        W0.a(executor, "Executor was null.");
        if (!isDone() && (i10 = this.f52997c) != I5.f52928d) {
            I5 i11 = new I5(runnable, executor);
            do {
                i11.f52931c = i10;
                if (T5.f52995h.d(this, i10, i11)) {
                    return;
                } else {
                    i10 = this.f52997c;
                }
            } while (i10 != I5.f52928d);
        }
        u(runnable, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String q() {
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

    public final void t(StringBuilder sb2) {
        try {
            Object objR = r(this);
            sb2.append("SUCCESS, result=[");
            if (objR == null) {
                sb2.append("null");
            } else if (objR == this) {
                sb2.append("this future");
            } else {
                sb2.append(objR.getClass().getName());
                sb2.append("@");
                sb2.append(Integer.toHexString(System.identityHashCode(objR)));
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

    @Override // com.google.android.gms.internal.cast.AbstractC4362b1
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
        if (this.f52996b instanceof F5) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            t(sb2);
        } else {
            int length = sb2.length();
            sb2.append("PENDING");
            Object obj = this.f52996b;
            String strConcat = null;
            if (obj instanceof G5) {
                sb2.append(", setFuture=[");
                ((G5) obj).getClass();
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
                    String strQ = q();
                    if (strQ != null && !strQ.isEmpty()) {
                        strConcat = strQ;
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
                t(sb2);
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
            Object obj = this.f52996b;
            if ((obj != null) & g(obj)) {
                return e(obj);
            }
            long j12 = 0;
            long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
            if (nanos >= 1000) {
                S5 s10 = this.f52998d;
                S5 s11 = S5.f52986c;
                if (s10 != s11) {
                    S5 s12 = new S5();
                    z10 = true;
                    while (true) {
                        L5 l10 = T5.f52995h;
                        l10.b(s12, s10);
                        if (l10.c(this, s10, s12)) {
                            j11 = j12;
                            do {
                                LockSupport.parkNanos(this, Math.min(nanos, 2147483647999999999L));
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.f52996b;
                                    if ((obj2 != null) & g(obj2)) {
                                        return e(obj2);
                                    }
                                    nanos = jNanoTime - System.nanoTime();
                                } else {
                                    a(s12);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            a(s12);
                            break;
                        }
                        long j13 = j12;
                        s10 = this.f52998d;
                        if (s10 != s11) {
                            j12 = j13;
                        }
                    }
                }
                Object obj3 = this.f52996b;
                Objects.requireNonNull(obj3);
                return e(obj3);
            }
            j11 = 0;
            z10 = true;
            while (nanos > j11) {
                Object obj4 = this.f52996b;
                if ((obj4 != null ? z10 : false) & g(obj4)) {
                    return e(obj4);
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
            J3.B.c(sb2, "Waited ", j10, " ");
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
                    J3.B.c(sb3, strConcat, jConvert, " ");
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
            throw new TimeoutException(F9.k.c(new StringBuilder(string3.length() + 5 + String.valueOf(string).length()), string3, " for ", string));
        }
        throw new InterruptedException();
    }

    public void n() {
    }
}
