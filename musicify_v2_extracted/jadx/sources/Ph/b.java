package Ph;

import Qh.g;
import p522zh.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b<T, R> implements f<T>, Th.d<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f15464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public zk.c f15465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Th.d<T> f15466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f15467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15468e;

    public b(f fVar) {
        this.f15464a = fVar;
    }

    @Override // zk.b
    public final void b() {
        if (this.f15467d) {
            return;
        }
        this.f15467d = true;
        this.f15464a.b();
    }

    @Override // zk.c
    public final void cancel() {
        this.f15465b.cancel();
    }

    @Override // Th.g
    public final void clear() {
        this.f15466c.clear();
    }

    @Override // zk.b
    public final void d(zk.c cVar) {
        if (g.n(this.f15465b, cVar)) {
            this.f15465b = cVar;
            if (cVar instanceof Th.d) {
                this.f15466c = (Th.d) cVar;
            }
            this.f15464a.d(this);
        }
    }

    @Override // Th.c
    public int g(int i10) {
        Th.d<T> dVar = this.f15466c;
        if (dVar == null || (i10 & 4) != 0) {
            return 0;
        }
        int iG = dVar.g(i10);
        if (iG == 0) {
            return iG;
        }
        this.f15468e = iG;
        return iG;
    }

    @Override // Th.g
    public final boolean isEmpty() {
        return this.f15466c.isEmpty();
    }

    @Override // Th.g
    public final boolean offer(R r10) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // zk.b
    public final void onError(Throwable th2) {
        if (this.f15467d) {
            Vh.a.a(th2);
        } else {
            this.f15467d = true;
            this.f15464a.onError(th2);
        }
    }

    @Override // zk.c
    public final void s(long j10) {
        this.f15465b.s(j10);
    }
}
