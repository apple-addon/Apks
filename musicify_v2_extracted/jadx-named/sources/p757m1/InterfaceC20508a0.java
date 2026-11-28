package p757m1;

import java.util.ArrayList;
import java.util.List;
import p295O1.C4288b;

/* JADX INFO: renamed from: m1.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC20508a0 {
    /* JADX INFO: renamed from: g */
    default int mo2982g(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new C20529l(list.get(i11), EnumC20551w.Min, EnumC20553x.Width, 0));
        }
        return mo2983h(new C20557z(interfaceC20549v, interfaceC20549v.getLayoutDirection()), arrayList, C4288b.m6460b(0, i10, 7)).mo8764g();
    }

    /* JADX INFO: renamed from: h */
    InterfaceC20510b0 mo2983h(InterfaceC20514d0 interfaceC20514d0, List<? extends InterfaceC20506Z> list, long j10);

    /* JADX INFO: renamed from: j */
    default int mo2984j(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new C20529l(list.get(i11), EnumC20551w.Min, EnumC20553x.Height, 0));
        }
        return mo2983h(new C20557z(interfaceC20549v, interfaceC20549v.getLayoutDirection()), arrayList, C4288b.m6460b(i10, 0, 13)).mo8763e();
    }

    /* JADX INFO: renamed from: k */
    default int mo2985k(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new C20529l(list.get(i11), EnumC20551w.Max, EnumC20553x.Height, 0));
        }
        return mo2983h(new C20557z(interfaceC20549v, interfaceC20549v.getLayoutDirection()), arrayList, C4288b.m6460b(i10, 0, 13)).mo8763e();
    }

    /* JADX INFO: renamed from: l */
    default int mo2986l(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new C20529l(list.get(i11), EnumC20551w.Max, EnumC20553x.Width, 0));
        }
        return mo2983h(new C20557z(interfaceC20549v, interfaceC20549v.getLayoutDirection()), arrayList, C4288b.m6460b(0, i10, 7)).mo8764g();
    }
}
