package N;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements p308oi.v {
    @Override // p308oi.v
    public final java.lang.Object j(java.lang.String r4, java.lang.Boolean r5, N.d r6, java.lang.Object r7, java.lang.Object r8, p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
            r3 = this;
            r3 = r5
            r5 = r6
            O0.i$a r6 = O0.i.a.f14365a
            boolean r3 = r3.booleanValue()
            oi.q r7 = (p308oi.q) r7
            oi.a r8 = (p308oi.a) r8
            int r10 = r10.intValue()
            r0 = r10 & 6
            if (r0 != 0) goto L1f
            boolean r0 = r9.O(r6)
            if (r0 == 0) goto L1c
            r0 = 4
            goto L1d
        L1c:
            r0 = 2
        L1d:
            r0 = r0 | r10
            goto L20
        L1f:
            r0 = r10
        L20:
            r1 = r10 & 48
            if (r1 != 0) goto L30
            boolean r1 = r9.O(r4)
            if (r1 == 0) goto L2d
            r1 = 32
            goto L2f
        L2d:
            r1 = 16
        L2f:
            r0 = r0 | r1
        L30:
            r1 = r10 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L40
            boolean r1 = r9.c(r3)
            if (r1 == 0) goto L3d
            r1 = 256(0x100, float:3.59E-43)
            goto L3f
        L3d:
            r1 = 128(0x80, float:1.8E-43)
        L3f:
            r0 = r0 | r1
        L40:
            r1 = r10 & 3072(0xc00, float:4.305E-42)
            if (r1 != 0) goto L50
            boolean r1 = r9.O(r5)
            if (r1 == 0) goto L4d
            r1 = 2048(0x800, float:2.87E-42)
            goto L4f
        L4d:
            r1 = 1024(0x400, float:1.435E-42)
        L4f:
            r0 = r0 | r1
        L50:
            r1 = r10 & 24576(0x6000, float:3.4438E-41)
            if (r1 != 0) goto L60
            boolean r1 = r9.C(r7)
            if (r1 == 0) goto L5d
            r1 = 16384(0x4000, float:2.2959E-41)
            goto L5f
        L5d:
            r1 = 8192(0x2000, float:1.148E-41)
        L5f:
            r0 = r0 | r1
        L60:
            r1 = 196608(0x30000, float:2.75506E-40)
            r10 = r10 & r1
            if (r10 != 0) goto L71
            boolean r10 = r9.C(r8)
            if (r10 == 0) goto L6e
            r10 = 131072(0x20000, float:1.83671E-40)
            goto L70
        L6e:
            r10 = 65536(0x10000, float:9.1835E-41)
        L70:
            r0 = r0 | r10
        L71:
            r10 = 599187(0x92493, float:8.3964E-40)
            r10 = r10 & r0
            r1 = 599186(0x92492, float:8.39638E-40)
            if (r10 == r1) goto L7c
            r10 = 1
            goto L7d
        L7c:
            r10 = 0
        L7d:
            r1 = r0 & 1
            boolean r10 = r9.s(r1, r10)
            if (r10 == 0) goto L9e
            int r10 = r0 >> 3
            r10 = r10 & 1022(0x3fe, float:1.432E-42)
            int r1 = r0 << 9
            r1 = r1 & 7168(0x1c00, float:1.0045E-41)
            r10 = r10 | r1
            r1 = 57344(0xe000, float:8.0356E-41)
            r1 = r1 & r0
            r10 = r10 | r1
            r1 = 458752(0x70000, float:6.42848E-40)
            r0 = r0 & r1
            r10 = r10 | r0
            r2 = r4
            r4 = r3
            r3 = r2
            N.n.c(r3, r4, r5, r6, r7, r8, r9, r10)
            goto La1
        L9e:
            r9.I()
        La1:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
