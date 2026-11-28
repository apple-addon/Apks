package p331q0;

import I.C1231c;
import I.C1255o;
import Nj.G;
import O1.f;
import Q.j;
import R6.b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "androidx.compose.material.DefaultButtonElevation$elevation$2$1", f = "Button.kt", l = {551, 560}, m = "invokeSuspend", v = 1)
public final class A extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1231c<f, C1255o> f68926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f68927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f68928d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(C1231c c1231c, float f10, b bVar, j jVar, Continuation continuation) {
        super(2, continuation);
        this.f68926b = c1231c;
        this.f68927c = f10;
        this.f68928d = jVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new A(this.f68926b, this.f68927c, null, this.f68928d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((A) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f68925a;
        if (i10 == 0) {
            r.b(obj);
            C1231c<f, C1255o> c1231c = this.f68926b;
            if (!f.e(((f) c1231c.f6719e.getValue()).f14397a, this.f68927c)) {
                float f10 = ((f) c1231c.f6719e.getValue()).f14397a;
                throw null;
            }
        } else {
            if (i10 != 1 && i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
