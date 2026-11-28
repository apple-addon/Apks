package p477xc;

import Nj.G;
import Re.M;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p458wc.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.svgroupactivities.impl.SVGroupActivitiesImpl$setAndNotifyParticipantsSyncList$1$1", f = "SVGroupActivitiesImpl.kt", l = {}, m = "invokeSuspend")
public final class h extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f83777a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(d dVar, Continuation<? super h> continuation) {
        super(2, continuation);
        this.f83777a = dVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new h(this.f83777a, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        d dVar = this.f83777a;
        int length = dVar.f83763j.length;
        dVar.f83766n.e(new M(10));
        Iterator it = dVar.f83759f.iterator();
        while (it.hasNext()) {
            ((b.a) it.next()).d(dVar.f83763j);
        }
        return Unit.f62964a;
    }
}
