package Hi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class P extends Hi.AbstractC1220t implements Ei.I {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p087dj.c f6418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f6419f;

    public P(Ei.D r4, p087dj.c r5) {
            r3 = this;
            java.lang.String r0 = "module"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "fqName"
            kotlin.jvm.internal.l.g(r5, r0)
            Fi.g$a$a r0 = Fi.g.a.f4448a
            dj.d r1 = r5.f56897a
            boolean r2 = r1.c()
            if (r2 == 0) goto L17
            dj.f r1 = p087dj.d.f56899e
            goto L1b
        L17:
            dj.f r1 = r1.f()
        L1b:
            Ei.b0$a r2 = Ei.b0.f3431a
            r3.<init>(r4, r0, r1, r2)
            r3.f6418e = r5
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "package "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = " of "
            r0.append(r5)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r3.f6419f = r4
            return
    }

    @Override // Ei.InterfaceC1078k
    public final <R, D> R D0(Ei.InterfaceC1080m<R, D> r1, D r2) {
            r0 = this;
            java.lang.Object r0 = r1.d(r0, r2)
            return r0
    }

    @Override // Ei.I
    public final p087dj.c c() {
            r0 = this;
            dj.c r0 = r0.f6418e
            return r0
    }

    @Override // Hi.AbstractC1220t, Ei.InterfaceC1078k
    public final Ei.D d() {
            r1 = this;
            Ei.k r1 = super.d()
            java.lang.String r0 = "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ModuleDescriptor"
            kotlin.jvm.internal.l.e(r1, r0)
            Ei.D r1 = (Ei.D) r1
            return r1
    }

    @Override // Hi.AbstractC1220t, Ei.InterfaceC1078k
    public final /* bridge */ /* synthetic */ Ei.InterfaceC1078k d() {
            r0 = this;
            Ei.D r0 = r0.d()
            return r0
    }

    @Override // Hi.AbstractC1220t, Ei.InterfaceC1081n
    public Ei.b0 h() {
            r0 = this;
            Ei.b0$a r0 = Ei.b0.f3431a
            return r0
    }

    @Override // Hi.AbstractC1219s
    public java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.f6419f
            return r0
    }
}
