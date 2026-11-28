package p233l0;

import Nj.C1727u0;
import Re.M;
import p213k0.a;
import p507z1.W;

/* JADX INFO: renamed from: l0.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5302r0 {
    public static final void a(a aVar, int i10, int i11) {
        W w = aVar.f61733e;
        int iMin = Math.min(i10, i11);
        int iMax = Math.max(i10, i11);
        aVar.c(iMin, iMax, "");
        if (w != null) {
            long jB = M.b(iMin, iMax, w.f86329a, 0);
            if (W.d(jB)) {
                aVar.e(null);
            } else {
                aVar.d(null, W.g(jB), W.f(jB));
            }
        }
    }

    public static final void b(a aVar, int i10, int i11, CharSequence charSequence) {
        int iMin = Math.min(i10, i11);
        int iMax = Math.max(i10, i11);
        int i12 = 0;
        int i13 = iMin;
        while (i13 < iMax && i12 < charSequence.length() && charSequence.charAt(i12) == aVar.f61730b.charAt(i13)) {
            i12++;
            i13++;
        }
        int length = charSequence.length();
        while (iMax > i13 && length > i12 && charSequence.charAt(length - 1) == aVar.f61730b.charAt(iMax - 1)) {
            length--;
            iMax--;
        }
        if (i13 == iMax && i12 == length) {
            aVar.e(null);
            aVar.f61735g = null;
        } else {
            aVar.c(i13, iMax, charSequence.subSequence(i12, length));
        }
        int length2 = charSequence.length() + iMin;
        aVar.f(C1727u0.d(length2, length2));
    }
}
