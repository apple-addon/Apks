package V0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S extends V0.d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.List<V0.C2558y> f23199c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList f23200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f23201e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f23202f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f23203g;

    public S() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public S(java.util.List r1, java.util.ArrayList r2, long r3, long r5, int r7) {
            r0 = this;
            r0.<init>()
            r0.f23199c = r1
            r0.f23200d = r2
            r0.f23201e = r3
            r0.f23202f = r5
            r0.f23203g = r7
            return
    }

    @Override // V0.d0
    public final android.graphics.Shader b(long r20) {
            r19 = this;
            r0 = r19
            long r1 = r0.f23201e
            r3 = 32
            long r4 = r1 >> r3
            int r4 = (int) r4
            float r5 = java.lang.Float.intBitsToFloat(r4)
            r6 = 2139095040(0x7f800000, float:Infinity)
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 != 0) goto L16
            long r4 = r20 >> r3
            int r4 = (int) r4
        L16:
            float r4 = java.lang.Float.intBitsToFloat(r4)
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r7
            int r1 = (int) r1
            float r2 = java.lang.Float.intBitsToFloat(r1)
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 != 0) goto L2c
            long r1 = r20 & r7
            int r1 = (int) r1
        L2c:
            float r1 = java.lang.Float.intBitsToFloat(r1)
            long r9 = r0.f23202f
            long r11 = r9 >> r3
            int r2 = (int) r11
            float r5 = java.lang.Float.intBitsToFloat(r2)
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 != 0) goto L40
            long r11 = r20 >> r3
            int r2 = (int) r11
        L40:
            float r2 = java.lang.Float.intBitsToFloat(r2)
            long r9 = r9 & r7
            int r5 = (int) r9
            float r9 = java.lang.Float.intBitsToFloat(r5)
            int r6 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r6 != 0) goto L51
            long r5 = r20 & r7
            int r5 = (int) r5
        L51:
            float r5 = java.lang.Float.intBitsToFloat(r5)
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r9 = (long) r4
            int r1 = java.lang.Float.floatToRawIntBits(r1)
            long r11 = (long) r1
            long r9 = r9 << r3
            long r11 = r11 & r7
            long r9 = r9 | r11
            int r1 = java.lang.Float.floatToRawIntBits(r2)
            long r1 = (long) r1
            int r4 = java.lang.Float.floatToRawIntBits(r5)
            long r4 = (long) r4
            long r1 = r1 << r3
            long r4 = r4 & r7
            long r1 = r1 | r4
            java.util.ArrayList r4 = r0.f23200d
            java.util.List<V0.y> r5 = r0.f23199c
            V0.C2549o.c(r4, r5)
            android.graphics.LinearGradient r11 = new android.graphics.LinearGradient
            long r12 = r9 >> r3
            int r6 = (int) r12
            float r12 = java.lang.Float.intBitsToFloat(r6)
            long r9 = r9 & r7
            int r6 = (int) r9
            float r13 = java.lang.Float.intBitsToFloat(r6)
            long r9 = r1 >> r3
            int r3 = (int) r9
            float r14 = java.lang.Float.intBitsToFloat(r3)
            long r1 = r1 & r7
            int r1 = (int) r1
            float r15 = java.lang.Float.intBitsToFloat(r1)
            int[] r16 = V0.C2549o.a(r5)
            float[] r17 = V0.C2549o.b(r4, r5)
            int r0 = r0.f23203g
            android.graphics.Shader$TileMode r18 = V0.C2550p.a(r0)
            r11.<init>(r12, r13, r14, r15, r16, r17, r18)
            return r11
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L3
            goto L3c
        L3:
            boolean r0 = r5 instanceof V0.S
            if (r0 != 0) goto L8
            goto L3e
        L8:
            V0.S r5 = (V0.S) r5
            java.util.List<V0.y> r0 = r5.f23199c
            java.util.List<V0.y> r1 = r4.f23199c
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L3e
        L15:
            java.util.ArrayList r0 = r4.f23200d
            java.util.ArrayList r1 = r5.f23200d
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L20
            goto L3e
        L20:
            long r0 = r4.f23201e
            long r2 = r5.f23201e
            boolean r0 = U0.c.b(r0, r2)
            if (r0 != 0) goto L2b
            goto L3e
        L2b:
            long r0 = r4.f23202f
            long r2 = r5.f23202f
            boolean r0 = U0.c.b(r0, r2)
            if (r0 != 0) goto L36
            goto L3e
        L36:
            int r4 = r4.f23203g
            int r5 = r5.f23203g
            if (r4 != r5) goto L3e
        L3c:
            r4 = 1
            return r4
        L3e:
            r4 = 0
            return r4
    }

    public final int hashCode() {
            r4 = this;
            java.util.List<V0.y> r0 = r4.f23199c
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.util.ArrayList r2 = r4.f23200d
            if (r2 == 0) goto L12
            int r2 = r2.hashCode()
            goto L13
        L12:
            r2 = 0
        L13:
            int r0 = r0 + r2
            int r0 = r0 * r1
            long r2 = r4.f23201e
            int r0 = F9.h.b(r0, r1, r2)
            long r2 = r4.f23202f
            int r0 = F9.h.b(r0, r1, r2)
            int r4 = r4.f23203g
            int r4 = java.lang.Integer.hashCode(r4)
            int r4 = r4 + r0
            return r4
    }

    public final java.lang.String toString() {
            r18 = this;
            r0 = r18
            long r1 = r0.f23201e
            r3 = 9187343241974906880(0x7f8000007f800000, double:1.404448428688076E306)
            long r5 = r1 & r3
            long r5 = r5 ^ r3
            r7 = 4294967297(0x100000001, double:2.1219957915E-314)
            long r5 = r5 - r7
            r9 = -9223372034707292160(0x8000000080000000, double:-1.0609978955E-314)
            long r5 = r5 & r9
            r11 = 0
            int r5 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            java.lang.String r6 = ""
            java.lang.String r13 = ", "
            if (r5 != 0) goto L38
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r14 = "start="
            r5.<init>(r14)
            java.lang.String r1 = U0.c.h(r1)
            r5.append(r1)
            r5.append(r13)
            java.lang.String r1 = r5.toString()
            goto L39
        L38:
            r1 = r6
        L39:
            long r14 = r0.f23202f
            long r16 = r14 & r3
            long r2 = r16 ^ r3
            long r2 = r2 - r7
            long r2 = r2 & r9
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r2 != 0) goto L5a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "end="
            r2.<init>(r3)
            java.lang.String r3 = U0.c.h(r14)
            r2.append(r3)
            r2.append(r13)
            java.lang.String r6 = r2.toString()
        L5a:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "LinearGradient(colors="
            r2.<init>(r3)
            java.util.List<V0.y> r3 = r0.f23199c
            r2.append(r3)
            java.lang.String r3 = ", stops="
            r2.append(r3)
            java.util.ArrayList r3 = r0.f23200d
            r2.append(r3)
            r2.append(r13)
            r2.append(r1)
            r2.append(r6)
            java.lang.String r1 = "tileMode="
            r2.append(r1)
            int r0 = r0.f23203g
            java.lang.String r0 = V0.k0.a(r0)
            r2.append(r0)
            r0 = 41
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            return r0
    }
}
