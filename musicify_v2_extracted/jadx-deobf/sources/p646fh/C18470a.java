package p646fh;

import java.util.Arrays;

/* JADX INFO: renamed from: fh.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18470a implements Cloneable {

    /* JADX INFO: renamed from: c */
    public static final int[] f59705c = new int[0];

    /* JADX INFO: renamed from: b */
    public int f59707b = 0;

    /* JADX INFO: renamed from: a */
    public int[] f59706a = f59705c;

    /* JADX INFO: renamed from: a */
    public final void m24619a(boolean z10) {
        m24621c(this.f59707b + 1);
        if (z10) {
            int[] iArr = this.f59706a;
            int i10 = this.f59707b;
            int i11 = i10 / 32;
            iArr[i11] = (1 << (i10 & 31)) | iArr[i11];
        }
        this.f59707b++;
    }

    /* JADX INFO: renamed from: b */
    public final void m24620b(int i10, int i11) {
        if (i11 < 0 || i11 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        int i12 = this.f59707b;
        m24621c(i12 + i11);
        for (int i13 = i11 - 1; i13 >= 0; i13--) {
            if (((1 << i13) & i10) != 0) {
                int[] iArr = this.f59706a;
                int i14 = i12 / 32;
                iArr[i14] = iArr[i14] | (1 << (i12 & 31));
            }
            i12++;
        }
        this.f59707b = i12;
    }

    /* JADX INFO: renamed from: c */
    public final void m24621c(int i10) {
        if (i10 > this.f59706a.length * 32) {
            int[] iArr = new int[(((int) Math.ceil(i10 / 0.75f)) + 31) / 32];
            int[] iArr2 = this.f59706a;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            this.f59706a = iArr;
        }
    }

    public final Object clone() throws CloneNotSupportedException {
        int[] iArr = (int[]) this.f59706a.clone();
        int i10 = this.f59707b;
        C18470a c18470a = new C18470a();
        c18470a.f59706a = iArr;
        c18470a.f59707b = i10;
        return c18470a;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m24622e(int i10) {
        return (this.f59706a[i10 / 32] & (1 << (i10 & 31))) != 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C18470a)) {
            return false;
        }
        C18470a c18470a = (C18470a) obj;
        return this.f59707b == c18470a.f59707b && Arrays.equals(this.f59706a, c18470a.f59706a);
    }

    /* JADX INFO: renamed from: f */
    public final int m24623f() {
        return (this.f59707b + 7) / 8;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f59706a) + (this.f59707b * 31);
    }

    public final String toString() {
        int i10 = this.f59707b;
        StringBuilder sb2 = new StringBuilder((i10 / 8) + i10 + 1);
        for (int i11 = 0; i11 < this.f59707b; i11++) {
            if ((i11 & 7) == 0) {
                sb2.append(' ');
            }
            sb2.append(m24622e(i11) ? 'X' : '.');
        }
        return sb2.toString();
    }
}
