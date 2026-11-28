package p150H;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p151H0.C1852h;
import p170I.C2046C0;
import p170I.C2072P0;
import p170I.C2079T0;
import p170I.C2096b0;
import p170I.C2118i1;
import p170I.InterfaceC2049E;
import p253M0.AbstractC3574g;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5605l;
import p438V0.C6966L;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25528H1;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: H.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1812j0 extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2046C0<Object> f5859a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC2049E<Float> f5860b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f5861c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1852h f5862d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1812j0(C2046C0 c2046c0, InterfaceC2049E interfaceC2049E, Object obj, C1852h c1852h) {
        super(2);
        this.f5859a = c2046c0;
        this.f5860b = interfaceC2049E;
        this.f5861c = obj;
        this.f5862d = c1852h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        Object value;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            C1806g0 c1806g0 = new C1806g0(this.f5860b);
            C2079T0 c2079t0 = C2118i1.f6833a;
            C2046C0<Object> c2046c0 = this.f5859a;
            boolean zM3399f = c2046c0.m3399f();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            C2096b0 c2096b0 = c2046c0.f6622a;
            if (zM3399f) {
                interfaceC25604n2.mo31810P(1666827533);
                interfaceC25604n2.mo31804J();
                value = c2096b0.f6777b.getValue();
            } else {
                interfaceC25604n2.mo31810P(1666573488);
                boolean zMo31809O = interfaceC25604n2.mo31809O(c2046c0);
                value = interfaceC25604n2.mo31795A();
                if (zMo31809O || value == c26305a) {
                    AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
                    InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
                    AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
                    try {
                        Object value2 = c2096b0.f6777b.getValue();
                        AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
                        interfaceC25604n2.mo31830t(value2);
                        value = value2;
                    } catch (Throwable th2) {
                        AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
                        throw th2;
                    }
                }
                interfaceC25604n2.mo31804J();
            }
            interfaceC25604n2.mo31810P(1378811975);
            Object obj = this.f5861c;
            float f10 = C19981l.m26521c(value, obj) ? 1.0f : 0.0f;
            interfaceC25604n2.mo31804J();
            Float fValueOf = Float.valueOf(f10);
            boolean zMo31809O2 = interfaceC25604n2.mo31809O(c2046c0);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A == c26305a) {
                objMo31795A = C0558f.m1091f(new C1808h0(c2046c0, 0));
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            Object value3 = ((InterfaceC25516D1) objMo31795A).getValue();
            interfaceC25604n2.mo31810P(1378811975);
            float f11 = C19981l.m26521c(value3, obj) ? 1.0f : 0.0f;
            interfaceC25604n2.mo31804J();
            Float fValueOf2 = Float.valueOf(f11);
            boolean zMo31809O3 = interfaceC25604n2.mo31809O(c2046c0);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31809O3 || objMo31795A2 == c26305a) {
                objMo31795A2 = C0558f.m1091f(new C1810i0(c2046c0));
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            C2046C0.d dVarM3420c = C2072P0.m3420c(c2046c0, fValueOf, fValueOf2, c1806g0.invoke(((InterfaceC25516D1) objMo31795A2).getValue(), interfaceC25604n2, 0), c2079t0, interfaceC25604n2, 0);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            boolean zMo31809O4 = interfaceC25604n2.mo31809O(dVarM3420c);
            Object objMo31795A3 = interfaceC25604n2.mo31795A();
            if (zMo31809O4 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C1803f0(dVarM3420c, 0);
                interfaceC25604n2.mo31830t(objMo31795A3);
            }
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(aVar, (InterfaceC21233l) objMo31795A3);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM9336a, interfaceC25604n2);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar2);
            } else {
                interfaceC25604n2.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            this.f5862d.invoke(obj, interfaceC25604n2, 0);
            interfaceC25604n2.mo31831u();
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
