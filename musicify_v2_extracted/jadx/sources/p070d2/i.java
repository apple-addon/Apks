package p070d2;

import java.util.ArrayList;
import p048c2.e;
import p048c2.h;
import p048c2.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i {
    public static o a(e eVar, int i10, ArrayList<o> arrayList, o oVar) {
        int i11;
        int i12 = i10 == 0 ? eVar.f36465t0 : eVar.f36467u0;
        if (i12 != -1 && (oVar == null || i12 != oVar.f56555b)) {
            for (int i13 = 0; i13 < arrayList.size(); i13++) {
                o oVar2 = arrayList.get(i13);
                if (oVar2.f56555b == i12) {
                    if (oVar != null) {
                        oVar.c(i10, oVar2);
                        arrayList.remove(oVar);
                    }
                    oVar = oVar2;
                    break;
                }
            }
        } else if (i12 != -1) {
            return oVar;
        }
        if (oVar == null) {
            if (eVar instanceof j) {
                j jVar = (j) eVar;
                int i14 = 0;
                while (true) {
                    if (i14 >= jVar.f36544w0) {
                        i11 = -1;
                        break;
                    }
                    e eVar2 = jVar.f36543v0[i14];
                    if ((i10 == 0 && (i11 = eVar2.f36465t0) != -1) || (i10 == 1 && (i11 = eVar2.f36467u0) != -1)) {
                        break;
                    }
                    i14++;
                }
                if (i11 != -1) {
                    for (int i15 = 0; i15 < arrayList.size(); i15++) {
                        o oVar3 = arrayList.get(i15);
                        if (oVar3.f56555b == i11) {
                            oVar = oVar3;
                            break;
                        }
                    }
                }
            }
            if (oVar == null) {
                oVar = new o();
                oVar.f56554a = new ArrayList<>();
                oVar.f56557d = null;
                oVar.f56558e = -1;
                int i16 = o.f56553f;
                o.f56553f = i16 + 1;
                oVar.f56555b = i16;
                oVar.f56556c = i10;
            }
            arrayList.add(oVar);
        }
        ArrayList<e> arrayList2 = oVar.f56554a;
        if (arrayList2.contains(eVar)) {
            return oVar;
        }
        arrayList2.add(eVar);
        if (eVar instanceof h) {
            h hVar = (h) eVar;
            hVar.f36540y0.c(hVar.f36541z0 == 0 ? 1 : 0, oVar, arrayList);
        }
        int i17 = oVar.f56555b;
        if (i10 == 0) {
            eVar.f36465t0 = i17;
            eVar.f36411K.c(i10, oVar, arrayList);
            eVar.f36413M.c(i10, oVar, arrayList);
        } else {
            eVar.f36467u0 = i17;
            eVar.f36412L.c(i10, oVar, arrayList);
            eVar.f36415O.c(i10, oVar, arrayList);
            eVar.f36414N.c(i10, oVar, arrayList);
        }
        eVar.f36418R.c(i10, oVar, arrayList);
        return oVar;
    }

    public static boolean b(e.b bVar, e.b bVar2, e.b bVar3, e.b bVar4) {
        e.b bVar5;
        e.b bVar6;
        e.b bVar7 = e.b.FIXED;
        return (bVar3 == bVar7 || bVar3 == (bVar6 = e.b.WRAP_CONTENT) || (bVar3 == e.b.MATCH_PARENT && bVar != bVar6)) || (bVar4 == bVar7 || bVar4 == (bVar5 = e.b.WRAP_CONTENT) || (bVar4 == e.b.MATCH_PARENT && bVar2 != bVar5));
    }
}
