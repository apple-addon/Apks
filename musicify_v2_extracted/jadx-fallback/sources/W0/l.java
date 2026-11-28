package W0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends W0.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float[] f24698d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float[] f24699e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float[] f24700f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float[] f24701g = null;

    static {
            r0 = 3
            r1 = 9
            float[] r2 = new float[r1]
            r2 = {x0034: FILL_ARRAY_DATA , data: [1062315416, 1023875789, 1027960238, 1052329625, 1064167266, 1049058052, -1107037235, 1024724339, 1059210267} // fill-array
            W0.a$a r3 = W0.a.f24652b
            float[] r4 = new float[r0]
            r4 = {x004a: FILL_ARRAY_DATA , data: [1064752793, 1065353216, 1062420362} // fill-array
            float[] r0 = new float[r0]
            r0 = {x0054: FILL_ARRAY_DATA , data: [1064521545, 1065353216, 1066098967} // fill-array
            float[] r3 = r3.f24653a
            float[] r0 = W0.d.b(r3, r4, r0)
            float[] r0 = W0.d.f(r2, r0)
            W0.l.f24698d = r0
            float[] r1 = new float[r1]
            r1 = {x005e: FILL_ARRAY_DATA , data: [1045922130, 1073557262, 1020540084, 1061890697, -1071944178, 1061708731, -1148883250, 1055306808, -1085340320} // fill-array
            W0.l.f24699e = r1
            float[] r0 = W0.d.e(r0)
            W0.l.f24700f = r0
            float[] r0 = W0.d.e(r1)
            W0.l.f24701g = r0
            return
    }

    @Override // W0.c
    public final float[] a(float[] r2) {
            r1 = this;
            float[] r1 = W0.l.f24698d
            W0.d.g(r1, r2)
            r1 = 0
            r0 = r2[r1]
            float r0 = O1.q.h(r0)
            r2[r1] = r0
            r1 = 1
            r0 = r2[r1]
            float r0 = O1.q.h(r0)
            r2[r1] = r0
            r1 = 2
            r0 = r2[r1]
            float r0 = O1.q.h(r0)
            r2[r1] = r0
            float[] r1 = W0.l.f24699e
            W0.d.g(r1, r2)
            return r2
    }

    @Override // W0.c
    public final float b(int r1) {
            r0 = this;
            if (r1 != 0) goto L5
            r0 = 1065353216(0x3f800000, float:1.0)
            return r0
        L5:
            r0 = 1056964608(0x3f000000, float:0.5)
            return r0
    }

    @Override // W0.c
    public final float c(int r1) {
            r0 = this;
            if (r1 != 0) goto L4
            r0 = 0
            return r0
        L4:
            r0 = -1090519040(0xffffffffbf000000, float:-0.5)
            return r0
    }

    @Override // W0.c
    public final long e(float r10, float r11, float r12) {
            r9 = this;
            r9 = 0
            int r0 = (r10 > r9 ? 1 : (r10 == r9 ? 0 : -1))
            if (r0 >= 0) goto L6
            r10 = r9
        L6:
            r9 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r10 > r9 ? 1 : (r10 == r9 ? 0 : -1))
            if (r0 <= 0) goto Ld
            r10 = r9
        Ld:
            r9 = -1090519040(0xffffffffbf000000, float:-0.5)
            int r0 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r0 >= 0) goto L14
            r11 = r9
        L14:
            r0 = 1056964608(0x3f000000, float:0.5)
            int r1 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r1 <= 0) goto L1b
            r11 = r0
        L1b:
            int r1 = (r12 > r9 ? 1 : (r12 == r9 ? 0 : -1))
            if (r1 >= 0) goto L20
            r12 = r9
        L20:
            int r9 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r9 <= 0) goto L25
            goto L26
        L25:
            r0 = r12
        L26:
            float[] r9 = W0.l.f24701g
            r12 = 0
            r1 = r9[r12]
            float r1 = r1 * r10
            r2 = 3
            r3 = r9[r2]
            float r3 = r3 * r11
            float r3 = r3 + r1
            r1 = 6
            r4 = r9[r1]
            float r4 = r4 * r0
            float r4 = r4 + r3
            r3 = 1
            r5 = r9[r3]
            float r5 = r5 * r10
            r6 = 4
            r7 = r9[r6]
            float r7 = r7 * r11
            float r7 = r7 + r5
            r5 = 7
            r8 = r9[r5]
            float r8 = r8 * r0
            float r8 = r8 + r7
            r7 = 2
            r7 = r9[r7]
            float r7 = r7 * r10
            r10 = 5
            r10 = r9[r10]
            float r10 = r10 * r11
            float r10 = r10 + r7
            r11 = 8
            r9 = r9[r11]
            float r9 = r9 * r0
            float r9 = r9 + r10
            float r10 = r4 * r4
            float r10 = r10 * r4
            float r11 = r8 * r8
            float r11 = r11 * r8
            float r0 = r9 * r9
            float r0 = r0 * r9
            float[] r9 = W0.l.f24700f
            r12 = r9[r12]
            float r12 = r12 * r10
            r2 = r9[r2]
            float r2 = r2 * r11
            float r2 = r2 + r12
            r12 = r9[r1]
            float r12 = r12 * r0
            float r12 = r12 + r2
            r1 = r9[r3]
            float r1 = r1 * r10
            r10 = r9[r6]
            float r10 = r10 * r11
            float r10 = r10 + r1
            r9 = r9[r5]
            float r9 = r9 * r0
            float r9 = r9 + r10
            int r10 = java.lang.Float.floatToRawIntBits(r12)
            long r10 = (long) r10
            int r9 = java.lang.Float.floatToRawIntBits(r9)
            long r0 = (long) r9
            r9 = 32
            long r9 = r10 << r9
            r11 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r11 = r11 & r0
            long r9 = r9 | r11
            return r9
    }

    @Override // W0.c
    public final float[] f(float[] r7) {
            r6 = this;
            r6 = 0
            r0 = r7[r6]
            r1 = 0
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 >= 0) goto L9
            r0 = r1
        L9:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 <= 0) goto L10
            r0 = r1
        L10:
            r7[r6] = r0
            r0 = 1
            r1 = r7[r0]
            r2 = -1090519040(0xffffffffbf000000, float:-0.5)
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 >= 0) goto L1c
            r1 = r2
        L1c:
            r3 = 1056964608(0x3f000000, float:0.5)
            int r4 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r4 <= 0) goto L23
            r1 = r3
        L23:
            r7[r0] = r1
            r1 = 2
            r4 = r7[r1]
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r5 >= 0) goto L2d
            goto L2e
        L2d:
            r2 = r4
        L2e:
            int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r4 <= 0) goto L33
            goto L34
        L33:
            r3 = r2
        L34:
            r7[r1] = r3
            float[] r2 = W0.l.f24701g
            W0.d.g(r2, r7)
            r2 = r7[r6]
            float r3 = r2 * r2
            float r3 = r3 * r2
            r7[r6] = r3
            r6 = r7[r0]
            float r2 = r6 * r6
            float r2 = r2 * r6
            r7[r0] = r2
            r6 = r7[r1]
            float r0 = r6 * r6
            float r0 = r0 * r6
            r7[r1] = r0
            float[] r6 = W0.l.f24700f
            W0.d.g(r6, r7)
            return r7
    }

    @Override // W0.c
    public final float g(float r6, float r7, float r8) {
            r5 = this;
            r5 = 0
            int r0 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r0 >= 0) goto L6
            r6 = r5
        L6:
            r5 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r0 <= 0) goto Ld
            r6 = r5
        Ld:
            r5 = -1090519040(0xffffffffbf000000, float:-0.5)
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 >= 0) goto L14
            r7 = r5
        L14:
            r0 = 1056964608(0x3f000000, float:0.5)
            int r1 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r1 <= 0) goto L1b
            r7 = r0
        L1b:
            int r1 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r1 >= 0) goto L20
            r8 = r5
        L20:
            int r5 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r5 <= 0) goto L25
            goto L26
        L25:
            r0 = r8
        L26:
            r5 = 0
            float[] r8 = W0.l.f24701g
            r5 = r8[r5]
            float r5 = r5 * r6
            r1 = 3
            r1 = r8[r1]
            float r1 = r1 * r7
            float r1 = r1 + r5
            r5 = 6
            r5 = r8[r5]
            float r5 = r5 * r0
            float r5 = r5 + r1
            r1 = 1
            r1 = r8[r1]
            float r1 = r1 * r6
            r2 = 4
            r2 = r8[r2]
            float r2 = r2 * r7
            float r2 = r2 + r1
            r1 = 7
            r1 = r8[r1]
            float r1 = r1 * r0
            float r1 = r1 + r2
            r2 = 2
            r3 = r8[r2]
            float r3 = r3 * r6
            r6 = 5
            r4 = r8[r6]
            float r4 = r4 * r7
            float r4 = r4 + r3
            r7 = 8
            r8 = r8[r7]
            float r8 = r8 * r0
            float r8 = r8 + r4
            float r0 = r5 * r5
            float r0 = r0 * r5
            float r5 = r1 * r1
            float r5 = r5 * r1
            float r1 = r8 * r8
            float r1 = r1 * r8
            float[] r8 = W0.l.f24700f
            r2 = r8[r2]
            float r2 = r2 * r0
            r6 = r8[r6]
            float r6 = r6 * r5
            float r6 = r6 + r2
            r5 = r8[r7]
            float r5 = r5 * r1
            float r5 = r5 + r6
            return r5
    }

    @Override // W0.c
    public final long h(float r12, float r13, float r14, float r15, W0.c r16) {
            r11 = this;
            float[] r11 = W0.l.f24698d
            r0 = 0
            r1 = r11[r0]
            float r1 = r1 * r12
            r2 = 3
            r3 = r11[r2]
            float r3 = r3 * r13
            float r3 = r3 + r1
            r1 = 6
            r4 = r11[r1]
            float r4 = r4 * r14
            float r4 = r4 + r3
            r3 = 1
            r5 = r11[r3]
            float r5 = r5 * r12
            r6 = 4
            r7 = r11[r6]
            float r7 = r7 * r13
            float r7 = r7 + r5
            r5 = 7
            r8 = r11[r5]
            float r8 = r8 * r14
            float r8 = r8 + r7
            r7 = 2
            r9 = r11[r7]
            float r9 = r9 * r12
            r12 = 5
            r10 = r11[r12]
            float r10 = r10 * r13
            float r10 = r10 + r9
            r13 = 8
            r11 = r11[r13]
            float r11 = r11 * r14
            float r11 = r11 + r10
            float r4 = O1.q.h(r4)
            float r8 = O1.q.h(r8)
            float r11 = O1.q.h(r11)
            float[] r9 = W0.l.f24699e
            r0 = r9[r0]
            float r0 = r0 * r4
            r2 = r9[r2]
            float r2 = r2 * r8
            float r2 = r2 + r0
            r0 = r9[r1]
            float r0 = r0 * r11
            float r0 = r0 + r2
            r1 = r9[r3]
            float r1 = r1 * r4
            r2 = r9[r6]
            float r2 = r2 * r8
            float r2 = r2 + r1
            r1 = r9[r5]
            float r1 = r1 * r11
            float r1 = r1 + r2
            r2 = r9[r7]
            float r2 = r2 * r4
            r12 = r9[r12]
            float r12 = r12 * r8
            float r12 = r12 + r2
            r13 = r9[r13]
            float r13 = r13 * r11
            float r13 = r13 + r12
            r12 = r16
            long r11 = F3.m.b(r0, r1, r13, r15, r12)
            return r11
    }
}
