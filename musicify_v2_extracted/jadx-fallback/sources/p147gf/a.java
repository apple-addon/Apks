package p147gf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f58830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f58831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f58832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f58833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f58834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f58835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f58836g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f58837h;

    public a(int r4, float r5, float r6, float r7, int r8, float r9, int r10, float r11, int r12, float r13) {
            r3 = this;
            r3.<init>()
            r3.f58830a = r4
            float r5 = Bd.c.e(r5, r6, r7)
            r3.f58831b = r5
            r3.f58832c = r8
            r3.f58834e = r9
            r3.f58833d = r10
            r3.f58835f = r11
            r3.f58836g = r12
            float r0 = (float) r12
            float r1 = r11 * r0
            float r10 = (float) r10
            float r9 = r9 * r10
            float r9 = r9 + r1
            float r10 = (float) r8
            float r1 = r5 * r10
            float r1 = r1 + r9
            float r9 = r13 - r1
            r1 = 0
            if (r8 <= 0) goto L32
            int r2 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r2 <= 0) goto L32
            float r9 = r9 / r10
            float r7 = r7 - r5
            float r6 = java.lang.Math.min(r9, r7)
            float r6 = r6 + r5
            r3.f58831b = r6
            goto L41
        L32:
            if (r8 <= 0) goto L41
            int r7 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r7 >= 0) goto L41
            float r9 = r9 / r10
            float r6 = r6 - r5
            float r6 = java.lang.Math.max(r9, r6)
            float r6 = r6 + r5
            r3.f58831b = r6
        L41:
            int r5 = r3.f58832c
            if (r5 <= 0) goto L48
            float r6 = r3.f58831b
            goto L49
        L48:
            r6 = r1
        L49:
            r3.f58831b = r6
            int r7 = r3.f58833d
            if (r5 <= 0) goto L51
            r8 = r6
            goto L52
        L51:
            r8 = r1
        L52:
            float r5 = (float) r5
            float r9 = (float) r7
            r10 = 1073741824(0x40000000, float:2.0)
            float r2 = r9 / r10
            float r5 = r5 + r2
            float r5 = r5 * r8
            float r13 = r13 - r5
            float r2 = r2 + r0
            float r13 = r13 / r2
            r3.f58835f = r13
            float r6 = r6 + r13
            float r6 = r6 / r10
            r3.f58834e = r6
            if (r7 <= 0) goto L9e
            int r5 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r5 == 0) goto L9e
            float r5 = r11 - r13
            float r5 = r5 * r0
            r7 = 1036831949(0x3dcccccd, float:0.1)
            float r6 = r6 * r7
            float r6 = r6 * r9
            float r7 = java.lang.Math.abs(r5)
            float r6 = java.lang.Math.min(r7, r6)
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 <= 0) goto L8e
            float r5 = r3.f58834e
            int r7 = r3.f58833d
            float r7 = (float) r7
            float r7 = r6 / r7
            float r5 = r5 - r7
            r3.f58834e = r5
            float r5 = r3.f58835f
            float r6 = r6 / r0
            float r6 = r6 + r5
            r3.f58835f = r6
            goto L9e
        L8e:
            float r5 = r3.f58834e
            int r7 = r3.f58833d
            float r7 = (float) r7
            float r7 = r6 / r7
            float r7 = r7 + r5
            r3.f58834e = r7
            float r5 = r3.f58835f
            float r6 = r6 / r0
            float r5 = r5 - r6
            r3.f58835f = r5
        L9e:
            if (r12 <= 0) goto Lb7
            int r5 = r3.f58832c
            if (r5 <= 0) goto Lb7
            int r5 = r3.f58833d
            if (r5 <= 0) goto Lb7
            float r5 = r3.f58835f
            float r6 = r3.f58834e
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 <= 0) goto Lc6
            float r5 = r3.f58831b
            int r5 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r5 <= 0) goto Lc6
            goto Lca
        Lb7:
            if (r12 <= 0) goto Lca
            int r5 = r3.f58832c
            if (r5 <= 0) goto Lca
            float r5 = r3.f58835f
            float r6 = r3.f58831b
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 <= 0) goto Lc6
            goto Lca
        Lc6:
            r4 = 2139095039(0x7f7fffff, float:3.4028235E38)
            goto Ld3
        Lca:
            float r5 = r3.f58835f
            float r11 = r11 - r5
            float r5 = java.lang.Math.abs(r11)
            float r4 = (float) r4
            float r4 = r4 * r5
        Ld3:
            r3.f58837h = r4
            return
    }

    public static p147gf.a a(float r22, float r23, float r24, float r25, int[] r26, float r27, int[] r28, float r29, int[] r30) {
            r0 = r26
            r1 = r28
            r2 = r30
            int r3 = r2.length
            r4 = 0
            r5 = 1
            r6 = 0
            r7 = r6
        Lb:
            if (r7 >= r3) goto L64
            r17 = r2[r7]
            int r8 = r1.length
            r9 = r6
        L11:
            if (r9 >= r8) goto L61
            r15 = r1[r9]
            int r10 = r0.length
            r11 = r6
        L17:
            if (r11 >= r10) goto L52
            r13 = r0[r11]
            r12 = r8
            gf.a r8 = new gf.a
            r14 = r9
            r9 = r5
            r5 = r14
            r18 = r22
            r14 = r27
            r16 = r29
            r20 = r10
            r21 = r11
            r19 = r12
            r10 = r23
            r11 = r24
            r12 = r25
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            float r10 = r8.f58837h
            if (r4 == 0) goto L40
            float r11 = r4.f58837h
            int r11 = (r10 > r11 ? 1 : (r10 == r11 ? 0 : -1))
            if (r11 >= 0) goto L47
        L40:
            r4 = 0
            int r4 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r4 != 0) goto L46
            return r8
        L46:
            r4 = r8
        L47:
            int r8 = r9 + 1
            int r11 = r21 + 1
            r9 = r5
            r5 = r8
            r8 = r19
            r10 = r20
            goto L17
        L52:
            r19 = r9
            r9 = r5
            r5 = r19
            r19 = r8
            int r5 = r5 + 1
            r8 = r9
            r9 = r5
            r5 = r8
            r8 = r19
            goto L11
        L61:
            int r7 = r7 + 1
            goto Lb
        L64:
            return r4
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Arrangement [priority="
            r0.<init>(r1)
            int r1 = r2.f58830a
            r0.append(r1)
            java.lang.String r1 = ", smallCount="
            r0.append(r1)
            int r1 = r2.f58832c
            r0.append(r1)
            java.lang.String r1 = ", smallSize="
            r0.append(r1)
            float r1 = r2.f58831b
            r0.append(r1)
            java.lang.String r1 = ", mediumCount="
            r0.append(r1)
            int r1 = r2.f58833d
            r0.append(r1)
            java.lang.String r1 = ", mediumSize="
            r0.append(r1)
            float r1 = r2.f58834e
            r0.append(r1)
            java.lang.String r1 = ", largeCount="
            r0.append(r1)
            int r1 = r2.f58836g
            r0.append(r1)
            java.lang.String r1 = ", largeSize="
            r0.append(r1)
            float r1 = r2.f58835f
            r0.append(r1)
            java.lang.String r1 = ", cost="
            r0.append(r1)
            float r2 = r2.f58837h
            r0.append(r2)
            java.lang.String r2 = "]"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
