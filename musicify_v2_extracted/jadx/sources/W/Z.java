package W;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V3.m f24448a = new V3.m(1);

    public static final List a(int i10, int i11, ArrayList arrayList, List list) {
        if (arrayList.isEmpty()) {
            return p042bi.x.f36258a;
        }
        ArrayList arrayListO0 = p042bi.v.O0(list);
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            Y y10 = (Y) arrayList.get(i12);
            int index = y10.getIndex();
            if (i10 <= index && index <= i11) {
                arrayListO0.add(y10);
            }
        }
        p042bi.s.P(arrayListO0, f24448a);
        return arrayListO0;
    }
}
