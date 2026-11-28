package p208jg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements p040bg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p208jg.n f61224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p040bg.k f61225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f61226c;

    public k(p208jg.n r1, p040bg.k r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f61224a = r1
            r0.f61225b = r2
            r0.f61226c = r3
            return
    }

    @Override // p040bg.a
    public final byte[] a(byte[] r7, byte[] r8) throws java.security.GeneralSecurityException {
            r6 = this;
            jg.n r0 = r6.f61224a
            byte[] r7 = r0.a(r7)
            if (r8 != 0) goto Lb
            r8 = 0
            byte[] r8 = new byte[r8]
        Lb:
            r0 = 8
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r0)
            int r2 = r8.length
            long r2 = (long) r2
            r4 = 8
            long r2 = r2 * r4
            java.nio.ByteBuffer r1 = r1.putLong(r2)
            byte[] r1 = r1.array()
            byte[] r0 = java.util.Arrays.copyOf(r1, r0)
            byte[][] r8 = new byte[][]{r8, r7, r0}
            byte[] r8 = p208jg.f.a(r8)
            bg.k r6 = r6.f61225b
            byte[] r6 = r6.b(r8)
            byte[][] r6 = new byte[][]{r7, r6}
            byte[] r6 = p208jg.f.a(r6)
            return r6
    }

    @Override // p040bg.a
    public final byte[] b(byte[] r8, byte[] r9) throws java.security.GeneralSecurityException {
            r7 = this;
            int r0 = r8.length
            int r1 = r7.f61226c
            if (r0 < r1) goto L42
            int r0 = r8.length
            int r0 = r0 - r1
            r2 = 0
            byte[] r0 = java.util.Arrays.copyOfRange(r8, r2, r0)
            int r3 = r8.length
            int r3 = r3 - r1
            int r1 = r8.length
            byte[] r8 = java.util.Arrays.copyOfRange(r8, r3, r1)
            if (r9 != 0) goto L17
            byte[] r9 = new byte[r2]
        L17:
            r1 = 8
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocate(r1)
            int r3 = r9.length
            long r3 = (long) r3
            r5 = 8
            long r3 = r3 * r5
            java.nio.ByteBuffer r2 = r2.putLong(r3)
            byte[] r2 = r2.array()
            byte[] r1 = java.util.Arrays.copyOf(r2, r1)
            byte[][] r9 = new byte[][]{r9, r0, r1}
            byte[] r9 = p208jg.f.a(r9)
            bg.k r1 = r7.f61225b
            r1.a(r8, r9)
            jg.n r7 = r7.f61224a
            byte[] r7 = r7.b(r0)
            return r7
        L42:
            java.security.GeneralSecurityException r7 = new java.security.GeneralSecurityException
            java.lang.String r8 = "ciphertext too short"
            r7.<init>(r8)
            throw r7
    }
}
