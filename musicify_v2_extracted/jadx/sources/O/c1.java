package O;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$1$1", f = "Scrollable.kt", l = {575}, m = "invokeSuspend", v = 1)
public final class c1 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1738a1 f13964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f13965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f13966d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(C1738a1 c1738a1, float f10, float f11, Continuation<? super c1> continuation) {
        super(2, continuation);
        this.f13964b = c1738a1;
        this.f13965c = f10;
        this.f13966d = f11;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new c1(this.f13964b, this.f13965c, this.f13966d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((c1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f13963a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            m1 m1Var = this.f13964b.f13936p0;
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(this.f13965c)) << 32) | (((long) Float.floatToRawIntBits(this.f13966d)) & 4294967295L);
            this.f13963a = 1;
            if (R0.a(m1Var, jFloatToRawIntBits, this) == aVar) {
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
