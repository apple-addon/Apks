package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M extends X2.m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public X2.s f27662d;

    @Override // X2.k
    public final X2.s a() {
            r0 = this;
            X2.s r0 = r0.f27662d
            return r0
    }

    @Override // X2.k
    public final X2.k b() {
            r2 = this;
            Z2.M r0 = new Z2.M
            r0.<init>()
            X2.s$a r1 = X2.s.a.f25535a
            r0.f27662d = r1
            X2.s r1 = r2.f27662d
            r0.f27662d = r1
            java.lang.String r1 = r2.f25532a
            r0.f25532a = r1
            l3.f r1 = r2.f25533b
            r0.f25533b = r1
            int r2 = r2.f25534c
            r0.f25534c = r2
            return r0
    }

    @Override // X2.k
    public final void c(X2.s r1) {
            r0 = this;
            r0.f27662d = r1
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EmittableCheckBox(modifier="
            r0.<init>(r1)
            X2.s r1 = r2.f27662d
            r0.append(r1)
            java.lang.String r1 = ", checked=false, text="
            r0.append(r1)
            java.lang.String r1 = r2.f25532a
            r0.append(r1)
            java.lang.String r1 = ", style="
            r0.append(r1)
            l3.f r1 = r2.f25533b
            r0.append(r1)
            java.lang.String r1 = ", colors=null, maxLines="
            r0.append(r1)
            int r2 = r2.f25534c
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
