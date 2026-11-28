package E7;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.helper.CollectionTrackListHelper$buildTrackListFlow$2$2", f = "CollectionTrackListHelper.kt", l = {}, m = "invokeSuspend")
public final class o extends p150gi.i implements p308oi.q<D7.p, D7.p, Continuation<? super D7.p>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ D7.p f3237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ D7.p f3238b;

    @Override // p308oi.q
    public final Object invoke(D7.p pVar, D7.p pVar2, Continuation<? super D7.p> continuation) {
        o oVar = new o(3, continuation);
        oVar.f3237a = pVar;
        oVar.f3238b = pVar2;
        return oVar.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        D7.p pVar = this.f3237a;
        D7.p pVar2 = this.f3238b;
        if (!(pVar2 instanceof D7.p.b)) {
            return null;
        }
        D7.h hVar = ((D7.p.b) pVar2).f2734a;
        boolean z10 = pVar != null;
        D7.j jVar = hVar.f2695e;
        if (jVar instanceof D7.j.b) {
            D7.j.b bVar = (D7.j.b) jVar;
            return new D7.p.c(bVar.f2705a, bVar.f2706b, z10);
        }
        if (jVar instanceof D7.j.a) {
            D7.j.a aVar2 = (D7.j.a) jVar;
            return new D7.p.a(aVar2.f2703a, aVar2.f2704b, z10);
        }
        if (jVar == null) {
            return null;
        }
        throw new p020ai.n();
    }
}
