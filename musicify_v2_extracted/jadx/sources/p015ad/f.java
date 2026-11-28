package p015ad;

import J3.B;
import J3.C1334e;
import Kc.q;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p037bd.i;
import p103ed.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f<R> implements Future, i, g<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public R f29013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f29014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f29015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f29016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f29017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q f29018f;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
    }

    @Override // p037bd.i
    public final synchronized void b(d dVar) {
        this.f29014b = dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p015ad.g
    public final synchronized void c(Object obj, Object obj2, Ic.a aVar, boolean z10) {
        this.f29016d = true;
        this.f29013a = obj;
        notifyAll();
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.f29015c = true;
                notifyAll();
                d dVar = null;
                if (z10) {
                    d dVar2 = this.f29014b;
                    this.f29014b = null;
                    dVar = dVar2;
                }
                if (dVar != null) {
                    dVar.clear();
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p037bd.i
    public final synchronized void d(Object obj) {
    }

    @Override // java.util.concurrent.Future
    public final R get() throws ExecutionException, InterruptedException {
        try {
            return l(null);
        } catch (TimeoutException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // p037bd.i
    public final synchronized d getRequest() {
        return this.f29014b;
    }

    @Override // p037bd.i
    public final void h(i iVar) throws Throwable {
        iVar.c(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // p037bd.i
    public final synchronized void i(Drawable drawable) {
    }

    @Override // java.util.concurrent.Future
    public final synchronized boolean isCancelled() {
        return this.f29015c;
    }

    @Override // java.util.concurrent.Future
    public final synchronized boolean isDone() {
        return this.f29015c || this.f29016d || this.f29017e;
    }

    @Override // p015ad.g
    public final synchronized void j(q qVar, Object obj, i iVar) {
        this.f29017e = true;
        this.f29018f = qVar;
        notifyAll();
    }

    public final synchronized R l(Long l) throws ExecutionException, InterruptedException, TimeoutException {
        if (!isDone()) {
            char[] cArr = l.f57242a;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                throw new IllegalArgumentException("You must call this method on a background thread");
            }
        }
        if (this.f29015c) {
            throw new CancellationException();
        }
        if (this.f29017e) {
            throw new ExecutionException(this.f29018f);
        }
        if (this.f29016d) {
            return this.f29013a;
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
        if (this.f29017e) {
            throw new ExecutionException(this.f29018f);
        }
        if (this.f29015c) {
            throw new CancellationException();
        }
        if (this.f29016d) {
            return this.f29013a;
        }
        throw new TimeoutException();
    }

    public final String toString() {
        d dVar;
        String str;
        String strA = B.a(new StringBuilder(), super.toString(), "[status=");
        synchronized (this) {
            try {
                dVar = null;
                if (this.f29015c) {
                    str = "CANCELLED";
                } else if (this.f29017e) {
                    str = "FAILURE";
                } else if (this.f29016d) {
                    str = "SUCCESS";
                } else {
                    str = "PENDING";
                    dVar = this.f29014b;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (dVar == null) {
            return C1334e.a(strA, str, "]");
        }
        return strA + str + ", request=[" + dVar + "]]";
    }

    @Override // java.util.concurrent.Future
    public final R get(long j10, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return l(Long.valueOf(timeUnit.toMillis(j10)));
    }

    @Override // Xc.f
    public final void a() {
    }

    @Override // Xc.f
    public final void k() {
    }

    @Override // Xc.f
    public final void onDestroy() {
    }

    @Override // p037bd.i
    public final void e(i iVar) {
    }

    @Override // p037bd.i
    public final void f(Drawable drawable) {
    }

    @Override // p037bd.i
    public final void g(Drawable drawable) {
    }
}
