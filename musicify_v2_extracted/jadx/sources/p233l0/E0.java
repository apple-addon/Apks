package p233l0;

import Ij.b;
import R.d;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E0 implements CharSequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f63031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public H f63032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f63033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f63034d;

    public final void a(int i10, int i11, int i12, CharSequence charSequence) {
        if (i10 > i11) {
            d.a("start=" + i10 + " > end=" + i11);
        }
        if (i12 < 0) {
            d.a("textStart=0 > textEnd=" + i12);
        }
        if (i10 < 0) {
            d.a("start must be non-negative, but was " + i10);
        }
        H h3 = this.f63032b;
        if (h3 == null) {
            int iMax = Math.max(255, i12 + 128);
            char[] cArr = new char[iMax];
            int iMin = Math.min(i10, 64);
            int iMin2 = Math.min(this.f63031a.length() - i11, 64);
            int i13 = i10 - iMin;
            b.h(this.f63031a, cArr, 0, i13, i10);
            int i14 = iMax - iMin2;
            int i15 = iMin2 + i11;
            b.h(this.f63031a, cArr, i14, i11, i15);
            b.h(charSequence, cArr, iMin, 0, i12);
            H h10 = new H();
            h10.f63048a = iMax;
            h10.f63049b = cArr;
            h10.f63050c = iMin + i12;
            h10.f63051d = i14;
            this.f63032b = h10;
            this.f63033c = i13;
            this.f63034d = i15;
            return;
        }
        int i16 = this.f63033c;
        int i17 = i10 - i16;
        int i18 = i11 - i16;
        if (i17 < 0 || i18 > h3.f63048a - h3.a()) {
            this.f63031a = toString();
            this.f63032b = null;
            this.f63033c = -1;
            this.f63034d = -1;
            a(i10, i11, i12, charSequence);
            return;
        }
        int i19 = i12 - (i18 - i17);
        if (i19 > h3.a()) {
            int iA = i19 - h3.a();
            int i20 = h3.f63048a;
            do {
                i20 *= 2;
            } while (i20 - h3.f63048a < iA);
            char[] cArr2 = new char[i20];
            C5335f0.i(h3.f63049b, cArr2, 0, 0, h3.f63050c);
            int i21 = h3.f63048a;
            int i22 = h3.f63051d;
            int i23 = i21 - i22;
            int i24 = i20 - i23;
            C5335f0.i(h3.f63049b, cArr2, i24, i22, i23 + i22);
            h3.f63049b = cArr2;
            h3.f63048a = i20;
            h3.f63051d = i24;
        }
        int i25 = h3.f63050c;
        if (i17 < i25 && i18 <= i25) {
            int i26 = i25 - i18;
            char[] cArr3 = h3.f63049b;
            C5335f0.i(cArr3, cArr3, h3.f63051d - i26, i18, i25);
            h3.f63050c = i17;
            h3.f63051d -= i26;
        } else if (i17 >= i25 || i18 < i25) {
            int iA2 = h3.a() + i17;
            int iA3 = h3.a() + i18;
            int i27 = h3.f63051d;
            char[] cArr4 = h3.f63049b;
            C5335f0.i(cArr4, cArr4, h3.f63050c, i27, iA2);
            h3.f63050c += iA2 - i27;
            h3.f63051d = iA3;
        } else {
            h3.f63051d = h3.a() + i18;
            h3.f63050c = i17;
        }
        b.h(charSequence, h3.f63049b, h3.f63050c, 0, i12);
        h3.f63050c += i12;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i10) {
        H h3 = this.f63032b;
        if (h3 == null) {
            return this.f63031a.charAt(i10);
        }
        if (i10 < this.f63033c) {
            return this.f63031a.charAt(i10);
        }
        int iA = h3.f63048a - h3.a();
        int i11 = this.f63033c;
        if (i10 >= iA + i11) {
            return this.f63031a.charAt(i10 - ((iA - this.f63034d) + i11));
        }
        int i12 = i10 - i11;
        int i13 = h3.f63050c;
        return i12 < i13 ? h3.f63049b[i12] : h3.f63049b[(i12 - i13) + h3.f63051d];
    }

    @Override // java.lang.CharSequence
    public final int length() {
        H h3 = this.f63032b;
        if (h3 == null) {
            return this.f63031a.length();
        }
        return (h3.f63048a - h3.a()) + (this.f63031a.length() - (this.f63034d - this.f63033c));
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i10, int i11) {
        return toString().subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        H h3 = this.f63032b;
        if (h3 == null) {
            return this.f63031a.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f63031a, 0, this.f63033c);
        sb2.append(h3.f63049b, 0, h3.f63050c);
        char[] cArr = h3.f63049b;
        int i10 = h3.f63051d;
        sb2.append(cArr, i10, h3.f63048a - i10);
        CharSequence charSequence = this.f63031a;
        sb2.append(charSequence, this.f63034d, charSequence.length());
        return sb2.toString();
    }
}
