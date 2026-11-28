package V0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static V0.c0 f23196a;

    public static final O0.i a(O0.i r1, p308oi.l<? super V0.M, kotlin.Unit> r2) {
            V0.s r0 = new V0.s
            r0.<init>(r2)
            O0.i r1 = r1.d1(r0)
            return r1
    }

    public static O0.i b(O0.i r19, float r20, float r21, float r22, float r23, V0.f0 r24, int r25) {
            r0 = r25
            r1 = r0 & 1
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 == 0) goto La
            r4 = r2
            goto Lc
        La:
            r4 = r20
        Lc:
            r1 = r0 & 2
            if (r1 == 0) goto L12
            r5 = r2
            goto L14
        L12:
            r5 = r21
        L14:
            r1 = r0 & 4
            if (r1 == 0) goto L1a
            r6 = r2
            goto L1c
        L1a:
            r6 = r22
        L1c:
            r1 = r0 & 32
            if (r1 == 0) goto L23
            r1 = 0
            r7 = r1
            goto L25
        L23:
            r7 = r23
        L25:
            long r9 = V0.l0.f23288b
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L2f
            V0.a0$a r0 = V0.a0.f23213a
            r11 = r0
            goto L31
        L2f:
            r11 = r24
        L31:
            long r13 = V0.N.f23197a
            V0.K r3 = new V0.K
            r8 = 0
            r12 = 0
            r17 = 0
            r18 = 3
            r15 = r13
            r3.<init>(r4, r5, r6, r7, r8, r9, r11, r12, r13, r15, r17, r18)
            r0 = r19
            O0.i r0 = r0.d1(r3)
            return r0
    }

    public static O0.i c(O0.i r19, float r20, float r21, float r22, float r23, V0.f0 r24, boolean r25, int r26) {
            r0 = r26
            r1 = r0 & 1
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 == 0) goto La
            r4 = r2
            goto Lc
        La:
            r4 = r20
        Lc:
            r1 = r0 & 2
            if (r1 == 0) goto L12
            r5 = r2
            goto L14
        L12:
            r5 = r21
        L14:
            r1 = r0 & 4
            if (r1 == 0) goto L1a
            r6 = r2
            goto L1c
        L1a:
            r6 = r22
        L1c:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L23
            r1 = 0
            r8 = r1
            goto L25
        L23:
            r8 = r23
        L25:
            long r9 = V0.l0.f23288b
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L2f
            V0.a0$a r1 = V0.a0.f23213a
            r11 = r1
            goto L31
        L2f:
            r11 = r24
        L31:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            r2 = 0
            if (r1 == 0) goto L38
            r12 = r2
            goto L3a
        L38:
            r12 = r25
        L3a:
            long r13 = V0.N.f23197a
            r1 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L44
        L41:
            r17 = r2
            goto L46
        L44:
            r2 = 1
            goto L41
        L46:
            r1 = 131072(0x20000, float:1.83671E-40)
            r0 = r0 & r1
            if (r0 == 0) goto L4f
            r0 = 3
        L4c:
            r18 = r0
            goto L52
        L4f:
            r0 = 8
            goto L4c
        L52:
            V0.K r3 = new V0.K
            r7 = 0
            r15 = r13
            r3.<init>(r4, r5, r6, r7, r8, r9, r11, r12, r13, r15, r17, r18)
            r0 = r19
            O0.i r0 = r0.d1(r3)
            return r0
    }
}
