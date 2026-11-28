package Ph;

import C3.J;
import Qh.g;
import com.apple.android.music.library3.librarypin.q;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import p522zh.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e<T> extends AtomicInteger implements f<T>, zk.c {
    private static final long serialVersionUID = -4945028590049415624L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f15482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rh.c f15483b = new Rh.c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicLong f15484c = new AtomicLong();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicReference<zk.c> f15485d = new AtomicReference<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f15486e = new AtomicBoolean();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f15487f;

    public e(f fVar) {
        this.f15482a = fVar;
    }

    @Override // zk.b
    public final void b() {
        this.f15487f = true;
        f fVar = this.f15482a;
        Rh.c cVar = this.f15483b;
        if (getAndIncrement() == 0) {
            cVar.f(fVar);
        }
    }

    @Override // zk.b
    public final void c(T t9) {
        if (get() == 0 && compareAndSet(0, 1)) {
            f fVar = this.f15482a;
            fVar.c(t9);
            if (decrementAndGet() == 0) {
                return;
            }
            this.f15483b.f(fVar);
        }
    }

    @Override // zk.c
    public final void cancel() {
        if (this.f15487f) {
            return;
        }
        g.a(this.f15485d);
    }

    @Override // zk.b
    public final void d(zk.c cVar) {
        if (!this.f15486e.compareAndSet(false, true)) {
            cVar.cancel();
            cancel();
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
            return;
        }
        this.f15482a.d(this);
        AtomicReference<zk.c> atomicReference = this.f15485d;
        AtomicLong atomicLong = this.f15484c;
        if (g.e(atomicReference, cVar)) {
            long andSet = atomicLong.getAndSet(0L);
            if (andSet != 0) {
                cVar.s(andSet);
            }
        }
    }

    @Override // zk.b
    public final void onError(Throwable th2) {
        this.f15487f = true;
        f fVar = this.f15482a;
        Rh.c cVar = this.f15483b;
        if (cVar.c(th2) && getAndIncrement() == 0) {
            cVar.f(fVar);
        }
    }

    @Override // zk.c
    public final void s(long j10) {
        if (j10 <= 0) {
            cancel();
            onError(new IllegalArgumentException(J.b(j10, "§3.9 violated: positive request amount required but it was ")));
            return;
        }
        AtomicReference<zk.c> atomicReference = this.f15485d;
        AtomicLong atomicLong = this.f15484c;
        zk.c cVar = atomicReference.get();
        if (cVar != null) {
            cVar.s(j10);
            return;
        }
        if (g.g(j10)) {
            q.d(atomicLong, j10);
            zk.c cVar2 = atomicReference.get();
            if (cVar2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    cVar2.s(andSet);
                }
            }
        }
    }
}
