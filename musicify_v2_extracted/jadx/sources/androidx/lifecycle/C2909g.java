package androidx.lifecycle;

import I.C1265t0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: androidx.lifecycle.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.lifecycle.CoroutineLiveDataKt$addDisposableSource$2", f = "CoroutineLiveData.kt", l = {}, m = "invokeSuspend", v = 1)
public final class C2909g extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super C2912j>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CoroutineLiveData f31557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ H<Object> f31558b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2909g(CoroutineLiveData coroutineLiveData, H h3, Continuation continuation) {
        super(2, continuation);
        this.f31557a = coroutineLiveData;
        this.f31558b = h3;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2909g(this.f31557a, this.f31558b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super C2912j> continuation) {
        return ((C2909g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        CoroutineLiveData coroutineLiveData = this.f31557a;
        CoroutineLiveDataKt$sam$androidx_lifecycle_Observer$0 coroutineLiveDataKt$sam$androidx_lifecycle_Observer$0 = new CoroutineLiveDataKt$sam$androidx_lifecycle_Observer$0(new C1265t0(coroutineLiveData, 2));
        H<Object> h3 = this.f31558b;
        coroutineLiveData.addSource(h3, coroutineLiveDataKt$sam$androidx_lifecycle_Observer$0);
        return new C2912j(h3, coroutineLiveData);
    }
}
