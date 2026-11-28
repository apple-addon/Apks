package Y5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r {
    public static final void a(java.lang.Object r17, O0.i r18, Z0.c r19, Z0.c r20, p308oi.l r21, p252m1.InterfaceC5453k r22, V0.B r23, int r24, p506z0.InterfaceC6988n r25, int r26, int r27, int r28) {
            r11 = r25
            r0 = r28
            r1 = 1693837359(0x64f5e82f, float:3.6289463E22)
            r11.z(r1)
            r1 = r0 & 8
            if (r1 == 0) goto L10
            r1 = 0
            goto L12
        L10:
            r1 = r19
        L12:
            r3 = r0 & 16
            if (r3 == 0) goto L18
            r3 = 0
            goto L1a
        L18:
            r3 = r20
        L1a:
            r4 = r0 & 256(0x100, float:3.59E-43)
            if (r4 == 0) goto L20
            r4 = 0
            goto L22
        L20:
            r4 = r21
        L22:
            O0.e r5 = O0.c.a.f14343e
            r6 = r0 & 1024(0x400, float:1.435E-42)
            if (r6 == 0) goto L2b
            m1.k$a$e r6 = p252m1.InterfaceC5453k.a.f64980b
            goto L2d
        L2b:
            r6 = r22
        L2d:
            r7 = r0 & 4096(0x1000, float:5.74E-42)
            if (r7 == 0) goto L33
            r8 = 0
            goto L35
        L33:
            r8 = r23
        L35:
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L3c
            r0 = 1
            r9 = r0
            goto L3e
        L3c:
            r9 = r24
        L3e:
            Y5.n$a r0 = Y5.n.f26778a
            z0.E1 r7 = Y5.q.f26780a
            X5.g r7 = Y5.p.a(r7, r11)
            r10 = r26 & 112(0x70, float:1.57E-43)
            r12 = 2392584(0x248208, float:3.352724E-39)
            r10 = r10 | r12
            int r12 = r26 << 3
            r13 = r12 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 | r13
            r13 = 29360128(0x1c00000, float:7.052966E-38)
            r14 = r12 & r13
            r10 = r10 | r14
            r14 = 234881024(0xe000000, float:1.5777218E-30)
            r15 = r12 & r14
            r10 = r10 | r15
            r15 = 1879048192(0x70000000, float:1.5845633E29)
            r12 = r12 & r15
            r10 = r10 | r12
            int r12 = r26 >> 27
            r12 = r12 & 14
            int r2 = r27 << 3
            r16 = r2 & 112(0x70, float:1.57E-43)
            r12 = r12 | r16
            r19 = r13
            r13 = r2 & 896(0x380, float:1.256E-42)
            r12 = r12 | r13
            r13 = r2 & 7168(0x1c00, float:1.0045E-41)
            r12 = r12 | r13
            r13 = 57344(0xe000, float:8.0356E-41)
            r13 = r13 & r2
            r12 = r12 | r13
            r13 = 458752(0x70000, float:6.42848E-40)
            r16 = r2 & r13
            r12 = r12 | r16
            r16 = 3670016(0x380000, float:5.142788E-39)
            r2 = r2 & r16
            r2 = r2 | r12
            r12 = -1481548872(0xffffffffa7b15bb8, float:-4.922681E-15)
            r11.z(r12)
            Y5.g r12 = new Y5.g
            r20 = r13
            r13 = r17
            r12.<init>(r13, r0, r7)
            j6.d r0 = Y5.w.f26788b
            if (r1 != 0) goto L9d
            if (r3 != 0) goto L9d
            if (r3 == 0) goto L99
            goto L9d
        L99:
            Y5.b$a r0 = Y5.b.f26711W
        L9b:
            r3 = r0
            goto La3
        L9d:
            Y5.v r0 = new Y5.v
            r0.<init>(r1, r3, r3)
            goto L9b
        La3:
            if (r4 == 0) goto Lac
            Y5.u r0 = new Y5.u
            r0.<init>(r4)
            r4 = r0
            goto Lad
        Lac:
            r4 = 0
        Lad:
            r0 = r10 & 112(0x70, float:1.57E-43)
            int r1 = r10 >> 3
            r1 = r1 & 896(0x380, float:1.256E-42)
            r0 = r0 | r1
            int r1 = r2 << 15
            r7 = r1 & r20
            r0 = r0 | r7
            r7 = r1 & r16
            r0 = r0 | r7
            r7 = r1 & r19
            r0 = r0 | r7
            r7 = r1 & r14
            r0 = r0 | r7
            r1 = r1 & r15
            r0 = r0 | r1
            int r1 = r2 >> 15
            r13 = r1 & 14
            r1 = 0
            r7 = 1065353216(0x3f800000, float:1.0)
            r10 = 1
            r2 = r12
            r12 = r0
            r0 = r2
            r2 = r18
            Y5.a.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r25.N()
            r25.N()
            return
    }

    public static final void b(java.lang.Object r12, java.lang.String r13, O0.i r14, p252m1.InterfaceC5453k r15, V0.r r16, p506z0.InterfaceC6988n r17, int r18, int r19) {
            r8 = r17
            r0 = r19
            r1 = 1451072229(0x567d9ae5, float:6.9710427E13)
            r8.z(r1)
            r1 = r0 & 4
            if (r1 == 0) goto L10
            O0.i$a r14 = O0.i.a.f14365a
        L10:
            r3 = r14
            Y5.b$a r4 = Y5.b.f26711W
            r14 = r0 & 64
            if (r14 == 0) goto L19
            m1.k$a$e r15 = p252m1.InterfaceC5453k.a.f64980b
        L19:
            r6 = r15
            r14 = r0 & 256(0x100, float:3.59E-43)
            if (r14 == 0) goto L21
            r14 = 0
            r7 = r14
            goto L23
        L21:
            r7 = r16
        L23:
            z0.E1 r14 = Y5.q.f26780a
            X5.g r2 = Y5.p.a(r14, r8)
            r14 = r18 & 112(0x70, float:1.57E-43)
            r14 = r14 | 520(0x208, float:7.29E-43)
            int r15 = r18 << 3
            r0 = r15 & 7168(0x1c00, float:1.0045E-41)
            r14 = r14 | r0
            r0 = 57344(0xe000, float:8.0356E-41)
            r0 = r0 & r15
            r14 = r14 | r0
            r0 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r15
            r14 = r14 | r0
            r0 = 3670016(0x380000, float:5.142788E-39)
            r0 = r0 & r15
            r14 = r14 | r0
            r0 = 29360128(0x1c00000, float:7.052966E-38)
            r0 = r0 & r15
            r14 = r14 | r0
            r0 = 234881024(0xe000000, float:1.5777218E-30)
            r0 = r0 & r15
            r14 = r14 | r0
            r0 = 1879048192(0x70000000, float:1.5845633E29)
            r15 = r15 & r0
            r9 = r14 | r15
            int r14 = r18 >> 27
            r10 = r14 & 14
            r11 = 0
            r5 = 0
            r0 = r12
            r1 = r13
            Y5.a.b(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r17.N()
            return
    }
}
