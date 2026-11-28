package p457W;

import bi.C10085x;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import p022B0.C0212c;
import p129G.C1477b;
import p356R.C4907d;
import p902ui.C23535f;

/* JADX INFO: renamed from: W.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7346q {
    /* JADX INFO: renamed from: a */
    public static final List<Integer> m9795a(InterfaceC7298L interfaceC7298L, C7323e0 c7323e0, C7334k c7334k) {
        C23535f c23535f;
        if (c7334k.f24840a.f734c == 0 && c7323e0.f24811a.isEmpty()) {
            return C10085x.f36819a;
        }
        ArrayList arrayList = new ArrayList();
        C0212c<C7334k.a> c0212c = c7334k.f24840a;
        if (c0212c.f734c != 0) {
            int i10 = c0212c.f734c;
            if (i10 == 0) {
                throw new NoSuchElementException("MutableVector is empty.");
            }
            C7334k.a[] aVarArr = c0212c.f732a;
            int i11 = aVarArr[0].f24841a;
            for (int i12 = 0; i12 < i10; i12++) {
                int i13 = aVarArr[i12].f24841a;
                if (i13 < i11) {
                    i11 = i13;
                }
            }
            if (i11 < 0) {
                C4907d.m7139a("negative minIndex");
            }
            int i14 = c0212c.f734c;
            if (i14 == 0) {
                throw new NoSuchElementException("MutableVector is empty.");
            }
            C7334k.a[] aVarArr2 = c0212c.f732a;
            int i15 = aVarArr2[0].f24842b;
            for (int i16 = 0; i16 < i14; i16++) {
                int i17 = aVarArr2[i16].f24842b;
                if (i17 > i15) {
                    i15 = i17;
                }
            }
            c23535f = new C23535f(i11, Math.min(i15, interfaceC7298L.getItemCount() - 1), 1);
        } else {
            c23535f = C23535f.f78739d;
        }
        int size = c7323e0.f24811a.size();
        for (int i18 = 0; i18 < size; i18++) {
            C7323e0.a aVar = (C7323e0.a) c7323e0.get(i18);
            int iM2536j = C1477b.m2536j(aVar.getIndex(), interfaceC7298L, aVar.getKey());
            int i19 = c23535f.f78732a;
            if ((iM2536j > c23535f.f78733b || i19 > iM2536j) && iM2536j >= 0 && iM2536j < interfaceC7298L.getItemCount()) {
                arrayList.add(Integer.valueOf(iM2536j));
            }
        }
        int i20 = c23535f.f78732a;
        int i21 = c23535f.f78733b;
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
