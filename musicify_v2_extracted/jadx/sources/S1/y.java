package S1;

import kotlin.Unit;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ L f19092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f19093b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(L l, InterfaceC7000t0 interfaceC7000t0) {
        super(2);
        this.f19092a = l;
        this.f19093b = interfaceC7000t0;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            p506z0.F.a(C2116k.f19055b.b(Boolean.TRUE), H0.i.c(1022273628, true, new x(this.f19092a, this.f19093b), interfaceC6988n2), interfaceC6988n2, 56);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
