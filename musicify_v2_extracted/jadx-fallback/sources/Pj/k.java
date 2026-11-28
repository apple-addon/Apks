package Pj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k {
    public static Pj.c a(int r2, int r3, Pj.a r4) {
            r0 = r3 & 1
            r1 = 0
            if (r0 == 0) goto L6
            r2 = r1
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            Pj.a r4 = Pj.a.SUSPEND
        Lc:
            r3 = -2
            r0 = 1
            if (r2 == r3) goto L54
            r3 = -1
            if (r2 == r3) goto L40
            if (r2 == 0) goto L30
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r2 == r3) goto L2a
            Pj.a r3 = Pj.a.SUSPEND
            if (r4 != r3) goto L24
            Pj.c r3 = new Pj.c
            r3.<init>(r2)
            return r3
        L24:
            Pj.q r3 = new Pj.q
            r3.<init>(r2, r4)
            return r3
        L2a:
            Pj.c r2 = new Pj.c
            r2.<init>(r3)
            return r2
        L30:
            Pj.a r2 = Pj.a.SUSPEND
            if (r4 != r2) goto L3a
            Pj.c r2 = new Pj.c
            r2.<init>(r1)
            return r2
        L3a:
            Pj.q r2 = new Pj.q
            r2.<init>(r0, r4)
            return r2
        L40:
            Pj.a r2 = Pj.a.SUSPEND
            if (r4 != r2) goto L4c
            Pj.q r2 = new Pj.q
            Pj.a r3 = Pj.a.DROP_OLDEST
            r2.<init>(r0, r3)
            return r2
        L4c:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "CONFLATED capacity cannot be used with non-default onBufferOverflow"
            r2.<init>(r3)
            throw r2
        L54:
            Pj.a r2 = Pj.a.SUSPEND
            if (r4 != r2) goto L65
            Pj.c r2 = new Pj.c
            Pj.h$a r3 = Pj.h.f15541p
            r3.getClass()
            int r3 = Pj.h.a.f15543b
            r2.<init>(r3)
            return r2
        L65:
            Pj.q r2 = new Pj.q
            r2.<init>(r0, r4)
            return r2
    }
}
