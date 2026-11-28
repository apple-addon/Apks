package T4;

import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: T4.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.CachedPagingDataKt$cachedIn$$inlined$simpleMapLatest$1", f = "CachedPagingData.kt", l = {105}, m = "invokeSuspend")
public final class C2358h extends p150gi.i implements p308oi.q<InterfaceC1833h<? super G<Object>>, androidx.paging.W<Object>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ InterfaceC1833h f20990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f20991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p413u3.a f20992d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2358h(Continuation continuation, p413u3.a aVar) {
        super(3, continuation);
        this.f20992d = aVar;
    }

    @Override // p308oi.q
    public final Object invoke(InterfaceC1833h<? super G<Object>> interfaceC1833h, androidx.paging.W<Object> w, Continuation<? super Unit> continuation) {
        C2358h c2358h = new C2358h(continuation, this.f20992d);
        c2358h.f20990b = interfaceC1833h;
        c2358h.f20991c = w;
        return c2358h.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f20989a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            InterfaceC1833h interfaceC1833h = this.f20990b;
            G g10 = new G(this.f20992d, (androidx.paging.W) this.f20991c);
            this.f20989a = 1;
            if (interfaceC1833h.emit(g10, this) == aVar) {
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
