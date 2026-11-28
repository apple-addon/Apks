package p477X;

import java.util.ArrayList;
import java.util.List;
import p108F.C1175B;
import p293O.EnumC4150D0;
import p294O0.C4276e;
import p295O1.EnumC4300n;
import p457W.C7311X;
import p757m1.InterfaceC20506Z;

/* JADX INFO: renamed from: X.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7520H {
    /* JADX INFO: renamed from: a */
    public static final C7549l m9974a(C7311X c7311x, int i10, long j10, C7518F c7518f, long j11, EnumC4150D0 enumC4150D0, C4276e.b bVar, EnumC4300n enumC4300n, int i11, C1175B c1175b) {
        List list;
        Object objMo8790f = c7518f.mo8790f(i10);
        List list2 = (List) c1175b.m2118b(i10);
        if (list2 != null) {
            list = list2;
        } else {
            List<InterfaceC20506Z> listM9771b = c7311x.m9771b(i10);
            int size = listM9771b.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i12 = 0; i12 < size; i12++) {
                arrayList.add(listM9771b.get(i12).mo27057z(j10));
            }
            c1175b.m2002i(i10, arrayList);
            list = arrayList;
        }
        return new C7549l(i10, i11, list, j11, objMo8790f, enumC4150D0, bVar, enumC4300n);
    }
}
