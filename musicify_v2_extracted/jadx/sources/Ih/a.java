package Ih;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a<T, R> extends AtomicInteger implements p522zh.f<T>, zk.c {
    private static final long serialVersionUID = -5050301752721603566L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p522zh.f f7633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public zk.c f7634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f7635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Throwable f7636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f7637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicLong f7638f = new AtomicLong();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicReference<R> f7639g = new AtomicReference<>();

    public a(p522zh.f fVar) {
        this.f7633a = fVar;
    }

    public final boolean a(boolean z10, boolean z11, p522zh.f fVar, AtomicReference atomicReference) {
        if (this.f7637e) {
            atomicReference.lazySet(null);
            return true;
        }
        if (!z10) {
            return false;
        }
        Throwable th2 = this.f7636d;
        if (th2 != null) {
            atomicReference.lazySet(null);
            fVar.onError(th2);
            return true;
        }
        if (!z11) {
            return false;
        }
        fVar.b();
        return true;
    }

    @Override // zk.b
    public final void b() {
        this.f7635c = true;
        e();
    }

    @Override // zk.c
    public final void cancel() {
        if (this.f7637e) {
            return;
        }
        this.f7637e = true;
        this.f7634b.cancel();
        if (getAndIncrement() == 0) {
            this.f7639g.lazySet(null);
        }
    }

    @Override // zk.b
    public final void d(zk.c cVar) {
        if (Qh.g.n(this.f7634b, cVar)) {
            this.f7634b = cVar;
            this.f7633a.d(this);
            cVar.s(Long.MAX_VALUE);
        }
    }

    public final void e() {
        if (getAndIncrement() != 0) {
            return;
        }
        p522zh.f fVar = this.f7633a;
        AtomicLong atomicLong = this.f7638f;
        AtomicReference<R> atomicReference = this.f7639g;
        int iAddAndGet = 1;
        do {
            long j10 = 0;
            while (true) {
                if (j10 == atomicLong.get()) {
                    break;
                }
                boolean z10 = this.f7635c;
                R andSet = atomicReference.getAndSet(null);
                boolean z11 = andSet == null;
                if (a(z10, z11, fVar, atomicReference)) {
                    return;
                }
                if (z11) {
                    break;
                }
                fVar.c(andSet);
                j10++;
            }
            if (j10 == atomicLong.get()) {
                if (a(this.f7635c, atomicReference.get() == null, fVar, atomicReference)) {
                    return;
                }
            }
            if (j10 != 0) {
                com.apple.android.music.library3.librarypin.q.m(atomicLong, j10);
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // zk.b
    public final void onError(Throwable th2) {
        this.f7636d = th2;
        this.f7635c = true;
        e();
    }

    @Override // zk.c
    public final void s(long j10) {
        if (Qh.g.g(j10)) {
            com.apple.android.music.library3.librarypin.q.d(this.f7638f, j10);
            e();
        }
    }
}
