package E1;

import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1056o f3051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3053d;

    public final int a() {
        C1056o c1056o = this.f3051b;
        if (c1056o == null) {
            return this.f3050a.length();
        }
        return (c1056o.f3142a - c1056o.a()) + (this.f3050a.length() - (this.f3053d - this.f3052c));
    }

    public final void b(int i10, int i11, String str) {
        if (i10 > i11) {
            F1.a.a("start index must be less than or equal to end index: " + i10 + " > " + i11);
        }
        if (i10 < 0) {
            F1.a.a("start must be non-negative, but was " + i10);
        }
        C1056o c1056o = this.f3051b;
        if (c1056o == null) {
            int iMax = Math.max(255, str.length() + 128);
            char[] cArr = new char[iMax];
            int iMin = Math.min(i10, 64);
            int iMin2 = Math.min(this.f3050a.length() - i11, 64);
            String str2 = this.f3050a;
            int i12 = i10 - iMin;
            kotlin.jvm.internal.l.e(str2, "null cannot be cast to non-null type java.lang.String");
            str2.getChars(i12, i10, cArr, 0);
            String str3 = this.f3050a;
            int i13 = iMax - iMin2;
            int i14 = iMin2 + i11;
            kotlin.jvm.internal.l.e(str3, "null cannot be cast to non-null type java.lang.String");
            str3.getChars(i11, i14, cArr, i13);
            str.getChars(0, str.length(), cArr, iMin);
            int length = str.length() + iMin;
            C1056o c1056o2 = new C1056o();
            c1056o2.f3142a = iMax;
            c1056o2.f3143b = cArr;
            c1056o2.f3144c = length;
            c1056o2.f3145d = i13;
            this.f3051b = c1056o2;
            this.f3052c = i12;
            this.f3053d = i14;
            return;
        }
        int i15 = this.f3052c;
        int i16 = i10 - i15;
        int i17 = i11 - i15;
        if (i16 < 0 || i17 > c1056o.f3142a - c1056o.a()) {
            this.f3050a = toString();
            this.f3051b = null;
            this.f3052c = -1;
            this.f3053d = -1;
            b(i10, i11, str);
            return;
        }
        int length2 = str.length() - (i17 - i16);
        if (length2 > c1056o.a()) {
            int iA = length2 - c1056o.a();
            int i18 = c1056o.f3142a;
            do {
                i18 *= 2;
            } while (i18 - c1056o.f3142a < iA);
            char[] cArr2 = new char[i18];
            C5335f0.i(c1056o.f3143b, cArr2, 0, 0, c1056o.f3144c);
            int i19 = c1056o.f3142a;
            int i20 = c1056o.f3145d;
            int i21 = i19 - i20;
            int i22 = i18 - i21;
            C5335f0.i(c1056o.f3143b, cArr2, i22, i20, i21 + i20);
            c1056o.f3143b = cArr2;
            c1056o.f3142a = i18;
            c1056o.f3145d = i22;
        }
        int i23 = c1056o.f3144c;
        if (i16 < i23 && i17 <= i23) {
            int i24 = i23 - i17;
            char[] cArr3 = c1056o.f3143b;
            C5335f0.i(cArr3, cArr3, c1056o.f3145d - i24, i17, i23);
            c1056o.f3144c = i16;
            c1056o.f3145d -= i24;
        } else if (i16 >= i23 || i17 < i23) {
            int iA2 = c1056o.a() + i16;
            int iA3 = c1056o.a() + i17;
            int i25 = c1056o.f3145d;
            char[] cArr4 = c1056o.f3143b;
            C5335f0.i(cArr4, cArr4, c1056o.f3144c, i25, iA2);
            c1056o.f3144c += iA2 - i25;
            c1056o.f3145d = iA3;
        } else {
            c1056o.f3145d = c1056o.a() + i17;
            c1056o.f3144c = i16;
        }
        str.getChars(0, str.length(), c1056o.f3143b, c1056o.f3144c);
        c1056o.f3144c = str.length() + c1056o.f3144c;
    }

    public final String toString() {
        C1056o c1056o = this.f3051b;
        if (c1056o == null) {
            return this.f3050a;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) this.f3050a, 0, this.f3052c);
        sb2.append(c1056o.f3143b, 0, c1056o.f3144c);
        char[] cArr = c1056o.f3143b;
        int i10 = c1056o.f3145d;
        sb2.append(cArr, i10, c1056o.f3142a - i10);
        String str = this.f3050a;
        sb2.append((CharSequence) str, this.f3053d, str.length());
        return sb2.toString();
    }
}
