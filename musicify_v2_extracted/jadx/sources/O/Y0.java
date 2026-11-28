package O;

import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.ScrollableNode$drag$2$1", f = "Scrollable.kt", l = {BR.secondarySubtitle}, m = "invokeSuspend", v = 1)
public final class Y0 extends p150gi.i implements p308oi.p<B0, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f13917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T.b.a f13918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f13919d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y0(T.b.a aVar, m1 m1Var, Continuation continuation) {
        super(2, continuation);
        this.f13918c = aVar;
        this.f13919d = m1Var;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Y0 y10 = new Y0(this.f13918c, this.f13919d, continuation);
        y10.f13917b = obj;
        return y10;
    }

    @Override // p308oi.p
    public final Object invoke(B0 b10, Continuation<? super Unit> continuation) {
        return ((Y0) create(b10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f13916a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            X0 x10 = new X0((B0) this.f13917b, 0, this.f13919d);
            this.f13916a = 1;
            if (this.f13918c.invoke(x10, this) == aVar) {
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
