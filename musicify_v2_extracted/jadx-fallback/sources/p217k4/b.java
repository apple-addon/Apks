package p217k4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends p082de.AbstractC4927f {
    public static p217k4.a h1(C3.K r8) {
            java.lang.String r1 = r8.v()
            r1.getClass()
            java.lang.String r2 = r8.v()
            r2.getClass()
            long r3 = r8.u()
            long r5 = r8.u()
            byte[] r0 = r8.f1638a
            int r7 = r8.f1639b
            int r8 = r8.f1640c
            byte[] r7 = java.util.Arrays.copyOfRange(r0, r7, r8)
            k4.a r0 = new k4.a
            r0.<init>(r1, r2, r3, r5, r7)
            return r0
    }

    @Override // p082de.AbstractC4927f
    public final p509z3.z K0(p176i4.a r2, java.nio.ByteBuffer r3) {
            r1 = this;
            z3.z r1 = new z3.z
            C3.K r2 = new C3.K
            byte[] r0 = r3.array()
            int r3 = r3.limit()
            r2.<init>(r0, r3)
            k4.a r2 = h1(r2)
            r3 = 1
            z3.z$a[] r3 = new z3.z.a[r3]
            r0 = 0
            r3[r0] = r2
            r1.<init>(r3)
            return r1
    }
}
