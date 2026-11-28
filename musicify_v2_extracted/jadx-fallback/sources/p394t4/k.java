package p394t4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f76019a = null;

    static {
            r0 = 29
            int[] r0 = new int[r0]
            r0 = {x000a: FILL_ARRAY_DATA , data: [1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686} // fill-array
            p394t4.k.f76019a = r0
            return
    }

    public static boolean a(int r4, boolean r5) {
            int r0 = r4 >>> 8
            r1 = 3368816(0x336770, float:4.720717E-39)
            r2 = 1
            if (r0 != r1) goto L9
            return r2
        L9:
            r0 = 1751476579(0x68656963, float:4.333464E24)
            if (r4 != r0) goto L11
            if (r5 == 0) goto L11
            return r2
        L11:
            int[] r5 = p394t4.k.f76019a
            r0 = 0
            r1 = r0
        L15:
            r3 = 29
            if (r1 >= r3) goto L21
            r3 = r5[r1]
            if (r3 != r4) goto L1e
            return r2
        L1e:
            int r1 = r1 + 1
            goto L15
        L21:
            return r0
    }

    public static Z3.J b(Z3.InterfaceC2807o r24, boolean r25, boolean r26) throws java.io.IOException {
            r0 = r24
            r1 = r26
            long r2 = r0.getLength()
            r4 = -1
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r7 = 4096(0x1000, double:2.0237E-320)
            if (r6 == 0) goto L16
            int r9 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r9 <= 0) goto L15
            goto L16
        L15:
            r7 = r2
        L16:
            int r7 = (int) r7
            C3.K r8 = new C3.K
            r9 = 64
            r8.<init>(r9)
            r9 = 0
            r10 = r9
            r11 = r10
        L21:
            if (r10 >= r7) goto L31
            r13 = 8
            r8.K(r13)
            byte[] r14 = r8.f1638a
            r15 = 1
            boolean r14 = r0.peekFully(r14, r9, r13, r15)
            if (r14 != 0) goto L36
        L31:
            r5 = r9
            r17 = 0
            goto L162
        L36:
            long r16 = r8.C()
            int r14 = r8.m()
            r18 = 1
            int r18 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r18 != 0) goto L5a
            r18 = r4
            byte[] r4 = r8.f1638a
            r0.peekFully(r4, r13, r13)
            r4 = 16
            r8.M(r4)
            long r16 = r8.u()
            r21 = r10
        L56:
            r9 = r16
            r5 = 0
            goto L7a
        L5a:
            r18 = r4
            r4 = 0
            int r4 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r4 != 0) goto L77
            long r4 = r0.getLength()
            int r20 = (r4 > r18 ? 1 : (r4 == r18 ? 0 : -1))
            if (r20 == 0) goto L77
            long r16 = r0.getPeekPosition()
            long r4 = r4 - r16
            r21 = r10
            long r9 = (long) r13
            long r16 = r4 + r9
        L75:
            r4 = r13
            goto L56
        L77:
            r21 = r10
            goto L75
        L7a:
            long r12 = (long) r4
            int r17 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r17 >= 0) goto L92
            r17 = r5
            r5 = 1718773093(0x66726565, float:2.8617077E23)
            if (r14 != r5) goto L8c
            r5 = 8
            if (r4 != r5) goto L8c
            r9 = r12
            goto L94
        L8c:
            t4.a r0 = new t4.a
            r0.<init>(r14, r9, r4)
            return r0
        L92:
            r17 = r5
        L94:
            int r4 = r21 + r4
            r5 = 1836019574(0x6d6f6f76, float:4.631354E27)
            if (r14 == r5) goto La3
            r15 = 1970628964(0x75756964, float:3.1109627E32)
            if (r14 != r15) goto La1
            goto La3
        La1:
            r15 = r6
            goto Lbb
        La3:
            int r15 = (int) r9
            int r7 = r7 + r15
            r15 = r6
            if (r6 == 0) goto Laf
            long r5 = (long) r7
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 <= 0) goto Laf
            int r5 = (int) r2
            r7 = r5
        Laf:
            r5 = 1836019574(0x6d6f6f76, float:4.631354E27)
            if (r14 != r5) goto Lbb
            r10 = r4
            r6 = r15
            r4 = r18
            r9 = 0
            goto L21
        Lbb:
            r5 = 1953653099(0x7472616b, float:7.681346E31)
            if (r14 == r5) goto Lca
            r5 = 1835297121(0x6d646961, float:4.4181236E27)
            if (r14 == r5) goto Lca
            r5 = 1835626086(0x6d696e66, float:4.515217E27)
            if (r14 != r5) goto Lcf
        Lca:
            r22 = r2
            r5 = 0
            goto L160
        Lcf:
            r5 = 1836019558(0x6d6f6f66, float:4.6313494E27)
            if (r14 == r5) goto L15e
            r5 = 1836475768(0x6d766578, float:4.7659988E27)
            if (r14 != r5) goto Ldb
            goto L15e
        Ldb:
            r5 = 1835295092(0x6d646174, float:4.4175247E27)
            if (r14 != r5) goto Le1
            r11 = 1
        Le1:
            r5 = 1937007212(0x7374626c, float:1.9362132E31)
            if (r14 != r5) goto Lf0
            r5 = 1000000(0xf4240, double:4.940656E-318)
            int r5 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r5 <= 0) goto Lf0
        Led:
            r9 = 0
            goto L163
        Lf0:
            long r5 = (long) r4
            long r5 = r5 + r9
            long r5 = r5 - r12
            r22 = r2
            long r2 = (long) r7
            int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r2 < 0) goto Lfb
            goto Led
        Lfb:
            long r9 = r9 - r12
            int r2 = (int) r9
            int r10 = r4 + r2
            r3 = 1718909296(0x66747970, float:2.8862439E23)
            if (r14 != r3) goto L150
            r5 = 8
            if (r2 >= r5) goto L10f
            t4.a r0 = new t4.a
            long r1 = (long) r2
            r0.<init>(r14, r1, r5)
            return r0
        L10f:
            r8.K(r2)
            byte[] r3 = r8.f1638a
            r5 = 0
            r0.peekFully(r3, r5, r2)
            int r2 = r8.m()
            boolean r3 = a(r2, r1)
            if (r3 == 0) goto L123
            r11 = 1
        L123:
            r3 = 4
            r8.O(r3)
            int r4 = r8.a()
            int r4 = r4 / r3
            if (r11 != 0) goto L146
            if (r4 <= 0) goto L146
            int[] r12 = new int[r4]
            r3 = r5
        L133:
            if (r3 >= r4) goto L148
            int r6 = r8.m()
            r12[r3] = r6
            boolean r6 = a(r6, r1)
            if (r6 == 0) goto L143
            r11 = 1
            goto L148
        L143:
            int r3 = r3 + 1
            goto L133
        L146:
            r12 = r17
        L148:
            if (r11 != 0) goto L156
            t4.p r0 = new t4.p
            r0.<init>(r2, r12)
            return r0
        L150:
            r5 = 0
            if (r2 == 0) goto L156
            r0.advancePeekPosition(r2)
        L156:
            r9 = r5
            r6 = r15
            r4 = r18
            r2 = r22
            goto L21
        L15e:
            r9 = 1
            goto L163
        L160:
            r10 = r4
            goto L156
        L162:
            r9 = r5
        L163:
            if (r11 != 0) goto L168
            t4.h r0 = p394t4.h.f76008a
            return r0
        L168:
            r0 = r25
            if (r0 == r9) goto L174
            if (r9 == 0) goto L171
            t4.e r0 = p394t4.e.f75966b
            return r0
        L171:
            t4.e r0 = p394t4.e.f75967c
            return r0
        L174:
            return r17
    }
}
