package Ck;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "sh.calvin.reorderable.ReorderableLazyCollectionState$onDrag$isScrollingStarted$2", f = "ReorderableLazyCollection.kt", l = {BR.videoAssetUrl}, m = "invokeSuspend")
public final class Q extends p150gi.i implements p308oi.l<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K<Object> f2265b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(K<Object> k10, Continuation<? super Q> continuation) {
        super(1, continuation);
        this.f2265b = k10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new Q(this.f2265b, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((Q) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f2264a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            u0.a aVar2 = u0.a.BACKWARD;
            this.f2264a = 1;
            if (K.a(this.f2265b, aVar2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
