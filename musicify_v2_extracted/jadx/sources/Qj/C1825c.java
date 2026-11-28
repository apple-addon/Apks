package Qj;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Qj.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1825c<T> extends Rj.g<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f16078f = AtomicIntegerFieldUpdater.newUpdater(C1825c.class, "consumed$volatile");
    private volatile /* synthetic */ int consumed$volatile;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Pj.v<T> f16079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f16080e;

    public /* synthetic */ C1825c(Pj.v vVar, boolean z10) {
        this(vVar, z10, p108ei.f.f57341a, -3, Pj.a.SUSPEND);
    }

    @Override // Rj.g, Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h<? super T> interfaceC1833h, Continuation<? super Unit> continuation) {
        if (this.f18475b != -3) {
            Object objCollect = super.collect(interfaceC1833h, continuation);
            return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
        }
        boolean z10 = this.f16080e;
        if (z10 && f16078f.getAndSet(this, 1) == 1) {
            throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once");
        }
        Object objA = C1836k.a(interfaceC1833h, this.f16079d, z10, continuation);
        return objA == p129fi.a.COROUTINE_SUSPENDED ? objA : Unit.f62964a;
    }

    @Override // Rj.g
    public final String e() {
        return "channel=" + this.f16079d;
    }

    @Override // Rj.g
    public final Object f(Pj.t<? super T> tVar, Continuation<? super Unit> continuation) {
        Object objA = C1836k.a(new Rj.y(tVar), this.f16079d, this.f16080e, continuation);
        return objA == p129fi.a.COROUTINE_SUSPENDED ? objA : Unit.f62964a;
    }

    @Override // Rj.g
    public final Rj.g<T> g(p108ei.e eVar, int i10, Pj.a aVar) {
        return new C1825c(this.f16079d, this.f16080e, eVar, i10, aVar);
    }

    @Override // Rj.g
    public final InterfaceC1832g<T> i() {
        return new C1825c(this.f16079d, this.f16080e);
    }

    @Override // Rj.g
    public final Pj.v<T> j(Nj.G g10) {
        if (this.f16080e && f16078f.getAndSet(this, 1) == 1) {
            throw new IllegalStateException("ReceiveChannel.consumeAsFlow can be collected just once");
        }
        return this.f18475b == -3 ? this.f16079d : super.j(g10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1825c(Pj.v<? extends T> vVar, boolean z10, p108ei.e eVar, int i10, Pj.a aVar) {
        super(eVar, i10, aVar);
        this.f16079d = vVar;
        this.f16080e = z10;
    }
}
