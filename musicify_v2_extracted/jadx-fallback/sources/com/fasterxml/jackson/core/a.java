package com.fasterxml.jackson.core;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements java.io.Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient int[] f52452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient char[] f52453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient byte[] f52454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f52455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient boolean f52456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient char f52457f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int f52458g;

    public a(com.fasterxml.jackson.core.a r6, java.lang.String r7, int r8) {
            r5 = this;
            r5.<init>()
            r0 = 128(0x80, float:1.8E-43)
            int[] r0 = new int[r0]
            r5.f52452a = r0
            r1 = 64
            char[] r2 = new char[r1]
            r5.f52453b = r2
            byte[] r1 = new byte[r1]
            r5.f52454c = r1
            r5.f52455d = r7
            byte[] r7 = r6.f52454c
            int r3 = r7.length
            r4 = 0
            java.lang.System.arraycopy(r7, r4, r1, r4, r3)
            char[] r7 = r6.f52453b
            int r1 = r7.length
            java.lang.System.arraycopy(r7, r4, r2, r4, r1)
            int[] r6 = r6.f52452a
            int r7 = r6.length
            java.lang.System.arraycopy(r6, r4, r0, r4, r7)
            r6 = 1
            r5.f52456e = r6
            r6 = 61
            r5.f52457f = r6
            r5.f52458g = r8
            return
    }

    public a(java.lang.String r5, java.lang.String r6, boolean r7, char r8, int r9) {
            r4 = this;
            r4.<init>()
            r0 = 128(0x80, float:1.8E-43)
            int[] r0 = new int[r0]
            r4.f52452a = r0
            r1 = 64
            char[] r2 = new char[r1]
            r4.f52453b = r2
            byte[] r3 = new byte[r1]
            r4.f52454c = r3
            r4.f52455d = r5
            r4.f52456e = r7
            r4.f52457f = r8
            r4.f52458g = r9
            int r5 = r6.length()
            if (r5 != r1) goto L43
            r9 = 0
            r6.getChars(r9, r5, r2, r9)
            r6 = -1
            java.util.Arrays.fill(r0, r6)
        L29:
            if (r9 >= r5) goto L3b
            char[] r6 = r4.f52453b
            char r6 = r6[r9]
            byte[] r0 = r4.f52454c
            byte r1 = (byte) r6
            r0[r9] = r1
            int[] r0 = r4.f52452a
            r0[r6] = r9
            int r9 = r9 + 1
            goto L29
        L3b:
            if (r7 == 0) goto L42
            int[] r4 = r4.f52452a
            r5 = -2
            r4[r8] = r5
        L42:
            return
        L43:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Base64Alphabet length must be exactly 64 (was "
            java.lang.String r7 = ")"
            java.lang.String r5 = J3.C1358q.d(r5, r6, r7)
            r4.<init>(r5)
            throw r4
    }

    public final int a(byte[] r4, int r5, int r6) {
            r3 = this;
            int r0 = r6 + 1
            int r1 = r5 >> 18
            r1 = r1 & 63
            byte[] r3 = r3.f52454c
            r1 = r3[r1]
            r4[r6] = r1
            int r1 = r6 + 2
            int r2 = r5 >> 12
            r2 = r2 & 63
            r2 = r3[r2]
            r4[r0] = r2
            int r0 = r6 + 3
            int r2 = r5 >> 6
            r2 = r2 & 63
            r2 = r3[r2]
            r4[r1] = r2
            int r6 = r6 + 4
            r5 = r5 & 63
            r3 = r3[r5]
            r4[r0] = r3
            return r6
    }

    public final int b(char[] r4, int r5, int r6) {
            r3 = this;
            int r0 = r6 + 1
            int r1 = r5 >> 18
            r1 = r1 & 63
            char[] r3 = r3.f52453b
            char r1 = r3[r1]
            r4[r6] = r1
            int r1 = r6 + 2
            int r2 = r5 >> 12
            r2 = r2 & 63
            char r2 = r3[r2]
            r4[r0] = r2
            int r0 = r6 + 3
            int r2 = r5 >> 6
            r2 = r2 & 63
            char r2 = r3[r2]
            r4[r1] = r2
            int r6 = r6 + 4
            r5 = r5 & 63
            char r3 = r3[r5]
            r4[r0] = r3
            return r6
    }

    public final int c(int r5, int r6, int r7, byte[] r8) {
            r4 = this;
            int r0 = r7 + 1
            int r1 = r5 >> 18
            r1 = r1 & 63
            byte[] r2 = r4.f52454c
            r1 = r2[r1]
            r8[r7] = r1
            int r1 = r7 + 2
            int r3 = r5 >> 12
            r3 = r3 & 63
            r3 = r2[r3]
            r8[r0] = r3
            r0 = 2
            boolean r3 = r4.f52456e
            if (r3 == 0) goto L31
            char r4 = r4.f52457f
            byte r4 = (byte) r4
            int r3 = r7 + 3
            if (r6 != r0) goto L29
            int r5 = r5 >> 6
            r5 = r5 & 63
            r5 = r2[r5]
            goto L2a
        L29:
            r5 = r4
        L2a:
            r8[r1] = r5
            int r7 = r7 + 4
            r8[r3] = r4
            return r7
        L31:
            if (r6 != r0) goto L3e
            int r7 = r7 + 3
            int r4 = r5 >> 6
            r4 = r4 & 63
            r4 = r2[r4]
            r8[r1] = r4
            return r7
        L3e:
            return r1
    }

    public final int d(int r5, int r6, int r7, char[] r8) {
            r4 = this;
            int r0 = r7 + 1
            int r1 = r5 >> 18
            r1 = r1 & 63
            char[] r2 = r4.f52453b
            char r1 = r2[r1]
            r8[r7] = r1
            int r1 = r7 + 2
            int r3 = r5 >> 12
            r3 = r3 & 63
            char r3 = r2[r3]
            r8[r0] = r3
            r0 = 2
            boolean r3 = r4.f52456e
            if (r3 == 0) goto L30
            int r3 = r7 + 3
            char r4 = r4.f52457f
            if (r6 != r0) goto L28
            int r5 = r5 >> 6
            r5 = r5 & 63
            char r5 = r2[r5]
            goto L29
        L28:
            r5 = r4
        L29:
            r8[r1] = r5
            int r7 = r7 + 4
            r8[r3] = r4
            return r7
        L30:
            if (r6 != r0) goto L3d
            int r7 = r7 + 3
            int r4 = r5 >> 6
            r4 = r4 & 63
            char r4 = r2[r4]
            r8[r1] = r4
            return r7
        L3d:
            return r1
    }

    public final boolean equals(java.lang.Object r1) {
            r0 = this;
            if (r1 != r0) goto L4
            r0 = 1
            return r0
        L4:
            r0 = 0
            return r0
    }

    public final int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.f52455d
            int r0 = r0.hashCode()
            return r0
    }

    public java.lang.Object readResolve() {
            r2 = this;
            com.fasterxml.jackson.core.a r0 = com.fasterxml.jackson.core.b.f52459a
            java.lang.String r1 = r0.f52455d
            java.lang.String r2 = r2.f52455d
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto Ld
            return r0
        Ld:
            com.fasterxml.jackson.core.a r0 = com.fasterxml.jackson.core.b.f52460b
            java.lang.String r1 = r0.f52455d
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L18
            return r0
        L18:
            com.fasterxml.jackson.core.a r0 = com.fasterxml.jackson.core.b.f52461c
            java.lang.String r1 = r0.f52455d
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L23
            return r0
        L23:
            com.fasterxml.jackson.core.a r0 = com.fasterxml.jackson.core.b.f52462d
            java.lang.String r1 = r0.f52455d
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L2e
            return r0
        L2e:
            if (r2 != 0) goto L33
            java.lang.String r2 = "<null>"
            goto L39
        L33:
            java.lang.String r0 = "'"
            java.lang.String r2 = F9.j.c(r0, r2, r0)
        L39:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "No Base64Variant with name "
            java.lang.String r2 = A.b.e(r1, r2)
            r0.<init>(r2)
            throw r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.f52455d
            return r0
    }
}
