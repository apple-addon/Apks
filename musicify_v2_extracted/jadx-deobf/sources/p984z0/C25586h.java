package p984z0;

import bi.C10076o;
import kotlin.Unit;
import p234L0.C3428u;
import p234L0.InterfaceC3430w;
import p803oi.InterfaceC21237p;
import p985z1.C25644B;
import p985z1.C25650H;
import p985z1.C25653K;
import p985z1.C25682m;

/* JADX INFO: renamed from: z0.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C25586h implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f87941a;

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f87941a) {
            case 0:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    interfaceC25604n.mo31803I();
                }
                return Unit.f64582a;
            default:
                C25644B c25644b = (C25644B) obj2;
                Boolean boolValueOf = Boolean.valueOf(c25644b.f88151a);
                C3428u c3428u = C25650H.f88162a;
                return C10076o.m14386p(boolValueOf, C25650H.m31963a(new C25682m(c25644b.f88152b), C25653K.f88194b, (InterfaceC3430w) obj));
        }
    }
}
