package F;

/* JADX INFO: renamed from: F.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1101i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f3636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3637b;

    public static int a(A a10, int i10) {
        int i11 = a10.f3637b;
        a10.getClass();
        if (i11 <= 0 || i11 > a10.f3637b) {
            E.a.m("");
            throw null;
        }
        int i12 = i11 - 1;
        int i13 = 0;
        while (i13 <= i12) {
            int i14 = (i13 + i12) >>> 1;
            int i15 = a10.f3636a[i14];
            if (i15 < i10) {
                i13 = i14 + 1;
            } else {
                if (i15 <= i10) {
                    return i14;
                }
                i12 = i14 - 1;
            }
        }
        return -(i13 + 1);
    }

    public final int b(int i10) {
        if (i10 >= 0 && i10 < this.f3637b) {
            return this.f3636a[i10];
        }
        E.a.m("Index must be between 0 and size");
        throw null;
    }

    public final int c() {
        int i10 = this.f3637b;
        if (i10 != 0) {
            return this.f3636a[i10 - 1];
        }
        E.a.n("IntList is empty.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof AbstractC1101i) {
            AbstractC1101i abstractC1101i = (AbstractC1101i) obj;
            int i10 = abstractC1101i.f3637b;
            int i11 = this.f3637b;
            if (i10 == i11) {
                int[] iArr = this.f3636a;
                int[] iArr2 = abstractC1101i.f3636a;
                p425ui.f fVarN = p425ui.j.n(0, i11);
                int i12 = fVarN.f76976a;
                int i13 = fVarN.f76977b;
                if (i12 > i13) {
                    return true;
                }
                while (iArr[i12] == iArr2[i12]) {
                    if (i12 == i13) {
                        return true;
                    }
                    i12++;
                }
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.f3636a;
        int i10 = this.f3637b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += Integer.hashCode(iArr[i11]) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "[");
        int[] iArr = this.f3636a;
        int i10 = this.f3637b;
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = iArr[i11];
            if (i11 == -1) {
                sb2.append((CharSequence) "...");
                String string = sb2.toString();
                kotlin.jvm.internal.l.f(string, "toString(...)");
                return string;
            }
            if (i11 != 0) {
                sb2.append((CharSequence) ", ");
            }
            sb2.append(i12);
        }
        sb2.append((CharSequence) "]");
        String string2 = sb2.toString();
        kotlin.jvm.internal.l.f(string2, "toString(...)");
        return string2;
    }
}
