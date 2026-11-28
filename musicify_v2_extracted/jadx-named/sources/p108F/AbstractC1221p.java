package p108F;

import kotlin.jvm.internal.C19981l;
import p902ui.C23535f;
import p902ui.C23539j;

/* JADX INFO: renamed from: F.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1221p {

    /* JADX INFO: renamed from: a */
    public long[] f3671a;

    /* JADX INFO: renamed from: b */
    public int f3672b;

    public final boolean equals(Object obj) {
        if (obj instanceof AbstractC1221p) {
            AbstractC1221p abstractC1221p = (AbstractC1221p) obj;
            int i10 = abstractC1221p.f3672b;
            int i11 = this.f3672b;
            if (i10 == i11) {
                long[] jArr = this.f3671a;
                long[] jArr2 = abstractC1221p.f3671a;
                C23535f c23535fM29866n = C23539j.m29866n(0, i11);
                int i12 = c23535fM29866n.f78732a;
                int i13 = c23535fM29866n.f78733b;
                if (i12 > i13) {
                    return true;
                }
                while (jArr[i12] == jArr2[i12]) {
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
        long[] jArr = this.f3671a;
        int i10 = this.f3672b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += Long.hashCode(jArr[i11]) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "[");
        long[] jArr = this.f3671a;
        int i10 = this.f3672b;
        for (int i11 = 0; i11 < i10; i11++) {
            long j10 = jArr[i11];
            if (i11 == -1) {
                sb2.append((CharSequence) "...");
                String string = sb2.toString();
                C19981l.m26524f(string, "toString(...)");
                return string;
            }
            if (i11 != 0) {
                sb2.append((CharSequence) ", ");
            }
            sb2.append(j10);
        }
        sb2.append((CharSequence) "]");
        String string2 = sb2.toString();
        C19981l.m26524f(string2, "toString(...)");
        return string2;
    }
}
