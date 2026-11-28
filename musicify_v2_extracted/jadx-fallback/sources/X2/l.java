package X2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends X2.q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public X2.s f25521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f25522e;

    public l() {
            r1 = this;
            r1.<init>()
            X2.s$a r0 = X2.s.a.f25535a
            r1.f25521d = r0
            r0 = 1
            r1.f25522e = r0
            return
    }

    @Override // X2.k
    public final X2.s a() {
            r0 = this;
            X2.s r0 = r0.f25521d
            return r0
    }

    @Override // X2.k
    public final X2.k b() {
            r2 = this;
            X2.l r0 = new X2.l
            r0.<init>()
            X2.s r1 = r2.f25521d
            r0.f25521d = r1
            java.lang.String r1 = r2.f25532a
            r0.f25532a = r1
            l3.f r1 = r2.f25533b
            r0.f25533b = r1
            boolean r1 = r2.f25522e
            r0.f25522e = r1
            int r2 = r2.f25534c
            r0.f25534c = r2
            return r0
    }

    @Override // X2.k
    public final void c(X2.s r1) {
            r0 = this;
            r0.f25521d = r1
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EmittableButton('"
            r0.<init>(r1)
            java.lang.String r1 = r2.f25532a
            r0.append(r1)
            java.lang.String r1 = "', enabled="
            r0.append(r1)
            boolean r1 = r2.f25522e
            r0.append(r1)
            java.lang.String r1 = ", style="
            r0.append(r1)
            l3.f r1 = r2.f25533b
            r0.append(r1)
            java.lang.String r1 = ", colors=null modifier="
            r0.append(r1)
            X2.s r1 = r2.f25521d
            r0.append(r1)
            java.lang.String r1 = ", maxLines="
            r0.append(r1)
            int r2 = r2.f25534c
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
