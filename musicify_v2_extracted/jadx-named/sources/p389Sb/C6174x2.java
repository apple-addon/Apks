package p389Sb;

import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p039Bh.C0404b;
import p064Ck.C0657E;
import p089E1.C0953M;
import p195J3.C2533x;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p388Sa.C5780Q;
import p397T.C6218a;
import p517Z.C8029c;
import p568bc.C9916a;
import p568bc.C9922g;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p920w0.C23995S5;
import p920w0.C24225x3;
import p920w0.C24239z3;
import p921w1.C24271l;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.x2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6174x2 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v9 */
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
    /* JADX INFO: renamed from: a */
    public static final void m8451a(List<C5780Q> list, Serializable serializable, InterfaceC21233l<? super Serializable, Unit> interfaceC21233l, InterfaceC25604n interfaceC25604n, int i10) {
        ?? r10;
        float fM1665f;
        C25613q c25613q;
        List<C5780Q> selections = list;
        Object selected = serializable;
        Object onSelect = interfaceC21233l;
        int i11 = 2;
        C19981l.m26525g(selections, "selections");
        C19981l.m26525g(selected, "selected");
        C19981l.m26525g(onSelect, "onSelect");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1148154018);
        int i12 = i10 | (c25613qMo31819i.mo31797C(selections) ? 4 : 2) | (c25613qMo31819i.mo31797C(selected) ? 32 : 16) | (c25613qMo31819i.mo31797C(onSelect) ? 256 : 128);
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            float f10 = 0.0f;
            InterfaceC4280i interfaceC4280iM726g = C0404b.m726g(C5550O0.m8150h(aVar, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), 0.0f, 2));
            C5584e.l lVar = C5584e.f18974c;
            C4276e.a aVar2 = InterfaceC4274c.a.f14532m;
            C5647z c5647zM8244a = C5641x.m8244a(lVar, aVar2, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM726g, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            boolean z10 = true;
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1722430437);
            Iterator it = selections.iterator();
            int i13 = 0;
            C25613q c25613q2 = c25613qMo31819i;
            while (it.hasNext()) {
                Object next = it.next();
                int i14 = i13 + 1;
                if (i13 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                C5780Q c5780q = (C5780Q) next;
                boolean zEquals = selected.equals(c5780q.f19479a);
                boolean z11 = i13 == 0 ? z10 : false;
                boolean z12 = i13 == selections.size() + (-1) ? z10 : false;
                InterfaceC4280i interfaceC4280iM8197h = C5589f1.m8197h(C5589f1.m8194e(aVar, 1.0f), C0953M.m1665f(c25613q2, R.dimen.preference_view_height), f10, i11);
                C24271l c24271l = new C24271l(3);
                c25613q2.mo31810P(-7472479);
                boolean zMo31797C = ((i12 & 896) == 256 ? z10 : false) | c25613q2.mo31797C(c5780q);
                Object objMo31795A = c25613q2.mo31795A();
                if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C0657E(onSelect, i11, c5780q);
                    c25613q2.mo31830t(objMo31795A);
                }
                c25613q2.m31917Y(false);
                InterfaceC4280i interfaceC4280iM10559b = C8029c.m10559b(interfaceC4280iM8197h, zEquals, false, c24271l, (InterfaceC21222a) objMo31795A, 10);
                C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613q2, 48);
                int iHashCode2 = Long.hashCode(c25613q2.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613q2.m31912T();
                InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM10559b, c25613q2);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar4 = InterfaceC21000g.a.f68441b;
                c25613q2.mo31801G();
                if (c25613q2.f88052S) {
                    c25613q2.mo31802H(aVar4);
                } else {
                    c25613q2.mo31828r();
                }
                InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
                C25528H1.m31692c(c5574a1M8172a, cVar, c25613q2);
                InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
                C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613q2);
                Integer numValueOf = Integer.valueOf(iHashCode2);
                InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
                C25528H1.m31690a(c25613q2, numValueOf, bVar);
                InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
                C25528H1.m31691b(c25613q2, c26255a);
                InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
                C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613q2);
                int i15 = i12;
                InterfaceC4280i.a aVar5 = aVar;
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                C5642x0 c5642x0 = new C5642x0(1.0f, z10);
                C5647z c5647zM8244a2 = C5641x.m8244a(C5584e.f18974c, aVar2, c25613q2, 0);
                int iHashCode3 = Long.hashCode(c25613q2.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613q2.m31912T();
                InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(c5642x0, c25613q2);
                c25613q2.mo31801G();
                if (c25613q2.f88052S) {
                    c25613q2.mo31802H(aVar4);
                } else {
                    c25613q2.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a2, cVar, c25613q2);
                C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613q2);
                C2533x.m4044f(iHashCode3, c25613q2, bVar, c25613q2, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613q2);
                C25519E1 c25519e1 = C5068n.f17225d;
                long j10 = ((C9916a) c25613q2.mo31835y(c25519e1)).f36216z;
                C25519E1 c25519e2 = C5068n.f17226e;
                C25613q c25613q3 = c25613q2;
                C4276e.a aVar6 = aVar2;
                Iterator it2 = it;
                C23995S5.m30325b(c5780q.f19480b, null, j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613q2.mo31835y(c25519e2)).f36258l.m24823d(c25613q2), c25613q3, 0, 0, 131066);
                C25613q c25613q4 = c25613q3;
                c25613q4.mo31810P(-215258267);
                String str = c5780q.f19481c;
                C25613q c25613q5 = c25613q4;
                if (str != null) {
                    C23995S5.m30325b(str, null, ((C9916a) c25613q4.mo31835y(c25519e1)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613q4.mo31835y(c25519e2)).f36263q.m24823d(c25613q4), c25613q4, 0, 0, 131066);
                    c25613q5 = c25613q4;
                    Unit unit = Unit.f64582a;
                }
                c25613q5.m31917Y(false);
                c25613q5.m31917Y(true);
                InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(aVar5, C0953M.m1665f(c25613q5, R.dimen.padding_8), 0.0f, 0.0f, 0.0f, 14);
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                int iHashCode4 = Long.hashCode(c25613q5.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613q5.m31912T();
                InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM8152j, c25613q5);
                c25613q5.mo31801G();
                if (c25613q5.f88052S) {
                    c25613q5.mo31802H(aVar4);
                } else {
                    c25613q5.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613q5);
                C25528H1.m31692c(interfaceC25533J0M31912T4, eVar, c25613q5);
                C2533x.m4044f(iHashCode4, c25613q5, bVar, c25613q5, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c4, dVar, c25613q5);
                C24225x3 c24225x3 = new C24225x3(((C9916a) c25613q5.mo31835y(c25519e1)).f36170J, ((C9916a) c25613q5.mo31835y(c25519e1)).f36213w, ((C9916a) c25613q5.mo31835y(c25519e1)).f36213w, ((C9916a) c25613q5.mo31835y(c25519e1)).f36213w);
                c25613q5.mo31810P(-215222170);
                if (z11) {
                    r10 = 0;
                    fM1665f = 0;
                } else {
                    r10 = 0;
                    fM1665f = C0953M.m1665f(c25613q5, R.dimen.padding_8);
                }
                float f11 = fM1665f;
                c25613q5.m31917Y(r10);
                c25613q5.mo31810P(-215211195);
                float fM1665f2 = z12 ? (float) r10 : C0953M.m1665f(c25613q5, R.dimen.padding_8);
                c25613q5.m31917Y(r10);
                C24239z3.m30455a(zEquals, C5550O0.m8152j(aVar5, 0.0f, f11, 0.0f, fM1665f2, 5), false, c24225x3, c25613q5, 48, 40);
                c25613q5.m31917Y(true);
                c25613q5.m31917Y(true);
                selections = list;
                selected = serializable;
                onSelect = interfaceC21233l;
                z10 = true;
                i13 = i14;
                i12 = i15;
                it = it2;
                aVar2 = aVar6;
                f10 = 0.0f;
                aVar = aVar5;
                i11 = 2;
                c25613q2 = c25613q5;
            }
            c25613q2.m31917Y(false);
            c25613q2.m31917Y(z10);
            c25613q = c25613q2;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6167w2(list, serializable, interfaceC21233l, i10);
        }
    }
}
