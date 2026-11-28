package Hi;

import Ei.InterfaceC1072e;
import Ei.InterfaceC1078k;
import Ei.o0;
import Ri.C2042v;
import com.apple.android.music.library3.X0;
import java.util.List;
import kotlin.Unit;
import p426uj.AbstractC6333z;
import p426uj.l0;
import p426uj.m0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class L implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f6402b;

    public /* synthetic */ L(Object obj, int i10) {
        this.f6401a = i10;
        this.f6402b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x015b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v8, types: [Hi.T, T] */
    /* JADX WARN: Type inference failed for: r8v1, types: [Hi.T, Pi.f, T] */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        char c10;
        boolean z10;
        Object obj2 = this.f6402b;
        switch (this.f6401a) {
            case 0:
                p087dj.c fqName = (p087dj.c) obj;
                kotlin.jvm.internal.l.g(fqName, "fqName");
                N n10 = (N) obj2;
                return n10.f6407f.a(n10, fqName, n10.f6404c);
            case 1:
                p087dj.f name = (p087dj.f) obj;
                kotlin.jvm.internal.l.g(name, "name");
                Ri.L l = (Ri.L) obj2;
                C2042v c2042v = l.f18338c;
                if (c2042v != null) {
                    return c2042v.f18342g.invoke(name);
                }
                Ui.n nVarD = l.f18340e.invoke().d(name);
                if (nVarD == null || nVarD.C()) {
                    return null;
                }
                kotlin.jvm.internal.F f10 = new kotlin.jvm.internal.F();
                boolean z11 = !nVarD.isFinal();
                Qi.i iVar = l.f18337b;
                Qi.f fVarI = D1.v.i(iVar, nVarD);
                InterfaceC1078k interfaceC1078kQ = l.q();
                Ei.B b10 = Ei.B.FINAL;
                Ei.r rVarA = Ni.L.a(nVarD.getVisibility());
                p087dj.f name2 = nVarD.getName();
                Qi.c cVar = iVar.f15907a;
                Ji.k.a aVarA = cVar.f15883j.a(nVarD);
                if (nVarD.isFinal() && nVarD.G()) {
                    c10 = 1;
                    z10 = true;
                } else {
                    c10 = 1;
                    z10 = false;
                }
                ?? T10 = Pi.f.T0(interfaceC1078kQ, fVarI, b10, rVarA, z11, name2, aVarA, z10);
                f10.f62969a = T10;
                T10.Q0(null, null, null, null);
                AbstractC6333z abstractC6333zD = iVar.f15910d.d(nVarD.getType(), X0.h(l0.COMMON, false, null, 7));
                if ((Bi.m.H(abstractC6333zD) || Bi.m.I(abstractC6333zD)) && nVarD.isFinal()) {
                    nVarD.G();
                }
                T t9 = (T) f10.f62969a;
                p042bi.x xVar = p042bi.x.f36258a;
                t9.S0(abstractC6333zD, xVar, l.p(), null, xVar);
                InterfaceC1078k interfaceC1078kQ2 = l.q();
                InterfaceC1072e interfaceC1072e = interfaceC1078kQ2 instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1078kQ2 : null;
                if (interfaceC1072e != null) {
                    f10.f62969a = cVar.f15895x.b(interfaceC1072e, (T) f10.f62969a, iVar);
                }
                T t10 = f10.f62969a;
                o0 o0Var = (o0) t10;
                AbstractC6333z type = ((T) t10).getType();
                if (o0Var == null) {
                    p151gj.h.a(66);
                    throw null;
                }
                if (type == null) {
                    p151gj.h.a(67);
                    throw null;
                }
                int i10 = p151gj.h.f58874a;
                if (!o0Var.N() && !p133g1.c.l(type)) {
                    if (m0.b(type)) {
                        ((T) f10.f62969a).M0(null, new Ri.D(l, nVarD, f10));
                    } else {
                        Bi.m mVarE = p232kj.d.e(o0Var);
                        if (Bi.m.H(type)) {
                            ((T) f10.f62969a).M0(null, new Ri.D(l, nVarD, f10));
                        } else {
                            vj.o oVar = vj.d.f77903a;
                            if (oVar.c(mVarE.v(), type) || oVar.c(mVarE.k("Number").m(), type) || oVar.c(mVarE.e(), type) || Bi.w.a(type)) {
                                ((T) f10.f62969a).M0(null, new Ri.D(l, nVarD, f10));
                            }
                        }
                    }
                }
                Ei.U u9 = (Ei.U) f10.f62969a;
                cVar.f15880g.getClass();
                if (u9 != null) {
                    return (Ei.U) f10.f62969a;
                }
                Object[] objArr = new Object[3];
                switch (6) {
                    case 1:
                        objArr[0] = "member";
                        break;
                    case 2:
                    case 4:
                    case 6:
                    case 8:
                        objArr[0] = "descriptor";
                        break;
                    case 3:
                        objArr[0] = "element";
                        break;
                    case 5:
                        objArr[0] = "field";
                        break;
                    case 7:
                        objArr[0] = "javaClass";
                        break;
                    default:
                        objArr[0] = "fqName";
                        break;
                }
                objArr[c10] = "kotlin/reflect/jvm/internal/impl/load/java/components/JavaResolverCache$1";
                switch (6) {
                    case 1:
                    case 2:
                        objArr[2] = "recordMethod";
                        break;
                    case 3:
                    case 4:
                        objArr[2] = "recordConstructor";
                        break;
                    case 5:
                    case 6:
                        objArr[2] = "recordField";
                        break;
                    case 7:
                    case 8:
                        objArr[2] = "recordClass";
                        break;
                    default:
                        objArr[2] = "getClassResolvedFromSource";
                        break;
                }
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
            case 2:
                Vi.Z.a.C0253a function = (Vi.Z.a.C0253a) obj;
                kotlin.jvm.internal.l.g(function, "$this$function");
                function.a((String) obj2, Vi.Q.f24269b);
                return Unit.f62964a;
            default:
                ((List) obj2).get(((Number) obj).intValue());
                return null;
        }
    }
}
