package V1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends V1.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public V1.g[] f23351f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public V1.g[] f23352g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f23353h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public V1.f.b f23354i;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements java.util.Comparator<V1.g> {
        @Override // java.util.Comparator
        public final int compare(V1.g r1, V1.g r2) {
                r0 = this;
                V1.g r1 = (V1.g) r1
                V1.g r2 = (V1.g) r2
                int r0 = r1.f23358b
                int r1 = r2.f23358b
                int r0 = r0 - r1
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public V1.g f23355a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ V1.f f23356b;

        public b(V1.f r1) {
                r0 = this;
                r0.<init>()
                r0.f23356b = r1
                return
        }

        public final java.lang.String toString() {
                r3 = this;
                V1.g r0 = r3.f23355a
                java.lang.String r1 = "[ "
                if (r0 == 0) goto L24
                r0 = 0
            L7:
                r2 = 9
                if (r0 >= r2) goto L24
                java.lang.StringBuilder r1 = G3.f.c(r1)
                V1.g r2 = r3.f23355a
                float[] r2 = r2.f23364h
                r2 = r2[r0]
                r1.append(r2)
                java.lang.String r2 = " "
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                int r0 = r0 + 1
                goto L7
            L24:
                java.lang.String r0 = "] "
                java.lang.StringBuilder r0 = A.e.e(r1, r0)
                V1.g r3 = r3.f23355a
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                return r3
        }
    }

    @Override // V1.b, V1.d.a
    public final V1.g a(boolean[] r10) {
            r9 = this;
            r0 = -1
            r1 = 0
            r2 = r0
        L3:
            int r3 = r9.f23353h
            if (r1 >= r3) goto L4d
            V1.g[] r3 = r9.f23351f
            r4 = r3[r1]
            int r5 = r4.f23358b
            boolean r5 = r10[r5]
            if (r5 == 0) goto L12
            goto L4a
        L12:
            V1.f$b r5 = r9.f23354i
            r5.f23355a = r4
            r4 = 8
            if (r2 != r0) goto L30
        L1a:
            if (r4 < 0) goto L4a
            V1.g r3 = r5.f23355a
            float[] r3 = r3.f23364h
            r3 = r3[r4]
            r6 = 0
            int r7 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r7 <= 0) goto L28
            goto L4a
        L28:
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 >= 0) goto L2d
            goto L49
        L2d:
            int r4 = r4 + (-1)
            goto L1a
        L30:
            r3 = r3[r2]
        L32:
            if (r4 < 0) goto L4a
            float[] r6 = r3.f23364h
            r6 = r6[r4]
            V1.g r7 = r5.f23355a
            float[] r7 = r7.f23364h
            r7 = r7[r4]
            int r8 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            if (r8 != 0) goto L45
            int r4 = r4 + (-1)
            goto L32
        L45:
            int r3 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            if (r3 >= 0) goto L4a
        L49:
            r2 = r1
        L4a:
            int r1 = r1 + 1
            goto L3
        L4d:
            if (r2 != r0) goto L51
            r9 = 0
            return r9
        L51:
            V1.g[] r9 = r9.f23351f
            r9 = r9[r2]
            return r9
    }

    @Override // V1.b
    public final boolean e() {
            r0 = this;
            int r0 = r0.f23353h
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    @Override // V1.b
    public final void i(V1.d r19, V1.b r20, boolean r21) {
            r18 = this;
            r0 = r18
            r1 = r20
            V1.g r2 = r1.f23325a
            if (r2 != 0) goto L9
            return
        L9:
            V1.b$a r3 = r1.f23328d
            int r4 = r3.e()
            r6 = 0
        L10:
            if (r6 >= r4) goto L8a
            V1.g r7 = r3.a(r6)
            float r8 = r3.g(r6)
            V1.f$b r9 = r0.f23354i
            r9.f23355a = r7
            boolean r10 = r7.f23357a
            float[] r11 = r2.f23364h
            r12 = 953267991(0x38d1b717, float:1.0E-4)
            r13 = 9
            r14 = 0
            if (r10 == 0) goto L59
            r7 = 1
            r10 = 0
        L2c:
            if (r10 >= r13) goto L4f
            V1.g r15 = r9.f23355a
            float[] r15 = r15.f23364h
            r16 = r15[r10]
            r17 = r11[r10]
            float r17 = r17 * r8
            float r17 = r17 + r16
            r15[r10] = r17
            float r15 = java.lang.Math.abs(r17)
            int r15 = (r15 > r12 ? 1 : (r15 == r12 ? 0 : -1))
            if (r15 >= 0) goto L4b
            V1.g r15 = r9.f23355a
            float[] r15 = r15.f23364h
            r15[r10] = r14
            goto L4c
        L4b:
            r7 = 0
        L4c:
            int r10 = r10 + 1
            goto L2c
        L4f:
            if (r7 == 0) goto L7f
            V1.g r7 = r9.f23355a
            V1.f r9 = r9.f23356b
            r9.k(r7)
            goto L7f
        L59:
            r10 = 0
        L5a:
            if (r10 >= r13) goto L7c
            r15 = r11[r10]
            int r16 = (r15 > r14 ? 1 : (r15 == r14 ? 0 : -1))
            if (r16 == 0) goto L73
            float r15 = r15 * r8
            float r16 = java.lang.Math.abs(r15)
            int r16 = (r16 > r12 ? 1 : (r16 == r12 ? 0 : -1))
            if (r16 >= 0) goto L6c
            r15 = r14
        L6c:
            V1.g r5 = r9.f23355a
            float[] r5 = r5.f23364h
            r5[r10] = r15
            goto L79
        L73:
            V1.g r5 = r9.f23355a
            float[] r5 = r5.f23364h
            r5[r10] = r14
        L79:
            int r10 = r10 + 1
            goto L5a
        L7c:
            r0.j(r7)
        L7f:
            float r5 = r0.f23326b
            float r7 = r1.f23326b
            float r7 = r7 * r8
            float r7 = r7 + r5
            r0.f23326b = r7
            int r6 = r6 + 1
            goto L10
        L8a:
            r0.k(r2)
            return
    }

    public final void j(V1.g r6) {
            r5 = this;
            int r0 = r5.f23353h
            r1 = 1
            int r0 = r0 + r1
            V1.g[] r2 = r5.f23351f
            int r3 = r2.length
            if (r0 <= r3) goto L1f
            int r0 = r2.length
            int r0 = r0 * 2
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r2, r0)
            V1.g[] r0 = (V1.g[]) r0
            r5.f23351f = r0
            int r2 = r0.length
            int r2 = r2 * 2
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r2)
            V1.g[] r0 = (V1.g[]) r0
            r5.f23352g = r0
        L1f:
            V1.g[] r0 = r5.f23351f
            int r2 = r5.f23353h
            r0[r2] = r6
            int r3 = r2 + 1
            r5.f23353h = r3
            if (r3 <= r1) goto L5d
            r0 = r0[r2]
            int r0 = r0.f23358b
            int r2 = r6.f23358b
            if (r0 <= r2) goto L5d
            r0 = 0
            r2 = r0
        L35:
            int r3 = r5.f23353h
            if (r2 >= r3) goto L44
            V1.g[] r3 = r5.f23352g
            V1.g[] r4 = r5.f23351f
            r4 = r4[r2]
            r3[r2] = r4
            int r2 = r2 + 1
            goto L35
        L44:
            V1.g[] r2 = r5.f23352g
            V1.f$a r4 = new V1.f$a
            r4.<init>()
            java.util.Arrays.sort(r2, r0, r3, r4)
        L4e:
            int r2 = r5.f23353h
            if (r0 >= r2) goto L5d
            V1.g[] r2 = r5.f23351f
            V1.g[] r3 = r5.f23352g
            r3 = r3[r0]
            r2[r0] = r3
            int r0 = r0 + 1
            goto L4e
        L5d:
            r6.f23357a = r1
            r6.a(r5)
            return
    }

    public final void k(V1.g r6) {
            r5 = this;
            r0 = 0
            r1 = r0
        L2:
            int r2 = r5.f23353h
            if (r1 >= r2) goto L26
            V1.g[] r2 = r5.f23351f
            r2 = r2[r1]
            if (r2 != r6) goto L23
        Lc:
            int r2 = r5.f23353h
            int r3 = r2 + (-1)
            if (r1 >= r3) goto L1c
            V1.g[] r2 = r5.f23351f
            int r3 = r1 + 1
            r4 = r2[r3]
            r2[r1] = r4
            r1 = r3
            goto Lc
        L1c:
            int r2 = r2 + (-1)
            r5.f23353h = r2
            r6.f23357a = r0
            return
        L23:
            int r1 = r1 + 1
            goto L2
        L26:
            return
    }

    @Override // V1.b
    public final java.lang.String toString() {
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = " goal -> ("
            r0.<init>(r1)
            float r1 = r4.f23326b
            r0.append(r1)
            java.lang.String r1 = ") : "
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 0
        L16:
            int r2 = r4.f23353h
            if (r1 >= r2) goto L39
            V1.g[] r2 = r4.f23351f
            r2 = r2[r1]
            V1.f$b r3 = r4.f23354i
            r3.f23355a = r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            r2.append(r3)
            java.lang.String r0 = " "
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            int r1 = r1 + 1
            goto L16
        L39:
            return r0
    }
}
