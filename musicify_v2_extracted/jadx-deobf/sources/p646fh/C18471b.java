package p646fh;

import java.util.Arrays;
import p155H4.C1894b;

/* JADX INFO: renamed from: fh.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18471b implements Cloneable {

    /* JADX INFO: renamed from: a */
    public int f59708a;

    /* JADX INFO: renamed from: b */
    public int f59709b;

    /* JADX INFO: renamed from: c */
    public int f59710c;

    /* JADX INFO: renamed from: d */
    public int[] f59711d;

    public final Object clone() throws CloneNotSupportedException {
        int[] iArr = (int[]) this.f59711d.clone();
        C18471b c18471b = new C18471b();
        c18471b.f59708a = this.f59708a;
        c18471b.f59709b = this.f59709b;
        c18471b.f59710c = this.f59710c;
        c18471b.f59711d = iArr;
        return c18471b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C18471b)) {
            return false;
        }
        C18471b c18471b = (C18471b) obj;
        return this.f59708a == c18471b.f59708a && this.f59709b == c18471b.f59709b && this.f59710c == c18471b.f59710c && Arrays.equals(this.f59711d, c18471b.f59711d);
    }

    public final int hashCode() {
        int i10 = this.f59708a;
        return Arrays.hashCode(this.f59711d) + ((((C1894b.m3196a(i10, 31, i10, 31) + this.f59709b) * 31) + this.f59710c) * 31);
    }

    public final String toString() {
        int i10 = this.f59708a;
        int i11 = this.f59709b;
        StringBuilder sb2 = new StringBuilder((i10 + 1) * i11);
        for (int i12 = 0; i12 < i11; i12++) {
            for (int i13 = 0; i13 < i10; i13++) {
                sb2.append(((this.f59711d[(i13 / 32) + (this.f59710c * i12)] >>> (i13 & 31)) & 1) != 0 ? "X " : "  ");
            }
            sb2.append("\n");
        }
        return sb2.toString();
    }
}
