package p012aa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements Z9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f28929a;

    public b() {
            r1 = this;
            r1.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f28929a = r0
            return
    }

    @Override // Z9.a
    public final void a(Z9.a.InterfaceC0318a r1) {
            r0 = this;
            java.util.ArrayList r0 = r0.f28929a
            r0.add(r1)
            return
    }

    @Override // Z9.a
    public final void b() {
            r0 = this;
            return
    }

    @Override // Z9.a
    public final java.lang.String c() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Z9.a
    public final p458wc.a[] d() {
            r0 = this;
            r0 = 0
            wc.a[] r0 = new p458wc.a[r0]
            return r0
    }

    @Override // Z9.a
    public final java.lang.String e() {
            r0 = this;
            java.lang.String r0 = ""
            return r0
    }

    @Override // Z9.a
    public final void f(Z9.a.InterfaceC0318a r2) {
            r1 = this;
            java.lang.String r0 = "listener"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.ArrayList r1 = r1.f28929a
            r1.remove(r2)
            return
    }

    @Override // Z9.a
    public final boolean k() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Z9.a
    public final void setVolume(float r1) {
            r0 = this;
            return
    }
}
