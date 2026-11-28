package Qj;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements InterfaceC1832g<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g f15957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p150gi.i f15958b;

    /* JADX WARN: Multi-variable type inference failed */
    public F(InterfaceC1832g interfaceC1832g, p308oi.p pVar) {
        this.f15957a = interfaceC1832g;
        this.f15958b = (p150gi.i) pVar;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [gi.i, oi.p] */
    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h<? super Object> interfaceC1833h, Continuation<? super Unit> continuation) {
        Object objCollect = this.f15957a.collect(new G(new kotlin.jvm.internal.B(), interfaceC1833h, this.f15958b), continuation);
        return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
    }
}
