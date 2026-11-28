package p311p0;

import I.C1231c;
import I.C1250l0;
import I.C1257p;
import Nj.G;
import U0.c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1$2$1", f = "SelectionMagnifier.kt", l = {96}, m = "invokeSuspend", v = 1)
public final class V extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1231c<c, C1257p> f67560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f67561c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(C1231c<c, C1257p> c1231c, long j10, Continuation<? super V> continuation) {
        super(2, continuation);
        this.f67560b = c1231c;
        this.f67561c = j10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new V(this.f67560b, this.f67561c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((V) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f67559a;
        if (i10 == 0) {
            r.b(obj);
            c cVar = new c(this.f67561c);
            C1250l0<c> c1250l0 = X.f67571d;
            this.f67559a = 1;
            if (C1231c.c(this.f67560b, cVar, c1250l0, null, this, 12) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
