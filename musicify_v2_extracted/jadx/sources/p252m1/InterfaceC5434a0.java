package p252m1;

import O1.b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: m1.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC5434a0 {
    default int g(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new C5455l(list.get(i11), EnumC5476w.Min, EnumC5478x.Width, 0));
        }
        return h(new C5481z(interfaceC5474v, interfaceC5474v.getLayoutDirection()), arrayList, b.b(0, i10, 7)).g();
    }

    InterfaceC5436b0 h(InterfaceC5440d0 interfaceC5440d0, List<? extends Z> list, long j10);

    default int j(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new C5455l(list.get(i11), EnumC5476w.Min, EnumC5478x.Height, 0));
        }
        return h(new C5481z(interfaceC5474v, interfaceC5474v.getLayoutDirection()), arrayList, b.b(i10, 0, 13)).e();
    }

    default int k(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new C5455l(list.get(i11), EnumC5476w.Max, EnumC5478x.Height, 0));
        }
        return h(new C5481z(interfaceC5474v, interfaceC5474v.getLayoutDirection()), arrayList, b.b(i10, 0, 13)).e();
    }

    default int l(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new C5455l(list.get(i11), EnumC5476w.Max, EnumC5478x.Width, 0));
        }
        return h(new C5481z(interfaceC5474v, interfaceC5474v.getLayoutDirection()), arrayList, b.b(0, i10, 7)).g();
    }
}
