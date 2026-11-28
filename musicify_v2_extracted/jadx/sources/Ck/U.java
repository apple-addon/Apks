package Ck;

import I.C1231c;
import I.C1257p;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "sh.calvin.reorderable.ReorderableLazyCollectionState$onDragStop$1", f = "ReorderableLazyCollection.kt", l = {BR.shuffleActionAllowed}, m = "invokeSuspend")
public final class U extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ K<Object> f2277b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(K<Object> k10, Continuation<? super U> continuation) {
        super(2, continuation);
        this.f2277b = k10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new U(this.f2277b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((U) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f2276a;
        K<Object> k10 = this.f2277b;
        if (i10 == 0) {
            p020ai.r.b(obj);
            C1231c<U0.c, C1257p> c1231c = k10.f2236t;
            U0.c cVar = new U0.c(0L);
            this.f2276a = 1;
            if (c1231c.e(cVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        k10.f2235s.setValue(null);
        return Unit.f62964a;
    }
}
