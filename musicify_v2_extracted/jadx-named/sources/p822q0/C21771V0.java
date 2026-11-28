package p822q0;

import bi.C10086y;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p295O1.C4287a;
import p757m1.AbstractC20556y0;
import p757m1.C20509b;
import p757m1.C20535o;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: q0.V0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21771V0 implements InterfaceC20508a0 {

    /* JADX INFO: renamed from: a */
    public static final C21771V0 f70731a = new C21771V0();

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: h */
    public final InterfaceC20510b0 mo2983h(InterfaceC20514d0 interfaceC20514d0, List<? extends InterfaceC20506Z> list, long j10) {
        final ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        boolean z10 = false;
        int iMo27065h = Integer.MIN_VALUE;
        int iMo27065h2 = Integer.MIN_VALUE;
        int iMax = 0;
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC20556y0 abstractC20556y0Mo27057z = list.get(i10).mo27057z(j10);
            arrayList.add(abstractC20556y0Mo27057z);
            C20535o c20535o = C20509b.f66602a;
            if (abstractC20556y0Mo27057z.mo27065h(c20535o) != Integer.MIN_VALUE && (iMo27065h == Integer.MIN_VALUE || abstractC20556y0Mo27057z.mo27065h(c20535o) < iMo27065h)) {
                iMo27065h = abstractC20556y0Mo27057z.mo27065h(c20535o);
            }
            C20535o c20535o2 = C20509b.f66603b;
            if (abstractC20556y0Mo27057z.mo27065h(c20535o2) != Integer.MIN_VALUE && (iMo27065h2 == Integer.MIN_VALUE || abstractC20556y0Mo27057z.mo27065h(c20535o2) > iMo27065h2)) {
                iMo27065h2 = abstractC20556y0Mo27057z.mo27065h(c20535o2);
            }
            iMax = Math.max(iMax, abstractC20556y0Mo27057z.f66671b);
        }
        if (iMo27065h != Integer.MIN_VALUE && iMo27065h2 != Integer.MIN_VALUE) {
            z10 = true;
        }
        final int iMax2 = Math.max(interfaceC20514d0.mo6324x0((iMo27065h == iMo27065h2 || !z10) ? C21773W0.f70740f : C21773W0.f70741g), iMax);
        return interfaceC20514d0.mo9770G0(C4287a.m6453h(j10), iMax2, C10086y.f36820a, new InterfaceC21233l() { // from class: q0.U0
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                AbstractC20556y0.a aVar = (AbstractC20556y0.a) obj;
                ArrayList arrayList2 = arrayList;
                int size2 = arrayList2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    AbstractC20556y0 abstractC20556y0 = (AbstractC20556y0) arrayList2.get(i11);
                    AbstractC20556y0.a.m27088k(aVar, abstractC20556y0, 0, (iMax2 - abstractC20556y0.f66671b) / 2);
                }
                return Unit.f64582a;
            }
        });
    }
}
