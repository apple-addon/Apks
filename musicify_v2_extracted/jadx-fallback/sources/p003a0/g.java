package p003a0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends p003a0.a {
    @Override // p003a0.a
    public final p003a0.g b(p003a0.b r1, p003a0.b r2, p003a0.b r3, p003a0.b r4) {
            r0 = this;
            a0.g r0 = new a0.g
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    @Override // p003a0.a
    public final V0.U d(long r17, float r19, float r20, float r21, float r22, O1.n r23) {
            r16 = this;
            r0 = r17
            r2 = r23
            float r3 = r19 + r20
            float r3 = r3 + r21
            float r3 = r3 + r22
            r4 = 0
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            r4 = 0
            if (r3 != 0) goto L1b
            V0.U$b r2 = new V0.U$b
            U0.d r0 = L0.a.e(r4, r0)
            r2.<init>(r0)
            return r2
        L1b:
            V0.U$c r3 = new V0.U$c
            U0.d r6 = L0.a.e(r4, r0)
            O1.n r0 = O1.n.Ltr
            if (r2 != r0) goto L28
            r1 = r19
            goto L2a
        L28:
            r1 = r20
        L2a:
            int r4 = java.lang.Float.floatToRawIntBits(r1)
            long r4 = (long) r4
            int r1 = java.lang.Float.floatToRawIntBits(r1)
            long r7 = (long) r1
            r1 = 32
            long r4 = r4 << r1
            r9 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r9
            long r7 = r7 | r4
            if (r2 != r0) goto L43
            r4 = r20
            goto L45
        L43:
            r4 = r19
        L45:
            int r5 = java.lang.Float.floatToRawIntBits(r4)
            long r11 = (long) r5
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r4 = (long) r4
            long r11 = r11 << r1
            long r4 = r4 & r9
            long r4 = r4 | r11
            if (r2 != r0) goto L57
            r11 = r21
            goto L59
        L57:
            r11 = r22
        L59:
            int r12 = java.lang.Float.floatToRawIntBits(r11)
            long r12 = (long) r12
            int r11 = java.lang.Float.floatToRawIntBits(r11)
            long r14 = (long) r11
            long r11 = r12 << r1
            long r13 = r14 & r9
            long r11 = r11 | r13
            if (r2 != r0) goto L6d
            r0 = r22
            goto L6f
        L6d:
            r0 = r21
        L6f:
            int r2 = java.lang.Float.floatToRawIntBits(r0)
            long r13 = (long) r2
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            r16 = r1
            long r1 = (long) r0
            long r13 = r13 << r16
            long r0 = r1 & r9
            long r13 = r13 | r0
            r9 = r4
            U0.e r0 = Ei.N.a(r6, r7, r9, r11, r13)
            r3.<init>(r0)
            return r3
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p003a0.g
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            a0.g r5 = (p003a0.g) r5
            a0.b r1 = r5.f28628a
            a0.b r3 = r4.f28628a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            a0.b r1 = r5.f28629b
            a0.b r3 = r4.f28629b
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L22
            return r2
        L22:
            a0.b r1 = r5.f28630c
            a0.b r3 = r4.f28630c
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            a0.b r5 = r5.f28631d
            a0.b r4 = r4.f28631d
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L38
            return r2
        L38:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            a0.b r0 = r2.f28628a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            a0.b r1 = r2.f28629b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            a0.b r0 = r2.f28630c
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            a0.b r2 = r2.f28631d
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RoundedCornerShape(topStart = "
            r0.<init>(r1)
            a0.b r1 = r2.f28628a
            r0.append(r1)
            java.lang.String r1 = ", topEnd = "
            r0.append(r1)
            a0.b r1 = r2.f28629b
            r0.append(r1)
            java.lang.String r1 = ", bottomEnd = "
            r0.append(r1)
            a0.b r1 = r2.f28630c
            r0.append(r1)
            java.lang.String r1 = ", bottomStart = "
            r0.append(r1)
            a0.b r2 = r2.f28631d
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
