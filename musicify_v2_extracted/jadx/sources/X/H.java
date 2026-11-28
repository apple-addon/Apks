package X;

import O.D0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H {
    public static final C2685l a(W.X x10, int i10, long j10, F f10, long j11, D0 d10, O0.e.b bVar, O1.n nVar, int i11, F.B b10) {
        List list;
        Object objF = f10.f(i10);
        List list2 = (List) b10.b(i10);
        if (list2 != null) {
            list = list2;
        } else {
            List<p252m1.Z> listB = x10.b(i10);
            int size = listB.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i12 = 0; i12 < size; i12++) {
                arrayList.add(listB.get(i12).z(j10));
            }
            b10.i(i10, arrayList);
            list = arrayList;
        }
        return new C2685l(i10, i11, list, j11, objF, d10, bVar, nVar);
    }
}
