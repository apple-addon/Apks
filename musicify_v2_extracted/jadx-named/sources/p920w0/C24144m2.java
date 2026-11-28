package p920w0;

import bi.C10086y;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p757m1.AbstractC20507a;
import p757m1.AbstractC20556y0;
import p757m1.C20491Q0;
import p757m1.C20535o;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p786o1.C21004i;
import p786o1.InterfaceC20950B;
import p786o1.InterfaceC21002h;
import p803oi.InterfaceC21233l;
import p837qi.C22829a;

/* JADX INFO: renamed from: w0.m2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24144m2 extends InterfaceC4280i.c implements InterfaceC21002h, InterfaceC20950B {

    /* JADX INFO: renamed from: L */
    public LinkedHashMap f81198L;

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        float f10 = ((C4292f) C21004i.m27763a(this, C24019W1.f80496c)).f14580a;
        float f11 = 0;
        if (f10 < f11) {
            f10 = f11;
        }
        final AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(j10);
        boolean z10 = this.f14548H && !Float.isNaN(f10) && C4292f.m6471a(f10, f11) > 0;
        int iMo6324x0 = !Float.isNaN(f10) ? interfaceC20514d0.mo6324x0(f10) : 0;
        final int iMax = z10 ? Math.max(abstractC20556y0Mo27057z.f66670a, iMo6324x0) : abstractC20556y0Mo27057z.f66670a;
        final int iMax2 = z10 ? Math.max(abstractC20556y0Mo27057z.f66671b, iMo6324x0) : abstractC20556y0Mo27057z.f66671b;
        if (z10) {
            LinkedHashMap linkedHashMap = this.f81198L;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap(2);
                this.f81198L = linkedHashMap;
            }
            C20491Q0 c20491q0 = C24019W1.f80495b;
            int iRound = Math.round((iMo6324x0 - abstractC20556y0Mo27057z.f66670a) / 2.0f);
            if (iRound < 0) {
                iRound = 0;
            }
            linkedHashMap.put(c20491q0, Integer.valueOf(iRound));
            C20535o c20535o = C24019W1.f80494a;
            int iRound2 = Math.round((iMo6324x0 - abstractC20556y0Mo27057z.f66671b) / 2.0f);
            linkedHashMap.put(c20535o, Integer.valueOf(iRound2 >= 0 ? iRound2 : 0));
        }
        Map<AbstractC20507a, Integer> map = this.f81198L;
        if (map == null) {
            map = C10086y.f36820a;
        }
        return interfaceC20514d0.mo9770G0(iMax, iMax2, map, new InterfaceC21233l() { // from class: w0.l2
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                AbstractC20556y0 abstractC20556y0 = abstractC20556y0Mo27057z;
                ((AbstractC20556y0.a) obj).m27094h(abstractC20556y0, C22829a.m29134b((iMax - abstractC20556y0.f66670a) / 2.0f), C22829a.m29134b((iMax2 - abstractC20556y0.f66671b) / 2.0f), 0.0f);
                return Unit.f64582a;
            }
        });
    }
}
