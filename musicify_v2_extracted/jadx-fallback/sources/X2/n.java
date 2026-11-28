package X2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n implements X2.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public X2.s f25523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public X2.E f25524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public X2.InterfaceC2705g f25525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.Float f25526d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f25527e;

    public n() {
            r1 = this;
            r1.<init>()
            X2.s$a r0 = X2.s.a.f25535a
            r1.f25523a = r0
            r0 = 1
            r1.f25527e = r0
            return
    }

    @Override // X2.k
    public final X2.s a() {
            r0 = this;
            X2.s r0 = r0.f25523a
            return r0
    }

    @Override // X2.k
    public final X2.k b() {
            r2 = this;
            X2.n r0 = new X2.n
            r0.<init>()
            X2.s r1 = r2.f25523a
            r0.f25523a = r1
            X2.E r1 = r2.f25524b
            r0.f25524b = r1
            X2.g r1 = r2.f25525c
            r0.f25525c = r1
            java.lang.Float r1 = r2.f25526d
            r0.f25526d = r1
            int r2 = r2.f25527e
            r0.f25527e = r2
            return r0
    }

    @Override // X2.k
    public final void c(X2.s r1) {
            r0 = this;
            r0.f25523a = r1
            return
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EmittableImage(modifier="
            r0.<init>(r1)
            X2.s r1 = r2.f25523a
            r0.append(r1)
            java.lang.String r1 = ", provider="
            r0.append(r1)
            X2.E r1 = r2.f25524b
            r0.append(r1)
            java.lang.String r1 = ", colorFilterParams="
            r0.append(r1)
            X2.g r1 = r2.f25525c
            r0.append(r1)
            java.lang.String r1 = ", alpha="
            r0.append(r1)
            java.lang.Float r1 = r2.f25526d
            r0.append(r1)
            java.lang.String r1 = ", contentScale="
            r0.append(r1)
            int r2 = r2.f25527e
            java.lang.String r2 = p135g3.m.a(r2)
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
