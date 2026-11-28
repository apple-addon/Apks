package p281nc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j {
    public static final void a(boolean r16, java.lang.String r17, java.util.ArrayList r18, java.lang.String r19, p506z0.InterfaceC6988n r20, int r21, int r22) {
            r3 = r18
            r5 = r21
            r0 = -329521730(0xffffffffec5be5be, float:-1.0633587E27)
            r1 = r20
            z0.q r13 = r1.i(r0)
            r1 = r16
            boolean r0 = r13.c(r1)
            if (r0 == 0) goto L17
            r0 = 4
            goto L18
        L17:
            r0 = 2
        L18:
            r0 = r0 | r5
            r2 = r17
            boolean r4 = r13.O(r2)
            if (r4 == 0) goto L24
            r4 = 32
            goto L26
        L24:
            r4 = 16
        L26:
            r0 = r0 | r4
            r4 = r5 & 384(0x180, float:5.38E-43)
            if (r4 != 0) goto L37
            boolean r4 = r13.C(r3)
            if (r4 == 0) goto L34
            r4 = 256(0x100, float:3.59E-43)
            goto L36
        L34:
            r4 = 128(0x80, float:1.8E-43)
        L36:
            r0 = r0 | r4
        L37:
            r4 = r22 & 8
            if (r4 == 0) goto L40
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            r6 = r19
            goto L4e
        L40:
            r6 = r19
            boolean r7 = r13.O(r6)
            if (r7 == 0) goto L4b
            r7 = 2048(0x800, float:2.87E-42)
            goto L4d
        L4b:
            r7 = 1024(0x400, float:1.435E-42)
        L4d:
            r0 = r0 | r7
        L4e:
            r7 = r0 & 1171(0x493, float:1.641E-42)
            r8 = 1170(0x492, float:1.64E-42)
            if (r7 != r8) goto L60
            boolean r7 = r13.j()
            if (r7 != 0) goto L5b
            goto L60
        L5b:
            r13.I()
            r4 = r6
            goto L8d
        L60:
            if (r4 == 0) goto L65
            r4 = 0
            r11 = r4
            goto L66
        L65:
            r11 = r6
        L66:
            nc.i r4 = new nc.i
            r4.<init>(r11, r3)
            r6 = -1954258343(0xffffffff8b846259, float:-5.099253E-32)
            r7 = 1
            H0.h r12 = H0.i.c(r6, r7, r4, r13)
            r4 = r0 & 14
            r6 = 1572864(0x180000, float:2.204052E-39)
            r4 = r4 | r6
            r6 = r0 & 112(0x70, float:1.57E-43)
            r4 = r4 | r6
            int r0 = r0 << 6
            r6 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r6
            r14 = r4 | r0
            r9 = 0
            r10 = 0
            r8 = 0
            r15 = 28
            r6 = r1
            r7 = r2
            p322pc.C5708l.a(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r4 = r11
        L8d:
            z0.S0 r7 = r13.a0()
            if (r7 == 0) goto La0
            nc.g r0 = new nc.g
            r1 = r16
            r2 = r17
            r6 = r22
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r7.f85921d = r0
        La0:
            return
    }

    public static final void b(java.util.ArrayList r7, p506z0.InterfaceC6988n r8, int r9) {
            r0 = 198030865(0xbcdb611, float:7.923707E-32)
            z0.q r5 = r8.i(r0)
            boolean r8 = r5.C(r7)
            r0 = 2
            if (r8 == 0) goto L10
            r8 = 4
            goto L11
        L10:
            r8 = r0
        L11:
            r8 = r8 | r9
            r1 = r8 & 3
            if (r1 != r0) goto L22
            boolean r0 = r5.j()
            if (r0 != 0) goto L1d
            goto L22
        L1d:
            r5.I()
        L20:
            r1 = r7
            goto L30
        L22:
            if (r7 == 0) goto L20
            H0.h r4 = p281nc.o.f65854a
            r8 = r8 & 14
            r6 = r8 | 24576(0x6000, float:3.4438E-41)
            r2 = 0
            r3 = 0
            r1 = r7
            p322pc.c0.a(r1, r2, r3, r4, r5, r6)
        L30:
            z0.S0 r7 = r5.a0()
            if (r7 == 0) goto L3d
            nc.h r8 = new nc.h
            r8.<init>(r9, r1)
            r7.f85921d = r8
        L3d:
            return
    }
}
