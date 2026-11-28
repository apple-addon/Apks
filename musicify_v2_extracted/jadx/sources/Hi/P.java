package Hi;

import Ei.InterfaceC1078k;
import Ei.InterfaceC1080m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class P extends AbstractC1220t implements Ei.I {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p087dj.c f6418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f6419f;

    /* JADX WARN: Illegal instructions before constructor call */
    public P(Ei.D module, p087dj.c fqName) {
        kotlin.jvm.internal.l.g(module, "module");
        kotlin.jvm.internal.l.g(fqName, "fqName");
        Fi.g.a.C0051a c0051a = Fi.g.a.f4448a;
        p087dj.d dVar = fqName.f56897a;
        super(module, c0051a, dVar.c() ? p087dj.d.f56899e : dVar.f(), Ei.b0.f3431a);
        this.f6418e = fqName;
        this.f6419f = "package " + fqName + " of " + module;
    }

    @Override // Ei.InterfaceC1078k
    public final <R, D> R D0(InterfaceC1080m<R, D> interfaceC1080m, D d10) {
        return (R) interfaceC1080m.d(this, d10);
    }

    @Override // Ei.I
    public final p087dj.c c() {
        return this.f6418e;
    }

    @Override // Hi.AbstractC1220t, Ei.InterfaceC1081n
    public Ei.b0 h() {
        return Ei.b0.f3431a;
    }

    @Override // Hi.AbstractC1219s
    public String toString() {
        return this.f6419f;
    }

    @Override // Hi.AbstractC1220t, Ei.InterfaceC1078k
    public final Ei.D d() {
        InterfaceC1078k interfaceC1078kD = super.d();
        kotlin.jvm.internal.l.e(interfaceC1078kD, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ModuleDescriptor");
        return (Ei.D) interfaceC1078kD;
    }
}
