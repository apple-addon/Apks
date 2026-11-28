package Hh;

import p522zh.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a<T, R> implements k<T>, Th.b<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k<? super R> f6310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ah.b f6311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Th.b<T> f6312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f6313d;

    public a(k<? super R> kVar) {
        this.f6310a = kVar;
    }

    @Override // p522zh.k
    public final void a(Ah.b bVar) {
        if (Eh.b.p(this.f6311b, bVar)) {
            this.f6311b = bVar;
            if (bVar instanceof Th.b) {
                this.f6312c = (Th.b) bVar;
            }
            this.f6310a.a(this);
        }
    }

    @Override // p522zh.k
    public final void b() {
        if (this.f6313d) {
            return;
        }
        this.f6313d = true;
        this.f6310a.b();
    }

    @Override // Th.g
    public final void clear() {
        this.f6312c.clear();
    }

    @Override // Ah.b
    public final void dispose() {
        this.f6311b.dispose();
    }

    @Override // Ah.b
    public final boolean e() {
        return this.f6311b.e();
    }

    @Override // Th.g
    public final boolean isEmpty() {
        return this.f6312c.isEmpty();
    }

    @Override // Th.g
    public final boolean offer(R r10) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // p522zh.k
    public final void onError(Throwable th2) {
        if (this.f6313d) {
            Vh.a.a(th2);
        } else {
            this.f6313d = true;
            this.f6310a.onError(th2);
        }
    }
}
