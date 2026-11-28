package p074d6;

import Nj.G;
import X5.b;
import X5.c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.F;
import p020ai.r;
import p052c6.g;
import p052c6.m;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p178i6.k;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@e(c = "coil.intercept.EngineInterceptor$execute$executeResult$1", f = "EngineInterceptor.kt", l = {131}, m = "invokeSuspend")
public final class d extends i implements p<G, Continuation<? super a.C0659a>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f56609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f56610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F<g> f56611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ F<b> f56612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p178i6.g f56613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f56614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ F<k> f56615g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c f56616h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(a aVar, F<g> f10, F<b> f11, p178i6.g gVar, Object obj, F<k> f12, c cVar, Continuation<? super d> continuation) {
        super(2, continuation);
        this.f56610b = aVar;
        this.f56611c = f10;
        this.f56612d = f11;
        this.f56613e = gVar;
        this.f56614f = obj;
        this.f56615g = f12;
        this.f56616h = cVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new d(this.f56610b, this.f56611c, this.f56612d, this.f56613e, this.f56614f, this.f56615g, this.f56616h, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super a.C0659a> continuation) {
        return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f56609a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        m mVar = (m) this.f56611c.f62969a;
        b bVar = this.f56612d.f62969a;
        k kVar = this.f56615g.f62969a;
        this.f56609a = 1;
        Object objB = a.b(this.f56610b, mVar, bVar, this.f56613e, this.f56614f, kVar, this.f56616h, this);
        return objB == aVar ? aVar : objB;
    }
}
