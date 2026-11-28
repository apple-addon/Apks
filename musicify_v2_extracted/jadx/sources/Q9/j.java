package Q9;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.onboarding.composables.WhatsNewAndGdprDialogKt$WhatsNewAndGdprDialog$1$1", f = "WhatsNewAndGdprDialog.kt", l = {}, m = "invokeSuspend")
public final class j extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f15764a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f15765b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(boolean z10, b bVar, Continuation continuation) {
        super(2, continuation);
        this.f15764a = z10;
        this.f15765b = bVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new j(this.f15764a, this.f15765b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((j) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        if (!this.f15764a) {
            com.apple.android.music.metrics.c.i(this.f15765b, null);
        }
        return Unit.f62964a;
    }
}
