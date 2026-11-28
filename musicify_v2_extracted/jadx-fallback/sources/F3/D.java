package F3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D extends F3.AbstractC1119b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f3713f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.net.DatagramPacket f3714g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.net.Uri f3715h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public java.net.DatagramSocket f3716i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.net.MulticastSocket f3717j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public java.net.InetAddress f3718k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3719m;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends F3.k {
    }

    public D() {
            r4 = this;
            r0 = 1
            r4.<init>(r0)
            r0 = 8000(0x1f40, float:1.121E-41)
            r4.f3712e = r0
            r0 = 2000(0x7d0, float:2.803E-42)
            byte[] r1 = new byte[r0]
            r4.f3713f = r1
            java.net.DatagramPacket r2 = new java.net.DatagramPacket
            r3 = 0
            r2.<init>(r1, r3, r0)
            r4.f3714g = r2
            return
    }

    @Override // F3.f
    public final long b(F3.n r4) throws F3.D.a {
            r3 = this;
            android.net.Uri r0 = r4.f3759a
            r3.f3715h = r0
            java.lang.String r0 = r0.getHost()
            r0.getClass()
            android.net.Uri r1 = r3.f3715h
            int r1 = r1.getPort()
            r3.e(r4)
            java.net.InetAddress r0 = java.net.InetAddress.getByName(r0)     // Catch: java.io.IOException -> L51 java.lang.SecurityException -> L5a
            r3.f3718k = r0     // Catch: java.io.IOException -> L51 java.lang.SecurityException -> L5a
            java.net.InetSocketAddress r0 = new java.net.InetSocketAddress     // Catch: java.io.IOException -> L51 java.lang.SecurityException -> L5a
            java.net.InetAddress r2 = r3.f3718k     // Catch: java.io.IOException -> L51 java.lang.SecurityException -> L5a
            r0.<init>(r2, r1)     // Catch: java.io.IOException -> L51 java.lang.SecurityException -> L5a
            java.net.InetAddress r1 = r3.f3718k     // Catch: java.io.IOException -> L51 java.lang.SecurityException -> L5a
            boolean r1 = r1.isMulticastAddress()     // Catch: java.io.IOException -> L51 java.lang.SecurityException -> L5a
            if (r1 == 0) goto L3a
            java.net.MulticastSocket r1 = new java.net.MulticastSocket     // Catch: java.io.IOException -> L51 java.lang.SecurityException -> L5a
            r1.<init>(r0)     // Catch: java.io.IOException -> L51 java.lang.SecurityException -> L5a
            r3.f3717j = r1     // Catch: java.io.IOException -> L51 java.lang.SecurityException -> L5a
            java.net.InetAddress r0 = r3.f3718k     // Catch: java.io.IOException -> L51 java.lang.SecurityException -> L5a
            r1.joinGroup(r0)     // Catch: java.io.IOException -> L51 java.lang.SecurityException -> L5a
            java.net.MulticastSocket r0 = r3.f3717j     // Catch: java.io.IOException -> L51 java.lang.SecurityException -> L5a
            r3.f3716i = r0     // Catch: java.io.IOException -> L51 java.lang.SecurityException -> L5a
            goto L41
        L3a:
            java.net.DatagramSocket r1 = new java.net.DatagramSocket     // Catch: java.io.IOException -> L51 java.lang.SecurityException -> L5a
            r1.<init>(r0)     // Catch: java.io.IOException -> L51 java.lang.SecurityException -> L5a
            r3.f3716i = r1     // Catch: java.io.IOException -> L51 java.lang.SecurityException -> L5a
        L41:
            java.net.DatagramSocket r0 = r3.f3716i     // Catch: java.io.IOException -> L51 java.lang.SecurityException -> L5a
            int r1 = r3.f3712e     // Catch: java.io.IOException -> L51 java.lang.SecurityException -> L5a
            r0.setSoTimeout(r1)     // Catch: java.io.IOException -> L51 java.lang.SecurityException -> L5a
            r0 = 1
            r3.l = r0
            r3.f(r4)
            r3 = -1
            return r3
        L51:
            r3 = move-exception
            F3.D$a r4 = new F3.D$a
            r0 = 2001(0x7d1, float:2.804E-42)
            r4.<init>(r0, r3)
            throw r4
        L5a:
            r3 = move-exception
            F3.D$a r4 = new F3.D$a
            r0 = 2006(0x7d6, float:2.811E-42)
            r4.<init>(r0, r3)
            throw r4
    }

    @Override // F3.f
    public final void close() {
            r3 = this;
            r0 = 0
            r3.f3715h = r0
            java.net.MulticastSocket r1 = r3.f3717j
            if (r1 == 0) goto L11
            java.net.InetAddress r2 = r3.f3718k     // Catch: java.io.IOException -> Lf
            r2.getClass()     // Catch: java.io.IOException -> Lf
            r1.leaveGroup(r2)     // Catch: java.io.IOException -> Lf
        Lf:
            r3.f3717j = r0
        L11:
            java.net.DatagramSocket r1 = r3.f3716i
            if (r1 == 0) goto L1a
            r1.close()
            r3.f3716i = r0
        L1a:
            r3.f3718k = r0
            r0 = 0
            r3.f3719m = r0
            boolean r1 = r3.l
            if (r1 == 0) goto L28
            r3.l = r0
            r3.d()
        L28:
            return
    }

    @Override // F3.f
    public final android.net.Uri getUri() {
            r0 = this;
            android.net.Uri r0 = r0.f3715h
            return r0
    }

    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] r3, int r4, int r5) throws F3.D.a {
            r2 = this;
            if (r5 != 0) goto L4
            r2 = 0
            return r2
        L4:
            int r0 = r2.f3719m
            java.net.DatagramPacket r1 = r2.f3714g
            if (r0 != 0) goto L2e
            java.net.DatagramSocket r0 = r2.f3716i     // Catch: java.io.IOException -> L1c java.net.SocketTimeoutException -> L25
            r0.getClass()     // Catch: java.io.IOException -> L1c java.net.SocketTimeoutException -> L25
            r0.receive(r1)     // Catch: java.io.IOException -> L1c java.net.SocketTimeoutException -> L25
            int r0 = r1.getLength()
            r2.f3719m = r0
            r2.c(r0)
            goto L2e
        L1c:
            r2 = move-exception
            F3.D$a r3 = new F3.D$a
            r4 = 2001(0x7d1, float:2.804E-42)
            r3.<init>(r4, r2)
            throw r3
        L25:
            r2 = move-exception
            F3.D$a r3 = new F3.D$a
            r4 = 2002(0x7d2, float:2.805E-42)
            r3.<init>(r4, r2)
            throw r3
        L2e:
            int r0 = r1.getLength()
            int r1 = r2.f3719m
            int r0 = r0 - r1
            int r5 = java.lang.Math.min(r1, r5)
            byte[] r1 = r2.f3713f
            java.lang.System.arraycopy(r1, r0, r3, r4, r5)
            int r3 = r2.f3719m
            int r3 = r3 - r5
            r2.f3719m = r3
            return r5
    }
}
