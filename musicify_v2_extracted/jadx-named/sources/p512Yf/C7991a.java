package p512Yf;

import java.io.Serializable;
import java.util.Arrays;
import p112F3.C1255m;

/* JADX INFO: renamed from: Yf.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7991a implements Serializable {

    /* JADX INFO: renamed from: c */
    public static final C7991a f27342c = new C7991a(new int[0]);

    /* JADX INFO: renamed from: a */
    public final int[] f27343a;

    /* JADX INFO: renamed from: b */
    public final int f27344b;

    public C7991a(int[] iArr) {
        int length = iArr.length;
        this.f27343a = iArr;
        this.f27344b = length;
    }

    /* JADX INFO: renamed from: a */
    public final int m10447a(int i10) {
        C1255m.m2205s(i10, this.f27344b);
        return this.f27343a[i10];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C7991a) {
            C7991a c7991a = (C7991a) obj;
            int i10 = c7991a.f27344b;
            int i11 = this.f27344b;
            if (i11 == i10) {
                for (int i12 = 0; i12 < i11; i12++) {
                    if (m10447a(i12) == c7991a.m10447a(i12)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f27344b; i11++) {
            i10 = (i10 * 31) + this.f27343a[i11];
        }
        return i10;
    }

    public Object readResolve() {
        return this.f27344b == 0 ? f27342c : this;
    }

    public final String toString() {
        int i10 = this.f27344b;
        if (i10 == 0) {
            return "[]";
        }
        StringBuilder sb2 = new StringBuilder(i10 * 5);
        sb2.append('[');
        int[] iArr = this.f27343a;
        sb2.append(iArr[0]);
        for (int i11 = 1; i11 < i10; i11++) {
            sb2.append(", ");
            sb2.append(iArr[i11]);
        }
        sb2.append(']');
        return sb2.toString();
    }

    public Object writeReplace() {
        int[] iArr = this.f27343a;
        int length = iArr.length;
        int i10 = this.f27344b;
        return i10 < length ? new C7991a(Arrays.copyOfRange(iArr, 0, i10)) : this;
    }
}
