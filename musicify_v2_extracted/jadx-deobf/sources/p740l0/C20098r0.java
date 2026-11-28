package p740l0;

import p292Nj.C4130u0;
import p371Re.C5173M;
import p723k0.C19631a;
import p985z1.C25664W;

/* JADX INFO: renamed from: l0.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20098r0 {
    /* JADX INFO: renamed from: a */
    public static final void m26641a(C19631a c19631a, int i10, int i11) {
        C25664W c25664w = c19631a.f63335e;
        int iMin = Math.min(i10, i11);
        int iMax = Math.max(i10, i11);
        c19631a.m26197c(iMin, iMax, "");
        if (c25664w != null) {
            long jM7509b = C5173M.m7509b(iMin, iMax, c25664w.f88247a, 0);
            if (C25664W.m31988d(jM7509b)) {
                c19631a.m26199e(null);
            } else {
                c19631a.m26198d(null, C25664W.m31991g(jM7509b), C25664W.m31990f(jM7509b));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m26642b(C19631a c19631a, int i10, int i11, CharSequence charSequence) {
        int iMin = Math.min(i10, i11);
        int iMax = Math.max(i10, i11);
        int i12 = 0;
        int i13 = iMin;
        while (i13 < iMax && i12 < charSequence.length() && charSequence.charAt(i12) == c19631a.f63332b.charAt(i13)) {
            i12++;
            i13++;
        }
        int length = charSequence.length();
        while (iMax > i13 && length > i12 && charSequence.charAt(length - 1) == c19631a.f63332b.charAt(iMax - 1)) {
            length--;
            iMax--;
        }
        if (i13 == iMax && i12 == length) {
            c19631a.m26199e(null);
            c19631a.f63337g = null;
        } else {
            c19631a.m26197c(i13, iMax, charSequence.subSequence(i12, length));
        }
        int length2 = charSequence.length() + iMin;
        c19631a.m26200f(C4130u0.m6260d(length2, length2));
    }
}
