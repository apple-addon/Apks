package p060ce;

/* JADX INFO: renamed from: ce.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC3209i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p146ge.C4993b f37269b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p060ce.D f37270a;

    static {
            ge.b r0 = new ge.b
            r1 = 0
            java.lang.String r2 = "Session"
            r0.<init>(r2, r1)
            p060ce.AbstractC3209i.f37269b = r0
            return
    }

    public AbstractC3209i(android.content.Context r2, java.lang.String r3, java.lang.String r4) {
            r1 = this;
            r1.<init>()
            ce.J r0 = new ce.J
            r0.<init>(r1)
            com.google.android.gms.internal.cast.L r2 = com.google.android.gms.internal.cast.G.a(r2)     // Catch: java.lang.Throwable -> L11
            ce.D r2 = r2.R(r3, r4, r0)     // Catch: java.lang.Throwable -> L11
            goto L25
        L11:
            java.lang.Class<com.google.android.gms.internal.cast.L> r2 = com.google.android.gms.internal.cast.L.class
            java.lang.String r2 = r2.getSimpleName()
            java.lang.String r3 = "newSessionImpl"
            java.lang.Object[] r2 = new java.lang.Object[]{r3, r2}
            java.lang.String r3 = "Unable to call %s on %s."
            ge.b r4 = com.google.android.gms.internal.cast.G.f52907a
            r4.b(r3, r2)
            r2 = 0
        L25:
            r1.f37270a = r2
            return
    }

    public abstract void a(boolean r1);

    public long b() {
            r2 = this;
            java.lang.String r2 = "Must be called from the main thread."
            p283ne.C5538m.d(r2)
            r0 = 0
            return r0
    }

    public final boolean c() {
            r3 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            r0 = 0
            ce.D r3 = r3.f37270a
            if (r3 == 0) goto L22
            boolean r3 = r3.i()     // Catch: android.os.RemoteException -> Lf
            return r3
        Lf:
            java.lang.Class<ce.D> r3 = p060ce.D.class
            java.lang.String r3 = r3.getSimpleName()
            java.lang.String r1 = "isConnected"
            java.lang.Object[] r3 = new java.lang.Object[]{r1, r3}
            java.lang.String r1 = "Unable to call %s on %s."
            ge.b r2 = p060ce.AbstractC3209i.f37269b
            r2.b(r1, r3)
        L22:
            return r0
    }

    public void d(android.os.Bundle r1) {
            r0 = this;
            return
    }

    public void e(android.os.Bundle r1) {
            r0 = this;
            return
    }

    public abstract void f(android.os.Bundle r1);

    public abstract void g(android.os.Bundle r1);

    public void h(android.os.Bundle r1) {
            r0 = this;
            return
    }

    public final int i() {
            r2 = this;
            java.lang.String r0 = "Must be called from the main thread."
            p283ne.C5538m.d(r0)
            ce.D r2 = r2.f37270a
            if (r2 == 0) goto L2a
            int r0 = r2.d()     // Catch: android.os.RemoteException -> L17
            r1 = 211100000(0xc952160, float:2.2977172E-31)
            if (r0 < r1) goto L2a
            int r2 = r2.z()     // Catch: android.os.RemoteException -> L17
            return r2
        L17:
            java.lang.Class<ce.D> r2 = p060ce.D.class
            java.lang.String r2 = r2.getSimpleName()
            java.lang.String r0 = "getSessionStartType"
            java.lang.Object[] r2 = new java.lang.Object[]{r0, r2}
            java.lang.String r0 = "Unable to call %s on %s."
            ge.b r1 = p060ce.AbstractC3209i.f37269b
            r1.b(r0, r2)
        L2a:
            r2 = 0
            return r2
    }
}
