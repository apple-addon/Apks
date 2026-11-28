package T4;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: T4.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.CachedPagingDataKt$cachedIn$2", f = "CachedPagingData.kt", l = {104}, m = "invokeSuspend")
public final class C2359i extends p150gi.i implements p308oi.q<G<Object>, G<Object>, Continuation<? super G<Object>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ G f20999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ G f21000c;

    @Override // p308oi.q
    public final Object invoke(G<Object> g10, G<Object> g11, Continuation<? super G<Object>> continuation) {
        C2359i c2359i = new C2359i(3, continuation);
        c2359i.f20999b = g10;
        c2359i.f21000c = g11;
        return c2359i.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f20998a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            G g10 = this.f20999b;
            p020ai.r.b(obj);
            return g10;
        }
        p020ai.r.b(obj);
        G g11 = this.f20999b;
        G g12 = this.f21000c;
        this.f20999b = g12;
        this.f20998a = 1;
        g11.f20850b.f32713d.a(null);
        return Unit.f62964a == aVar ? aVar : g12;
    }
}
