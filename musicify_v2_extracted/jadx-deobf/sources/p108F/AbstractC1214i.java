package p108F;

import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p902ui.C23535f;
import p902ui.C23539j;

/* JADX INFO: renamed from: F.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1214i {

    /* JADX INFO: renamed from: a */
    public int[] f3646a;

    /* JADX INFO: renamed from: b */
    public int f3647b;

    /* JADX INFO: renamed from: a */
    public static int m2114a(C1174A c1174a, int i10) {
        int i11 = c1174a.f3647b;
        c1174a.getClass();
        if (i11 <= 0 || i11 > c1174a.f3647b) {
            C0911a.m1580m("");
            throw null;
        }
        int i12 = i11 - 1;
        int i13 = 0;
        while (i13 <= i12) {
            int i14 = (i13 + i12) >>> 1;
            int i15 = c1174a.f3646a[i14];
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

    /* JADX INFO: renamed from: b */
    public final int m2115b(int i10) {
        if (i10 >= 0 && i10 < this.f3647b) {
            return this.f3646a[i10];
        }
        C0911a.m1580m("Index must be between 0 and size");
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public final int m2116c() {
        int i10 = this.f3647b;
        if (i10 != 0) {
            return this.f3646a[i10 - 1];
        }
        C0911a.m1581n("IntList is empty.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof AbstractC1214i) {
            AbstractC1214i abstractC1214i = (AbstractC1214i) obj;
            int i10 = abstractC1214i.f3647b;
            int i11 = this.f3647b;
            if (i10 == i11) {
                int[] iArr = this.f3646a;
                int[] iArr2 = abstractC1214i.f3646a;
                C23535f c23535fM29866n = C23539j.m29866n(0, i11);
                int i12 = c23535fM29866n.f78732a;
                int i13 = c23535fM29866n.f78733b;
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
        int[] iArr = this.f3646a;
        int i10 = this.f3647b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += Integer.hashCode(iArr[i11]) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "[");
        int[] iArr = this.f3646a;
        int i10 = this.f3647b;
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = iArr[i11];
            if (i11 == -1) {
                sb2.append((CharSequence) "...");
                String string = sb2.toString();
                C19981l.m26524f(string, "toString(...)");
                return string;
            }
            if (i11 != 0) {
                sb2.append((CharSequence) ", ");
            }
            sb2.append(i12);
        }
        sb2.append((CharSequence) "]");
        String string2 = sb2.toString();
        C19981l.m26524f(string2, "toString(...)");
        return string2;
    }
}
