package p740l0;

import la.C20236f0;
import p190Ij.C2430b;
import p356R.C4907d;

/* JADX INFO: renamed from: l0.E0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20005E0 implements CharSequence {

    /* JADX INFO: renamed from: a */
    public CharSequence f64651a;

    /* JADX INFO: renamed from: b */
    public C20010H f64652b;

    /* JADX INFO: renamed from: c */
    public int f64653c;

    /* JADX INFO: renamed from: d */
    public int f64654d;

    /* JADX INFO: renamed from: a */
    public final void m26544a(int i10, int i11, int i12, CharSequence charSequence) {
        if (i10 > i11) {
            C4907d.m7139a("start=" + i10 + " > end=" + i11);
        }
        if (i12 < 0) {
            C4907d.m7139a("textStart=0 > textEnd=" + i12);
        }
        if (i10 < 0) {
            C4907d.m7139a("start must be non-negative, but was " + i10);
        }
        C20010H c20010h = this.f64652b;
        if (c20010h == null) {
            int iMax = Math.max(255, i12 + 128);
            char[] cArr = new char[iMax];
            int iMin = Math.min(i10, 64);
            int iMin2 = Math.min(this.f64651a.length() - i11, 64);
            int i13 = i10 - iMin;
            C2430b.m3834h(this.f64651a, cArr, 0, i13, i10);
            int i14 = iMax - iMin2;
            int i15 = iMin2 + i11;
            C2430b.m3834h(this.f64651a, cArr, i14, i11, i15);
            C2430b.m3834h(charSequence, cArr, iMin, 0, i12);
            C20010H c20010h2 = new C20010H();
            c20010h2.f64668a = iMax;
            c20010h2.f64669b = cArr;
            c20010h2.f64670c = iMin + i12;
            c20010h2.f64671d = i14;
            this.f64652b = c20010h2;
            this.f64653c = i13;
            this.f64654d = i15;
            return;
        }
        int i16 = this.f64653c;
        int i17 = i10 - i16;
        int i18 = i11 - i16;
        if (i17 < 0 || i18 > c20010h.f64668a - c20010h.m26550a()) {
            this.f64651a = toString();
            this.f64652b = null;
            this.f64653c = -1;
            this.f64654d = -1;
            m26544a(i10, i11, i12, charSequence);
            return;
        }
        int i19 = i12 - (i18 - i17);
        if (i19 > c20010h.m26550a()) {
            int iM26550a = i19 - c20010h.m26550a();
            int i20 = c20010h.f64668a;
            do {
                i20 *= 2;
            } while (i20 - c20010h.f64668a < iM26550a);
            char[] cArr2 = new char[i20];
            C20236f0.m26727i(c20010h.f64669b, cArr2, 0, 0, c20010h.f64670c);
            int i21 = c20010h.f64668a;
            int i22 = c20010h.f64671d;
            int i23 = i21 - i22;
            int i24 = i20 - i23;
            C20236f0.m26727i(c20010h.f64669b, cArr2, i24, i22, i23 + i22);
            c20010h.f64669b = cArr2;
            c20010h.f64668a = i20;
            c20010h.f64671d = i24;
        }
        int i25 = c20010h.f64670c;
        if (i17 < i25 && i18 <= i25) {
            int i26 = i25 - i18;
            char[] cArr3 = c20010h.f64669b;
            C20236f0.m26727i(cArr3, cArr3, c20010h.f64671d - i26, i18, i25);
            c20010h.f64670c = i17;
            c20010h.f64671d -= i26;
        } else if (i17 >= i25 || i18 < i25) {
            int iM26550a2 = c20010h.m26550a() + i17;
            int iM26550a3 = c20010h.m26550a() + i18;
            int i27 = c20010h.f64671d;
            char[] cArr4 = c20010h.f64669b;
            C20236f0.m26727i(cArr4, cArr4, c20010h.f64670c, i27, iM26550a2);
            c20010h.f64670c += iM26550a2 - i27;
            c20010h.f64671d = iM26550a3;
        } else {
            c20010h.f64671d = c20010h.m26550a() + i18;
            c20010h.f64670c = i17;
        }
        C2430b.m3834h(charSequence, c20010h.f64669b, c20010h.f64670c, 0, i12);
        c20010h.f64670c += i12;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i10) {
        C20010H c20010h = this.f64652b;
        if (c20010h == null) {
            return this.f64651a.charAt(i10);
        }
        if (i10 < this.f64653c) {
            return this.f64651a.charAt(i10);
        }
        int iM26550a = c20010h.f64668a - c20010h.m26550a();
        int i11 = this.f64653c;
        if (i10 >= iM26550a + i11) {
            return this.f64651a.charAt(i10 - ((iM26550a - this.f64654d) + i11));
        }
        int i12 = i10 - i11;
        int i13 = c20010h.f64670c;
        return i12 < i13 ? c20010h.f64669b[i12] : c20010h.f64669b[(i12 - i13) + c20010h.f64671d];
    }

    @Override // java.lang.CharSequence
    public final int length() {
        C20010H c20010h = this.f64652b;
        if (c20010h == null) {
            return this.f64651a.length();
        }
        return (c20010h.f64668a - c20010h.m26550a()) + (this.f64651a.length() - (this.f64654d - this.f64653c));
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i10, int i11) {
        return toString().subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        C20010H c20010h = this.f64652b;
        if (c20010h == null) {
            return this.f64651a.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f64651a, 0, this.f64653c);
        sb2.append(c20010h.f64669b, 0, c20010h.f64670c);
        char[] cArr = c20010h.f64669b;
        int i10 = c20010h.f64671d;
        sb2.append(cArr, i10, c20010h.f64668a - i10);
        CharSequence charSequence = this.f64651a;
        sb2.append(charSequence, this.f64654d, charSequence.length());
        return sb2.toString();
    }
}
