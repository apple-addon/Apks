package Qj;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D implements InterfaceC1832g<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g f15943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f15944b;

    public D(InterfaceC1832g interfaceC1832g, int i10) {
        this.f15943a = interfaceC1832g;
        this.f15944b = i10;
    }

    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h<? super Object> interfaceC1833h, Continuation<? super Unit> continuation) {
        Object objCollect = this.f15943a.collect(new E(new kotlin.jvm.internal.D(), this.f15944b, interfaceC1833h), continuation);
        return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
    }
}
