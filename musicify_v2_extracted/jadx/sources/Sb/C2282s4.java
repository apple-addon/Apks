package Sb;

import O.C1758k;
import O.C1768p;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Sb.s4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.component.SwipeToRevealKt$SwipeToReveal$3$3$1$3$1$1$1", f = "SwipeToReveal.kt", l = {BR.hasNext}, m = "invokeSuspend")
public final class C2282s4 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1768p<C4> f20464b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2282s4(C1768p<C4> c1768p, Continuation<? super C2282s4> continuation) {
        super(2, continuation);
        this.f20464b = c1768p;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2282s4(this.f20464b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C2282s4) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f20463a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            C4 c10 = C4.Neutral;
            this.f20463a = 1;
            if (C1758k.c(this.f20464b, c10, this) == aVar) {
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
