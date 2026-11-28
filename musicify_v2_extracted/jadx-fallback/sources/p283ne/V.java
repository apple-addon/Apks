package p283ne;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V extends p283ne.H {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.os.IBinder f65928g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p283ne.AbstractC5527b f65929h;

    public V(p283ne.AbstractC5527b r1, int r2, android.os.IBinder r3, android.os.Bundle r4) {
            r0 = this;
            java.util.Objects.requireNonNull(r1)
            r0.f65929h = r1
            r0.<init>(r1, r2, r4)
            r0.f65928g = r3
            return
    }

    @Override // p283ne.H
    public final boolean b() {
            r4 = this;
            android.os.IBinder r0 = r4.f65928g
            r1 = 0
            p283ne.C5538m.h(r0)     // Catch: android.os.RemoteException -> L57
            r2 = r0
            android.os.IBinder r2 = (android.os.IBinder) r2     // Catch: android.os.RemoteException -> L57
            java.lang.String r2 = r2.getInterfaceDescriptor()     // Catch: android.os.RemoteException -> L57
            ne.b r4 = r4.f65929h
            java.lang.String r3 = r4.A()
            boolean r3 = r3.equals(r2)
            if (r3 != 0) goto L32
            java.lang.String r4 = r4.A()
            int r4 = r4.length()
            java.lang.String r0 = java.lang.String.valueOf(r2)
            int r4 = r4 + 34
            int r0 = r0.length()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            int r4 = r4 + r0
            r2.<init>(r4)
            return r1
        L32:
            android.os.IInterface r0 = r4.s(r0)
            if (r0 == 0) goto L57
            r2 = 2
            r3 = 4
            boolean r2 = r4.G(r2, r3, r0)
            if (r2 != 0) goto L47
            r2 = 3
            boolean r0 = r4.G(r2, r3, r0)
            if (r0 == 0) goto L57
        L47:
            r0 = 0
            r4.f65945X = r0
            android.os.Bundle r0 = r4.w()
            ne.b$a r4 = r4.f65939M
            if (r4 == 0) goto L55
            r4.a(r0)
        L55:
            r4 = 1
            return r4
        L57:
            return r1
    }

    @Override // p283ne.H
    public final void c(p206je.C5155b r2) {
            r1 = this;
            ne.b r1 = r1.f65929h
            ne.b$b r0 = r1.f65940Q
            if (r0 == 0) goto L9
            r0.s(r2)
        L9:
            r1.D(r2)
            return
    }
}
