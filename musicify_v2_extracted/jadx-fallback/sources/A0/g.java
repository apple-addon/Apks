package A0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements A0.e, Ve.InterfaceC2599b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f105b;

    public /* synthetic */ g(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.f104a = r1
            r0.f105b = r2
            r0.<init>()
            return
    }

    public g(p245le.b0 r1, android.app.AlertDialog r2) {
            r0 = this;
            r0.<init>()
            r0.f104a = r2
            r0.f105b = r1
            return
    }

    @Override // Ve.InterfaceC2599b
    public java.lang.Object c(Ve.k r4) {
            r3 = this;
            java.lang.Object r0 = r3.f104a
            ie.c r0 = (p186ie.C5065c) r0
            r0.getClass()
            boolean r1 = r4.o()
            if (r1 != 0) goto Le
            return r4
        Le:
            java.lang.Object r1 = r4.k()
            android.os.Bundle r1 = (android.os.Bundle) r1
            if (r1 == 0) goto L2f
            java.lang.String r2 = "google.messenger"
            boolean r1 = r1.containsKey(r2)
            if (r1 == 0) goto L2f
            java.lang.Object r3 = r3.f105b
            android.os.Bundle r3 = (android.os.Bundle) r3
            Ve.F r3 = r0.a(r3)
            ie.C r4 = p186ie.C.f59786a
            ie.B r0 = p186ie.B.f59785a
            Ve.k r3 = r3.q(r4, r0)
            return r3
        L2f:
            return r4
    }

    @Override // A0.e
    public java.util.List d(java.lang.Integer r4) {
            r3 = this;
            java.lang.Object r0 = r3.f104a
            A0.e r0 = (A0.e) r0
            r1 = 0
            java.util.List r0 = r0.d(r1)
            java.lang.Object r3 = r3.f105b
            z0.o1 r3 = (p506z0.o1) r3
            int r1 = r3.f86107v
            if (r1 >= 0) goto L12
            return r0
        L12:
            int[] r2 = r3.f86088b
            int r2 = r3.G(r1, r2)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.util.List r3 = N0.c.a(r3, r4, r1, r2)
            java.util.Collection r3 = (java.util.Collection) r3
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r3 = p042bi.v.u0(r0, r3)
            return r3
    }
}
