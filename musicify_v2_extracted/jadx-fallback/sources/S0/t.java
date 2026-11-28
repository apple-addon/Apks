package S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t implements V0.I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public F.H<Y0.e> f18952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public V0.I f18953b;

    @Override // V0.I
    public final void a(Y0.e r1) {
            r0 = this;
            V0.I r0 = r0.f18953b
            if (r0 == 0) goto L7
            r0.a(r1)
        L7:
            return
    }

    @Override // V0.I
    public final p004a1.k b() {
            r1 = this;
            V0.I r1 = r1.f18953b
            if (r1 == 0) goto L5
            goto La
        L5:
            java.lang.String r0 = "GraphicsContext not provided"
            p234l1.a.b(r0)
        La:
            a1.k r1 = r1.b()
            return r1
    }

    @Override // V0.I
    public final Y0.e c() {
            r3 = this;
            V0.I r0 = r3.f18953b
            if (r0 == 0) goto L5
            goto La
        L5:
            java.lang.String r1 = "GraphicsContext not provided"
            p234l1.a.b(r1)
        La:
            Y0.e r0 = r0.c()
            F.H<Y0.e> r1 = r3.f18952a
            if (r1 != 0) goto L20
            java.lang.Object[] r1 = F.Q.f3529a
            F.H r1 = new F.H
            r2 = 1
            r1.<init>(r2)
            r1.g(r0)
            r3.f18952a = r1
            return r0
        L20:
            r1.g(r0)
            return r0
    }

    public final void d() {
            r5 = this;
            F.H<Y0.e> r0 = r5.f18952a
            if (r0 == 0) goto L18
            java.lang.Object[] r1 = r0.f3526a
            int r2 = r0.f3527b
            r3 = 0
        L9:
            if (r3 >= r2) goto L15
            r4 = r1[r3]
            Y0.e r4 = (Y0.e) r4
            r5.a(r4)
            int r3 = r3 + 1
            goto L9
        L15:
            r0.j()
        L18:
            return
    }
}
