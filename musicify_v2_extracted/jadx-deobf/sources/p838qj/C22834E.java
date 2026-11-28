package p838qj;

import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import bi.C10086y;
import dj.C18164c;
import dj.C18167f;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p106Ei.AbstractC1160p;
import p106Ei.EnumC1106B;
import p106Ei.EnumC1140f;
import p106Ei.InterfaceC1113I;
import p106Ei.InterfaceC1127X;
import p106Ei.InterfaceC1130a;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1150k;
import p106Ei.InterfaceC1157n0;
import p127Fi.InterfaceC1441g;
import p168Hi.C1977A;
import p168Hi.C1996U;
import p168Hi.C1997V;
import p168Hi.C1998W;
import p168Hi.C2011e0;
import p515Yi.C7998c;
import p515Yi.C8003h;
import p515Yi.C8008m;
import p515Yi.C8011p;
import p515Yi.C8013r;
import p515Yi.C8015t;
import p515Yi.EnumC8004i;
import p515Yi.EnumC8005j;
import p515Yi.EnumC8018w;
import p552aj.C8551b;
import p552aj.C8555f;
import p552aj.C8556g;
import p552aj.C8557h;
import p552aj.InterfaceC8552c;
import p626ej.AbstractC18320h;
import p659gj.C18788g;
import p738kj.C19955d;
import p903uj.AbstractC23607z;
import sj.C23210a;
import sj.C23212c;
import sj.C23219j;
import sj.C23230u;
import sj.C23231v;
import sj.C23234y;

