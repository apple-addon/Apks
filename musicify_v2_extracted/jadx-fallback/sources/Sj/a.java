package Sj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a<T> extends Nj.AbstractC1687a<T> implements java.util.function.BiFunction<T, java.lang.Throwable, kotlin.Unit> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.concurrent.CompletableFuture<T> f20677d;

    public a(p108ei.e r2, java.util.concurrent.CompletableFuture<T> r3) {
            r1 = this;
            r0 = 1
            r1.<init>(r2, r0)
            r1.f20677d = r3
            return
    }

    @Override // Nj.AbstractC1687a
    public final void A0(T r1) {
            r0 = this;
            java.util.concurrent.CompletableFuture<T> r0 = r0.f20677d
            r0.complete(r1)
            return
    }

    @Override // java.util.function.BiFunction
    public final kotlin.Unit apply(java.lang.Object r1, java.lang.Throwable r2) {
            r0 = this;
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            r1 = 0
            r0.a(r1)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }

    @Override // Nj.AbstractC1687a
    public final void z0(java.lang.Throwable r1, boolean r2) {
            r0 = this;
            java.util.concurrent.CompletableFuture<T> r0 = r0.f20677d
            r0.completeExceptionally(r1)
            return
    }
}
