package F;

/* JADX INFO: renamed from: F.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1108p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f3661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3662b;

    public final boolean equals(Object obj) {
        if (obj instanceof AbstractC1108p) {
            AbstractC1108p abstractC1108p = (AbstractC1108p) obj;
            int i10 = abstractC1108p.f3662b;
            int i11 = this.f3662b;
            if (i10 == i11) {
                long[] jArr = this.f3661a;
                long[] jArr2 = abstractC1108p.f3661a;
                p425ui.f fVarN = p425ui.j.n(0, i11);
                int i12 = fVarN.f76976a;
                int i13 = fVarN.f76977b;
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
        long[] jArr = this.f3661a;
        int i10 = this.f3662b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += Long.hashCode(jArr[i11]) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "[");
        long[] jArr = this.f3661a;
        int i10 = this.f3662b;
        for (int i11 = 0; i11 < i10; i11++) {
            long j10 = jArr[i11];
            if (i11 == -1) {
                sb2.append((CharSequence) "...");
                String string = sb2.toString();
                kotlin.jvm.internal.l.f(string, "toString(...)");
                return string;
            }
            if (i11 != 0) {
                sb2.append((CharSequence) ", ");
            }
            sb2.append(j10);
        }
        sb2.append((CharSequence) "]");
        String string2 = sb2.toString();
        kotlin.jvm.internal.l.f(string2, "toString(...)");
        return string2;
    }
}
