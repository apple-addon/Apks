package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q extends X2.m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public X2.s f27676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f27677e;

    @Override // X2.k
    public final X2.s a() {
            r0 = this;
            X2.s r0 = r0.f27676d
            return r0
    }

    @Override // X2.k
    public final X2.k b() {
            r2 = this;
            Z2.Q r0 = new Z2.Q
            r0.<init>()
            X2.s$a r1 = X2.s.a.f25535a
            r0.f27676d = r1
            r1 = 1
            r0.f27677e = r1
            X2.s r1 = r2.f27676d
            r0.f27676d = r1
            boolean r1 = r2.f27677e
            r0.f27677e = r1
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
            r0.f27676d = r1
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EmittableRadioButton("
            r0.<init>(r1)
            java.lang.String r1 = r2.f25532a
            r0.append(r1)
            java.lang.String r1 = ", modifier="
            r0.append(r1)
            X2.s r1 = r2.f27676d
            r0.append(r1)
            java.lang.String r1 = ", checked=false, enabled="
            r0.append(r1)
            boolean r1 = r2.f27677e
            r0.append(r1)
            java.lang.String r1 = ", text="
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
            java.lang.String r1 = ", )"
            java.lang.String r2 = G8.m.b(r2, r1, r0)
            return r2
    }
}
