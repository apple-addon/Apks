package T4;

import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p202ja.C5126l0;

/* JADX INFO: renamed from: T4.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2367q implements InterfaceC1832g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1832g f21057b;

    public /* synthetic */ C2367q(InterfaceC1832g interfaceC1832g, int i10) {
        this.f21056a = i10;
        this.f21057b = interfaceC1832g;
    }

    @Override // Qj.InterfaceC1832g
    public final Object collect(InterfaceC1833h interfaceC1833h, Continuation continuation) throws Throwable {
        switch (this.f21056a) {
            case 0:
                Object objCollect = ((Qj.y0) this.f21057b).collect(new C2366p(interfaceC1833h), continuation);
                return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
            default:
                Object objCollect2 = this.f21057b.collect(new C5126l0(interfaceC1833h), continuation);
                return objCollect2 == p129fi.a.COROUTINE_SUSPENDED ? objCollect2 : Unit.f62964a;
        }
    }
}
