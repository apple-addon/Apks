package androidx.paging;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: androidx.paging.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.ContiguousPagedList$deferBoundaryCallbacks$1", f = "ContiguousPagedList.jvm.kt", l = {}, m = "invokeSuspend")
public final class C2933f extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f32721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2934g<Object, Object> f32722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f32723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f32724d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2933f(boolean z10, C2934g<Object, Object> c2934g, boolean z11, boolean z12, Continuation<? super C2933f> continuation) {
        super(2, continuation);
        this.f32721a = z10;
        this.f32722b = c2934g;
        this.f32723c = z11;
        this.f32724d = z12;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2933f(this.f32721a, this.f32722b, this.f32723c, this.f32724d, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((C2933f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        boolean z10 = this.f32721a;
        C2934g<Object, Object> c2934g = this.f32722b;
        if (z10) {
            c2934g.f32738x.c();
        }
        if (this.f32723c) {
            c2934g.f32731M = true;
        }
        if (this.f32724d) {
            c2934g.f32732Q = true;
        }
        int i10 = C2934g.f32728Y;
        c2934g.I(false);
        return Unit.f62964a;
    }
}
