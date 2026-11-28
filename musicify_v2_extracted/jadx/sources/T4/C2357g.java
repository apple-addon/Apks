package T4;

import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: T4.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2357g implements InterfaceC1832g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g f20988b;

    public /* synthetic */ C2357g(InterfaceC1832g interfaceC1832g, int i10) {
        this.f20987a = i10;
        this.f20988b = interfaceC1832g;
    }

    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h interfaceC1833h, Continuation continuation) throws Throwable {
        switch (this.f20987a) {
            case 0:
                Object objCollect = ((Qj.m0) this.f20988b).collect(new C2356f(interfaceC1833h), continuation);
                return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
            default:
                Object objCollect2 = this.f20988b.collect(new p202ja.Z(interfaceC1833h), continuation);
                return objCollect2 == p129fi.a.COROUTINE_SUSPENDED ? objCollect2 : Unit.f62964a;
        }
    }
}
