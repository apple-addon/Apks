package Z3;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t {
    public static v.a a(C3.K k10) {
        k10.O(1);
        int iD = k10.D();
        long j10 = ((long) k10.f1639b) + ((long) iD);
        int i10 = iD / 18;
        long[] jArrCopyOf = new long[i10];
        long[] jArrCopyOf2 = new long[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            long jU = k10.u();
            if (jU == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i11);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i11);
                break;
            }
            jArrCopyOf[i11] = jU;
            jArrCopyOf2[i11] = k10.u();
            k10.O(2);
        }
        k10.O((int) (j10 - ((long) k10.f1639b)));
        return new v.a(jArrCopyOf, jArrCopyOf2);
    }
}
