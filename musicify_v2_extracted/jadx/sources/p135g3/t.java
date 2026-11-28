package p135g3;

import X2.s;
import android.content.res.Resources;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t {
    public static final float a(List list, Resources resources) {
        float dimension = 0;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            dimension += resources.getDimension(((Number) it.next()).intValue()) / resources.getDisplayMetrics().density;
        }
        return dimension;
    }

    public static final s b(s sVar, float f10) {
        s sVarE = e(f10);
        return sVar.d(new u(sVarE, sVarE, sVarE, sVarE, 9));
    }

    public static final s c(s sVar, float f10, float f11, float f12, float f13) {
        return sVar.d(new u(e(f10), e(f11), e(f12), e(f13), 9));
    }

    public static s d(s sVar, float f10, float f11, float f12, float f13, int i10) {
        if ((i10 & 1) != 0) {
            f10 = 0;
        }
        if ((i10 & 2) != 0) {
            f11 = 0;
        }
        if ((i10 & 4) != 0) {
            f12 = 0;
        }
        if ((i10 & 8) != 0) {
            f13 = 0;
        }
        return c(sVar, f10, f11, f12, f13);
    }

    public static final s e(float f10) {
        return new s(f10, 2);
    }
}
