package K2;

import Nj.C1699g;
import Nj.C1722s;
import com.apple.android.music.playback.BR;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.datastore.core.DataStoreImpl$updateData$2", f = "DataStoreImpl.kt", l = {BR.hideDivider}, m = "invokeSuspend")
public final class E extends p150gi.i implements p308oi.p<Nj.G, Continuation<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f9909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1585m<Object> f9910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.p<Object, Continuation<Object>, Object> f9911d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public E(C1585m<Object> c1585m, p308oi.p<Object, ? super Continuation<Object>, ? extends Object> pVar, Continuation<? super E> continuation) {
        super(2, continuation);
        this.f9910c = c1585m;
        this.f9911d = pVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        E e10 = new E(this.f9910c, this.f9911d, continuation);
        e10.f9909b = obj;
        return e10;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<Object> continuation) {
        return ((E) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f9908a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            return obj;
        }
        p020ai.r.b(obj);
        Nj.G g10 = (Nj.G) this.f9909b;
        C1722s c1722s = new C1722s();
        C1585m<Object> c1585m = this.f9910c;
        Z.a aVar2 = new Z.a(this.f9911d, c1722s, c1585m.f10054h.a(), g10.getCoroutineContext());
        g0<Z.a<Object>> g0Var = c1585m.l;
        Object objE = g0Var.f9997c.e(aVar2);
        if (objE instanceof Pj.l.a) {
            Throwable thA = Pj.l.a(objE);
            if (thA == null) {
                throw new Pj.p("Channel was closed normally");
            }
            throw thA;
        }
        if (objE instanceof Pj.l.b) {
            throw new IllegalStateException("Check failed.");
        }
        if (((AtomicInteger) g0Var.f9998d.f3096a).getAndIncrement() == 0) {
            C1699g.c(g0Var.f9995a, null, null, new f0(g0Var, null), 3);
        }
        this.f9908a = 1;
        Object objO = c1722s.O(this);
        return objO == aVar ? aVar : objO;
    }
}
