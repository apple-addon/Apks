package Rj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements p108ei.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p108ei.e f18524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Throwable f18525b;

    public o(p108ei.e r1, java.lang.Throwable r2) {
            r0 = this;
            r0.<init>()
            r0.f18524a = r1
            r0.f18525b = r2
            return
    }

    @Override // p108ei.e
    public final <R> R fold(R r1, p308oi.p<? super R, ? super ei.e.a, ? extends R> r2) {
            r0 = this;
            ei.e r0 = r0.f18524a
            java.lang.Object r0 = r0.fold(r1, r2)
            return r0
    }

    @Override // p108ei.e
    public final <E extends ei.e.a> E get(ei.e.b<E> r1) {
            r0 = this;
            ei.e r0 = r0.f18524a
            ei.e$a r0 = r0.get(r1)
            return r0
    }

    @Override // p108ei.e
    public final p108ei.e minusKey(ei.e.b<?> r1) {
            r0 = this;
            ei.e r0 = r0.f18524a
            ei.e r0 = r0.minusKey(r1)
            return r0
    }

    @Override // p108ei.e
    public final p108ei.e plus(p108ei.e r1) {
            r0 = this;
            ei.e r0 = r0.f18524a
            ei.e r0 = r0.plus(r1)
            return r0
    }
}
