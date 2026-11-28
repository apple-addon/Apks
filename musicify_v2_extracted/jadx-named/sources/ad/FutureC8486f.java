package ad;

import android.graphics.drawable.Drawable;
import android.os.Looper;
import bd.InterfaceC9950i;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p183Ic.EnumC2356a;
import p195J3.C2446B;
import p195J3.C2495e;
import p225Kc.C3276q;
import p622ed.C18279l;

/* JADX INFO: renamed from: ad.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class FutureC8486f<R> implements Future, InterfaceC9950i, InterfaceC8487g<R> {

    /* JADX INFO: renamed from: a */
    public R f29425a;

    /* JADX INFO: renamed from: b */
    public InterfaceC8484d f29426b;

    /* JADX INFO: renamed from: c */
    public boolean f29427c;

    /* JADX INFO: renamed from: d */
    public boolean f29428d;

    /* JADX INFO: renamed from: e */
    public boolean f29429e;

    /* JADX INFO: renamed from: f */
    public C3276q f29430f;

    /* JADX INFO: renamed from: ad.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {
    }

    @Override // bd.InterfaceC9950i
    /* JADX INFO: renamed from: b */
    public final synchronized void mo10996b(InterfaceC8484d interfaceC8484d) {
        this.f29426b = interfaceC8484d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ad.InterfaceC8487g
    /* JADX INFO: renamed from: c */
    public final synchronized void mo10997c(Object obj, Object obj2, EnumC2356a enumC2356a, boolean z10) {
        this.f29428d = true;
        this.f29425a = obj;
        notifyAll();
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.f29427c = true;
                notifyAll();
                InterfaceC8484d interfaceC8484d = null;
                if (z10) {
                    InterfaceC8484d interfaceC8484d2 = this.f29426b;
                    this.f29426b = null;
                    interfaceC8484d = interfaceC8484d2;
                }
                if (interfaceC8484d != null) {
                    interfaceC8484d.clear();
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // bd.InterfaceC9950i
    /* JADX INFO: renamed from: d */
    public final synchronized void mo9651d(Object obj) {
    }

    @Override // java.util.concurrent.Future
    public final R get() throws ExecutionException, InterruptedException {
        try {
            return m11003l(null);
        } catch (TimeoutException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // bd.InterfaceC9950i
    public final synchronized InterfaceC8484d getRequest() {
        return this.f29426b;
    }

    @Override // bd.InterfaceC9950i
    /* JADX INFO: renamed from: h */
    public final void mo11000h(C8489i c8489i) throws Throwable {
        c8489i.mo11004c(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // bd.InterfaceC9950i
    /* JADX INFO: renamed from: i */
    public final synchronized void mo11001i(Drawable drawable) {
    }

    @Override // java.util.concurrent.Future
    public final synchronized boolean isCancelled() {
        return this.f29427c;
    }

    @Override // java.util.concurrent.Future
    public final synchronized boolean isDone() {
        return this.f29427c || this.f29428d || this.f29429e;
    }

    @Override // ad.InterfaceC8487g
    /* JADX INFO: renamed from: j */
    public final synchronized void mo11002j(C3276q c3276q, Object obj, InterfaceC9950i interfaceC9950i) {
        this.f29429e = true;
        this.f29430f = c3276q;
        notifyAll();
    }

    /* JADX INFO: renamed from: l */
    public final synchronized R m11003l(Long l) throws ExecutionException, InterruptedException, TimeoutException {
        if (!isDone()) {
            char[] cArr = C18279l.f58759a;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                throw new IllegalArgumentException("You must call this method on a background thread");
            }
        }
        if (this.f29427c) {
            throw new CancellationException();
        }
        if (this.f29429e) {
            throw new ExecutionException(this.f29430f);
        }
        if (this.f29428d) {
            return this.f29425a;
        }
        if (l == null) {
            wait(0L);
        } else if (l.longValue() > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jLongValue = l.longValue() + jCurrentTimeMillis;
            while (!isDone() && jCurrentTimeMillis < jLongValue) {
                wait(jLongValue - jCurrentTimeMillis);
                jCurrentTimeMillis = System.currentTimeMillis();
            }
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        if (this.f29429e) {
            throw new ExecutionException(this.f29430f);
        }
        if (this.f29427c) {
            throw new CancellationException();
        }
        if (this.f29428d) {
            return this.f29425a;
        }
        throw new TimeoutException();
    }

    public final String toString() {
        InterfaceC8484d interfaceC8484d;
        String str;
        String strM3847a = C2446B.m3847a(new StringBuilder(), super.toString(), "[status=");
        synchronized (this) {
            try {
                interfaceC8484d = null;
                if (this.f29427c) {
                    str = "CANCELLED";
                } else if (this.f29429e) {
                    str = "FAILURE";
                } else if (this.f29428d) {
                    str = "SUCCESS";
                } else {
                    str = "PENDING";
                    interfaceC8484d = this.f29426b;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (interfaceC8484d == null) {
            return C2495e.m3980a(strM3847a, str, "]");
        }
        return strM3847a + str + ", request=[" + interfaceC8484d + "]]";
    }

    @Override // java.util.concurrent.Future
    public final R get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return m11003l(Long.valueOf(timeUnit.toMillis(j10)));
    }

    @Override // p489Xc.InterfaceC7799f
    /* JADX INFO: renamed from: a */
    public final void mo10253a() {
    }

    @Override // p489Xc.InterfaceC7799f
    /* JADX INFO: renamed from: k */
    public final void mo10254k() {
    }

    @Override // p489Xc.InterfaceC7799f
    public final void onDestroy() {
    }

    @Override // bd.InterfaceC9950i
    /* JADX INFO: renamed from: e */
    public final void mo10998e(C8489i c8489i) {
    }

    @Override // bd.InterfaceC9950i
    /* JADX INFO: renamed from: f */
    public final void mo10999f(Drawable drawable) {
    }

    @Override // bd.InterfaceC9950i
    /* JADX INFO: renamed from: g */
    public final void mo9652g(Drawable drawable) {
    }
}
