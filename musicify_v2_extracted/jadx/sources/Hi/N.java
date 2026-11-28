package Hi;

import Ei.C1090x;
import Ei.C1091y;
import Ei.InterfaceC1078k;
import Ei.InterfaceC1080m;
import Ei.InterfaceC1092z;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N extends AbstractC1219s implements Ei.D {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p408tj.c f6404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bi.m f6405d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<Ei.C, Object> f6406e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Q f6407f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public K f6408g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Ei.J f6409h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f6410j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p408tj.g<p087dj.c, Ei.P> f6411k;
    public final p020ai.t l;

    public N() {
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(p087dj.f moduleName, p408tj.c cVar, Bi.m mVar, int i10) {
        super(Fi.g.a.f4448a, moduleName);
        p042bi.y yVar = p042bi.y.f36259a;
        kotlin.jvm.internal.l.g(moduleName, "moduleName");
        this.f6404c = cVar;
        this.f6405d = mVar;
        if (!moduleName.f56906b) {
            throw new IllegalArgumentException("Module name must be special: " + moduleName);
        }
        this.f6406e = yVar;
        Q.f6420a.getClass();
        Q q2 = (Q) i0(Q.a.f6422b);
        this.f6407f = q2 == null ? Q.b.f6423b : q2;
        this.f6410j = true;
        this.f6411k = cVar.e(new L(this, 0));
        this.l = p020ai.l.b(new M(this));
    }

    @Override // Ei.InterfaceC1078k
    public final <R, D> R D0(InterfaceC1080m<R, D> interfaceC1080m, D d10) {
        return (R) interfaceC1080m.c(this, d10);
    }

    public final void L0() {
        if (this.f6410j) {
            return;
        }
        InterfaceC1092z interfaceC1092z = (InterfaceC1092z) i0(C1091y.f3476a);
        if (interfaceC1092z != null) {
            interfaceC1092z.a();
            return;
        }
        String message = "Accessing invalid module descriptor " + this;
        kotlin.jvm.internal.l.g(message, "message");
        throw new C1090x(message);
    }

    @Override // Ei.InterfaceC1078k
    public final InterfaceC1078k d() {
        return null;
    }

    @Override // Ei.D
    public final <T> T i0(Ei.C capability) {
        kotlin.jvm.internal.l.g(capability, "capability");
        T t9 = (T) this.f6406e.get(capability);
        if (t9 == null) {
            return null;
        }
        return t9;
    }

    @Override // Ei.D
    public final Bi.m j() {
        return this.f6405d;
    }

    @Override // Ei.D
    public final Ei.P o0(p087dj.c fqName) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        L0();
        return (Ei.P) ((tj.c.k) this.f6411k).invoke(fqName);
    }

    @Override // Ei.D
    public final Collection<p087dj.c> s(p087dj.c fqName, p308oi.l<? super p087dj.f, Boolean> lVar) {
        kotlin.jvm.internal.l.g(fqName, "fqName");
        L0();
        L0();
        return ((r) this.l.getValue()).s(fqName, lVar);
    }

    @Override // Hi.AbstractC1219s
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(AbstractC1219s.K0(this));
        if (!this.f6410j) {
            sb2.append(" !isValid");
        }
        sb2.append(" packageFragmentProvider: ");
        Ei.J j10 = this.f6409h;
        sb2.append(j10 != null ? j10.getClass().getSimpleName() : null);
        return sb2.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Ei.D
    public final boolean w(Ei.D targetModule) {
        kotlin.jvm.internal.l.g(targetModule, "targetModule");
        if (equals(targetModule)) {
            return true;
        }
        kotlin.jvm.internal.l.d(this.f6408g);
        if (p042bi.v.T(p042bi.z.f36260a, targetModule)) {
            return true;
        }
        y0();
        if (targetModule instanceof Void) {
        }
        return targetModule.y0().contains(this);
    }

    @Override // Ei.D
    public final List<Ei.D> y0() {
        if (this.f6408g != null) {
            return p042bi.x.f36258a;
        }
        StringBuilder sb2 = new StringBuilder("Dependencies of module ");
        String str = getName().f56905a;
        kotlin.jvm.internal.l.f(str, "toString(...)");
        sb2.append(str);
        sb2.append(" were not set");
        throw new AssertionError(sb2.toString());
    }
}
