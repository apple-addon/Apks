package p206je;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class u extends Ie.i implements p283ne.k0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f61169g = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f61170f;

    public u(byte[] r3) {
            r2 = this;
            java.lang.String r0 = "com.google.android.gms.common.internal.ICertData"
            r2.<init>(r0)
            int r0 = r3.length
            r1 = 25
            if (r0 != r1) goto Lc
            r0 = 1
            goto Ld
        Lc:
            r0 = 0
        Ld:
            p283ne.C5538m.b(r0)
            int r3 = java.util.Arrays.hashCode(r3)
            r2.f61170f = r3
            return
    }

    public static byte[] j1(java.lang.String r1) {
            java.lang.String r0 = "ISO-8859-1"
            byte[] r1 = r1.getBytes(r0)     // Catch: java.io.UnsupportedEncodingException -> L7
            return r1
        L7:
            r1 = move-exception
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>(r1)
            throw r0
    }

    public abstract byte[] A();

    @Override // p283ne.k0
    public final int d() {
            r0 = this;
            int r0 = r0.f61170f
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            boolean r0 = r3 instanceof p283ne.k0
            if (r0 != 0) goto L5
            goto L25
        L5:
            ne.k0 r3 = (p283ne.k0) r3     // Catch: android.os.RemoteException -> L25
            int r0 = r3.d()     // Catch: android.os.RemoteException -> L25
            int r1 = r2.f61170f     // Catch: android.os.RemoteException -> L25
            if (r0 == r1) goto L10
            goto L25
        L10:
            ve.a r3 = r3.f()     // Catch: android.os.RemoteException -> L25
            if (r3 == 0) goto L25
            java.lang.Object r3 = p441ve.b.j1(r3)     // Catch: android.os.RemoteException -> L25
            byte[] r3 = (byte[]) r3     // Catch: android.os.RemoteException -> L25
            byte[] r2 = r2.A()     // Catch: android.os.RemoteException -> L25
            boolean r2 = java.util.Arrays.equals(r2, r3)     // Catch: android.os.RemoteException -> L25
            return r2
        L25:
            r2 = 0
            return r2
    }

    @Override // p283ne.k0
    public final p441ve.a f() {
            r1 = this;
            byte[] r1 = r1.A()
            ve.b r0 = new ve.b
            r0.<init>(r1)
            return r0
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f61170f
            return r0
    }

    @Override // Ie.i
    public final boolean s(int r2, android.os.Parcel r3, android.os.Parcel r4) throws android.os.RemoteException {
            r1 = this;
            r3 = 1
            if (r2 == r3) goto L11
            r0 = 2
            if (r2 == r0) goto L8
            r1 = 0
            return r1
        L8:
            r4.writeNoException()
            int r1 = r1.f61170f
            r4.writeInt(r1)
            return r3
        L11:
            ve.a r1 = r1.f()
            r4.writeNoException()
            Ie.j.b(r4, r1)
            return r3
    }
}
