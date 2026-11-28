package J3;

/* JADX INFO: renamed from: J3.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1350m implements C3.C1004w.a, Tf.e, Dh.e, p311p0.E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7966a;

    public /* synthetic */ C1350m(int r1) {
            r0 = this;
            r0.f7966a = r1
            r0.<init>()
            return
    }

    public /* synthetic */ C1350m(J3.InterfaceC1328b.a r1) {
            r0 = this;
            r1 = 0
            r0.f7966a = r1
            r0.<init>()
            return
    }

    @Override // Dh.e
    public void accept(java.lang.Object r1) {
            r0 = this;
            com.apple.android.medialibrary.results.j r1 = (com.apple.android.medialibrary.results.j) r1
            com.apple.android.music.pushnotifications.controllers.PushNotificationsService.c(r1)
            return
    }

    @Override // Tf.e
    public java.lang.Object apply(java.lang.Object r3) {
            r2 = this;
            int r2 = r2.f7966a
            switch(r2) {
                case 1: goto L37;
                default: goto L5;
            }
        L5:
            R3.T r3 = (R3.T) r3
            r3.getClass()
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            Uf.l0 r3 = r3.f16697b
            int r1 = r3.f22822d
            r0.<init>(r1)
            r1 = 0
            Uf.E$b r3 = r3.B(r1)
        L1d:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L31
            java.lang.Object r1 = r3.next()
            z3.N r1 = (p509z3.N) r1
            android.os.Bundle r1 = r1.d()
            r0.add(r1)
            goto L1d
        L31:
            java.lang.String r3 = R3.T.f16695e
            r2.putParcelableArrayList(r3, r0)
            return r2
        L37:
            w4.c r3 = (p450w4.c) r3
            long r2 = r3.f80212c
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            return r2
    }

    @Override // p311p0.E
    public p311p0.D c(p311p0.d0 r1) {
            r0 = this;
            p0.E$a$b r0 = p0.E.a.b.f67509a
            p0.D r0 = p311p0.H.a(r1, r0)
            return r0
    }

    @Override // C3.C1004w.a
    public void invoke(java.lang.Object r1) {
            r0 = this;
            J3.b r1 = (J3.InterfaceC1328b) r1
            r1.getClass()
            return
    }
}
