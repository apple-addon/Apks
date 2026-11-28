package Sb;

import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class B implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.a<Unit> f19346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f19347b;

    public B(p308oi.a<Unit> aVar, boolean z10) {
        this.f19346a = aVar;
        this.f19347b = z10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            C2208i.a(H0.i.c(1557644008, true, new A(this.f19346a, this.f19347b), interfaceC6988n2), this.f19346a, false, 0L, interfaceC6988n2, 6, 12);
        }
        return Unit.f62964a;
    }
}
