package p509z3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z3.z.a[] f87227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f87228b;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        default void a(z3.y.a r1) {
                r0 = this;
                return
        }

        default byte[] getWrappedMetadataBytes() {
                r0 = this;
                r0 = 0
                return r0
        }

        default p509z3.r getWrappedMetadataFormat() {
                r0 = this;
                r0 = 0
                return r0
        }
    }

    public z() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public z(long r1, z3.z.a... r3) {
            r0 = this;
            r0.<init>()
            r0.f87228b = r1
            r0.f87227a = r3
            return
    }

    public z(java.util.List<? extends z3.z.a> r2) {
            r1 = this;
            r0 = 0
            z3.z$a[] r0 = new z3.z.a[r0]
            java.lang.Object[] r2 = r2.toArray(r0)
            z3.z$a[] r2 = (z3.z.a[]) r2
            r1.<init>(r2)
            return
    }

    public z(z3.z.a... r3) {
            r2 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.<init>(r0, r3)
            return
    }

    public final p509z3.z a(z3.z.a... r6) {
            r5 = this;
            int r0 = r6.length
            if (r0 != 0) goto L4
            return r5
        L4:
            z3.z r0 = new z3.z
            int r1 = C3.d0.f1720a
            z3.z$a[] r1 = r5.f87227a
            int r2 = r1.length
            int r3 = r6.length
            int r2 = r2 + r3
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r1, r2)
            int r1 = r1.length
            int r3 = r6.length
            r4 = 0
            java.lang.System.arraycopy(r6, r4, r2, r1, r3)
            z3.z$a[] r2 = (z3.z.a[]) r2
            long r5 = r5.f87228b
            r0.<init>(r5, r2)
            return r0
    }

    public final p509z3.z b(p509z3.z r1) {
            r0 = this;
            if (r1 != 0) goto L3
            return r0
        L3:
            z3.z$a[] r1 = r1.f87227a
            z3.z r0 = r0.a(r1)
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L25
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<z3.z> r3 = p509z3.z.class
            if (r3 == r2) goto L10
            goto L25
        L10:
            z3.z r5 = (p509z3.z) r5
            z3.z$a[] r2 = r4.f87227a
            z3.z$a[] r3 = r5.f87227a
            boolean r2 = java.util.Arrays.equals(r2, r3)
            if (r2 == 0) goto L25
            long r2 = r4.f87228b
            long r4 = r5.f87228b
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 != 0) goto L25
            return r0
        L25:
            return r1
    }

    public final int hashCode() {
            r3 = this;
            z3.z$a[] r0 = r3.f87227a
            int r0 = java.util.Arrays.hashCode(r0)
            int r0 = r0 * 31
            long r1 = r3.f87228b
            int r3 = Yf.c.b(r1)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "entries="
            r0.<init>(r1)
            z3.z$a[] r1 = r5.f87227a
            java.lang.String r1 = java.util.Arrays.toString(r1)
            r0.append(r1)
            r1 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            long r3 = r5.f87228b
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r5 != 0) goto L1e
            java.lang.String r5 = ""
            goto L2c
        L1e:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r1 = ", presentationTimeUs="
            r5.<init>(r1)
            r5.append(r3)
            java.lang.String r5 = r5.toString()
        L2c:
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            return r5
    }
}
