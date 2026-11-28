package W;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: W.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2658q {
    public static final List<Integer> a(L l, C2638e0 c2638e0, C2649k c2649k) {
        p425ui.f fVar;
        if (c2649k.f24520a.f757c == 0 && c2638e0.f24491a.isEmpty()) {
            return p042bi.x.f36258a;
        }
        ArrayList arrayList = new ArrayList();
        B0.c<C2649k.a> cVar = c2649k.f24520a;
        if (cVar.f757c != 0) {
            int i10 = cVar.f757c;
            if (i10 == 0) {
                throw new NoSuchElementException("MutableVector is empty.");
            }
            C2649k.a[] aVarArr = cVar.f755a;
            int i11 = aVarArr[0].f24521a;
            for (int i12 = 0; i12 < i10; i12++) {
                int i13 = aVarArr[i12].f24521a;
                if (i13 < i11) {
                    i11 = i13;
                }
            }
            if (i11 < 0) {
                R.d.a("negative minIndex");
            }
            int i14 = cVar.f757c;
            if (i14 == 0) {
                throw new NoSuchElementException("MutableVector is empty.");
            }
            C2649k.a[] aVarArr2 = cVar.f755a;
            int i15 = aVarArr2[0].f24522b;
            for (int i16 = 0; i16 < i14; i16++) {
                int i17 = aVarArr2[i16].f24522b;
                if (i17 > i15) {
                    i15 = i17;
                }
            }
            fVar = new p425ui.f(i11, Math.min(i15, l.getItemCount() - 1), 1);
        } else {
            fVar = p425ui.f.f76983d;
        }
        int size = c2638e0.f24491a.size();
        for (int i18 = 0; i18 < size; i18++) {
            C2638e0.a aVar = (C2638e0.a) c2638e0.get(i18);
            int iJ = G.b.j(aVar.getIndex(), l, aVar.getKey());
            int i19 = fVar.f76976a;
            if ((iJ > fVar.f76977b || i19 > iJ) && iJ >= 0 && iJ < l.getItemCount()) {
                arrayList.add(Integer.valueOf(iJ));
            }
        }
        int i20 = fVar.f76976a;
        int i21 = fVar.f76977b;
        if (i20 <= i21) {
            while (true) {
                arrayList.add(Integer.valueOf(i20));
                if (i20 == i21) {
                    break;
                }
                i20++;
            }
        }
        return arrayList;
    }
}
