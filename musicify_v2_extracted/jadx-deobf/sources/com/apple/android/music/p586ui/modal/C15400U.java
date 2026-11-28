package com.apple.android.music.p586ui.modal;

import ac.C8475b;
import ac.C8478e;
import ac.C8480g;
import com.apple.android.music.library3.C12989i;
import com.apple.android.music.profiles.C14061J;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p151H0.C1853i;
import p212K.C3018i1;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p368Rb.C5072r;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p377S.InterfaceC5512A;
import p379S1.C5684H;
import p568bc.C9916a;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15400U {

    /* JADX INFO: renamed from: a */
    public static final float f52163a = 320;

    /* JADX INFO: renamed from: com.apple.android.music.ui.modal.U$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f52164a;

        public a(String str) {
            this.f52164a = str;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C8480g.m10975a(null, this.f52164a, null, 0L, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.ui.modal.U$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f52165a;

        public b(String str) {
            this.f52165a = str;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C8478e.m10974a(null, this.f52165a, null, 0L, 0, interfaceC25604n2, 0, 29);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.ui.modal.U$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C15402V f52166a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C1852h f52167b;

        public c(C15402V c15402v, C1852h c1852h) {
            this.f52166a = c15402v;
            this.f52167b = c1852h;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC5512A AppleAlertDialog = interfaceC5512A;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(AppleAlertDialog, "$this$AppleAlertDialog");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C15402V c15402v = this.f52166a;
                C15402V.a aVar = C15402V.a.VERTICAL;
                C1852h c1852h = this.f52167b;
                InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
                if (c15402v.f52173e == aVar) {
                    interfaceC25604n2.mo31810P(-1825574270);
                    InterfaceC4280i interfaceC4280iM4850c = C3018i1.m4850c(C5589f1.m8197h(aVar2, 0.0f, C15400U.f52163a, 1), C3018i1.m4849b(interfaceC25604n2), true, true);
                    C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14534o, interfaceC25604n2, 48);
                    int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                    InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4850c, interfaceC25604n2);
                    InterfaceC21000g.f68439I.getClass();
                    C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
                    if (interfaceC25604n2.mo31821k() == null) {
                        C4060K.m6155g();
                        throw null;
                    }
                    interfaceC25604n2.mo31801G();
                    if (interfaceC25604n2.mo31817g()) {
                        interfaceC25604n2.mo31802H(aVar3);
                    } else {
                        interfaceC25604n2.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                    C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                    C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                    c1852h.invoke(interfaceC25604n2, 6);
                    interfaceC25604n2.mo31831u();
                    interfaceC25604n2.mo31804J();
                } else {
                    interfaceC25604n2.mo31810P(-1824991501);
                    InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar2, 1.0f);
                    C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18973b, InterfaceC4274c.a.f14529j, interfaceC25604n2, 6);
                    int iHashCode2 = Long.hashCode(interfaceC25604n2.mo31823m());
                    InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n2.mo31827q();
                    InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8194e, interfaceC25604n2);
                    InterfaceC21000g.f68439I.getClass();
                    C20956E.a aVar4 = InterfaceC21000g.a.f68441b;
                    if (interfaceC25604n2.mo31821k() == null) {
                        C4060K.m6155g();
                        throw null;
                    }
                    interfaceC25604n2.mo31801G();
                    if (interfaceC25604n2.mo31817g()) {
                        interfaceC25604n2.mo31802H(aVar4);
                    } else {
                        interfaceC25604n2.mo31828r();
                    }
                    C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                    C25528H1.m31692c(interfaceC25533J0Mo31827q2, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                    C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode2), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c2, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                    c1852h.invoke(interfaceC25604n2, 6);
                    interfaceC25604n2.mo31831u();
                    interfaceC25604n2.mo31804J();
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.ui.modal.U$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C15402V f52168a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21222a<Unit> f52169b;

        public d(C15402V c15402v, InterfaceC21222a<Unit> interfaceC21222a) {
            this.f52168a = c15402v;
            this.f52169b = interfaceC21222a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            long j10;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                for (C15402V.b bVar : this.f52168a.f52172d) {
                    String str = bVar.f52175a;
                    if (bVar.f52176b) {
                        interfaceC25604n2.mo31810P(604561352);
                        j10 = ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36198h;
                        interfaceC25604n2.mo31804J();
                    } else {
                        interfaceC25604n2.mo31810P(604643657);
                        j10 = ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36170J;
                        interfaceC25604n2.mo31804J();
                    }
                    long j11 = j10;
                    interfaceC25604n2.mo31810P(-1088870685);
                    InterfaceC21222a<Unit> interfaceC21222a = this.f52169b;
                    boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21222a) | interfaceC25604n2.mo31809O(bVar);
                    Object objMo31795A = interfaceC25604n2.mo31795A();
                    if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                        objMo31795A = new C14061J(interfaceC21222a, 1, bVar);
                        interfaceC25604n2.mo31830t(objMo31795A);
                    }
                    interfaceC25604n2.mo31804J();
                    C8475b.m10973a(str, (InterfaceC21222a) objMo31795A, null, j11, null, interfaceC25604n2, 0, 20);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m19252a(C15402V c15402v, InterfaceC21222a<Unit> onDismiss, InterfaceC25604n interfaceC25604n, int i10) {
        C19981l.m26525g(onDismiss, "onDismiss");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1268991569);
        int i11 = (c25613qMo31819i.mo31809O(c15402v) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(onDismiss) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.mo31810P(1864453701);
            boolean z10 = ((i11 & 14) == 4) | ((i11 & 112) == 32);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C5072r(onDismiss, 1, c15402v);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            C1852h c1852hM3073c = C1853i.m3073c(-1921595544, true, new d(c15402v, interfaceC21222a), c25613qMo31819i);
            C5684H c5684h = new C5684H(5, false, c15402v.f52174f);
            c25613qMo31819i.mo31810P(1864477634);
            String str = c15402v.f52214a;
            C1852h c1852hM3073c2 = str == null ? null : C1853i.m3073c(-872737758, true, new a(str), c25613qMo31819i);
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(1864480325);
            String str2 = c15402v.f52215b;
            C1852h c1852hM3073c3 = str2 != null ? C1853i.m3073c(813162177, true, new b(str2), c25613qMo31819i) : null;
            c25613qMo31819i.m31917Y(false);
            C15457p.m19260b(interfaceC21222a, null, c5684h, c1852hM3073c2, c1852hM3073c3, C1853i.m3073c(-355987099, true, new c(c15402v, c1852hM3073c), c25613qMo31819i), c25613qMo31819i, 196608, 2);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C12989i(c15402v, onDismiss, i10, 1);
        }
    }
}
