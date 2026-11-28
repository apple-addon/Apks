package Zf;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o<V> implements q<V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o f28426b = new o(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Logger f28427c = Logger.getLogger(o.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V f28428a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<V> extends b.i<V> {
    }

    public o(V v9) {
        this.f28428a = v9;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final V get() {
        return this.f28428a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    @Override // Zf.q
    public final void o(Runnable runnable, Executor executor) {
        F3.m.u(executor, "Executor was null.");
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            Level level = Level.SEVERE;
            String strValueOf = String.valueOf(runnable);
            String strValueOf2 = String.valueOf(executor);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + strValueOf.length() + 57);
            sb2.append("RuntimeException while executing runnable ");
            sb2.append(strValueOf);
            sb2.append(" with executor ");
            sb2.append(strValueOf2);
            f28427c.log(level, sb2.toString(), (Throwable) e10);
        }
    }

    public final String toString() {
        String string = super.toString();
        String strValueOf = String.valueOf(this.f28428a);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + A.c.c(27, string));
        sb2.append(string);
        sb2.append("[status=SUCCESS, result=[");
        sb2.append(strValueOf);
        sb2.append("]]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final V get(long j10, TimeUnit timeUnit) throws ExecutionException {
        timeUnit.getClass();
        return this.f28428a;
    }
}
