package p869s7;

import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.p586ui.modal.C15383L;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p118F9.C1365k;
import p195J3.C2533x;
import p212K.C2980U;
import p212K.C3058w;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p345Q9.C4767k;
import p368Rb.C5068n;
import p377S.C5522D0;
import p377S.C5540J0;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5585e0;
import p377S.C5589f1;
import p377S.C5625r1;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p389Sb.C6101n;
import p397T.C6218a;
import p424U5.C6644e;
import p438V0.C7017y;
import p518Z0.AbstractC8041c;
import p539a0.C8365h;
import p568bc.C9916a;
import p568bc.C9922g;
import p757m1.C20542r0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p888u1.C23398c;
import p920w0.C23880C1;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p921w1.C24281v;
import p927w7.C24363i0;
import p984z0.C25506A0;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25617r0;
import p985z1.C25665X;

/* JADX INFO: renamed from: s7.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23086D {
    /* JADX INFO: renamed from: a */
    public static final void m29393a(final List<C23118z> actionList, final boolean z10, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        boolean z11;
        C19981l.m26525g(actionList, "actionList");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-378323991);
        int i12 = (c25613qMo31819i.mo31797C(actionList) ? 4 : 2) | i10 | (c25613qMo31819i.mo31813c(z10) ? 32 : 16);
        if ((i12 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            if (actionList.isEmpty()) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p(i10, actionList, z10) { // from class: s7.A

                        /* JADX INFO: renamed from: a */
                        public final /* synthetic */ List f77052a;

                        /* JADX INFO: renamed from: b */
                        public final /* synthetic */ boolean f77053b;

                        {
                            this.f77052a = actionList;
                            this.f77053b = z10;
                        }

                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(1);
                            C23086D.m29393a(this.f77052a, this.f77053b, (InterfaceC25604n) obj, iM16738m);
                            return Unit.f64582a;
                        }
                    };
                    return;
                }
                return;
            }
            c25613qMo31819i.mo31810P(978758716);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C25506A0(0);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC25617r0 interfaceC25617r0 = (InterfaceC25617r0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C5589f1.m8212w(C5589f1.m8194e(aVar, 1.0f), null, 3), 0.0f, C23087E.f77058a, 1);
            C5584e.l lVar = C5584e.f18974c;
            boolean z12 = true;
            C4276e.a aVar2 = InterfaceC4274c.a.f14532m;
            C5647z c5647zM8244a = C5641x.m8244a(lVar, aVar2, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(aVar, 0.0f, 0.0f, 0.0f, 10, 7);
            c25613qMo31819i.mo31810P(-820336633);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new C4767k(8);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280iM8152j, false, (InterfaceC21233l) objMo31795A2);
            String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.quick_action_title);
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36267u.m24823d(c25613qMo31819i);
            C25519E1 c25519e1 = C5068n.f17225d;
            InterfaceC25604n.a.C26305a c26305a2 = c26305a;
            C23995S5.m30325b(strM6520s, interfaceC4280iM30493b, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36164D, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, c25613qMo31819i, 0, 0, 131064);
            c25613qMo31819i = c25613qMo31819i;
            float f10 = 1.0f;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar, 1.0f);
            c25613qMo31819i.mo31810P(-820325371);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (objMo31795A3 == c26305a2) {
                objMo31795A3 = new C6644e(interfaceC25617r0, 9);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iMo6436d1 = C3058w.m4886b(C20542r0.m27077a(interfaceC4280iM8194e, (InterfaceC21233l) objMo31795A3), C7017y.m9469b(((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36202l, 0.05f), C8365h.m10884a(15)).mo6436d1(new C5585e0(aVar2));
            C5647z c5647zM8244a2 = C5641x.m8244a(lVar, aVar2, c25613qMo31819i, 0);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iMo6436d1, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a2, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1565682580);
            Iterator it = actionList.iterator();
            int i13 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i14 = i13 + 1;
                if (i13 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                final C23118z c23118z = (C23118z) next;
                int i15 = C24363i0.f82327a;
                String str = c23118z.f77182a;
                InterfaceC4280i interfaceC4280iM8149g = C5550O0.m8149g(C5589f1.m8195f(C5589f1.m8194e(aVar, f10), C15383L.f52099n), C15383L.f52098m, C15383L.f52089d);
                c25613qMo31819i.mo31810P(-515583231);
                boolean zMo31809O = c25613qMo31819i.mo31809O(c23118z) | ((i12 & 112) == 32 ? z12 : false);
                Object objMo31795A4 = c25613qMo31819i.mo31795A();
                if (zMo31809O || objMo31795A4 == c26305a2) {
                    objMo31795A4 = new InterfaceC21222a() { // from class: s7.B
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            C23118z c23118z2;
                            C6101n c6101n;
                            if (z10 && (c6101n = (c23118z2 = c23118z).f77185d) != null) {
                                c6101n.invoke(c23118z2.f77184c, c23118z2.f77182a);
                            }
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A4);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM8149g, false, null, null, (InterfaceC21222a) objMo31795A4, 15);
                C5584e.k kVar = C5584e.f18972a;
                C4276e.b bVar2 = InterfaceC4274c.a.f14529j;
                C5574a1 c5574a1M8172a = C5569Y0.m8172a(kVar, bVar2, c25613qMo31819i, 0);
                int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM4801c, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar4 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar4);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                InterfaceC21000g.a.c cVar2 = InterfaceC21000g.a.f68445f;
                C25528H1.m31692c(c5574a1M8172a, cVar2, c25613qMo31819i);
                InterfaceC21000g.a.e eVar2 = InterfaceC21000g.a.f68444e;
                C25528H1.m31692c(interfaceC25533J0M31912T3, eVar2, c25613qMo31819i);
                Integer numValueOf2 = Integer.valueOf(iHashCode3);
                InterfaceC21000g.a.b bVar3 = InterfaceC21000g.a.f68446g;
                C25528H1.m31690a(c25613qMo31819i, numValueOf2, bVar3);
                InterfaceC21000g.a.C26255a c26255a2 = InterfaceC21000g.a.f68447h;
                C25528H1.m31691b(c25613qMo31819i, c26255a2);
                InterfaceC21000g.a.d dVar2 = InterfaceC21000g.a.f68443d;
                C25528H1.m31692c(interfaceC4280iM6435c3, dVar2, c25613qMo31819i);
                AbstractC8041c abstractC8041cM29691a = C23398c.m29691a(c23118z.f77183b, c25613qMo31819i, 0);
                Iterator it2 = it;
                int i16 = i13;
                InterfaceC4280i interfaceC4280iM8136a = C5540J0.m8136a(C5589f1.m8203n(aVar, C23087E.f77059b), 1.0f, false);
                C4276e.b bVar4 = InterfaceC4274c.a.f14530k;
                InterfaceC4280i interfaceC4280iMo6436d2 = interfaceC4280iM8136a.mo6436d1(new C5625r1());
                C25519E1 c25519e2 = C5068n.f17225d;
                InterfaceC25604n.a.C26305a c26305a3 = c26305a2;
                C25613q c25613q = c25613qMo31819i;
                C23984R1.m30321b(abstractC8041cM29691a, null, interfaceC4280iMo6436d2, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36202l, c25613q, 56, 0);
                InterfaceC4280i interfaceC4280iMo6436d3 = C5589f1.m8194e(aVar, 1.0f).mo6436d1(new C5625r1());
                C5647z c5647zM8244a3 = C5641x.m8244a(C5584e.f18974c, aVar2, c25613q, 0);
                int iHashCode4 = Long.hashCode(c25613q.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613q.m31912T();
                InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iMo6436d3, c25613q);
                c25613q.mo31801G();
                if (c25613q.f88052S) {
                    c25613q.mo31802H(aVar4);
                } else {
                    c25613q.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a3, cVar2, c25613q);
                C25528H1.m31692c(interfaceC25533J0M31912T4, eVar2, c25613q);
                C2533x.m4044f(iHashCode4, c25613q, bVar3, c25613q, c26255a2);
                C25528H1.m31692c(interfaceC4280iM6435c4, dVar2, c25613q);
                c25613q.mo31810P(1396161009);
                if (i16 > 0) {
                    i11 = 2;
                    z11 = false;
                    C23880C1.m30274a(C5550O0.m8152j(C5522D0.m8129c(C5589f1.m8211v(C5589f1.m8194e(aVar, 1.0f), bVar2, 2), 0.0f, (-C15383L.f52095j) / 2, z12 ? 1 : 0), 12, 0.0f, 0.0f, 0.0f, 14), C0953M.m1665f(c25613q, R.dimen.line_divider_stroke), 0L, c25613q, 6, 4);
                } else {
                    i11 = 2;
                    z11 = false;
                }
                c25613q.m31917Y(false);
                c25613q.mo31810P(1396178329);
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                InterfaceC4280i interfaceC4280iM8211v = C5589f1.m8211v(C5589f1.m8194e(new C5642x0(1.0f, true), 1.0f), bVar4, i11);
                float f11 = 12;
                C23995S5.m30325b(c23118z.f77182a, C5550O0.m8152j(interfaceC4280iM8211v, f11, 0.0f, f11, 0.0f, 10), ((C9916a) c25613q.mo31835y(c25519e2)).f36202l, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, ((C9922g) c25613q.mo31835y(C5068n.f17226e)).f36263q.m24823d(c25613q), c25613q, 0, 24576, 114680);
                c25613qMo31819i = c25613q;
                C1365k.m2303g(c25613qMo31819i, false, true, true);
                f10 = 1.0f;
                z12 = true;
                i13 = i14;
                it = it2;
                c26305a2 = c26305a3;
            }
            boolean z13 = z12;
            C1365k.m2303g(c25613qMo31819i, false, z13, z13);
        }
        C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new InterfaceC21237p(i10, actionList, z10) { // from class: s7.C

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ List f77056a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ boolean f77057b;

                {
                    this.f77056a = actionList;
                    this.f77057b = z10;
                }

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C23086D.m29393a(this.f77056a, this.f77057b, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
