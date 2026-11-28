package com.apple.android.music.p586ui.modal;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player2.C13942O;
import com.google.android.exoplayer2.C16311C;
import java.io.File;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p064Ck.C0695i0;
import p118F9.C1365k;
import p151H0.C1853i;
import p195J3.C2533x;
import p212K.C2942A0;
import p212K.C2980U;
import p234L0.C3411d;
import p279N5.C3861P;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5581d;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5641x;
import p377S.C5647z;
import p377S.InterfaceC5512A;
import p438V0.C7017y;
import p457W.C7340n;
import p503Y5.C7936s;
import p546a7.C8429b;
import p567b9.C9875a0;
import p568bc.C9921f;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p920w0.C23955N;
import p920w0.C23958N2;
import p920w0.C23996T;
import p920w0.C24154n4;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15367D {

    /* JADX INFO: renamed from: com.apple.android.music.ui.modal.D$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C15417b1 f52037a;

        public a(C15417b1 c15417b1) {
            this.f52037a = c15417b1;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC5512A Card = interfaceC5512A;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(Card, "$this$Card");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C15406X c15406x = this.f52037a.f52228a;
                if (c15406x != null) {
                    ContextMenuImageKt.m19246a(c15406x, interfaceC25604n2, 0);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m19247a(final InterfaceC4280i interfaceC4280i, final List menuItems, final C15477y0 c15477y0, final C15417b1 c15417b1, final List list, final boolean z10, float f10, C5559T0 c5559t0, final InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613q;
        final C5559T0 c5559t1;
        final float f11;
        C19981l.m26525g(menuItems, "menuItems");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1595334130);
        int i11 = i10 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | (c25613qMo31819i.mo31797C(menuItems) ? 32 : 16) | (c25613qMo31819i.mo31797C(c15477y0) ? 256 : 128) | (c25613qMo31819i.mo31797C(c15417b1) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(list) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31813c(z10) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | 14155776 | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 67108864 : 33554432);
        if ((38347923 & i11) == 38347922 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            f11 = f10;
            c5559t1 = c5559t0;
            c25613q = c25613qMo31819i;
        } else {
            float f12 = 0;
            float f13 = 0;
            C5559T0 c5559t2 = new C5559T0(f13, f13, f13, f13);
            Object[] objArr = new Object[0];
            c25613qMo31819i.mo31810P(-381889573);
            boolean z11 = (458752 & i11) == 131072;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z11 || objMo31795A == c26305a) {
                objMo31795A = new InterfaceC21222a() { // from class: com.apple.android.music.ui.modal.A
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return C0558f.m1093h(Boolean.valueOf(z10));
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C24154n4 c24154n4M30308f = C23958N2.m30308f(((Boolean) ((InterfaceC25623t0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 0)).getValue()).booleanValue(), c25613qMo31819i, 0, 2);
            c25613qMo31819i.mo31810P(-381866173);
            boolean z12 = (234881024 & i11) == 67108864;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z12 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C9875a0(1, interfaceC21222a);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-381877813);
            boolean zMo31797C = c25613qMo31819i.mo31797C(c15477y0);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A3 == c26305a) {
                objMo31795A3 = new C7340n(c15477y0, 9);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A3;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-381871087);
            boolean zMo31797C2 = c25613qMo31819i.mo31797C(menuItems);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A4 == c26305a) {
                objMo31795A4 = new C0695i0(menuItems, 5);
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            c25613qMo31819i.m31917Y(false);
            c25613q = c25613qMo31819i;
            C15475x0.m19265a(interfaceC4280i, c5559t2, f12, 0L, 0L, 0.0f, c24154n4M30308f, interfaceC21222a2, interfaceC21233l, (InterfaceC21233l) objMo31795A4, C1853i.m3073c(-2098752298, true, new C15365C(c15417b1, list), c25613qMo31819i), c25613q, (i11 & 14) | C13449BR.textColorOverride, 56);
            c5559t1 = c5559t2;
            f11 = f12;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(menuItems, c15477y0, c15417b1, list, z10, f11, c5559t1, interfaceC21222a, i10) { // from class: com.apple.android.music.ui.modal.B

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ List f52023b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C15477y0 f52024c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ C15417b1 f52025d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ List f52026e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ boolean f52027f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ float f52028g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ C5559T0 f52029h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ InterfaceC21222a f52030j;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C5559T0 c5559t3 = this.f52029h;
                    InterfaceC21222a interfaceC21222a3 = this.f52030j;
                    C15367D.m19247a(this.f52022a, this.f52023b, this.f52024c, this.f52025d, this.f52026e, this.f52027f, this.f52028g, c5559t3, interfaceC21222a3, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m19248b(InterfaceC4280i interfaceC4280i, C15417b1 c15417b1, InterfaceC25604n interfaceC25604n, int i10) {
        String str;
        int i11 = 1;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1548018383);
        if ((((c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(c15417b1) ? 32 : 16)) & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(interfaceC4280i, 1.0f);
            c25613qMo31819i.mo31810P(1620368502);
            boolean zMo31797C = c25613qMo31819i.mo31797C(c15417b1);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C3861P(c15417b1, 9);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM8194e, false, null, null, (InterfaceC21222a) objMo31795A, 15);
            C5584e.k kVar = C5584e.f18972a;
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.m8186g(C15375H.f52057e), InterfaceC4274c.a.f14530k, c25613qMo31819i, 54);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4801c, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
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
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            long j10 = C7017y.f23611h;
            C23996T.m30327a(null, ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36231g, new C23955N(j10, j10, j10, j10), null, null, C1853i.m3073c(-1394403527, true, new a(c15417b1), c25613qMo31819i), c25613qMo31819i, 196608, 25);
            InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(InterfaceC4280i.a.f14547a, C15375H.f52056d);
            C5647z c5647zM8244a = C5641x.m8244a(new C5584e.j(4, false, new C5581d(0, (byte) 0)), InterfaceC4274c.a.f14532m, c25613qMo31819i, 6);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8195f, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1881893661);
            C15419c0 c15419c0 = c15417b1.f52229b;
            if (c15419c0 != null) {
                C15416b0.m19256a(c15419c0, c25613qMo31819i, 0);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-1881888508);
            C15419c0 c15419c1 = c15417b1.f52231d;
            if (c15419c1 != null && (str = c15419c1.f52244b) != null && str.length() != 0) {
                C15416b0.m19256a(c15419c1, c25613qMo31819i, 0);
            }
            i11 = 1;
            C1365k.m2303g(c25613qMo31819i, false, true, true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C13942O(i10, i11, interfaceC4280i, c15417b1);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m19249c(C15406X imageState, InterfaceC25604n interfaceC25604n, int i10) {
        C19981l.m26525g(imageState, "imageState");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(927778457);
        if ((((c25613qMo31819i.mo31797C(imageState) ? 4 : 2) | i10) & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            File file = imageState.f52186c;
            if (file != null) {
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(C5589f1.m8194e(aVar, 1.0f), C15375H.f52066n);
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8195f, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                C2942A0.m4779a(C7936s.m10400a(file, c25613qMo31819i), null, C5550O0.m8148f(aVar, C15375H.f52067o), null, null, 0.0f, null, c25613qMo31819i, C13449BR.textColorOverride, 120);
                c25613qMo31819i.m31917Y(true);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C8429b(imageState, i10);
        }
    }
}
