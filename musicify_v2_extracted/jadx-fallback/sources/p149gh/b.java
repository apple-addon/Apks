package p149gh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p149gh.a f58860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f58861b;

    public b(p149gh.a r4, int[] r5) {
            r3 = this;
            r3.<init>()
            int r0 = r5.length
            if (r0 == 0) goto L2f
            r3.f58860a = r4
            int r4 = r5.length
            r0 = 1
            if (r4 <= r0) goto L2c
            r1 = 0
            r2 = r5[r1]
            if (r2 != 0) goto L2c
        L11:
            if (r0 >= r4) goto L1a
            r2 = r5[r0]
            if (r2 != 0) goto L1a
            int r0 = r0 + 1
            goto L11
        L1a:
            if (r0 != r4) goto L23
            int[] r4 = new int[]{r1}
            r3.f58861b = r4
            return
        L23:
            int r4 = r4 - r0
            int[] r2 = new int[r4]
            r3.f58861b = r2
            java.lang.System.arraycopy(r5, r0, r2, r1, r4)
            return
        L2c:
            r3.f58861b = r5
            return
        L2f:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            r3.<init>()
            throw r3
    }

    public final p149gh.b a(p149gh.b r8) {
            r7 = this;
            gh.a r0 = r8.f58860a
            gh.a r1 = r7.f58860a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L44
            boolean r0 = r7.c()
            if (r0 == 0) goto L11
            return r8
        L11:
            boolean r0 = r8.c()
            if (r0 == 0) goto L18
            return r7
        L18:
            int[] r7 = r7.f58861b
            int r0 = r7.length
            int[] r8 = r8.f58861b
            int r2 = r8.length
            if (r0 <= r2) goto L21
            goto L24
        L21:
            r6 = r8
            r8 = r7
            r7 = r6
        L24:
            int r0 = r7.length
            int[] r0 = new int[r0]
            int r2 = r7.length
            int r3 = r8.length
            int r2 = r2 - r3
            r3 = 0
            java.lang.System.arraycopy(r7, r3, r0, r3, r2)
            r3 = r2
        L2f:
            int r4 = r7.length
            if (r3 >= r4) goto L3e
            int r4 = r3 - r2
            r4 = r8[r4]
            r5 = r7[r3]
            r4 = r4 ^ r5
            r0[r3] = r4
            int r3 = r3 + 1
            goto L2f
        L3e:
            gh.b r7 = new gh.b
            r7.<init>(r1, r0)
            return r7
        L44:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "GenericGFPolys do not have same GenericGF field"
            r7.<init>(r8)
            throw r7
    }

    public final int b() {
            r0 = this;
            int[] r0 = r0.f58861b
            int r0 = r0.length
            int r0 = r0 + (-1)
            return r0
    }

    public final boolean c() {
            r1 = this;
            int[] r1 = r1.f58861b
            r0 = 0
            r1 = r1[r0]
            if (r1 != 0) goto L9
            r1 = 1
            return r1
        L9:
            return r0
    }

    public final java.lang.String toString() {
            r5 = this;
            boolean r0 = r5.c()
            if (r0 == 0) goto L9
            java.lang.String r5 = "0"
            return r5
        L9:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r5.b()
            int r1 = r1 * 8
            r0.<init>(r1)
            int r1 = r5.b()
        L18:
            if (r1 < 0) goto L87
            int[] r2 = r5.f58861b
            int r3 = r2.length
            r4 = 1
            int r3 = r3 - r4
            int r3 = r3 - r1
            r2 = r2[r3]
            if (r2 == 0) goto L84
            if (r2 >= 0) goto L39
            int r3 = r5.b()
            if (r1 != r3) goto L32
            java.lang.String r3 = "-"
            r0.append(r3)
            goto L37
        L32:
            java.lang.String r3 = " - "
            r0.append(r3)
        L37:
            int r2 = -r2
            goto L44
        L39:
            int r3 = r0.length()
            if (r3 <= 0) goto L44
            java.lang.String r3 = " + "
            r0.append(r3)
        L44:
            if (r1 == 0) goto L48
            if (r2 == r4) goto L68
        L48:
            gh.a r3 = r5.f58860a
            if (r2 == 0) goto L7b
            int[] r3 = r3.f58855b
            r2 = r3[r2]
            if (r2 != 0) goto L58
            r2 = 49
            r0.append(r2)
            goto L68
        L58:
            if (r2 != r4) goto L60
            r2 = 97
            r0.append(r2)
            goto L68
        L60:
            java.lang.String r3 = "a^"
            r0.append(r3)
            r0.append(r2)
        L68:
            if (r1 == 0) goto L84
            if (r1 != r4) goto L72
            r2 = 120(0x78, float:1.68E-43)
            r0.append(r2)
            goto L84
        L72:
            java.lang.String r2 = "x^"
            r0.append(r2)
            r0.append(r1)
            goto L84
        L7b:
            r3.getClass()
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            r5.<init>()
            throw r5
        L84:
            int r1 = r1 + (-1)
            goto L18
        L87:
            java.lang.String r5 = r0.toString()
            return r5
    }
}
