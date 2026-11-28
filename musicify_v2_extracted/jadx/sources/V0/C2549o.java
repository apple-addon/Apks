package V0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: V0.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2549o {
    public static final int[] a(List list) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = F3.m.L(((C2558y) list.get(i10)).f23313a);
        }
        return iArr;
    }

    public static final float[] b(ArrayList arrayList, List list) {
        if (arrayList != null) {
            return p042bi.v.K0(arrayList);
        }
        return null;
    }

    public static final void c(ArrayList arrayList, List list) {
        if (arrayList == null) {
            if (list.size() < 2) {
                throw new IllegalArgumentException("colors must have length of at least 2 if colorStops is omitted.");
            }
        } else if (list.size() != arrayList.size()) {
            throw new IllegalArgumentException("colors and colorStops arguments must have equal length.");
        }
    }
}
