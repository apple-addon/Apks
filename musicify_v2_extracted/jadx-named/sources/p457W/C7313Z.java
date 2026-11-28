package p457W;

import bi.C10080s;
import bi.C10083v;
import bi.C10085x;
import java.util.ArrayList;
import java.util.List;
import p441V3.C7039m;

/* JADX INFO: renamed from: W.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7313Z {

    /* JADX INFO: renamed from: a */
    public static final C7039m f24768a = new C7039m(1);

    /* JADX INFO: renamed from: a */
    public static final List m9774a(int i10, int i11, ArrayList arrayList, List list) {
        if (arrayList.isEmpty()) {
            return C10085x.f36819a;
        }
        ArrayList arrayListM14428O0 = C10083v.m14428O0(list);
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            InterfaceC7312Y interfaceC7312Y = (InterfaceC7312Y) arrayList.get(i12);
            int index = interfaceC7312Y.getIndex();
            if (i10 <= index && index <= i11) {
                arrayListM14428O0.add(interfaceC7312Y);
            }
        }
        C10080s.m14412P(arrayListM14428O0, f24768a);
        return arrayListM14428O0;
    }
}
