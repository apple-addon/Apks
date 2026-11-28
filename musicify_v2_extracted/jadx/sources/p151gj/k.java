package p151gj;

import Ei.InterfaceC1072e;
import Ei.InterfaceC1077j;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1088v;
import Ei.U;
import Ei.f0;
import java.util.Comparator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements Comparator<InterfaceC1078k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f58875a = new k();

    public static int a(InterfaceC1078k interfaceC1078k) {
        if (h.m(interfaceC1078k)) {
            return 8;
        }
        if (interfaceC1078k instanceof InterfaceC1077j) {
            return 7;
        }
        if (interfaceC1078k instanceof U) {
            return ((U) interfaceC1078k).O() == null ? 6 : 5;
        }
        if (interfaceC1078k instanceof InterfaceC1088v) {
            return ((InterfaceC1088v) interfaceC1078k).O() == null ? 4 : 3;
        }
        if (interfaceC1078k instanceof InterfaceC1072e) {
            return 2;
        }
        return interfaceC1078k instanceof f0 ? 1 : 0;
    }

    @Override // java.util.Comparator
    public final int compare(InterfaceC1078k interfaceC1078k, InterfaceC1078k interfaceC1078k2) {
        Integer numValueOf;
        InterfaceC1078k interfaceC1078k3 = interfaceC1078k;
        InterfaceC1078k interfaceC1078k4 = interfaceC1078k2;
        int iA = a(interfaceC1078k4) - a(interfaceC1078k3);
        if (iA != 0) {
            numValueOf = Integer.valueOf(iA);
        } else if (h.m(interfaceC1078k3) && h.m(interfaceC1078k4)) {
            numValueOf = 0;
        } else {
            int iCompareTo = interfaceC1078k3.getName().f56905a.compareTo(interfaceC1078k4.getName().f56905a);
            numValueOf = iCompareTo != 0 ? Integer.valueOf(iCompareTo) : null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