/* JADX INFO: renamed from: qj.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22834E {

    /* JADX INFO: renamed from: a */
    public final C22858n f76100a;

    /* JADX INFO: renamed from: b */
    public final C22850f f76101b;

    public C22834E(C22858n c10) {
        C19981l.m26525g(c10, "c");
        this.f76100a = c10;
        C22856l c22856l = c10.f76176a;
        this.f76101b = new C22850f(c22856l.f76156b, c22856l.f76166l);
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC22837H m29136a(InterfaceC1150k interfaceC1150k) {
        if (interfaceC1150k instanceof InterfaceC1113I) {
            C18164c c18164cMo1823c = ((InterfaceC1113I) interfaceC1150k).mo1823c();
            C22858n c22858n = this.f76100a;
            return new AbstractC22837H.b(c18164cMo1823c, c22858n.f76177b, c22858n.f76179d, c22858n.f76182g);
        }
        if (interfaceC1150k instanceof C23219j) {
            return ((C23219j) interfaceC1150k).f77465Y;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC1441g m29137b(AbstractC18320h.d dVar, int i10, EnumC22847c enumC22847c) {
        return !C8551b.f29566c.m11037c(i10).booleanValue() ? InterfaceC1441g.a.f4468a : new C23234y(this.f76100a.f76176a.f76155a, new C22869y(this, dVar, enumC22847c));
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC1441g m29138c(C8008m c8008m, boolean z10) {
        return !C8551b.f29566c.m11037c(c8008m.f27611d).booleanValue() ? InterfaceC1441g.a.f4468a : new C23234y(this.f76100a.f76176a.f76155a, new C22870z(this, z10, c8008m));
    }

    /* JADX INFO: renamed from: d */
    public final C23212c m29139d(C7998c c7998c, boolean z10) {
        C22858n c22858n = this.f76100a;
        InterfaceC1150k interfaceC1150k = c22858n.f76178c;
        C19981l.m26523e(interfaceC1150k, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        InterfaceC1138e interfaceC1138e = (InterfaceC1138e) interfaceC1150k;
        int i10 = c7998c.f27470d;
        EnumC22847c enumC22847c = EnumC22847c.FUNCTION;
        C23212c c23212c = new C23212c(interfaceC1138e, null, m29137b(c7998c, i10, enumC22847c), z10, InterfaceC1132b.a.DECLARATION, c7998c, c22858n.f76177b, c22858n.f76179d, c22858n.f76180e, c22858n.f76182g, null);
        C22858n c22858nM29165a = c22858n.m29165a(c23212c, C10085x.f36819a, c22858n.f76177b, c22858n.f76179d, c22858n.f76180e, c22858n.f76181f);
        List<C8015t> list = c7998c.f27471e;
        C19981l.m26524f(list, "getValueParameterList(...)");
        c23212c.m3350Y0(c22858nM29165a.f76184i.m29142g(list, c7998c, enumC22847c), C22839J.m29147a((EnumC8018w) C8551b.f29567d.m11038c(c7998c.f27470d)));
        c23212c.m3283V0(interfaceC1138e.mo1865m());
        c23212c.f6393T = interfaceC1138e.mo1226h0();
        c23212c.f6398Y = !C8551b.f29578o.m11037c(c7998c.f27470d).booleanValue();
        return c23212c;
    }

    /* JADX INFO: renamed from: e */
    public final C23231v m29140e(C8003h proto) {
        int i10;
        AbstractC23607z abstractC23607zM29156g;
        C19981l.m26525g(proto, "proto");
        if ((proto.f27542c & 1) == 1) {
            i10 = proto.f27543d;
        } else {
            int i11 = proto.f27544e;
            i10 = ((i11 >> 8) << 6) + (i11 & 63);
        }
        int i12 = i10;
        EnumC22847c enumC22847c = EnumC22847c.FUNCTION;
        InterfaceC1441g interfaceC1441gM29137b = m29137b(proto, i12, enumC22847c);
        int i13 = proto.f27542c;
        int i14 = i13 & 32;
        InterfaceC1441g.a.C25963a c25963a = InterfaceC1441g.a.f4468a;
        C22858n c22858n = this.f76100a;
        InterfaceC1441g c23210a = (i14 == 32 || (i13 & 64) == 64) ? new C23210a(c22858n.f76176a.f76155a, new C22830A(this, proto, enumC22847c)) : c25963a;
        C18164c c18164cM26453g = C19955d.m26453g(c22858n.f76178c);
        int i15 = proto.f27545f;
        InterfaceC8552c interfaceC8552c = c22858n.f76177b;
        C8557h c8557h = c18164cM26453g.m24168a(C22835F.m29144b(interfaceC8552c, i15)).equals(C22840K.f76121a) ? C8557h.f29597b : c22858n.f76180e;
        C18167f c18167fM29144b = C22835F.m29144b(interfaceC8552c, proto.f27545f);
        InterfaceC1132b.a aVarM29148b = C22839J.m29148b((EnumC8004i) C8551b.f29579p.m11038c(i12));
        C8556g c8556g = c22858n.f76179d;
        InterfaceC1441g interfaceC1441g = c23210a;
        C23231v c23231v = new C23231v(c22858n.f76178c, null, interfaceC1441gM29137b, c18167fM29144b, aVarM29148b, proto, c22858n.f76177b, c8556g, c8557h, c22858n.f76182g, null);
        List<C8013r> list = proto.f27548j;
        C19981l.m26524f(list, "getTypeParameterList(...)");
        C22858n c22858nM29165a = c22858n.m29165a(c23231v, list, c22858n.f76177b, c22858n.f76179d, c22858n.f76180e, c22858n.f76181f);
        C8011p c8011pM11048b = C8555f.m11048b(proto, c8556g);
        C22843N c22843n = c22858nM29165a.f76183h;
        C1998W c1998wM24921h = (c8011pM11048b == null || (abstractC23607zM29156g = c22843n.m29156g(c8011pM11048b)) == null) ? null : C18788g.m24921h(c23231v, abstractC23607zM29156g, interfaceC1441g);
        InterfaceC1150k interfaceC1150k = c22858n.f76178c;
        InterfaceC1138e interfaceC1138e = interfaceC1150k instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1150k : null;
        InterfaceC1127X interfaceC1127XMo1867H0 = interfaceC1138e != null ? interfaceC1138e.mo1867H0() : null;
        List<C8011p> list2 = proto.f27551x;
        if (list2.isEmpty()) {
            list2 = null;
        }
        if (list2 == null) {
            List<Integer> list3 = proto.f27552y;
            C19981l.m26524f(list3, "getContextReceiverTypeIdList(...)");
            List<Integer> list4 = list3;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(list4, 10));
            for (Integer num : list4) {
                C19981l.m26522d(num);
                arrayList.add(c8556g.m11052a(num.intValue()));
            }
            list2 = arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        int i16 = 0;
        for (Object obj : list2) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                C10076o.m14396z();
                throw null;
            }
            C1998W c1998wM24915b = C18788g.m24915b(c23231v, c22843n.m29156g((C8011p) obj), null, c25963a, i16);
            if (c1998wM24915b != null) {
                arrayList2.add(c1998wM24915b);
            }
            i16 = i17;
        }
        List<InterfaceC1143g0> listM29153b = c22843n.m29153b();
        List<C8015t> list5 = proto.f27535L;
        C19981l.m26524f(list5, "getValueParameterList(...)");
        c23231v.mo3317a1(c1998wM24921h, interfaceC1127XMo1867H0, arrayList2, listM29153b, c22858nM29165a.f76184i.m29142g(list5, proto, EnumC22847c.FUNCTION), c22843n.m29156g(C8555f.m11049c(proto, c8556g)), C22838I.m29146a((EnumC8005j) C8551b.f29568e.m11038c(i12)), C22839J.m29147a((EnumC8018w) C8551b.f29567d.m11038c(i12)), C10086y.f36820a);
        c23231v.f6414y = C8551b.f29580q.m11037c(i12).booleanValue();
        c23231v.f6389H = C8551b.f29581r.m11037c(i12).booleanValue();
        c23231v.f6390L = C8551b.f29584u.m11037c(i12).booleanValue();
        c23231v.f6391M = C8551b.f29582s.m11037c(i12).booleanValue();
        c23231v.f6392Q = C8551b.f29583t.m11037c(i12).booleanValue();
        c23231v.f6397X = C8551b.f29585v.m11037c(i12).booleanValue();
        c23231v.f6393T = C8551b.f29586w.m11037c(i12).booleanValue();
        c23231v.f6398Y = !C8551b.f29587x.m11037c(i12).booleanValue();
        c22858n.f76176a.f76167m.getClass();
        return c23231v;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0104  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v12, types: [tj.j] */
    /* JADX WARN: Type inference failed for: r4v0, types: [Ei.U, Ei.a, Hi.T, Hi.g0, Hi.t, sj.u] */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19, types: [Hi.V] */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX INFO: renamed from: f */
    public final C23230u m29141f(C8008m proto) throws Throwable {
        int i10;
        C22834E c22834e;
        InterfaceC1441g c23210a;
        boolean z10;
        int i11;
        Throwable th2;
        C8551b.b bVar;
        C8551b.b bVar2;
        C8551b.a aVar;
        C1996U c1996u;
        C22834E c22834e2;
        ?? M24917d;
        C1996U c1996uM24916c;
        AbstractC23607z abstractC23607zM29156g;
        C19981l.m26525g(proto, "proto");
        if ((proto.f27610c & 1) == 1) {
            i10 = proto.f27611d;
        } else {
            int i12 = proto.f27612e;
            i10 = ((i12 >> 8) << 6) + (i12 & 63);
        }
        C22858n c22858n = this.f76100a;
        InterfaceC1150k interfaceC1150k = c22858n.f76178c;
        InterfaceC1441g interfaceC1441gM29137b = m29137b(proto, i10, EnumC22847c.PROPERTY);
        EnumC1106B enumC1106BM29146a = C22838I.m29146a((EnumC8005j) C8551b.f29568e.m11038c(i10));
        AbstractC1160p abstractC1160pM29147a = C22839J.m29147a((EnumC8018w) C8551b.f29567d.m11038c(i10));
        boolean zBooleanValue = C8551b.f29588y.m11037c(i10).booleanValue();
        C18167f c18167fM29144b = C22835F.m29144b(c22858n.f76177b, proto.f27613f);
        InterfaceC1132b.a aVarM29148b = C22839J.m29148b((EnumC8004i) C8551b.f29579p.m11038c(i10));
        boolean zBooleanValue2 = C8551b.f29552C.m11037c(i10).booleanValue();
        boolean zBooleanValue3 = C8551b.f29551B.m11037c(i10).booleanValue();
        boolean zBooleanValue4 = C8551b.f29554E.m11037c(i10).booleanValue();
        boolean zBooleanValue5 = C8551b.f29555F.m11037c(i10).booleanValue();
        boolean zBooleanValue6 = C8551b.f29556G.m11037c(i10).booleanValue();
        int i13 = i10;
        C8556g c8556g = c22858n.f76179d;
        ?? c23230u = new C23230u(interfaceC1150k, null, interfaceC1441gM29137b, enumC1106BM29146a, abstractC1160pM29147a, zBooleanValue, c18167fM29144b, aVarM29148b, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue5, zBooleanValue6, proto, c22858n.f76177b, c8556g, c22858n.f76180e, c22858n.f76182g);
        List<C8013r> list = proto.f27616j;
        C19981l.m26524f(list, "getTypeParameterList(...)");
        C22858n c22858nM29165a = c22858n.m29165a(c23230u, list, c22858n.f76177b, c22858n.f76179d, c22858n.f76180e, c22858n.f76181f);
        boolean zBooleanValue7 = C8551b.f29589z.m11037c(i13).booleanValue();
        InterfaceC1441g.a.C25963a c25963a = InterfaceC1441g.a.f4468a;
        if (zBooleanValue7) {
            int i14 = proto.f27610c;
            if ((i14 & 32) == 32 || (i14 & 64) == 64) {
                c22834e = this;
                c23210a = new C23210a(c22858n.f76176a.f76155a, new C22830A(c22834e, proto, EnumC22847c.PROPERTY_GETTER));
            } else {
                c22834e = this;
                c23210a = c25963a;
            }
        } else {
            c22834e = this;
            c23210a = c25963a;
        }
        C8011p c8011pM11050d = C8555f.m11050d(proto, c8556g);
        C22843N c22843n = c22858nM29165a.f76183h;
        AbstractC23607z abstractC23607zM29156g2 = c22843n.m29156g(c8011pM11050d);
        List<InterfaceC1143g0> listM29153b = c22843n.m29153b();
        InterfaceC1150k interfaceC1150k2 = c22858n.f76178c;
        InterfaceC1138e interfaceC1138e = interfaceC1150k2 instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1150k2 : null;
        InterfaceC1127X interfaceC1127XMo1867H0 = interfaceC1138e != null ? interfaceC1138e.mo1867H0() : null;
        int i15 = proto.f27610c;
        C8011p c8011pM11052a = (i15 & 32) == 32 ? proto.f27617k : (i15 & 64) == 64 ? c8556g.m11052a(proto.f27618l) : null;
        C1998W c1998wM24921h = (c8011pM11052a == null || (abstractC23607zM29156g = c22843n.m29156g(c8011pM11052a)) == null) ? null : C18788g.m24921h(c23230u, abstractC23607zM29156g, c23210a);
        List<C8011p> list2 = proto.f27619x;
        if (list2.isEmpty()) {
            list2 = null;
        }
        int i16 = 10;
        if (list2 == null) {
            List<Integer> list3 = proto.f27620y;
            C19981l.m26524f(list3, "getContextReceiverTypeIdList(...)");
            List<Integer> list4 = list3;
            ArrayList arrayList = new ArrayList(C10077p.m14397A(list4, 10));
            for (Integer num : list4) {
                C19981l.m26522d(num);
                arrayList.add(c8556g.m11052a(num.intValue()));
            }
            list2 = arrayList;
        }
        List<C8011p> list5 = list2;
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(list5, 10));
        int i17 = 0;
        for (Object obj : list5) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                C10076o.m14396z();
                throw null;
            }
            arrayList2.add(C18788g.m24915b(c23230u, c22843n.m29156g((C8011p) obj), null, c25963a, i17));
            i17 = i18;
            i16 = i16;
        }
        int i19 = i16;
        c23230u.m3302S0(abstractC23607zM29156g2, listM29153b, interfaceC1127XMo1867H0, c1998wM24921h, arrayList2);
        C8551b.a aVar2 = C8551b.f29566c;
        boolean zBooleanValue8 = aVar2.m11037c(i13).booleanValue();
        C8551b.b bVar3 = C8551b.f29567d;
        EnumC8018w enumC8018w = (EnumC8018w) bVar3.m11038c(i13);
        C8551b.b bVar4 = C8551b.f29568e;
        EnumC8005j enumC8005j = (EnumC8005j) bVar4.m11038c(i13);
        if (enumC8018w == null) {
            C8551b.m11036a(i19);
            throw null;
        }
        if (enumC8005j == null) {
            C8551b.m11036a(11);
            throw null;
        }
        if (zBooleanValue8) {
            z10 = true;
            i11 = 1 << aVar2.f29591a;
        } else {
            z10 = true;
            i11 = 0;
        }
        int number = i11 | (enumC8005j.getNumber() << bVar4.f29591a) | (enumC8018w.getNumber() << bVar3.f29591a);
        C8551b.a aVar3 = C8551b.f29560K;
        aVar3.getClass();
        C8551b.a aVar4 = C8551b.f29561L;
        aVar4.getClass();
        C8551b.a aVar5 = C8551b.f29562M;
        aVar5.getClass();
        InterfaceC1133b0.a aVar6 = InterfaceC1133b0.f3439a;
        if (zBooleanValue7) {
            int i20 = (proto.f27610c & 256) == 256 ? proto.f27604M : number;
            boolean zBooleanValue9 = aVar3.m11037c(i20).booleanValue();
            boolean zBooleanValue10 = aVar4.m11037c(i20).booleanValue();
            boolean zBooleanValue11 = aVar5.m11037c(i20).booleanValue();
            th2 = null;
            InterfaceC1441g interfaceC1441gM29137b2 = c22834e.m29137b(proto, i20, EnumC22847c.PROPERTY_GETTER);
            if (zBooleanValue9) {
                bVar2 = bVar4;
                aVar = aVar3;
                bVar = bVar3;
                c1996uM24916c = new C1996U(c23230u, interfaceC1441gM29137b2, C22838I.m29146a((EnumC8005j) bVar4.m11038c(i20)), C22839J.m29147a((EnumC8018w) bVar3.m11038c(i20)), !zBooleanValue9, zBooleanValue10, zBooleanValue11, c23230u.getKind(), null, aVar6);
            } else {
                bVar = bVar3;
                bVar2 = bVar4;
                aVar = aVar3;
                c1996uM24916c = C18788g.m24916c(c23230u, interfaceC1441gM29137b2);
            }
            c1996u = c1996uM24916c;
            c1996u.m3307P0(c23230u.getReturnType());
        } else {
            th2 = null;
            c22858nM29165a = c22858nM29165a;
            bVar = bVar3;
            aVar4 = aVar4;
            bVar2 = bVar4;
            aVar5 = aVar5;
            z10 = z10;
            number = number;
            aVar = aVar3;
            c1996u = null;
        }
        if (C8551b.f29550A.m11037c(i13).booleanValue()) {
            int i21 = (proto.f27610c & 512) == 512 ? proto.f27605Q : number;
            boolean zBooleanValue12 = aVar.m11037c(i21).booleanValue();
            boolean zBooleanValue13 = aVar4.m11037c(i21).booleanValue();
            boolean zBooleanValue14 = aVar5.m11037c(i21).booleanValue();
            EnumC22847c enumC22847c = EnumC22847c.PROPERTY_SETTER;
            c22834e2 = this;
            InterfaceC1441g interfaceC1441gM29137b3 = c22834e2.m29137b(proto, i21, enumC22847c);
            if (zBooleanValue12) {
                C1997V c1997v = new C1997V(c23230u, interfaceC1441gM29137b3, C22838I.m29146a((EnumC8005j) bVar2.m11038c(i21)), C22839J.m29147a((EnumC8018w) bVar.m11038c(i21)), !zBooleanValue12, zBooleanValue13, zBooleanValue14, c23230u.getKind(), null, aVar6);
                C22858n c22858n2 = c22858nM29165a;
                InterfaceC1157n0 interfaceC1157n0 = (InterfaceC1157n0) C10083v.m14470z0(c22858n2.m29165a(c1997v, C10085x.f36819a, c22858n2.f76177b, c22858n2.f76179d, c22858n2.f76180e, c22858n2.f76181f).f76184i.m29142g(C0354c.m568l(proto.f27603L), proto, enumC22847c));
                if (interfaceC1157n0 == null) {
                    C1997V.m3308I0(6);
                    throw th2;
                }
                c1997v.f6523y = interfaceC1157n0;
                M24917d = c1997v;
            } else {
                M24917d = C18788g.m24917d(c23230u, interfaceC1441gM29137b3);
            }
        } else {
            c22834e2 = this;
            M24917d = th2;
        }
        if (C8551b.f29553D.m11037c(i13).booleanValue()) {
            c23230u.m3336M0(th2, new C22867w(c22834e2, proto, c23230u));
        }
        InterfaceC1150k interfaceC1150k3 = c22858n.f76178c;
        InterfaceC1138e interfaceC1138e2 = interfaceC1150k3 instanceof InterfaceC1138e ? (InterfaceC1138e) interfaceC1150k3 : null;
        if ((interfaceC1138e2 != null ? interfaceC1138e2.getKind() : null) == EnumC1140f.ANNOTATION_CLASS) {
            c23230u.m3336M0(null, new C22868x(c22834e2, proto, c23230u));
        }
        c23230u.m3300Q0(c1996u, M24917d, new C1977A(c22834e2.m29138c(proto, false), c23230u), new C1977A(c22834e2.m29138c(proto, z10), c23230u));
        return c23230u;
    }

    /* JADX INFO: renamed from: g */
    public final List m29142g(List list, AbstractC18320h.d dVar, EnumC22847c enumC22847c) {
        C22834E c22834e = this;
        C22858n c22858n = c22834e.f76100a;
        InterfaceC1150k interfaceC1150k = c22858n.f76178c;
        C19981l.m26523e(interfaceC1150k, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        InterfaceC1130a interfaceC1130a = (InterfaceC1130a) interfaceC1150k;
        InterfaceC1150k interfaceC1150kMo1223d = interfaceC1130a.mo1223d();
        C19981l.m26524f(interfaceC1150kMo1223d, "getContainingDeclaration(...)");
        AbstractC22837H abstractC22837HM29136a = c22834e.m29136a(interfaceC1150kMo1223d);
        List list2 = list;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list2, 10));
        int i10 = 0;
        for (Object obj : list2) {
            int i11 = i10 + 1;
            AbstractC23607z abstractC23607zM29156g = null;
            if (i10 < 0) {
                C10076o.m14396z();
                throw null;
            }
            C8015t c8015t = (C8015t) obj;
            int i12 = (c8015t.f27774c & 1) == 1 ? c8015t.f27775d : 0;
            InterfaceC1441g c23234y = (abstractC22837HM29136a == null || !C8551b.f29566c.m11037c(i12).booleanValue()) ? InterfaceC1441g.a.f4468a : new C23234y(c22858n.f76176a.f76155a, new C22831B(c22834e, abstractC22837HM29136a, dVar, enumC22847c, i10, c8015t));
            C18167f c18167fM29144b = C22835F.m29144b(c22858n.f76177b, c8015t.f27776e);
            C8556g c8556g = c22858n.f76179d;
            C8011p c8011pM11051e = C8555f.m11051e(c8015t, c8556g);
            C22843N c22843n = c22858n.f76183h;
            AbstractC23607z abstractC23607zM29156g2 = c22843n.m29156g(c8011pM11051e);
            boolean zBooleanValue = C8551b.f29557H.m11037c(i12).booleanValue();
            boolean zBooleanValue2 = C8551b.f29558I.m11037c(i12).booleanValue();
            boolean zBooleanValue3 = C8551b.f29559J.m11037c(i12).booleanValue();
            int i13 = c8015t.f27774c;
            C8011p c8011pM11052a = (i13 & 16) == 16 ? c8015t.f27779h : (i13 & 32) == 32 ? c8556g.m11052a(c8015t.f27780j) : null;
            if (c8011pM11052a != null) {
                abstractC23607zM29156g = c22843n.m29156g(c8011pM11052a);
            }
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new C2011e0(interfaceC1130a, null, i10, c23234y, c18167fM29144b, abstractC23607zM29156g2, zBooleanValue, zBooleanValue2, zBooleanValue3, abstractC23607zM29156g, InterfaceC1133b0.f3439a));
            c22834e = this;
            arrayList = arrayList2;
            i10 = i11;
        }
        return C10083v.m14426M0(arrayList);
    }
}
