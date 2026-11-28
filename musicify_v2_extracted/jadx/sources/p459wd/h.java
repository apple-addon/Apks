package p459wd;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p342qd.f;
import p422ud.C6303a;
import p422ud.C6304b;
import p422ud.g;
import p426uj.AbstractC6315g;
import p440vd.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h extends AbstractC6315g implements Serializable {
    private static final long serialVersionUID = 1;

    public static void d(C6303a c6303a, a aVar, f fVar, p303od.a aVar2, HashMap map) {
        String strL;
        if (aVar.f77662c == null && (strL = aVar2.L(c6303a)) != null) {
            aVar = new a(aVar.f77660a, strL);
        }
        if (map.containsKey(aVar)) {
            if (aVar.f77662c == null || ((a) map.get(aVar)).f77662c != null) {
                return;
            }
            map.put(aVar, aVar);
            return;
        }
        map.put(aVar, aVar);
        List<a> listK = aVar2.K(c6303a);
        if (listK != null) {
            ArrayList<a> arrayList = (ArrayList) listK;
            if (arrayList.isEmpty()) {
                return;
            }
            for (a aVar3 : arrayList) {
                d(C6304b.d(fVar, aVar3.f77660a), aVar3, fVar, aVar2, map);
            }
        }
    }

    public final ArrayList e(f fVar, g gVar, p303od.g gVar2) {
        List<a> listK;
        p303od.a aVarC = fVar.c();
        Class<?> clsT0 = gVar2 == null ? gVar.T0() : gVar2.f67370b;
        HashMap map = new HashMap();
        if (gVar != null && (listK = aVarC.K(gVar)) != null) {
            for (a aVar : (ArrayList) listK) {
                d(C6304b.d(fVar, aVar.f77660a), aVar, fVar, aVarC, map);
            }
        }
        d(C6304b.d(fVar, clsT0), new a(clsT0, null), fVar, aVarC, map);
        return new ArrayList(map.values());
    }
}
