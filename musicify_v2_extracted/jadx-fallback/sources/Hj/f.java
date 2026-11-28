package Hj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p287ni.b
public final class f implements java.lang.Comparable {
    public static long a(long r7) {
            long r0 = Hj.e.a()
            Hj.c r2 = Hj.c.NANOSECONDS
            java.lang.String r3 = "unit"
            kotlin.jvm.internal.l.g(r2, r3)
            r3 = 1
            long r5 = r7 - r3
            long r3 = r3 | r5
            r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L22
            long r7 = Hj.d.d(r7)
            long r7 = Hj.a.v(r7)
            return r7
        L22:
            long r7 = Hj.d.e(r0, r7, r2)
            return r7
    }
}
