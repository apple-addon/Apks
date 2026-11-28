package H;

import I.C1230b0;
import I.i1;
import S.C2076l;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.D1;
import p506z0.H1;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: H.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1170j0 extends kotlin.jvm.internal.n implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I.C0<Object> f5813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I.E<Float> f5814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ H0.h f5816d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1170j0(I.C0 c10, I.E e10, Object obj, H0.h hVar) {
        super(2);
        this.f5813a = c10;
        this.f5814b = e10;
        this.f5815c = obj;
        this.f5816d = hVar;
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
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        Object value;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            C1164g0 c1164g0 = new C1164g0(this.f5814b);
            I.T0 t9 = i1.f6768a;
            I.C0<Object> c10 = this.f5813a;
            boolean zF = c10.f();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            C1230b0 c1230b0 = c10.f6558a;
            if (zF) {
                interfaceC6988n2.P(1666827533);
                interfaceC6988n2.J();
                value = c1230b0.f6712b.getValue();
            } else {
                interfaceC6988n2.P(1666573488);
                boolean zO = interfaceC6988n2.O(c10);
                value = interfaceC6988n2.A();
                if (zO || value == c0912a) {
                    M0.g gVarA = M0.g.a.a();
                    p308oi.l<Object, Unit> lVarE = gVarA != null ? gVarA.e() : null;
                    M0.g gVarB = M0.g.a.b(gVarA);
                    try {
                        Object value2 = c1230b0.f6712b.getValue();
                        M0.g.a.d(gVarA, gVarB, lVarE);
                        interfaceC6988n2.t(value2);
                        value = value2;
                    } catch (Throwable th2) {
                        M0.g.a.d(gVarA, gVarB, lVarE);
                        throw th2;
                    }
                }
                interfaceC6988n2.J();
            }
            interfaceC6988n2.P(1378811975);
            Object obj = this.f5815c;
            float f10 = kotlin.jvm.internal.l.c(value, obj) ? 1.0f : 0.0f;
            interfaceC6988n2.J();
            Float fValueOf = Float.valueOf(f10);
            boolean zO2 = interfaceC6988n2.O(c10);
            Object objA = interfaceC6988n2.A();
            if (zO2 || objA == c0912a) {
                objA = C4.f.f(new C1166h0(c10, 0));
                interfaceC6988n2.t(objA);
            }
            Object value3 = ((D1) objA).getValue();
            interfaceC6988n2.P(1378811975);
            float f11 = kotlin.jvm.internal.l.c(value3, obj) ? 1.0f : 0.0f;
            interfaceC6988n2.J();
            Float fValueOf2 = Float.valueOf(f11);
            boolean zO3 = interfaceC6988n2.O(c10);
            Object objA2 = interfaceC6988n2.A();
            if (zO3 || objA2 == c0912a) {
                objA2 = C4.f.f(new C1168i0(c10));
                interfaceC6988n2.t(objA2);
            }
            I.C0.d dVarC = I.P0.c(c10, fValueOf, fValueOf2, c1164g0.invoke(((D1) objA2).getValue(), interfaceC6988n2, 0), t9, interfaceC6988n2, 0);
            O0.i.a aVar = O0.i.a.f14365a;
            boolean zO4 = interfaceC6988n2.O(dVarC);
            Object objA3 = interfaceC6988n2.A();
            if (zO4 || objA3 == c0912a) {
                objA3 = new C1162f0(dVarC, 0);
                interfaceC6988n2.t(objA3);
            }
            O0.i iVarA = V0.L.a(aVar, (p308oi.l) objA3);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(iVarA, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar2);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            this.f5816d.invoke(obj, interfaceC6988n2, 0);
            interfaceC6988n2.u();
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
