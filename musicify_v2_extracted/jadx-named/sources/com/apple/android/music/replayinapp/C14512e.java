package com.apple.android.music.replayinapp;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.replayinapp.C14512e;
import com.apple.android.music.utils.C15564i;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20279r;
import p048C4.C0558f;
import p151H0.C1853i;
import p195J3.C2533x;
import p212K.C3058w;
import p253M0.C3586s;
import p292Nj.C4060K;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5642x0;
import p377S.InterfaceC5577b1;
import p397T.C6218a;
import p438V0.C6981a0;
import p539a0.C8364g;
import p558b0.C9611K;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9922g;
import p568bc.C9927l;
import p757m1.C20534n0;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p888u1.C23401f;
import p920w0.C23871B;
import p920w0.C23878C;
import p920w0.C23941L;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p920w0.C24179r;
import p927w7.C24372n;
import p930wa.C24583P;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p985z1.C25665X;

/* JADX INFO: renamed from: com.apple.android.music.replayinapp.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C14512e {

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity f49871a;

        public a(MediaEntity mediaEntity) {
            this.f49871a = mediaEntity;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC5577b1 Button = interfaceC5577b1;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(Button, "$this$Button");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C4276e.b bVar = InterfaceC4274c.a.f14530k;
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, bVar, interfaceC25604n2, 48);
                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, interfaceC25604n2);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                String strM19433p = null;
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
                C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                MediaEntity mediaEntity = this.f49871a;
                Attributes attributes = mediaEntity.getAttributes();
                Integer year = attributes != null ? attributes.getYear() : null;
                Attributes attributes2 = mediaEntity.getAttributes();
                if (C19981l.m26521c(attributes2 != null ? attributes2.getPeriod() : null, "all-time")) {
                    strM19433p = mediaEntity.getTitle();
                } else if (year != null) {
                    strM19433p = C15564i.m19433p(year.intValue());
                }
                String str = strM19433p;
                interfaceC25604n2.mo31810P(-1392837565);
                if (str != null) {
                    C23995S5.m30325b(str, null, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36258l.m24823d(interfaceC25604n2), interfaceC25604n2, 0, 0, 131066);
                    interfaceC25604n2 = interfaceC25604n2;
                }
                interfaceC25604n2.mo31804J();
                C23984R1.m30322c(C23401f.m29694b(R.drawable.ic_actionsheet_chevron_down, interfaceC25604n2, 54), null, null, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z, interfaceC25604n2, 48, 4);
                interfaceC25604n2.mo31831u();
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m18815a(InterfaceC14526s.d yearSelectorUiState, final MediaEntity selectedYear, final InterfaceC21233l onYearSelected, final InterfaceC21233l interfaceC21233l, InterfaceC25604n interfaceC25604n, final int i10) {
        InterfaceC14526s.d dVar;
        C25613q c25613q;
        C19981l.m26525g(yearSelectorUiState, "yearSelectorUiState");
        C19981l.m26525g(selectedYear, "selectedYear");
        C19981l.m26525g(onYearSelected, "onYearSelected");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-160662838);
        int i11 = i10 | (c25613qMo31819i.mo31797C(yearSelectorUiState) ? 4 : 2) | (c25613qMo31819i.mo31797C(selectedYear) ? 32 : 16) | (c25613qMo31819i.mo31797C(onYearSelected) ? 256 : 128) | (c25613qMo31819i.mo31797C(interfaceC21233l) ? 2048 : 1024);
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
            dVar = yearSelectorUiState;
        } else {
            c25613qMo31819i.mo31810P(-81918568);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C0558f.m1093h(Boolean.FALSE);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            c25613qMo31819i.mo31810P(-81915041);
            boolean z10 = (i11 & 7168) == 2048;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C3586s(interfaceC21233l, 13);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM27074a = C20534n0.m27074a(aVar, (InterfaceC21233l) objMo31795A2);
            C25519E1 c25519e1 = C5068n.f17224c;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(interfaceC4280iM27074a, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b, 0.0f, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b, C24583P.f83810d, 2);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14531l, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8152j, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5574a1M8172a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar2 = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar2, c25613qMo31819i);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C5642x0 c5642x0 = new C5642x0(1.0f, true);
            String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.replay);
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36248b.m24823d(c25613qMo31819i);
            C25519E1 c25519e2 = C5068n.f17225d;
            C23995S5.m30325b(strM6520s, c5642x0, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, c25613qMo31819i, 0, 0, 131064);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(aVar, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar2, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1534209819);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (objMo31795A3 == c26305a) {
                objMo31795A3 = new C24372n(interfaceC25623t0, 1);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            m18816b(selectedYear, (InterfaceC21222a) objMo31795A3, c25613qMo31819i, ((i11 >> 3) & 14) | 48);
            InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C5589f1.m8209t(aVar, C24583P.f83807a, 0.0f, 2), ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36207q, C6981a0.f23513a);
            boolean zBooleanValue = ((Boolean) interfaceC25623t0.getValue()).booleanValue();
            c25613qMo31819i.mo31810P(-1534198738);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (objMo31795A4 == c26305a) {
                objMo31795A4 = new C9611K(interfaceC25623t0, 2);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            c25613qMo31819i.m31917Y(false);
            dVar = yearSelectorUiState;
            C24179r.m30429a(zBooleanValue, (InterfaceC21222a) objMo31795A4, interfaceC4280iM4886b, 0L, null, null, null, 0L, 0.0f, 0.0f, C1853i.m3073c(947892251, true, new C14510d(dVar, onYearSelected, interfaceC25623t0), c25613qMo31819i), c25613qMo31819i, 48, 2040);
            c25613q = c25613qMo31819i;
            c25613q.m31917Y(true);
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            final InterfaceC14526s.d dVar3 = dVar;
            c25550s0M31919a0.f87827d = new InterfaceC21237p(selectedYear, onYearSelected, interfaceC21233l, i10) { // from class: wa.N

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ MediaEntity f83797b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21233l f83798c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21233l f83799d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21233l interfaceC21233l2 = this.f83798c;
                    InterfaceC21233l interfaceC21233l3 = this.f83799d;
                    C14512e.m18815a(this.f83796a, this.f83797b, interfaceC21233l2, interfaceC21233l3, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m18816b(MediaEntity mediaEntity, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        int i12 = 3;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1185834926);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(mediaEntity) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(InterfaceC4280i.a.f14547a, C24583P.f83809c);
            C5559T0 c5559t0 = C23878C.f79777a;
            C23871B c23871bM30270a = C23878C.m30270a(((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36214x, 0L, 0L, 0L, c25613qMo31819i, 14);
            C8364g c8364g = ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36233i;
            float f10 = C24583P.f83808b;
            C23941L.m30292a(interfaceC21222a, interfaceC4280iM8195f, false, c8364g, c23871bM30270a, null, null, C5550O0.m8144b(f10, 0.0f, f10, 0.0f, 10), null, C1853i.m3073c(-1180206658, true, new a(mediaEntity), c25613qMo31819i), c25613qMo31819i, ((i11 >> 3) & 14) | 817889328, 356);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C20279r(i10, i12, mediaEntity, interfaceC21222a);
        }
    }
}
