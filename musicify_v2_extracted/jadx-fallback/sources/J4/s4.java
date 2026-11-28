package J4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final J4.s4 f9000b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final java.lang.String f9001c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uf.L<J4.r4> f9002a;

    static {
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            J4.s4 r1 = new J4.s4
            r1.<init>(r0)
            J4.s4.f9000b = r1
            int r0 = C3.d0.f1720a
            r0 = 36
            r1 = 0
            java.lang.String r0 = java.lang.Integer.toString(r1, r0)
            J4.s4.f9001c = r0
            return
    }

    public s4() {
            r0 = this;
            r0 = 0
            throw r0
    }

    public s4(java.util.HashSet r1) {
            r0 = this;
            r0.<init>()
            Uf.L r1 = Uf.L.y(r1)
            r0.f9002a = r1
            return
    }

    public static J4.s4 a(android.os.Bundle r3) {
            java.lang.String r0 = J4.s4.f9001c
            java.util.ArrayList r3 = r3.getParcelableArrayList(r0)
            if (r3 != 0) goto L10
            java.lang.String r3 = "Missing commands. Creating an empty SessionCommands"
            C3.C1005x.g(r3)
            J4.s4 r3 = J4.s4.f9000b
            return r3
        L10:
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1 = 0
        L16:
            int r2 = r3.size()
            if (r1 >= r2) goto L2c
            java.lang.Object r2 = r3.get(r1)
            android.os.Bundle r2 = (android.os.Bundle) r2
            J4.r4 r2 = J4.r4.a(r2)
            r0.add(r2)
            int r1 = r1 + 1
            goto L16
        L2c:
            J4.s4 r3 = new J4.s4
            r3.<init>(r0)
            return r3
    }

    public final android.os.Bundle b() {
            r3 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            Uf.L<J4.r4> r3 = r3.f9002a
            Uf.z0 r3 = r3.r()
        L10:
            boolean r2 = r3.hasNext()
            if (r2 == 0) goto L24
            java.lang.Object r2 = r3.next()
            J4.r4 r2 = (J4.r4) r2
            android.os.Bundle r2 = r2.b()
            r1.add(r2)
            goto L10
        L24:
            java.lang.String r3 = J4.s4.f9001c
            r0.putParcelableArrayList(r3, r1)
            return r0
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof J4.s4
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            J4.s4 r2 = (J4.s4) r2
            Uf.L<J4.r4> r1 = r1.f9002a
            Uf.L<J4.r4> r2 = r2.f9002a
            boolean r1 = r1.equals(r2)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            Uf.L<J4.r4> r0 = r0.f9002a
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            int r0 = java.util.Objects.hash(r0)
            return r0
    }
}
