package p234L0;

import bi.C10076o;
import kotlin.Unit;
import p419U0.C6543c;
import p437V.C6924Z;
import p438V0.C6989e0;
import p438V0.C7017y;
import p561b3.C9760c;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p985z1.C25650H;

/* JADX INFO: renamed from: L0.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3427t implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11481a;

    public /* synthetic */ C3427t(int i10) {
        this.f11481a = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f11481a) {
            case 0:
                return obj2;
            case 1:
                C6924Z c6924z = (C6924Z) obj2;
                return C10076o.m14390t(Integer.valueOf(c6924z.m9316g()), Integer.valueOf(c6924z.m9317h()));
            case 2:
                ((C9760c) obj).f35548f = ((Long) obj2).longValue();
                return Unit.f64582a;
            case 3:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    interfaceC25604n.mo31803I();
                }
                return Unit.f64582a;
            default:
                InterfaceC3430w interfaceC3430w = (InterfaceC3430w) obj;
                C6989e0 c6989e0 = (C6989e0) obj2;
                return C10076o.m14386p(C25650H.m31963a(new C7017y(c6989e0.f23547a), C25650H.f88179r, interfaceC3430w), C25650H.m31963a(new C6543c(c6989e0.f23548b), C25650H.f88187z, interfaceC3430w), Float.valueOf(c6989e0.f23549c));
        }
    }
}
