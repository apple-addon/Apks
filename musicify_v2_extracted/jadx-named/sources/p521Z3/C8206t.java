package p521Z3;

import java.util.Arrays;
import p047C3.C0497K;

/* JADX INFO: renamed from: Z3.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8206t {
    /* JADX INFO: renamed from: a */
    public static C8208v.a m10745a(C0497K c0497k) {
        c0497k.m884O(1);
        int iM873D = c0497k.m873D();
        long j10 = ((long) c0497k.f1632b) + ((long) iM873D);
        int i10 = iM873D / 18;
        long[] jArrCopyOf = new long[i10];
        long[] jArrCopyOf2 = new long[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            long jM902u = c0497k.m902u();
            if (jM902u == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i11);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i11);
                break;
            }
            jArrCopyOf[i11] = jM902u;
            jArrCopyOf2[i11] = c0497k.m902u();
            c0497k.m884O(2);
        }
        c0497k.m884O((int) (j10 - ((long) c0497k.f1632b)));
        return new C8208v.a(jArrCopyOf, jArrCopyOf2);
    }
}
