package Hi;

import Ei.InterfaceC1078k;
import Ei.InterfaceC1080m;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H extends AbstractC1219s implements Ei.P {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<Object>[] f6387h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final N f6388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p087dj.c f6389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p408tj.i f6390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p408tj.i f6391f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p288nj.j f6392g;

    static {
        kotlin.jvm.internal.x xVar = new kotlin.jvm.internal.x(H.class, "fragments", "getFragments()Ljava/util/List;", 0);
        kotlin.jvm.internal.H h3 = kotlin.jvm.internal.G.f62970a;
        f6387h = new p445vi.l[]{h3.g(xVar), H4.a.c(H.class, "empty", "getEmpty()Z", 0, h3)};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public H(N module, p087dj.c fqName, p408tj.c storageManager) {
        kotlin.jvm.internal.l.g(module, "module");
        kotlin.jvm.internal.l.g(fqName, "fqName");
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        Fi.g.a.C0051a c0051a = Fi.g.a.f4448a;
        p087dj.d dVar = fqName.f56897a;
        super(c0051a, dVar.c() ? p087dj.d.f56899e : dVar.f());
        this.f6388c = module;
        this.f6389d = fqName;
        this.f6390e = new tj.c.h(storageManager, new Ei.Y(this, 1));
        this.f6391f = new tj.c.h(storageManager, new F(this));
        this.f6392g = new p288nj.j(storageManager, new G(this, 0));
    }

    @Override // Ei.P
    public final N A0() {
        return this.f6388c;
    }

    @Override // Ei.InterfaceC1078k
    public final <R, D> R D0(InterfaceC1080m<R, D> interfaceC1080m, D d10) {
        return (R) interfaceC1080m.f(this, d10);
    }

    @Override // Ei.P
    public final p087dj.c c() {
        return this.f6389d;
    }

    @Override // Ei.InterfaceC1078k
    public final InterfaceC1078k d() {
        p087dj.c cVar = this.f6389d;
        if (cVar.f56897a.c()) {
            return null;
        }
        return this.f6388c.o0(cVar.b());
    }

    public final boolean equals(Object obj) {
        Ei.P p8 = obj instanceof Ei.P ? (Ei.P) obj : null;
        if (p8 == null) {
            return false;
        }
        if (kotlin.jvm.internal.l.c(this.f6389d, p8.c())) {
            return kotlin.jvm.internal.l.c(this.f6388c, p8.A0());
        }
        return false;
    }

    @Override // Ei.P
    public final List<Ei.I> f0() {
        return (List) D1.v.f(this.f6390e, f6387h[0]);
    }

    public final int hashCode() {
        return this.f6389d.hashCode() + (this.f6388c.hashCode() * 31);
    }

    @Override // Ei.P
    public final boolean isEmpty() {
        return ((Boolean) D1.v.f(this.f6391f, f6387h[1])).booleanValue();
    }

    @Override // Ei.P
    public final p288nj.l l() {
        return this.f6392g;
    }
}
