package Ph;

import Qh.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a<T, R> implements Th.a<T>, Th.d<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Th.a<? super R> f15459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public zk.c f15460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Th.d<T> f15461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f15462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f15463e;

    public a(Th.a<? super R> aVar) {
        this.f15459a = aVar;
    }

    @Override // zk.b
    public final void b() {
        if (this.f15462d) {
            return;
        }
        this.f15462d = true;
        this.f15459a.b();
    }

    @Override // zk.c
    public final void cancel() {
        this.f15460b.cancel();
    }

    @Override // Th.g
    public final void clear() {
        this.f15461c.clear();
    }

    @Override // zk.b
    public final void d(zk.c cVar) {
        if (g.n(this.f15460b, cVar)) {
            this.f15460b = cVar;
            if (cVar instanceof Th.d) {
                this.f15461c = (Th.d) cVar;
            }
            this.f15459a.d(this);
        }
    }

    @Override // Th.c
    public int g(int i10) {
        Th.d<T> dVar = this.f15461c;
        if (dVar == null || (i10 & 4) != 0) {
            return 0;
        }
        int iG = dVar.g(i10);
        if (iG == 0) {
            return iG;
        }
        this.f15463e = iG;
        return iG;
    }

    @Override // Th.g
    public final boolean isEmpty() {
        return this.f15461c.isEmpty();
    }

    @Override // Th.g
    public final boolean offer(R r10) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // zk.b
    public final void onError(Throwable th2) {
        if (this.f15462d) {
            Vh.a.a(th2);
        } else {
            this.f15462d = true;
            this.f15459a.onError(th2);
        }
    }

    @Override // zk.c
    public final void s(long j10) {
        this.f15460b.s(j10);
    }
}
