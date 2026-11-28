package gh;

/* JADX INFO: renamed from: gh.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18772b {

    /* JADX INFO: renamed from: a */
    public final C18771a f60420a;

    /* JADX INFO: renamed from: b */
    public final int[] f60421b;

    public C18772b(C18771a c18771a, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.f60420a = c18771a;
        int length = iArr.length;
        int i10 = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.f60421b = iArr;
            return;
        }
        while (i10 < length && iArr[i10] == 0) {
            i10++;
        }
        if (i10 == length) {
            this.f60421b = new int[]{0};
            return;
        }
        int i11 = length - i10;
        int[] iArr2 = new int[i11];
        this.f60421b = iArr2;
        System.arraycopy(iArr, i10, iArr2, 0, i11);
    }

    /* JADX INFO: renamed from: a */
    public final C18772b m24900a(C18772b c18772b) {
        C18771a c18771a = c18772b.f60420a;
        C18771a c18771a2 = this.f60420a;
        if (!c18771a2.equals(c18771a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (m24902c()) {
            return c18772b;
        }
        if (c18772b.m24902c()) {
            return this;
        }
        int[] iArr = this.f60421b;
        int length = iArr.length;
        int[] iArr2 = c18772b.f60421b;
        if (length <= iArr2.length) {
            iArr2 = iArr;
            iArr = iArr2;
        }
        int[] iArr3 = new int[iArr.length];
        int length2 = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length2);
        for (int i10 = length2; i10 < iArr.length; i10++) {
            iArr3[i10] = iArr2[i10 - length2] ^ iArr[i10];
        }
        return new C18772b(c18771a2, iArr3);
    }

    /* JADX INFO: renamed from: b */
    public final int m24901b() {
        return this.f60421b.length - 1;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m24902c() {
        return this.f60421b[0] == 0;
    }

    public final String toString() {
        if (m24902c()) {
            return "0";
        }
        StringBuilder sb2 = new StringBuilder(m24901b() * 8);
        for (int iM24901b = m24901b(); iM24901b >= 0; iM24901b--) {
            int[] iArr = this.f60421b;
            int i10 = iArr[(iArr.length - 1) - iM24901b];
            if (i10 != 0) {
                if (i10 < 0) {
                    if (iM24901b == m24901b()) {
                        sb2.append("-");
                    } else {
                        sb2.append(" - ");
                    }
                    i10 = -i10;
                } else if (sb2.length() > 0) {
                    sb2.append(" + ");
                }
                if (iM24901b == 0 || i10 != 1) {
                    C18771a c18771a = this.f60420a;
                    if (i10 == 0) {
                        c18771a.getClass();
                        throw new IllegalArgumentException();
                    }
                    int i11 = c18771a.f60415b[i10];
                    if (i11 == 0) {
                        sb2.append('1');
                    } else if (i11 == 1) {
                        sb2.append('a');
                    } else {
                        sb2.append("a^");
                        sb2.append(i11);
                    }
                }
                if (iM24901b != 0) {
                    if (iM24901b == 1) {
                        sb2.append('x');
                    } else {
                        sb2.append("x^");
                        sb2.append(iM24901b);
                    }
                }
            }
        }
        return sb2.toString();
    }
}
