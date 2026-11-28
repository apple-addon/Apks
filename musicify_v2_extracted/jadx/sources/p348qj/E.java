package p348qj;

import Ei.AbstractC1083p;
import Ei.B;
import Ei.EnumC1073f;
import Ei.I;
import Ei.InterfaceC1068a;
import Ei.InterfaceC1069b;
import Ei.InterfaceC1072e;
import Ei.InterfaceC1078k;
import Ei.X;
import Ei.b0;
import Ei.g0;
import Ei.n0;
import Fi.g;
import Hi.A;
import Hi.U;
import Hi.V;
import Hi.W;
import Hi.e0;
import Yi.i;
import Yi.m;
import Yi.p;
import Yi.r;
import Yi.t;
import Yi.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.l;
import p021aj.b;
import p042bi.o;
import p042bi.x;
import p087dj.c;
import p087dj.f;
import p109ej.h;
import p232kj.d;
import p388sj.a;
import p388sj.j;
import p388sj.u;
import p388sj.v;
import p388sj.y;
import p426uj.AbstractC6333z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C6251n f74386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C6243f f74387b;

    public E(C6251n c10) {
        l.g(c10, "c");
        this.f74386a = c10;
        C6249l c6249l = c10.f74461a;
        this.f74387b = new C6243f(c6249l.f74442b, c6249l.l);
    }

    public final H a(InterfaceC1078k interfaceC1078k) {
        if (interfaceC1078k instanceof I) {
            c cVarC = ((I) interfaceC1078k).c();
            C6251n c6251n = this.f74386a;
            return new H.b(cVarC, c6251n.f74462b, c6251n.f74464d, c6251n.f74467g);
        }
        if (interfaceC1078k instanceof j) {
            return ((j) interfaceC1078k).f75731Y;
        }
        return null;
    }

    public final g b(h.d dVar, int i10, EnumC6240c enumC6240c) {
        return !b.f29152c.c(i10).booleanValue() ? g.a.f4448a : new y(this.f74386a.f74461a.f74441a, new y(this, dVar, enumC6240c));
    }

    public final g c(m mVar, boolean z10) {
        return !b.f29152c.c(mVar.f27235d).booleanValue() ? g.a.f4448a : new y(this.f74386a.f74461a.f74441a, new z(this, z10, mVar));
    }

    public final p388sj.c d(Yi.c cVar, boolean z10) {
        C6251n c6251n = this.f74386a;
        InterfaceC1078k interfaceC1078k = c6251n.f74463c;
        l.e(interfaceC1078k, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        InterfaceC1072e interfaceC1072e = (InterfaceC1072e) interfaceC1078k;
        int i10 = cVar.f27099d;
        EnumC6240c enumC6240c = EnumC6240c.FUNCTION;
        p388sj.c cVar2 = new p388sj.c(interfaceC1072e, null, b(cVar, i10, enumC6240c), z10, InterfaceC1069b.a.DECLARATION, cVar, c6251n.f74462b, c6251n.f74464d, c6251n.f74465e, c6251n.f74467g, null);
        C6251n c6251nA = c6251n.a(cVar2, x.f36258a, c6251n.f74462b, c6251n.f74464d, c6251n.f74465e, c6251n.f74466f);
        List<t> list = cVar.f27100e;
        l.f(list, "getValueParameterList(...)");
        cVar2.Y0(c6251nA.f74469i.g(list, cVar, enumC6240c), J.a((w) b.f29153d.c(cVar.f27099d)));
        cVar2.V0(interfaceC1072e.m());
        cVar2.f6339T = interfaceC1072e.h0();
        cVar2.f6344Y = !b.f29163o.c(cVar.f27099d).booleanValue();
        return cVar2;
    }

    public final v e(Yi.h proto) {
        int i10;
        AbstractC6333z abstractC6333zG;
        l.g(proto, "proto");
        if ((proto.f27170c & 1) == 1) {
            i10 = proto.f27171d;
        } else {
            int i11 = proto.f27172e;
            i10 = ((i11 >> 8) << 6) + (i11 & 63);
        }
        int i12 = i10;
        EnumC6240c enumC6240c = EnumC6240c.FUNCTION;
        g gVarB = b(proto, i12, enumC6240c);
        int i13 = proto.f27170c;
        int i14 = i13 & 32;
        g.a.C0051a c0051a = g.a.f4448a;
        C6251n c6251n = this.f74386a;
        g aVar = (i14 == 32 || (i13 & 64) == 64) ? new a(c6251n.f74461a.f74441a, new A(this, proto, enumC6240c)) : c0051a;
        c cVarG = d.g(c6251n.f74463c);
        int i15 = proto.f27173f;
        p021aj.c cVar = c6251n.f74462b;
        p021aj.h hVar = cVarG.a(F.b(cVar, i15)).equals(K.f74407a) ? p021aj.h.f29181b : c6251n.f74465e;
        f fVarB = F.b(cVar, proto.f27173f);
        InterfaceC1069b.a aVarB = J.b((i) b.f29164p.c(i12));
        p021aj.g gVar = c6251n.f74464d;
        g gVar2 = aVar;
        v vVar = new v(c6251n.f74463c, null, gVarB, fVarB, aVarB, proto, c6251n.f74462b, gVar, hVar, c6251n.f74467g, null);
        List<r> list = proto.f27176j;
        l.f(list, "getTypeParameterList(...)");
        C6251n c6251nA = c6251n.a(vVar, list, c6251n.f74462b, c6251n.f74464d, c6251n.f74465e, c6251n.f74466f);
        p pVarB = p021aj.f.b(proto, gVar);
        N n10 = c6251nA.f74468h;
        W wH = (pVarB == null || (abstractC6333zG = n10.g(pVarB)) == null) ? null : p151gj.g.h(vVar, abstractC6333zG, gVar2);
        InterfaceC1078k interfaceC1078k = c6251n.f74463c;
        InterfaceC1072e interfaceC1072e = interfaceC1078k instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1078k : null;
        X xH0 = interfaceC1072e != null ? interfaceC1072e.H0() : null;
        List<p> list2 = proto.f27178x;
        if (list2.isEmpty()) {
            list2 = null;
        }
        if (list2 == null) {
            List<Integer> list3 = proto.f27179y;
            l.f(list3, "getContextReceiverTypeIdList(...)");
            List<Integer> list4 = list3;
            ArrayList arrayList = new ArrayList(p042bi.p.A(list4, 10));
            for (Integer num : list4) {
                l.d(num);
                arrayList.add(gVar.a(num.intValue()));
            }
            list2 = arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        int i16 = 0;
        for (Object obj : list2) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                o.z();
                throw null;
            }
            W wB = p151gj.g.b(vVar, n10.g((p) obj), null, c0051a, i16);
            if (wB != null) {
                arrayList2.add(wB);
            }
            i16 = i17;
        }
        List<g0> listB = n10.b();
        List<t> list5 = proto.f27163L;
        l.f(list5, "getValueParameterList(...)");
        vVar.a1(wH, xH0, arrayList2, listB, c6251nA.f74469i.g(list5, proto, EnumC6240c.FUNCTION), n10.g(p021aj.f.c(proto, gVar)), I.a((Yi.j) b.f29154e.c(i12)), J.a((w) b.f29153d.c(i12)), p042bi.y.f36259a);
        vVar.f6359y = b.f29165q.c(i12).booleanValue();
        vVar.f6335H = b.f29166r.c(i12).booleanValue();
        vVar.f6336L = b.f29169u.c(i12).booleanValue();
        vVar.f6337M = b.f29167s.c(i12).booleanValue();
        vVar.f6338Q = b.f29168t.c(i12).booleanValue();
        vVar.f6343X = b.f29170v.c(i12).booleanValue();
        vVar.f6339T = b.w.c(i12).booleanValue();
        vVar.f6344Y = !b.f29171x.c(i12).booleanValue();
        c6251n.f74461a.f74452m.getClass();
        return vVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0104  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v12, types: [tj.j] */
    /* JADX WARN: Type inference failed for: r4v0, types: [Ei.U, Ei.a, Hi.T, Hi.g0, Hi.t, sj.u] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19, types: [Hi.V] */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v40 */
    public final u f(m proto) throws Throwable {
        int i10;
        E e10;
        g aVar;
        boolean z10;
        int i11;
        Throwable th2;
        b.C0336b c0336b;
        b.C0336b c0336b2;
        b.a aVar2;
        U u9;
        E e11;
        ?? D10;
        U uC;
        AbstractC6333z abstractC6333zG;
        l.g(proto, "proto");
        if ((proto.f27234c & 1) == 1) {
            i10 = proto.f27235d;
        } else {
            int i12 = proto.f27236e;
            i10 = ((i12 >> 8) << 6) + (i12 & 63);
        }
        C6251n c6251n = this.f74386a;
        InterfaceC1078k interfaceC1078k = c6251n.f74463c;
        g gVarB = b(proto, i10, EnumC6240c.PROPERTY);
        B bA = I.a((Yi.j) b.f29154e.c(i10));
        AbstractC1083p abstractC1083pA = J.a((w) b.f29153d.c(i10));
        boolean zBooleanValue = b.f29172y.c(i10).booleanValue();
        f fVarB = F.b(c6251n.f74462b, proto.f27237f);
        InterfaceC1069b.a aVarB = J.b((i) b.f29164p.c(i10));
        boolean zBooleanValue2 = b.f29138C.c(i10).booleanValue();
        boolean zBooleanValue3 = b.f29137B.c(i10).booleanValue();
        boolean zBooleanValue4 = b.f29140E.c(i10).booleanValue();
        boolean zBooleanValue5 = b.f29141F.c(i10).booleanValue();
        boolean zBooleanValue6 = b.f29142G.c(i10).booleanValue();
        int i13 = i10;
        p021aj.g gVar = c6251n.f74464d;
        ?? uVar = new u(interfaceC1078k, null, gVarB, bA, abstractC1083pA, zBooleanValue, fVarB, aVarB, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue5, zBooleanValue6, proto, c6251n.f74462b, gVar, c6251n.f74465e, c6251n.f74467g);
        List<r> list = proto.f27240j;
        l.f(list, "getTypeParameterList(...)");
        C6251n c6251nA = c6251n.a(uVar, list, c6251n.f74462b, c6251n.f74464d, c6251n.f74465e, c6251n.f74466f);
        boolean zBooleanValue7 = b.f29173z.c(i13).booleanValue();
        g.a.C0051a c0051a = g.a.f4448a;
        if (zBooleanValue7) {
            int i14 = proto.f27234c;
            if ((i14 & 32) == 32 || (i14 & 64) == 64) {
                e10 = this;
                aVar = new a(c6251n.f74461a.f74441a, new A(e10, proto, EnumC6240c.PROPERTY_GETTER));
            } else {
                e10 = this;
                aVar = c0051a;
            }
        } else {
            e10 = this;
            aVar = c0051a;
        }
        p pVarD = p021aj.f.d(proto, gVar);
        N n10 = c6251nA.f74468h;
        AbstractC6333z abstractC6333zG2 = n10.g(pVarD);
        List<g0> listB = n10.b();
        InterfaceC1078k interfaceC1078k2 = c6251n.f74463c;
        InterfaceC1072e interfaceC1072e = interfaceC1078k2 instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1078k2 : null;
        X xH0 = interfaceC1072e != null ? interfaceC1072e.H0() : null;
        int i15 = proto.f27234c;
        p pVarA = (i15 & 32) == 32 ? proto.f27241k : (i15 & 64) == 64 ? gVar.a(proto.l) : null;
        W wH = (pVarA == null || (abstractC6333zG = n10.g(pVarA)) == null) ? null : p151gj.g.h(uVar, abstractC6333zG, aVar);
        List<p> list2 = proto.f27242x;
        if (list2.isEmpty()) {
            list2 = null;
        }
        int i16 = 10;
        if (list2 == null) {
            List<Integer> list3 = proto.f27243y;
            l.f(list3, "getContextReceiverTypeIdList(...)");
            List<Integer> list4 = list3;
            ArrayList arrayList = new ArrayList(p042bi.p.A(list4, 10));
            for (Integer num : list4) {
                l.d(num);
                arrayList.add(gVar.a(num.intValue()));
            }
            list2 = arrayList;
        }
        List<p> list5 = list2;
        ArrayList arrayList2 = new ArrayList(p042bi.p.A(list5, 10));
        int i17 = 0;
        for (Object obj : list5) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                o.z();
                throw null;
            }
            arrayList2.add(p151gj.g.b(uVar, n10.g((p) obj), null, c0051a, i17));
            i17 = i18;
            i16 = i16;
        }
        int i19 = i16;
        uVar.S0(abstractC6333zG2, listB, xH0, wH, arrayList2);
        b.a aVar3 = b.f29152c;
        boolean zBooleanValue8 = aVar3.c(i13).booleanValue();
        b.C0336b c0336b3 = b.f29153d;
        w wVar = (w) c0336b3.c(i13);
        b.C0336b c0336b4 = b.f29154e;
        Yi.j jVar = (Yi.j) c0336b4.c(i13);
        if (wVar == null) {
            b.a(i19);
            throw null;
        }
        if (jVar == null) {
            b.a(11);
            throw null;
        }
        if (zBooleanValue8) {
            z10 = true;
            i11 = 1 << aVar3.f29175a;
        } else {
            z10 = true;
            i11 = 0;
        }
        int number = i11 | (jVar.getNumber() << c0336b4.f29175a) | (wVar.getNumber() << c0336b3.f29175a);
        b.a aVar4 = b.f29146K;
        aVar4.getClass();
        b.a aVar5 = b.f29147L;
        aVar5.getClass();
        b.a aVar6 = b.f29148M;
        aVar6.getClass();
        b0.a aVar7 = b0.f3431a;
        if (zBooleanValue7) {
            int i20 = (proto.f27234c & 256) == 256 ? proto.f27228M : number;
            boolean zBooleanValue9 = aVar4.c(i20).booleanValue();
            boolean zBooleanValue10 = aVar5.c(i20).booleanValue();
            boolean zBooleanValue11 = aVar6.c(i20).booleanValue();
            th2 = null;
            g gVarB2 = e10.b(proto, i20, EnumC6240c.PROPERTY_GETTER);
            if (zBooleanValue9) {
                c0336b2 = c0336b4;
                aVar2 = aVar4;
                c0336b = c0336b3;
                uC = new U(uVar, gVarB2, I.a((Yi.j) c0336b4.c(i20)), J.a((w) c0336b3.c(i20)), !zBooleanValue9, zBooleanValue10, zBooleanValue11, uVar.getKind(), null, aVar7);
            } else {
                c0336b = c0336b3;
                c0336b2 = c0336b4;
                aVar2 = aVar4;
                uC = p151gj.g.c(uVar, gVarB2);
            }
            u9 = uC;
            u9.P0(uVar.getReturnType());
        } else {
            th2 = null;
            c6251nA = c6251nA;
            c0336b = c0336b3;
            aVar5 = aVar5;
            c0336b2 = c0336b4;
            aVar6 = aVar6;
            z10 = z10;
            number = number;
            aVar2 = aVar4;
            u9 = null;
        }
        if (b.f29136A.c(i13).booleanValue()) {
            int i21 = (proto.f27234c & 512) == 512 ? proto.f27229Q : number;
            boolean zBooleanValue12 = aVar2.c(i21).booleanValue();
            boolean zBooleanValue13 = aVar5.c(i21).booleanValue();
            boolean zBooleanValue14 = aVar6.c(i21).booleanValue();
            EnumC6240c enumC6240c = EnumC6240c.PROPERTY_SETTER;
            e11 = this;
            g gVarB3 = e11.b(proto, i21, enumC6240c);
            if (zBooleanValue12) {
                V v9 = new V(uVar, gVarB3, I.a((Yi.j) c0336b2.c(i21)), J.a((w) c0336b.c(i21)), !zBooleanValue12, zBooleanValue13, zBooleanValue14, uVar.getKind(), null, aVar7);
                C6251n c6251n2 = c6251nA;
                n0 n0Var = (n0) p042bi.v.z0(c6251n2.a(v9, x.f36258a, c6251n2.f74462b, c6251n2.f74464d, c6251n2.f74465e, c6251n2.f74466f).f74469i.g(Bd.c.l(proto.f27227L), proto, enumC6240c));
                if (n0Var == null) {
                    V.I0(6);
                    throw th2;
                }
                v9.f6462y = n0Var;
                D10 = v9;
            } else {
                D10 = p151gj.g.d(uVar, gVarB3);
            }
        } else {
            e11 = this;
            D10 = th2;
        }
        if (b.f29139D.c(i13).booleanValue()) {
            uVar.M0(th2, new w(e11, proto, uVar));
        }
        InterfaceC1078k interfaceC1078k3 = c6251n.f74463c;
        InterfaceC1072e interfaceC1072e2 = interfaceC1078k3 instanceof InterfaceC1072e ? (InterfaceC1072e) interfaceC1078k3 : null;
        if ((interfaceC1072e2 != null ? interfaceC1072e2.getKind() : null) == EnumC1073f.ANNOTATION_CLASS) {
            uVar.M0(null, new x(e11, proto, uVar));
        }
        uVar.Q0(u9, D10, new A(e11.c(proto, false), uVar), new A(e11.c(proto, z10), uVar));
        return uVar;
    }

    public final List g(List list, h.d dVar, EnumC6240c enumC6240c) {
        E e10 = this;
        C6251n c6251n = e10.f74386a;
        InterfaceC1078k interfaceC1078k = c6251n.f74463c;
        l.e(interfaceC1078k, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        InterfaceC1068a interfaceC1068a = (InterfaceC1068a) interfaceC1078k;
        InterfaceC1078k interfaceC1078kD = interfaceC1068a.d();
        l.f(interfaceC1078kD, "getContainingDeclaration(...)");
        H hA = e10.a(interfaceC1078kD);
        List list2 = list;
        ArrayList arrayList = new ArrayList(p042bi.p.A(list2, 10));
        int i10 = 0;
        for (Object obj : list2) {
            int i11 = i10 + 1;
            AbstractC6333z abstractC6333zG = null;
            if (i10 < 0) {
                o.z();
                throw null;
            }
            t tVar = (t) obj;
            int i12 = (tVar.f27389c & 1) == 1 ? tVar.f27390d : 0;
            g yVar = (hA == null || !b.f29152c.c(i12).booleanValue()) ? g.a.f4448a : new y(c6251n.f74461a.f74441a, new B(e10, hA, dVar, enumC6240c, i10, tVar));
            f fVarB = F.b(c6251n.f74462b, tVar.f27391e);
            p021aj.g gVar = c6251n.f74464d;
            p pVarE = p021aj.f.e(tVar, gVar);
            N n10 = c6251n.f74468h;
            AbstractC6333z abstractC6333zG2 = n10.g(pVarE);
            boolean zBooleanValue = b.f29143H.c(i12).booleanValue();
            boolean zBooleanValue2 = b.f29144I.c(i12).booleanValue();
            boolean zBooleanValue3 = b.f29145J.c(i12).booleanValue();
            int i13 = tVar.f27389c;
            p pVarA = (i13 & 16) == 16 ? tVar.f27394h : (i13 & 32) == 32 ? gVar.a(tVar.f27395j) : null;
            if (pVarA != null) {
                abstractC6333zG = n10.g(pVarA);
            }
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new e0(interfaceC1068a, null, i10, yVar, fVarB, abstractC6333zG2, zBooleanValue, zBooleanValue2, zBooleanValue3, abstractC6333zG, b0.f3431a));
            e10 = this;
            arrayList = arrayList2;
            i10 = i11;
        }
        return p042bi.v.M0(arrayList);
    }
}
