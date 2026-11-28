package p168Hi;

import ai.C8535l;
import ai.C8543t;
import bi.C10083v;
import bi.C10085x;
import bi.C10086y;
import bi.C10087z;
import dj.C18164c;
import dj.C18167f;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p106Ei.C1107C;
import p106Ei.C1170x;
import p106Ei.C1171y;
import p106Ei.InterfaceC1108D;
import p106Ei.InterfaceC1114J;
import p106Ei.InterfaceC1120P;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1154m;
import p106Ei.InterfaceC1172z;
import p127Fi.InterfaceC1441g;
import p803oi.InterfaceC21233l;
import tj.C23360c;
import tj.InterfaceC23364g;

/* JADX INFO: renamed from: Hi.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1990N extends AbstractC2027s implements InterfaceC1108D {

    /* JADX INFO: renamed from: c */
    public final C23360c f6461c;

    /* JADX INFO: renamed from: d */
    public final AbstractC0422m f6462d;

    /* JADX INFO: renamed from: e */
    public final Map<C1107C, Object> f6463e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC1993Q f6464f;

    /* JADX INFO: renamed from: g */
    public C1987K f6465g;

    /* JADX INFO: renamed from: h */
    public InterfaceC1114J f6466h;

    /* JADX INFO: renamed from: j */
    public final boolean f6467j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC23364g<C18164c, InterfaceC1120P> f6468k;

    /* JADX INFO: renamed from: l */
    public final C8543t f6469l;

    public C1990N() {
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1990N(C18167f moduleName, C23360c c23360c, AbstractC0422m abstractC0422m, int i10) {
        super(InterfaceC1441g.a.f4468a, moduleName);
        C10086y c10086y = C10086y.f36820a;
        C19981l.m26525g(moduleName, "moduleName");
        this.f6461c = c23360c;
        this.f6462d = abstractC0422m;
        if (!moduleName.f58415b) {
            throw new IllegalArgumentException("Module name must be special: " + moduleName);
        }
        this.f6463e = c10086y;
        InterfaceC1993Q.f6479a.getClass();
        InterfaceC1993Q interfaceC1993Q = (InterfaceC1993Q) mo1815i0(InterfaceC1993Q.a.f6481b);
        this.f6464f = interfaceC1993Q == null ? InterfaceC1993Q.b.f6482b : interfaceC1993Q;
        this.f6467j = true;
        this.f6468k = c23360c.m29658e(new C1988L(this, 0));
        this.f6469l = C8535l.m11031b(new C1989M(this));
    }

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: D0 */
    public final <R, D> R mo1862D0(InterfaceC1154m<R, D> interfaceC1154m, D d10) {
        return (R) interfaceC1154m.mo1892c(this, d10);
    }

    /* JADX INFO: renamed from: L0 */
    public final void m3290L0() {
        if (this.f6467j) {
            return;
        }
        InterfaceC1172z interfaceC1172z = (InterfaceC1172z) mo1815i0(C1171y.f3485a);
        if (interfaceC1172z != null) {
            interfaceC1172z.m1989a();
            return;
        }
        String message = "Accessing invalid module descriptor " + this;
        C19981l.m26525g(message, "message");
        throw new C1170x(message);
    }

    @Override // p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: d */
    public final InterfaceC1150k mo1223d() {
        return null;
    }

    @Override // p106Ei.InterfaceC1108D
    /* JADX INFO: renamed from: i0 */
    public final <T> T mo1815i0(C1107C capability) {
        C19981l.m26525g(capability, "capability");
        T t9 = (T) this.f6463e.get(capability);
        if (t9 == null) {
            return null;
        }
        return t9;
    }

    @Override // p106Ei.InterfaceC1108D
    /* JADX INFO: renamed from: j */
    public final AbstractC0422m mo1816j() {
        return this.f6462d;
    }

    @Override // p106Ei.InterfaceC1108D
    /* JADX INFO: renamed from: o0 */
    public final InterfaceC1120P mo1817o0(C18164c fqName) {
        C19981l.m26525g(fqName, "fqName");
        m3290L0();
        return (InterfaceC1120P) ((C23360c.k) this.f6468k).invoke(fqName);
    }

    @Override // p106Ei.InterfaceC1108D
    /* JADX INFO: renamed from: s */
    public final Collection<C18164c> mo1818s(C18164c fqName, InterfaceC21233l<? super C18167f, Boolean> interfaceC21233l) {
        C19981l.m26525g(fqName, "fqName");
        m3290L0();
        m3290L0();
        return ((C2026r) this.f6469l.getValue()).mo1825s(fqName, interfaceC21233l);
    }

    @Override // p168Hi.AbstractC2027s
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(AbstractC2027s.m3356K0(this));
        if (!this.f6467j) {
            sb2.append(" !isValid");
        }
        sb2.append(" packageFragmentProvider: ");
        InterfaceC1114J interfaceC1114J = this.f6466h;
        sb2.append(interfaceC1114J != null ? interfaceC1114J.getClass().getSimpleName() : null);
        return sb2.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p106Ei.InterfaceC1108D
    /* JADX INFO: renamed from: w */
    public final boolean mo1819w(InterfaceC1108D targetModule) {
        C19981l.m26525g(targetModule, "targetModule");
        if (equals(targetModule)) {
            return true;
        }
        C19981l.m26522d(this.f6465g);
        if (C10083v.m14436T(C10087z.f36821a, targetModule)) {
            return true;
        }
        mo1820y0();
        if (targetModule instanceof Void) {
        }
        return targetModule.mo1820y0().contains(this);
    }

    @Override // p106Ei.InterfaceC1108D
    /* JADX INFO: renamed from: y0 */
    public final List<InterfaceC1108D> mo1820y0() {
        if (this.f6465g != null) {
            return C10085x.f36819a;
        }
        StringBuilder sb2 = new StringBuilder("Dependencies of module ");
        String str = getName().f58414a;
        C19981l.m26524f(str, "toString(...)");
        sb2.append(str);
        sb2.append(" were not set");
        throw new AssertionError(sb2.toString());
    }
}
