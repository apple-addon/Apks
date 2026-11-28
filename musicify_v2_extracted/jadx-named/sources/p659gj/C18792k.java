package p659gj;

import java.util.Comparator;
import p106Ei.InterfaceC1124U;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1141f0;
import p106Ei.InterfaceC1148j;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1168v;

/* JADX INFO: renamed from: gj.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18792k implements Comparator<InterfaceC1150k> {

    /* JADX INFO: renamed from: a */
    public static final C18792k f60435a = new C18792k();

    /* JADX INFO: renamed from: a */
    public static int m24954a(InterfaceC1150k interfaceC1150k) {
        if (C18789h.m24937m(interfaceC1150k)) {
            return 8;
        }
        if (interfaceC1150k instanceof InterfaceC1148j) {
            return 7;
        }
        if (interfaceC1150k instanceof InterfaceC1124U) {
            return ((InterfaceC1124U) interfaceC1150k).mo1853O() == null ? 6 : 5;
        }
        if (interfaceC1150k instanceof InterfaceC1168v) {
            return ((InterfaceC1168v) interfaceC1150k).mo1853O() == null ? 4 : 3;
        }
        if (interfaceC1150k instanceof InterfaceC1138e) {
            return 2;
        }
        return interfaceC1150k instanceof InterfaceC1141f0 ? 1 : 0;
    }

    @Override // java.util.Comparator
    public final int compare(InterfaceC1150k interfaceC1150k, InterfaceC1150k interfaceC1150k2) {
        Integer numValueOf;
        InterfaceC1150k interfaceC1150k3 = interfaceC1150k;
        InterfaceC1150k interfaceC1150k4 = interfaceC1150k2;
        int iM24954a = m24954a(interfaceC1150k4) - m24954a(interfaceC1150k3);
        if (iM24954a != 0) {
            numValueOf = Integer.valueOf(iM24954a);
        } else if (C18789h.m24937m(interfaceC1150k3) && C18789h.m24937m(interfaceC1150k4)) {
            numValueOf = 0;
        } else {
            int iCompareTo = interfaceC1150k3.getName().f58414a.compareTo(interfaceC1150k4.getName().f58414a);
            numValueOf = iCompareTo != 0 ? Integer.valueOf(iCompareTo) : null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
