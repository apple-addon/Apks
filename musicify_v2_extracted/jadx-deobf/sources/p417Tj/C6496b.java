package p417Tj;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import p292Nj.InterfaceC4066N;
import p533Zf.AbstractC8282b;
import p533Zf.C8302v;
import p533Zf.C8304x;
import p533Zf.InterfaceFutureC8297q;

/* JADX INFO: renamed from: Tj.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6496b<T> implements InterfaceFutureC8297q<T> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4066N f21822a;

    /* JADX INFO: renamed from: b */
    public final C8302v<Object> f21823b = new C8302v<>();

    /* JADX INFO: renamed from: c */
    public boolean f21824c;

    public C6496b(InterfaceC4066N interfaceC4066N) {
        this.f21822a = interfaceC4066N;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        if (!this.f21823b.cancel(z10)) {
            return false;
        }
        this.f21822a.mo6132a(null);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.Future
    public final T get() throws Throwable {
        T t9 = (T) this.f21823b.get();
        if (t9 instanceof C6495a) {
            throw new CancellationException().initCause(((C6495a) t9).f21821a);
        }
        return t9;
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        boolean z10;
        if (this.f21823b.f28798a instanceof AbstractC8282b.b) {
            return true;
        }
        if (this.f21823b.isDone() && !this.f21824c) {
            try {
                z10 = C8304x.m10858a(this.f21823b) instanceof C6495a;
            } catch (CancellationException unused) {
                z10 = true;
            } catch (ExecutionException unused2) {
                this.f21824c = true;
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
        return this.f21823b.isDone();
    }

    @Override // p533Zf.InterfaceFutureC8297q
    /* JADX INFO: renamed from: o */
    public final void mo8594o(Runnable runnable, Executor executor) {
        this.f21823b.mo8594o(runnable, executor);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        C8302v<Object> c8302v = this.f21823b;
        if (c8302v.isDone()) {
            try {
                Object objM10858a = C8304x.m10858a(c8302v);
                if (objM10858a instanceof C6495a) {
                    sb2.append("CANCELLED, cause=[" + ((C6495a) objM10858a).f21821a + ']');
                } else {
                    sb2.append("SUCCESS, result=[" + objM10858a + ']');
                }
            } catch (CancellationException unused) {
                sb2.append("CANCELLED");
            } catch (ExecutionException e10) {
                sb2.append("FAILURE, cause=[" + e10.getCause() + ']');
            } catch (Throwable th2) {
                sb2.append("UNKNOWN, cause=[" + th2.getClass() + " thrown from get()]");
            }
        } else {
            sb2.append("PENDING, delegate=[" + c8302v + ']');
        }
        sb2.append(']');
        return sb2.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.Future
    public final T get(long j10, TimeUnit timeUnit) throws Throwable {
        T t9 = (T) this.f21823b.get(j10, timeUnit);
        if (t9 instanceof C6495a) {
            throw new CancellationException().initCause(((C6495a) t9).f21821a);
        }
        return t9;
    }
}
