package Qj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uj.y f16186a = null;

    static {
            Uj.y r0 = new Uj.y
            java.lang.String r1 = "NO_VALUE"
            r0.<init>(r1)
            Qj.q0.f16186a = r0
            return
    }

    public static final Qj.o0 a(int r1, int r2, Pj.a r3) {
            if (r1 < 0) goto L41
            if (r2 < 0) goto L31
            if (r1 > 0) goto L25
            if (r2 > 0) goto L25
            Pj.a r0 = Pj.a.SUSPEND
            if (r3 != r0) goto Ld
            goto L25
        Ld:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r1 = r1.toString()
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L25:
            int r2 = r2 + r1
            if (r2 >= 0) goto L2b
            r2 = 2147483647(0x7fffffff, float:NaN)
        L2b:
            Qj.o0 r0 = new Qj.o0
            r0.<init>(r1, r2, r3)
            return r0
        L31:
            java.lang.String r1 = "extraBufferCapacity cannot be negative, but was "
            java.lang.String r1 = F9.c.a(r2, r1)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
        L41:
            java.lang.String r2 = "replay cannot be negative, but was "
            java.lang.String r1 = F9.c.a(r1, r2)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }

    public static /* synthetic */ Qj.o0 b(int r2, int r3, Pj.a r4, int r5) {
            r0 = r5 & 1
            r1 = 0
            if (r0 == 0) goto L6
            r2 = r1
        L6:
            r0 = r5 & 2
            if (r0 == 0) goto Lb
            r3 = r1
        Lb:
            r5 = r5 & 4
            if (r5 == 0) goto L11
            Pj.a r4 = Pj.a.SUSPEND
        L11:
            Qj.o0 r2 = a(r2, r3, r4)
            return r2
    }

    public static final void c(java.lang.Object[] r0, long r1, java.lang.Object r3) {
            int r1 = (int) r1
            int r2 = r0.length
            int r2 = r2 + (-1)
            r1 = r1 & r2
            r0[r1] = r3
            return
    }

    public static final <T> Qj.InterfaceC1832g<T> d(Qj.n0<? extends T> r1, p108ei.e r2, int r3, Pj.a r4) {
            if (r3 == 0) goto L5
            r0 = -3
            if (r3 != r0) goto La
        L5:
            Pj.a r0 = Pj.a.SUSPEND
            if (r4 != r0) goto La
            return r1
        La:
            Rj.j r0 = new Rj.j
            r0.<init>(r3, r4, r1, r2)
            return r0
    }
}
