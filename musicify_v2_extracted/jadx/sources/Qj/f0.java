package Qj;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 implements InterfaceC1832g<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g f16109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g f16110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f16111c;

    /* JADX WARN: Multi-variable type inference failed */
    public f0(InterfaceC1832g interfaceC1832g, InterfaceC1832g interfaceC1832g2, p308oi.q qVar) {
        this.f16109a = interfaceC1832g;
        this.f16110b = interfaceC1832g2;
        this.f16111c = (p150gi.i) qVar;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [gi.i, oi.q] */
    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h<? super Object> interfaceC1833h, Continuation<? super Unit> continuation) {
        Object objA = Rj.n.a(interfaceC1833h, continuation, h0.f16116a, new g0(this.f16111c, null), new InterfaceC1832g[]{this.f16109a, this.f16110b});
        return objA == p129fi.a.COROUTINE_SUSPENDED ? objA : Unit.f62964a;
    }
}
