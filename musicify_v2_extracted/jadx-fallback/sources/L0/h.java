package L0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11326a;

    public /* synthetic */ h(int r1) {
            r0 = this;
            r0.f11326a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r14, java.lang.Object r15) {
            r13 = this;
            int r13 = r13.f11326a
            switch(r13) {
                case 0: goto L21;
                case 1: goto L10;
                default: goto L5;
            }
        L5:
            L0.w r14 = (L0.w) r14
            D1.p r15 = (D1.p) r15
            int r13 = r15.f2521a
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            return r13
        L10:
            m1.u r14 = (p252m1.InterfaceC5472u) r14
            java.lang.Integer r15 = (java.lang.Integer) r15
            int r13 = r15.intValue()
            int r13 = r14.f(r13)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            return r13
        L21:
            L0.w r14 = (L0.w) r14
            L0.l r15 = (L0.l) r15
            F.K<java.lang.Object, L0.n> r13 = r15.f11340b
            java.lang.Object[] r14 = r13.f3548b
            java.lang.Object[] r0 = r13.f3549c
            long[] r13 = r13.f3547a
            int r1 = r13.length
            int r1 = r1 + (-2)
            java.util.Map<java.lang.Object, java.util.Map<java.lang.String, java.util.List<java.lang.Object>>> r15 = r15.f11339a
            if (r1 < 0) goto L80
            r2 = 0
            r3 = r2
        L36:
            r4 = r13[r3]
            long r6 = ~r4
            r8 = 7
            long r6 = r6 << r8
            long r6 = r6 & r4
            r8 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 == 0) goto L7b
            int r6 = r3 - r1
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r8 = r2
        L50:
            if (r8 >= r6) goto L79
            r9 = 255(0xff, double:1.26E-321)
            long r9 = r9 & r4
            r11 = 128(0x80, double:6.3E-322)
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 >= 0) goto L75
            int r9 = r3 << 3
            int r9 = r9 + r8
            r10 = r14[r9]
            r9 = r0[r9]
            L0.n r9 = (L0.n) r9
            java.util.Map r9 = r9.c()
            boolean r11 = r9.isEmpty()
            if (r11 == 0) goto L72
            r15.remove(r10)
            goto L75
        L72:
            r15.put(r10, r9)
        L75:
            long r4 = r4 >> r7
            int r8 = r8 + 1
            goto L50
        L79:
            if (r6 != r7) goto L80
        L7b:
            if (r3 == r1) goto L80
            int r3 = r3 + 1
            goto L36
        L80:
            boolean r13 = r15.isEmpty()
            if (r13 == 0) goto L87
            r15 = 0
        L87:
            return r15
    }
}
