package p089E1;

import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p110F1.C1235a;

/* JADX INFO: renamed from: E1.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0943C {

    /* JADX INFO: renamed from: a */
    public String f3053a;

    /* JADX INFO: renamed from: b */
    public C0980o f3054b;

    /* JADX INFO: renamed from: c */
    public int f3055c;

    /* JADX INFO: renamed from: d */
    public int f3056d;

    /* JADX INFO: renamed from: a */
    public final int m1646a() {
        C0980o c0980o = this.f3054b;
        if (c0980o == null) {
            return this.f3053a.length();
        }
        return (c0980o.f3147a - c0980o.m1697a()) + (this.f3053a.length() - (this.f3056d - this.f3055c));
    }

    /* JADX INFO: renamed from: b */
    public final void m1647b(int i10, int i11, String str) {
        if (i10 > i11) {
            C1235a.m2146a("start index must be less than or equal to end index: " + i10 + " > " + i11);
        }
        if (i10 < 0) {
            C1235a.m2146a("start must be non-negative, but was " + i10);
        }
        C0980o c0980o = this.f3054b;
        if (c0980o == null) {
            int iMax = Math.max(255, str.length() + 128);
            char[] cArr = new char[iMax];
            int iMin = Math.min(i10, 64);
            int iMin2 = Math.min(this.f3053a.length() - i11, 64);
            String str2 = this.f3053a;
            int i12 = i10 - iMin;
            C19981l.m26523e(str2, "null cannot be cast to non-null type java.lang.String");
            str2.getChars(i12, i10, cArr, 0);
            String str3 = this.f3053a;
            int i13 = iMax - iMin2;
            int i14 = iMin2 + i11;
            C19981l.m26523e(str3, "null cannot be cast to non-null type java.lang.String");
            str3.getChars(i11, i14, cArr, i13);
            str.getChars(0, str.length(), cArr, iMin);
            int length = str.length() + iMin;
            C0980o c0980o2 = new C0980o();
            c0980o2.f3147a = iMax;
            c0980o2.f3148b = cArr;
            c0980o2.f3149c = length;
            c0980o2.f3150d = i13;
            this.f3054b = c0980o2;
            this.f3055c = i12;
            this.f3056d = i14;
            return;
        }
        int i15 = this.f3055c;
        int i16 = i10 - i15;
        int i17 = i11 - i15;
        if (i16 < 0 || i17 > c0980o.f3147a - c0980o.m1697a()) {
            this.f3053a = toString();
            this.f3054b = null;
            this.f3055c = -1;
            this.f3056d = -1;
            m1647b(i10, i11, str);
            return;
        }
        int length2 = str.length() - (i17 - i16);
        if (length2 > c0980o.m1697a()) {
            int iM1697a = length2 - c0980o.m1697a();
            int i18 = c0980o.f3147a;
            do {
                i18 *= 2;
            } while (i18 - c0980o.f3147a < iM1697a);
            char[] cArr2 = new char[i18];
            C20236f0.m26727i(c0980o.f3148b, cArr2, 0, 0, c0980o.f3149c);
            int i19 = c0980o.f3147a;
            int i20 = c0980o.f3150d;
            int i21 = i19 - i20;
            int i22 = i18 - i21;
            C20236f0.m26727i(c0980o.f3148b, cArr2, i22, i20, i21 + i20);
            c0980o.f3148b = cArr2;
            c0980o.f3147a = i18;
            c0980o.f3150d = i22;
        }
        int i23 = c0980o.f3149c;
        if (i16 < i23 && i17 <= i23) {
            int i24 = i23 - i17;
            char[] cArr3 = c0980o.f3148b;
            C20236f0.m26727i(cArr3, cArr3, c0980o.f3150d - i24, i17, i23);
            c0980o.f3149c = i16;
            c0980o.f3150d -= i24;
        } else if (i16 >= i23 || i17 < i23) {
            int iM1697a2 = c0980o.m1697a() + i16;
            int iM1697a3 = c0980o.m1697a() + i17;
            int i25 = c0980o.f3150d;
            char[] cArr4 = c0980o.f3148b;
            C20236f0.m26727i(cArr4, cArr4, c0980o.f3149c, i25, iM1697a2);
            c0980o.f3149c += iM1697a2 - i25;
            c0980o.f3150d = iM1697a3;
        } else {
            c0980o.f3150d = c0980o.m1697a() + i17;
            c0980o.f3149c = i16;
        }
        str.getChars(0, str.length(), c0980o.f3148b, c0980o.f3149c);
        c0980o.f3149c = str.length() + c0980o.f3149c;
    }

    public final String toString() {
        C0980o c0980o = this.f3054b;
        if (c0980o == null) {
            return this.f3053a;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) this.f3053a, 0, this.f3055c);
        sb2.append(c0980o.f3148b, 0, c0980o.f3149c);
        char[] cArr = c0980o.f3148b;
        int i10 = c0980o.f3150d;
        sb2.append(cArr, i10, c0980o.f3147a - i10);
        String str = this.f3053a;
        sb2.append((CharSequence) str, this.f3056d, str.length());
        return sb2.toString();
    }
}
