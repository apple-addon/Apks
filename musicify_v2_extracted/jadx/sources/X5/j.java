package X5;

import Nj.C1699g;
import Nj.G;
import Nj.O;
import Nj.Y;
import Uj.q;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "coil.RealImageLoader$execute$2", f = "RealImageLoader.kt", l = {BR.explanation}, m = "invokeSuspend")
public final class j extends p150gi.i implements p<G, Continuation<? super p178i6.h>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f25813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p178i6.g f25814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f25815d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "coil.RealImageLoader$execute$2$job$1", f = "RealImageLoader.kt", l = {129}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p<G, Continuation<? super p178i6.h>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f25816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ n f25817b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p178i6.g f25818c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(n nVar, p178i6.g gVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f25817b = nVar;
            this.f25818c = gVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f25817b, this.f25818c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super p178i6.h> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f25816a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            this.f25816a = 1;
            Object objC = n.c(this.f25817b, this.f25818c, 1, this);
            return objC == aVar ? aVar : objC;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(n nVar, p178i6.g gVar, Continuation continuation) {
        super(2, continuation);
        this.f25814c = gVar;
        this.f25815d = nVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        j jVar = new j(this.f25815d, this.f25814c, continuation);
        jVar.f25813b = obj;
        return jVar;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super p178i6.h> continuation) {
        return ((j) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f25812a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        G g10 = (G) this.f25813b;
        Xj.c cVar = Y.f13596a;
        Oj.e eVarZ0 = q.f22955a.z0();
        n nVar = this.f25815d;
        p178i6.g gVar = this.f25814c;
        O oA = C1699g.a(g10, eVarZ0, null, new a(nVar, gVar, null), 2);
        p219k6.a aVar2 = gVar.f59592c;
        if (aVar2 instanceof p219k6.b) {
            p276n6.g.c(((p219k6.b) aVar2).getView()).a(oA);
        }
        this.f25812a = 1;
        Object objO = oA.O(this);
        return objO == aVar ? aVar : objO;
    }
}
