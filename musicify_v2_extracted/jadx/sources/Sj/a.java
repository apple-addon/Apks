package Sj;

import Nj.AbstractC1687a;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiFunction;
import kotlin.Unit;
import p108ei.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a<T> extends AbstractC1687a<T> implements BiFunction<T, Throwable, Unit> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CompletableFuture<T> f20677d;

    public a(e eVar, CompletableFuture<T> completableFuture) {
        super(eVar, true);
        this.f20677d = completableFuture;
    }

    @Override // Nj.AbstractC1687a
    public final void A0(T t9) {
        this.f20677d.complete(t9);
    }

    @Override // java.util.function.BiFunction
    public final Unit apply(Object obj, Throwable th2) {
        a(null);
        return Unit.f62964a;
    }

    @Override // Nj.AbstractC1687a
    public final void z0(Throwable th2, boolean z10) {
        this.f20677d.completeExceptionally(th2);
    }
}
