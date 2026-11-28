package p438V0;

import bi.C10083v;
import java.util.ArrayList;
import java.util.List;
import p112F3.C1255m;

/* JADX INFO: renamed from: V0.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7007o {
    /* JADX INFO: renamed from: a */
    public static final int[] m9452a(List list) {
        int size = list.size();
        int[] iArr = new int[size];
        for (int i10 = 0; i10 < size; i10++) {
            iArr[i10] = C1255m.m2187L(((C7017y) list.get(i10)).f23614a);
        }
        return iArr;
    }

    /* JADX INFO: renamed from: b */
    public static final float[] m9453b(ArrayList arrayList, List list) {
        if (arrayList != null) {
            return C10083v.m14424K0(arrayList);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final void m9454c(ArrayList arrayList, List list) {
        if (arrayList == null) {
            if (list.size() < 2) {
                throw new IllegalArgumentException("colors must have length of at least 2 if colorStops is omitted.");
            }
        } else if (list.size() != arrayList.size()) {
            throw new IllegalArgumentException("colors and colorStops arguments must have equal length.");
        }
    }
}
