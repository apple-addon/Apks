package p252m1;

import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class W extends n implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ P.b f64933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p<InterfaceC6988n, Integer, Unit> f64934b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public W(P.b bVar, p<? super InterfaceC6988n, ? super Integer, Unit> pVar) {
        super(2);
        this.f64933a = bVar;
        this.f64934b = pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            Boolean bool = (Boolean) this.f64933a.f64886g.getValue();
            boolean zBooleanValue = bool.booleanValue();
            interfaceC6988n2.E(bool);
            boolean zC = interfaceC6988n2.c(zBooleanValue);
            if (zBooleanValue) {
                this.f64934b.invoke(interfaceC6988n2, 0);
            } else {
                interfaceC6988n2.h(zC);
            }
            interfaceC6988n2.x();
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
