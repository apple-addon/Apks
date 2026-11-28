package p807p0;

import bi.C10086y;
import java.util.ArrayList;
import java.util.List;
import p066D0.C0737g;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;

/* JADX INFO: renamed from: p0.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21325b0 implements InterfaceC20508a0 {

    /* JADX INFO: renamed from: a */
    public static final C21325b0 f69259a = new C21325b0();

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: h */
    public final InterfaceC20510b0 mo2983h(InterfaceC20514d0 interfaceC20514d0, List<? extends InterfaceC20506Z> list, long j10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC20556y0 abstractC20556y0Mo27057z = list.get(i10).mo27057z(j10);
            iMax = Math.max(iMax, abstractC20556y0Mo27057z.f66670a);
            iMax2 = Math.max(iMax2, abstractC20556y0Mo27057z.f66671b);
            arrayList.add(abstractC20556y0Mo27057z);
        }
        return interfaceC20514d0.mo9770G0(iMax, iMax2, C10086y.f36820a, new C0737g(arrayList, 9));
    }
}
