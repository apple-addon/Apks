package p135g3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements X2.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public X2.s f58580a;

    public q() {
            r1 = this;
            r1.<init>()
            X2.s$a r0 = X2.s.a.f25535a
            r1.f58580a = r0
            return
    }

    @Override // X2.k
    public final X2.s a() {
            r0 = this;
            X2.s r0 = r0.f58580a
            return r0
    }

    @Override // X2.k
    public final X2.k b() {
            r1 = this;
            g3.q r0 = new g3.q
            r0.<init>()
            X2.s r1 = r1.f58580a
            r0.f58580a = r1
            return r0
    }

    @Override // X2.k
    public final void c(X2.s r1) {
            r0 = this;
            r0.f58580a = r1
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EmittableSpacer(modifier="
            r0.<init>(r1)
            X2.s r2 = r2.f58580a
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
