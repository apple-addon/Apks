package p518zd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z extends p518zd.T<java.util.UUID> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final char[] f87390c = null;

    static {
            java.lang.String r0 = "0123456789abcdef"
            char[] r0 = r0.toCharArray()
            p518zd.Z.f87390c = r0
            return
    }

    public static final void o(byte[] r2, int r3, int r4) {
            int r0 = r3 >> 24
            byte r0 = (byte) r0
            r2[r4] = r0
            int r0 = r4 + 1
            int r1 = r3 >> 16
            byte r1 = (byte) r1
            r2[r0] = r1
            int r0 = r4 + 2
            int r1 = r3 >> 8
            byte r1 = (byte) r1
            r2[r0] = r1
            int r4 = r4 + 3
            byte r3 = (byte) r3
            r2[r4] = r3
            return
    }

    public static void p(char[] r3, int r4, int r5) {
            int r0 = r4 >> 12
            r0 = r0 & 15
            char[] r1 = p518zd.Z.f87390c
            char r0 = r1[r0]
            r3[r5] = r0
            int r0 = r5 + 1
            int r2 = r4 >> 8
            r2 = r2 & 15
            char r2 = r1[r2]
            r3[r0] = r2
            int r0 = r5 + 2
            int r2 = r4 >> 4
            r2 = r2 & 15
            char r2 = r1[r2]
            r3[r0] = r2
            int r5 = r5 + 3
            r4 = r4 & 15
            char r4 = r1[r4]
            r3[r5] = r4
            return
    }

    @Override // p303od.l
    public final boolean d(java.lang.Object r5, p303od.w r6) {
            r4 = this;
            java.util.UUID r5 = (java.util.UUID) r5
            long r0 = r5.getLeastSignificantBits()
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L16
            long r4 = r5.getMostSignificantBits()
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 != 0) goto L16
            r4 = 1
            return r4
        L16:
            r4 = 0
            return r4
    }

    @Override // p303od.l
    public final void f(java.lang.Object r11, com.fasterxml.jackson.core.f r12, p303od.w r13) throws java.io.IOException {
            r10 = this;
            java.util.UUID r11 = (java.util.UUID) r11
            r12.getClass()
            boolean r10 = r12 instanceof Bd.s
            r13 = 4
            r0 = 32
            r1 = 0
            r2 = 8
            if (r10 == 0) goto L39
            if (r10 != 0) goto L39
            r10 = 16
            byte[] r3 = new byte[r10]
            long r4 = r11.getMostSignificantBits()
            long r6 = r11.getLeastSignificantBits()
            long r8 = r4 >> r0
            int r11 = (int) r8
            o(r3, r11, r1)
            int r11 = (int) r4
            o(r3, r11, r13)
            long r4 = r6 >> r0
            int r11 = (int) r4
            o(r3, r11, r2)
            int r11 = (int) r6
            r13 = 12
            o(r3, r11, r13)
            com.fasterxml.jackson.core.a r11 = com.fasterxml.jackson.core.b.f52460b
            r12.j(r11, r3, r1, r10)
            return
        L39:
            r10 = 36
            char[] r3 = new char[r10]
            long r4 = r11.getMostSignificantBits()
            long r6 = r4 >> r0
            int r6 = (int) r6
            int r7 = r6 >> 16
            p(r3, r7, r1)
            p(r3, r6, r13)
            r13 = 45
            r3[r2] = r13
            int r2 = (int) r4
            int r4 = r2 >>> 16
            r5 = 9
            p(r3, r4, r5)
            r4 = 13
            r3[r4] = r13
            r4 = 14
            p(r3, r2, r4)
            r2 = 18
            r3[r2] = r13
            long r4 = r11.getLeastSignificantBits()
            r11 = 48
            long r6 = r4 >>> r11
            int r11 = (int) r6
            r2 = 19
            p(r3, r11, r2)
            r11 = 23
            r3[r11] = r13
            long r6 = r4 >>> r0
            int r11 = (int) r6
            r13 = 24
            p(r3, r11, r13)
            int r11 = (int) r4
            int r13 = r11 >> 16
            r2 = 28
            p(r3, r13, r2)
            p(r3, r11, r0)
            r12.z0(r3, r1, r10)
            return
    }
}
