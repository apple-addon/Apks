package E7;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.helper.CollectionTrackListHelper$buildTrackListFlow$2$1", f = "CollectionTrackListHelper.kt", l = {}, m = "invokeSuspend")
public final class n extends p150gi.i implements p308oi.p<D7.h, Continuation<? super D7.p>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f3236a;

    public n() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        n nVar = new n(2, continuation);
        nVar.f3236a = obj;
        return nVar;
    }

    @Override // p308oi.p
    public final Object invoke(D7.h hVar, Continuation<? super D7.p> continuation) {
        return ((n) create(hVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        return new D7.p.b((D7.h) this.f3236a);
    }
}
