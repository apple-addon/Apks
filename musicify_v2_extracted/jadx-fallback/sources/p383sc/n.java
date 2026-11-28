package p383sc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n {
    public static final void a(O0.i.a r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.util.List r18, java.lang.String r19, int r20, java.lang.String r21, p506z0.InterfaceC6988n r22, int r23) {
            r7 = r18
            r6 = r19
            r8 = r21
            java.lang.String r0 = "listItems"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "listSectionTitle"
            kotlin.jvm.internal.l.g(r6, r0)
            r0 = 1219552616(0x48b0e568, float:362283.25)
            r1 = r22
            z0.q r9 = r1.i(r0)
            r0 = r23 | 6
            boolean r1 = r9.O(r15)
            if (r1 == 0) goto L24
            r1 = 32
            goto L26
        L24:
            r1 = 16
        L26:
            r0 = r0 | r1
            r3 = r16
            boolean r1 = r9.O(r3)
            if (r1 == 0) goto L32
            r1 = 256(0x100, float:3.59E-43)
            goto L34
        L32:
            r1 = 128(0x80, float:1.8E-43)
        L34:
            r0 = r0 | r1
            r1 = r17
            boolean r4 = r9.O(r1)
            if (r4 == 0) goto L40
            r4 = 2048(0x800, float:2.87E-42)
            goto L42
        L40:
            r4 = 1024(0x400, float:1.435E-42)
        L42:
            r0 = r0 | r4
            boolean r4 = r9.C(r7)
            if (r4 == 0) goto L4c
            r4 = 16384(0x4000, float:2.2959E-41)
            goto L4e
        L4c:
            r4 = 8192(0x2000, float:1.148E-41)
        L4e:
            r0 = r0 | r4
            boolean r4 = r9.O(r6)
            if (r4 == 0) goto L58
            r4 = 131072(0x20000, float:1.83671E-40)
            goto L5a
        L58:
            r4 = 65536(0x10000, float:9.1835E-41)
        L5a:
            r0 = r0 | r4
            r4 = r20
            boolean r5 = r9.e(r4)
            if (r5 == 0) goto L66
            r5 = 1048576(0x100000, float:1.469368E-39)
            goto L68
        L66:
            r5 = 524288(0x80000, float:7.34684E-40)
        L68:
            r0 = r0 | r5
            boolean r5 = r9.O(r8)
            if (r5 == 0) goto L72
            r5 = 8388608(0x800000, float:1.1754944E-38)
            goto L74
        L72:
            r5 = 4194304(0x400000, float:5.877472E-39)
        L74:
            r10 = r0 | r5
            r0 = 4793491(0x492493, float:6.717112E-39)
            r0 = r0 & r10
            r5 = 4793490(0x492492, float:6.71711E-39)
            if (r0 != r5) goto L8c
            boolean r0 = r9.j()
            if (r0 != 0) goto L86
            goto L8c
        L86:
            r9.I()
            r5 = r9
        L8a:
            r1 = r14
            goto Lcb
        L8c:
            O0.i$a r14 = O0.i.a.f14365a
            z0.T r0 = p383sc.A.f75595a
            java.lang.Object r0 = r9.y(r0)
            sc.q r0 = (p383sc.q) r0
            r11 = 1
            if (r8 == 0) goto L9b
            r12 = r11
            goto L9d
        L9b:
            r5 = 0
            r12 = r5
        L9d:
            if (r8 == 0) goto La2
            r13 = r6
        La0:
            r4 = r0
            goto La5
        La2:
            r5 = 0
            r13 = r5
            goto La0
        La5:
            sc.m r0 = new sc.m
            r2 = r20
            r5 = r3
            r3 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r1 = -632690040(0xffffffffda49ea88, float:-1.4208585E16)
            H0.h r4 = H0.i.c(r1, r11, r0, r9)
            int r0 = r10 >> 9
            r1 = 57344(0xe000, float:8.0356E-41)
            r0 = r0 & r1
            r1 = 196614(0x30006, float:2.75515E-40)
            r6 = r1 | r0
            r7 = 8
            r2 = 0
            r3 = r8
            r5 = r9
            r1 = r12
            r0 = r13
            p383sc.y.b(r0, r1, r2, r3, r4, r5, r6, r7)
            goto L8a
        Lcb:
            z0.S0 r14 = r5.a0()
            if (r14 == 0) goto Le7
            sc.l r0 = new sc.l
            r2 = r15
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r19
            r7 = r20
            r8 = r21
            r9 = r23
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            r14.f85921d = r0
        Le7:
            return
    }
}
