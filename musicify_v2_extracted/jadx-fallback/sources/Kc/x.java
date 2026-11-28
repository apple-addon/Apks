package Kc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x implements Ic.f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final p103ed.i<java.lang.Class<?>, byte[]> f10948j = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lc.g f10949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ic.f f10950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Ic.f f10951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10952e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10953f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.Class<?> f10954g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Ic.i f10955h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Ic.m<?> f10956i;

    static {
            ed.i r0 = new ed.i
            r1 = 50
            r0.<init>(r1)
            Kc.x.f10948j = r0
            return
    }

    public x(Lc.g r1, Ic.f r2, Ic.f r3, int r4, int r5, Ic.m r6, java.lang.Class r7, Ic.i r8) {
            r0 = this;
            r0.<init>()
            r0.f10949b = r1
            r0.f10950c = r2
            r0.f10951d = r3
            r0.f10952e = r4
            r0.f10953f = r5
            r0.f10956i = r6
            r0.f10954g = r7
            r0.f10955h = r8
            return
    }

    @Override // Ic.f
    public final void b(java.security.MessageDigest r6) {
            r5 = this;
            Lc.g r0 = r5.f10949b
            java.lang.Class<byte[]> r1 = byte[].class
            monitor-enter(r0)
            Lc.g$b r2 = r0.f11667b     // Catch: java.lang.Throwable -> L72
            java.lang.Object r3 = r2.f6668a     // Catch: java.lang.Throwable -> L72
            java.util.ArrayDeque r3 = (java.util.ArrayDeque) r3     // Catch: java.lang.Throwable -> L72
            java.lang.Object r3 = r3.poll()     // Catch: java.lang.Throwable -> L72
            Lc.i r3 = (Lc.i) r3     // Catch: java.lang.Throwable -> L72
            if (r3 != 0) goto L17
            Lc.i r3 = r2.C()     // Catch: java.lang.Throwable -> L72
        L17:
            Lc.g$a r3 = (Lc.g.a) r3     // Catch: java.lang.Throwable -> L72
            r2 = 8
            r3.f11673b = r2     // Catch: java.lang.Throwable -> L72
            r3.f11674c = r1     // Catch: java.lang.Throwable -> L72
            java.lang.Object r1 = r0.f(r3, r1)     // Catch: java.lang.Throwable -> L72
            monitor-exit(r0)
            byte[] r1 = (byte[]) r1
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.wrap(r1)
            int r3 = r5.f10952e
            java.nio.ByteBuffer r2 = r2.putInt(r3)
            int r3 = r5.f10953f
            java.nio.ByteBuffer r2 = r2.putInt(r3)
            r2.array()
            Ic.f r2 = r5.f10951d
            r2.b(r6)
            Ic.f r2 = r5.f10950c
            r2.b(r6)
            r6.update(r1)
            Ic.m<?> r2 = r5.f10956i
            if (r2 == 0) goto L4d
            r2.b(r6)
        L4d:
            Ic.i r2 = r5.f10955h
            r2.b(r6)
            ed.i<java.lang.Class<?>, byte[]> r2 = Kc.x.f10948j
            java.lang.Class<?> r5 = r5.f10954g
            java.lang.Object r3 = r2.a(r5)
            byte[] r3 = (byte[]) r3
            if (r3 != 0) goto L6b
            java.lang.String r3 = r5.getName()
            java.nio.charset.Charset r4 = Ic.f.f7587a
            byte[] r3 = r3.getBytes(r4)
            r2.d(r5, r3)
        L6b:
            r6.update(r3)
            r0.h(r1)
            return
        L72:
            r5 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L72
            throw r5
    }

    @Override // Ic.f
    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            boolean r0 = r4 instanceof Kc.x
            r1 = 0
            if (r0 == 0) goto L47
            Kc.x r4 = (Kc.x) r4
            int r0 = r4.f10953f
            int r2 = r3.f10953f
            if (r2 != r0) goto L47
            int r0 = r3.f10952e
            int r2 = r4.f10952e
            if (r0 != r2) goto L47
            Ic.m<?> r0 = r3.f10956i
            Ic.m<?> r2 = r4.f10956i
            boolean r0 = p103ed.l.b(r0, r2)
            if (r0 == 0) goto L47
            java.lang.Class<?> r0 = r3.f10954g
            java.lang.Class<?> r2 = r4.f10954g
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L47
            Ic.f r0 = r3.f10950c
            Ic.f r2 = r4.f10950c
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L47
            Ic.f r0 = r3.f10951d
            Ic.f r2 = r4.f10951d
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L47
            Ic.i r3 = r3.f10955h
            Ic.i r4 = r4.f10955h
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L47
            r3 = 1
            return r3
        L47:
            return r1
    }

    @Override // Ic.f
    public final int hashCode() {
            r2 = this;
            Ic.f r0 = r2.f10950c
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            Ic.f r1 = r2.f10951d
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            int r0 = r2.f10952e
            int r1 = r1 + r0
            int r1 = r1 * 31
            int r0 = r2.f10953f
            int r1 = r1 + r0
            Ic.m<?> r0 = r2.f10956i
            if (r0 == 0) goto L24
            int r1 = r1 * 31
            int r0 = r0.hashCode()
            int r1 = r1 + r0
        L24:
            int r1 = r1 * 31
            java.lang.Class<?> r0 = r2.f10954g
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            Ic.i r2 = r2.f10955h
            ed.b r2 = r2.f7594b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            return r2
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ResourceCacheKey{sourceKey="
            r0.<init>(r1)
            Ic.f r1 = r2.f10950c
            r0.append(r1)
            java.lang.String r1 = ", signature="
            r0.append(r1)
            Ic.f r1 = r2.f10951d
            r0.append(r1)
            java.lang.String r1 = ", width="
            r0.append(r1)
            int r1 = r2.f10952e
            r0.append(r1)
            java.lang.String r1 = ", height="
            r0.append(r1)
            int r1 = r2.f10953f
            r0.append(r1)
            java.lang.String r1 = ", decodedResourceClass="
            r0.append(r1)
            java.lang.Class<?> r1 = r2.f10954g
            r0.append(r1)
            java.lang.String r1 = ", transformation='"
            r0.append(r1)
            Ic.m<?> r1 = r2.f10956i
            r0.append(r1)
            java.lang.String r1 = "', options="
            r0.append(r1)
            Ic.i r2 = r2.f10955h
            r0.append(r2)
            r2 = 125(0x7d, float:1.75E-43)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
