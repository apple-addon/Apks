package p477xc;

import Nj.G;
import Pj.c;
import java.util.Iterator;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p458wc.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.svgroupactivities.impl.SVGroupActivitiesImpl$notifyStateChanged$1$1", f = "SVGroupActivitiesImpl.kt", l = {}, m = "invokeSuspend")
public final class g extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b.EnumC0873b f83774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b.EnumC0873b f83775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f83776c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(b.EnumC0873b enumC0873b, b.EnumC0873b enumC0873b2, d dVar, Continuation<? super g> continuation) {
        super(2, continuation);
        this.f83774a = enumC0873b;
        this.f83775b = enumC0873b2;
        this.f83776c = dVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new g(this.f83774a, this.f83775b, this.f83776c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        b.EnumC0873b prevState = this.f83774a;
        Objects.toString(prevState);
        b.EnumC0873b currState = this.f83775b;
        Objects.toString(currState);
        d dVar = this.f83776c;
        c cVar = dVar.f83766n;
        l.g(prevState, "prevState");
        l.g(currState, "currState");
        cVar.e(new p497yc.a());
        Iterator it = dVar.f83759f.iterator();
        while (it.hasNext()) {
            ((b.a) it.next()).b(prevState, currState);
        }
        return Unit.f62964a;
    }
}
