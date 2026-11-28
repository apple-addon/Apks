package N5;

/* JADX INFO: renamed from: N5.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1671w implements Ve.InterfaceC2602e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f13122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f13123b;

    public C1671w(E6.a r1) {
            r0 = this;
            r0.<init>()
            r0.f13122a = r1
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r0.f13123b = r1
            return
    }

    public C1671w(com.android.billingclient.api.d r1, java.util.ArrayList r2) {
            r0 = this;
            r0.<init>()
            r0.f13122a = r2
            r0.f13123b = r1
            return
    }

    public C1671w(p245le.r r1, Ve.l r2) {
            r0 = this;
            r0.<init>()
            r0.f13122a = r2
            java.util.Objects.requireNonNull(r1)
            r0.f13123b = r1
            return
    }

    public boolean a(U5.r r2) {
            r1 = this;
            java.lang.Object r0 = r1.f13123b
            monitor-enter(r0)
            java.lang.Object r1 = r1.f13122a     // Catch: java.lang.Throwable -> L11
            E6.a r1 = (E6.a) r1     // Catch: java.lang.Throwable -> L11
            java.lang.Object r1 = r1.f3198a     // Catch: java.lang.Throwable -> L11
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1     // Catch: java.lang.Throwable -> L11
            boolean r1 = r1.containsKey(r2)     // Catch: java.lang.Throwable -> L11
            monitor-exit(r0)
            return r1
        L11:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    @Override // Ve.InterfaceC2602e
    public void b(Ve.k r1) {
            r0 = this;
            java.lang.Object r1 = r0.f13123b
            le.r r1 = (p245le.r) r1
            java.util.Map r1 = r1.f64452b
            java.lang.Object r0 = r0.f13122a
            Ve.l r0 = (Ve.l) r0
            r1.remove(r0)
            return
    }

    public N5.C1670v c(U5.r r2) {
            r1 = this;
            java.lang.String r0 = "id"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r0 = r1.f13123b
            monitor-enter(r0)
            java.lang.Object r1 = r1.f13122a     // Catch: java.lang.Throwable -> L12
            E6.a r1 = (E6.a) r1     // Catch: java.lang.Throwable -> L12
            N5.v r1 = r1.a(r2)     // Catch: java.lang.Throwable -> L12
            monitor-exit(r0)
            return r1
        L12:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }

    public N5.C1670v d(U5.r r2) {
            r1 = this;
            java.lang.Object r0 = r1.f13123b
            monitor-enter(r0)
            java.lang.Object r1 = r1.f13122a     // Catch: java.lang.Throwable -> Ld
            E6.a r1 = (E6.a) r1     // Catch: java.lang.Throwable -> Ld
            N5.v r1 = r1.d(r2)     // Catch: java.lang.Throwable -> Ld
            monitor-exit(r0)
            return r1
        Ld:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
    }
}
