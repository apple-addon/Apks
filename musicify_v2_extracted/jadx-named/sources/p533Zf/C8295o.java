package p533Zf;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import p000A.C0002c;
import p112F3.C1255m;

/* JADX INFO: renamed from: Zf.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8295o<V> implements InterfaceFutureC8297q<V> {

    /* JADX INFO: renamed from: b */
    public static final C8295o f28833b = new C8295o(null);

    /* JADX INFO: renamed from: c */
    public static final Logger f28834c = Logger.getLogger(C8295o.class.getName());

    /* JADX INFO: renamed from: a */
    public final V f28835a;

    /* JADX INFO: renamed from: Zf.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<V> extends AbstractC8282b.i<V> {
    }

    public C8295o(V v9) {
        this.f28835a = v9;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final V get() {
        return this.f28835a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    @Override // p533Zf.InterfaceFutureC8297q
    /* JADX INFO: renamed from: o */
    public final void mo8594o(Runnable runnable, Executor executor) {
        C1255m.m2207u(executor, "Executor was null.");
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
            f28834c.log(level, sb2.toString(), (Throwable) e10);
        }
    }

    public final String toString() {
        String string = super.toString();
        String strValueOf = String.valueOf(this.f28835a);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + C0002c.m9c(27, string));
        sb2.append(string);
        sb2.append("[status=SUCCESS, result=[");
        sb2.append(strValueOf);
        sb2.append("]]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final V get(long j10, TimeUnit timeUnit) throws ExecutionException {
        timeUnit.getClass();
        return this.f28835a;
    }
}
