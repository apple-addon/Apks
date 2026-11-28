package p396Sj;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiFunction;
import kotlin.Unit;
import p292Nj.AbstractC4089a;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Sj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6217a<T> extends AbstractC4089a<T> implements BiFunction<T, Throwable, Unit> {

    /* JADX INFO: renamed from: d */
    public final CompletableFuture<T> f20939d;

    public C6217a(InterfaceC18310e interfaceC18310e, CompletableFuture<T> completableFuture) {
        super(interfaceC18310e, true);
        this.f20939d = completableFuture;
    }

    @Override // p292Nj.AbstractC4089a
    /* JADX INFO: renamed from: A0 */
    public final void mo6200A0(T t9) {
        this.f20939d.complete(t9);
    }

    @Override // java.util.function.BiFunction
    public final Unit apply(Object obj, Throwable th2) {
        mo6132a(null);
        return Unit.f64582a;
    }

    @Override // p292Nj.AbstractC4089a
    /* JADX INFO: renamed from: z0 */
    public final void mo6205z0(Throwable th2, boolean z10) {
        this.f20939d.completeExceptionally(th2);
    }
}
