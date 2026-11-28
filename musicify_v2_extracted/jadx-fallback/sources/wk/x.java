package wk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x extends p042bi.AbstractC3139c<wk.C6719i> implements java.util.RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wk.C6719i[] f82451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f82452b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static void a(long r20, wk.C6716f r22, int r23, java.util.ArrayList r24, int r25, int r26, java.util.ArrayList r27) {
                r0 = r22
                r1 = r23
                r5 = r24
                r2 = r25
                r10 = r26
                r8 = r27
                java.lang.String r3 = "Failed requirement."
                if (r2 >= r10) goto L1af
                r4 = r2
            L11:
                if (r4 >= r10) goto L28
                java.lang.Object r6 = r5.get(r4)
                wk.i r6 = (wk.C6719i) r6
                int r6 = r6.n()
                if (r6 < r1) goto L22
                int r4 = r4 + 1
                goto L11
            L22:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                r0.<init>(r3)
                throw r0
            L28:
                java.lang.Object r3 = r24.get(r25)
                wk.i r3 = (wk.C6719i) r3
                int r4 = r10 + (-1)
                java.lang.Object r4 = r5.get(r4)
                wk.i r4 = (wk.C6719i) r4
                int r6 = r3.n()
                if (r1 != r6) goto L55
                java.lang.Object r3 = r8.get(r2)
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                int r2 = r2 + 1
                java.lang.Object r6 = r5.get(r2)
                wk.i r6 = (wk.C6719i) r6
                r19 = r6
                r6 = r2
                r2 = r3
                r3 = r19
                goto L57
            L55:
                r6 = r2
                r2 = -1
            L57:
                byte r7 = r3.s(r1)
                byte r9 = r4.s(r1)
                r12 = 4
                r13 = 2
                if (r7 == r9) goto L127
                int r3 = r6 + 1
                r4 = 1
            L66:
                if (r3 >= r10) goto L85
                int r7 = r3 + (-1)
                java.lang.Object r7 = r5.get(r7)
                wk.i r7 = (wk.C6719i) r7
                byte r7 = r7.s(r1)
                java.lang.Object r9 = r5.get(r3)
                wk.i r9 = (wk.C6719i) r9
                byte r9 = r9.s(r1)
                if (r7 == r9) goto L82
                int r4 = r4 + 1
            L82:
                int r3 = r3 + 1
                goto L66
            L85:
                long r14 = r0.f82414b
                r16 = -1
                long r11 = (long) r12
                long r14 = r14 / r11
                long r14 = r14 + r20
                r17 = r11
                long r11 = (long) r13
                long r14 = r14 + r11
                int r3 = r4 * 2
                long r11 = (long) r3
                long r14 = r14 + r11
                r0.D0(r4)
                r0.D0(r2)
                r2 = r6
            L9c:
                if (r2 >= r10) goto Lc0
                java.lang.Object r3 = r5.get(r2)
                wk.i r3 = (wk.C6719i) r3
                byte r3 = r3.s(r1)
                if (r2 == r6) goto Lb8
                int r4 = r2 + (-1)
                java.lang.Object r4 = r5.get(r4)
                wk.i r4 = (wk.C6719i) r4
                byte r4 = r4.s(r1)
                if (r3 == r4) goto Lbd
            Lb8:
                r3 = r3 & 255(0xff, float:3.57E-43)
                r0.D0(r3)
            Lbd:
                int r2 = r2 + 1
                goto L9c
            Lc0:
                wk.f r4 = new wk.f
                r4.<init>()
                r7 = r6
            Lc6:
                if (r7 >= r10) goto L123
                java.lang.Object r2 = r5.get(r7)
                wk.i r2 = (wk.C6719i) r2
                byte r2 = r2.s(r1)
                int r3 = r7 + 1
                r6 = r3
            Ld5:
                if (r6 >= r10) goto Le7
                java.lang.Object r9 = r5.get(r6)
                wk.i r9 = (wk.C6719i) r9
                byte r9 = r9.s(r1)
                if (r2 == r9) goto Le4
                goto Le8
            Le4:
                int r6 = r6 + 1
                goto Ld5
            Le7:
                r6 = r10
            Le8:
                if (r3 != r6) goto L109
                int r2 = r1 + 1
                java.lang.Object r3 = r5.get(r7)
                wk.i r3 = (wk.C6719i) r3
                int r3 = r3.n()
                if (r2 != r3) goto L109
                java.lang.Object r2 = r8.get(r7)
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                r0.D0(r2)
                r9 = r8
                r2 = r14
                r8 = r6
                goto L11f
            L109:
                long r2 = r4.f82414b
                long r2 = r2 / r17
                long r2 = r2 + r14
                int r2 = (int) r2
                int r2 = r2 * (-1)
                r0.D0(r2)
                int r5 = r1 + 1
                r9 = r8
                r2 = r14
                r8 = r6
                r6 = r24
                a(r2, r4, r5, r6, r7, r8, r9)
                r5 = r6
            L11f:
                r14 = r2
                r7 = r8
                r8 = r9
                goto Lc6
            L123:
                r0.f0(r4)
                return
            L127:
                r9 = r8
                r16 = -1
                int r7 = r3.n()
                int r8 = r4.n()
                int r7 = java.lang.Math.min(r7, r8)
                r8 = 0
                r11 = r1
            L138:
                if (r11 >= r7) goto L149
                byte r14 = r3.s(r11)
                byte r15 = r4.s(r11)
                if (r14 != r15) goto L149
                int r8 = r8 + 1
                int r11 = r11 + 1
                goto L138
            L149:
                long r14 = r0.f82414b
                long r11 = (long) r12
                long r14 = r14 / r11
                long r14 = r14 + r20
                r17 = r11
                long r11 = (long) r13
                long r14 = r14 + r11
                long r11 = (long) r8
                long r14 = r14 + r11
                r11 = 1
                long r14 = r14 + r11
                int r4 = -r8
                r0.D0(r4)
                r0.D0(r2)
                int r4 = r1 + r8
            L161:
                if (r1 >= r4) goto L16f
                byte r2 = r3.s(r1)
                r2 = r2 & 255(0xff, float:3.57E-43)
                r0.D0(r2)
                int r1 = r1 + 1
                goto L161
            L16f:
                int r1 = r6 + 1
                if (r1 != r10) goto L195
                java.lang.Object r1 = r5.get(r6)
                wk.i r1 = (wk.C6719i) r1
                int r1 = r1.n()
                if (r4 != r1) goto L18d
                java.lang.Object r1 = r9.get(r6)
                java.lang.Number r1 = (java.lang.Number) r1
                int r1 = r1.intValue()
                r0.D0(r1)
                return
            L18d:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "Check failed."
                r0.<init>(r1)
                throw r0
            L195:
                wk.f r3 = new wk.f
                r3.<init>()
                long r1 = r3.f82414b
                long r1 = r1 / r17
                long r1 = r1 + r14
                int r1 = (int) r1
                int r1 = r1 * (-1)
                r0.D0(r1)
                r8 = r9
                r7 = r10
                r1 = r14
                a(r1, r3, r4, r5, r6, r7, r8)
                r0.f0(r3)
                return
            L1af:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                r0.<init>(r3)
                throw r0
        }
    }

    public x(wk.C6719i[] r1, int[] r2) {
            r0 = this;
            r0.<init>()
            r0.f82451a = r1
            r0.f82452b = r2
            return
    }

    @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof wk.C6719i
            if (r0 != 0) goto L6
            r1 = 0
            return r1
        L6:
            wk.i r2 = (wk.C6719i) r2
            boolean r1 = super.contains(r2)
            return r1
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
            r0 = this;
            wk.i[] r0 = r0.f82451a
            int r0 = r0.length
            return r0
    }

    @Override // java.util.List
    public final java.lang.Object get(int r1) {
            r0 = this;
            wk.i[] r0 = r0.f82451a
            r0 = r0[r1]
            return r0
    }

    @Override // p042bi.AbstractC3139c, java.util.List
    public final /* bridge */ int indexOf(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof wk.C6719i
            if (r0 != 0) goto L6
            r1 = -1
            return r1
        L6:
            wk.i r2 = (wk.C6719i) r2
            int r1 = super.indexOf(r2)
            return r1
    }

    @Override // p042bi.AbstractC3139c, java.util.List
    public final /* bridge */ int lastIndexOf(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof wk.C6719i
            if (r0 != 0) goto L6
            r1 = -1
            return r1
        L6:
            wk.i r2 = (wk.C6719i) r2
            int r1 = super.lastIndexOf(r2)
            return r1
    }
}
