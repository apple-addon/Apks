package p482xh;

import F9.f;
import H0.h;
import O0.c;
import O0.e;
import O0.i;
import S.B;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2082o;
import S.C2099x;
import S.C2103z;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.n;
import p252m1.InterfaceC5434a0;
import p252m1.K;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.p;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.j1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L extends n implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f83953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f83954b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(h hVar, h hVar2) {
        super(2);
        this.f83953a = hVar;
        this.f83954b = hVar2;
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
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) throws Throwable {
        Throwable th2;
        C2082o c2082o;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 11) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            i.a aVar = i.a.f14365a;
            i iVarE = C2062f1.e(aVar, 1.0f);
            interfaceC6988n2.z(-483455358);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, interfaceC6988n2, 0);
            interfaceC6988n2.z(-1323940314);
            int iK = interfaceC6988n2.K();
            J0 j0Q = interfaceC6988n2.q();
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            h hVar = new h(-511438721, new K(iVarE), true);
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
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(c2103zA, cVar, interfaceC6988n2);
            InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
            H1.c(j0Q, eVar, interfaceC6988n2);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (interfaceC6988n2.g() || !l.c(interfaceC6988n2.A(), Integer.valueOf(iK))) {
                f.d(iK, interfaceC6988n2, iK, bVar);
            }
            hVar.invoke(new j1(interfaceC6988n2), interfaceC6988n2, 0);
            interfaceC6988n2.z(2058660585);
            B b10 = B.f18549a;
            interfaceC6988n2.z(-215243235);
            h hVar2 = this.f83953a;
            i iVarB = b10.b(aVar, c.a.f14351n);
            interfaceC6988n2.z(733328855);
            e eVar2 = c.a.f14339a;
            F.K<c, InterfaceC5434a0> k10 = C2076l.f18798a;
            if (eVar2.equals(eVar2)) {
                interfaceC6988n2.P(244332343);
                interfaceC6988n2.J();
                c2082o = C2076l.f18800c;
                th2 = null;
            } else {
                th2 = null;
                interfaceC6988n2.P(244380021);
                boolean zO = interfaceC6988n2.O(eVar2) | interfaceC6988n2.c(false);
                Object objA = interfaceC6988n2.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    objA = new C2082o(eVar2, false);
                    interfaceC6988n2.t(objA);
                }
                c2082o = (C2082o) objA;
                interfaceC6988n2.J();
            }
            interfaceC6988n2.z(-1323940314);
            int iK2 = interfaceC6988n2.K();
            J0 j0Q2 = interfaceC6988n2.q();
            h hVar3 = new h(-511438721, new K(iVarB), true);
            if (interfaceC6988n2.k() == null) {
                Nj.K.g();
                throw th2;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar2);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2082o, cVar, interfaceC6988n2);
            H1.c(j0Q2, eVar, interfaceC6988n2);
            if (interfaceC6988n2.g() || !l.c(interfaceC6988n2.A(), Integer.valueOf(iK2))) {
                f.d(iK2, interfaceC6988n2, iK2, bVar);
            }
            hVar3.invoke(new j1(interfaceC6988n2), interfaceC6988n2, 0);
            interfaceC6988n2.z(2058660585);
            hVar2.invoke(interfaceC6988n2, 0);
            interfaceC6988n2.N();
            interfaceC6988n2.u();
            interfaceC6988n2.N();
            interfaceC6988n2.N();
            interfaceC6988n2.N();
            this.f83954b.invoke(b10, interfaceC6988n2, 6);
            interfaceC6988n2.N();
            interfaceC6988n2.u();
            interfaceC6988n2.N();
            interfaceC6988n2.N();
        }
        return Unit.f62964a;
    }
}
