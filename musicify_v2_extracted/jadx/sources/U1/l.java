package U1;

import Ei.k0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p252m1.Z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l {
    public static final void a(G g10, List<? extends Z> list) {
        ArrayList<String> arrayList;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Z z10 = list.get(i10);
            Object objA = p252m1.D.a(z10);
            if (objA == null && (objA = k0.h(z10)) == null) {
                objA = new p133g1.c(5);
            }
            Z1.a aVarB = g10.b(objA.toString());
            if (aVarB != null) {
                aVarB.f27548g0 = z10;
                p048c2.e eVar = aVarB.f27550h0;
                if (eVar != null) {
                    eVar.f36444i0 = z10;
                }
            }
            Object objD = z10.d();
            o oVar = objD instanceof o ? (o) objD : null;
            String strB = oVar != null ? oVar.b() : null;
            if (strB != null && (objA instanceof String)) {
                String str = (String) objA;
                if (g10.b(str) != null) {
                    HashMap<String, ArrayList<String>> map = g10.f27599e;
                    if (map.containsKey(strB)) {
                        arrayList = map.get(strB);
                    } else {
                        arrayList = new ArrayList<>();
                        map.put(strB, arrayList);
                    }
                    arrayList.add(str);
                }
            }
        }
    }
}
