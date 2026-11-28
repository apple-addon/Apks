package Tj;

import Nj.N;
import Zf.q;
import Zf.v;
import Zf.x;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b<T> implements q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N f21554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v<Object> f21555b = new v<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f21556c;

    public b(N n10) {
        this.f21554a = n10;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        if (!this.f21555b.cancel(z10)) {
            return false;
        }
        this.f21554a.a(null);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.Future
    public final T get() throws Throwable {
        T t9 = (T) this.f21555b.get();
        if (t9 instanceof a) {
            throw new CancellationException().initCause(((a) t9).f21553a);
        }
        return t9;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        boolean z10;
        if (this.f21555b.f28391a instanceof Zf.b.C0323b) {
            return true;
        }
        if (this.f21555b.isDone() && !this.f21556c) {
            try {
                z10 = x.a(this.f21555b) instanceof a;
            } catch (CancellationException unused) {
                z10 = true;
            } catch (ExecutionException unused2) {
                this.f21556c = true;
                z10 = false;
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f21555b.isDone();
    }

    @Override // Zf.q
    public final void o(Runnable runnable, Executor executor) {
        this.f21555b.o(runnable, executor);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        v<Object> vVar = this.f21555b;
        if (vVar.isDone()) {
            try {
                Object objA = x.a(vVar);
                if (objA instanceof a) {
                    sb2.append("CANCELLED, cause=[" + ((a) objA).f21553a + ']');
                } else {
                    sb2.append("SUCCESS, result=[" + objA + ']');
                }
            } catch (CancellationException unused) {
                sb2.append("CANCELLED");
            } catch (ExecutionException e10) {
                sb2.append("FAILURE, cause=[" + e10.getCause() + ']');
            } catch (Throwable th2) {
                sb2.append("UNKNOWN, cause=[" + th2.getClass() + " thrown from get()]");
            }
        } else {
            sb2.append("PENDING, delegate=[" + vVar + ']');
        }
        sb2.append(']');
        return sb2.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.Future
    public final T get(long j10, TimeUnit timeUnit) throws Throwable {
        T t9 = (T) this.f21555b.get(j10, timeUnit);
        if (t9 instanceof a) {
            throw new CancellationException().initCause(((a) t9).f21553a);
        }
        return t9;
    }
}
