package Rj;

import Nj.C1699g;
import Nj.G;
import Nj.I;
import Qj.InterfaceC1832g;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l<T> extends g<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Iterable<InterfaceC1832g<T>> f18500d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge$collectTo$2$1", f = "Merge.kt", l = {92}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f18501a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1832g<T> f18502b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ y<T> f18503c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC1832g<? extends T> interfaceC1832g, y<T> yVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f18502b = interfaceC1832g;
            this.f18503c = yVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f18502b, this.f18503c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f18501a;
            if (i10 == 0) {
                p020ai.r.b(obj);
                this.f18501a = 1;
                if (this.f18502b.collect(this.f18503c, this) == aVar) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public l(Iterable<? extends InterfaceC1832g<? extends T>> iterable, p108ei.e eVar, int i10, Pj.a aVar) {
        super(eVar, i10, aVar);
        this.f18500d = iterable;
    }

    @Override // Rj.g
    public final Object f(Pj.t<? super T> tVar, Continuation<? super Unit> continuation) {
        y yVar = new y(tVar);
        Iterator<InterfaceC1832g<T>> it = this.f18500d.iterator();
        while (it.hasNext()) {
            C1699g.c(tVar, null, null, new a(it.next(), yVar, null), 3);
        }
        return Unit.f62964a;
    }

    @Override // Rj.g
    public final g<T> g(p108ei.e eVar, int i10, Pj.a aVar) {
        return new l(this.f18500d, eVar, i10, aVar);
    }

    @Override // Rj.g
    public final Pj.v<T> j(G g10) {
        p308oi.p fVar = new f(this, null);
        Pj.a aVar = Pj.a.SUSPEND;
        I i10 = I.DEFAULT;
        Pj.s sVar = new Pj.s(Nj.A.b(g10, this.f18474a), Pj.k.a(this.f18475b, 4, aVar));
        sVar.B0(i10, sVar, fVar);
        return sVar;
    }
}
