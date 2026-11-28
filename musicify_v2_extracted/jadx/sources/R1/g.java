package R1;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.ui.viewinterop.BringIntoViewNode$requester$1$1", f = "AndroidViewHolder.android.kt", l = {763}, m = "invokeSuspend", v = 1)
public final class g extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f16403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U0.d f16404c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<U0.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ U0.d f16405a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(U0.d dVar) {
            super(0);
            this.f16405a = dVar;
        }

        @Override // p308oi.a
        public final U0.d invoke() {
            return this.f16405a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar, U0.d dVar, Continuation<? super g> continuation) {
        super(2, continuation);
        this.f16403b = iVar;
        this.f16404c = dVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new g(this.f16403b, this.f16404c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f16402a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            a aVar2 = new a(this.f16404c);
            this.f16402a = 1;
            if (p391t1.c.a(this.f16403b, aVar2, this) == aVar) {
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
