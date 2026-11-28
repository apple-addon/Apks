package p263mc;

import Ba.C;
import K.L0;
import Nj.K;
import O0.c;
import O0.h;
import O0.i;
import S.C2076l;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.p;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: renamed from: mc.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5501u implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC5502v f65420a;

    public C5501u(AbstractC5502v abstractC5502v) {
        this.f65420a = abstractC5502v;
    }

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
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            i.a aVar = i.a.f14365a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            i iVarC = h.c(aVar, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                K.g();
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
            AbstractC5502v abstractC5502v = this.f65420a;
            abstractC5502v.PageContent(interfaceC6988n2, 0);
            C c10 = C.f988a;
            interfaceC6988n2.P(357027245);
            boolean zO = interfaceC6988n2.O(abstractC5502v);
            Object objA = interfaceC6988n2.A();
            if (zO || objA == InterfaceC6988n.a.f86081a) {
                objA = new L0(abstractC5502v, 8);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            c10.a(null, null, null, (a) objA, interfaceC6988n2, 24576, 7);
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
