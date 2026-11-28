package com.apple.android.music.collection.mediaapi.fragment;

import com.apple.android.music.p586ui.modal.C15409Y0;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p089E1.C0953M;
import p151H0.C1852h;
import p151H0.C1853i;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p361R4.C5017n;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5642x0;
import p377S.InterfaceC5555R0;
import p397T.C6218a;
import p398T0.InterfaceC6251o;
import p408Ta.C6395Y;
import p567b9.C9904y;
import p568bc.C9927l;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p828q7.C21866j;
import p828q7.C21867k;
import p927w7.C24323C;
import p927w7.C24362i;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25617r0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.d1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10969d1 implements InterfaceC21238q<InterfaceC5555R0, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25617r0 f40284a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PlaylistEditFragment f40285b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f40286c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f40287d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C21867k f40288e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC6251o f40289f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ float f40290g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ boolean f40291h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C15409Y0 f40292j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC25623t0 f40293k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f40294l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ InterfaceC25623t0<Pair<Integer, Integer>> f40295x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ InterfaceC25617r0 f40296y;

    public C10969d1(InterfaceC25617r0 interfaceC25617r0, PlaylistEditFragment playlistEditFragment, int i10, int i11, C21867k c21867k, InterfaceC6251o interfaceC6251o, float f10, boolean z10, C15409Y0 c15409y0, InterfaceC25623t0 interfaceC25623t0, InterfaceC25623t0 interfaceC25623t1, InterfaceC25623t0 interfaceC25623t2, InterfaceC25617r0 interfaceC25617r1) {
        this.f40284a = interfaceC25617r0;
        this.f40285b = playlistEditFragment;
        this.f40286c = i10;
        this.f40287d = i11;
        this.f40288e = c21867k;
        this.f40289f = interfaceC6251o;
        this.f40290g = f10;
        this.f40291h = z10;
        this.f40292j = c15409y0;
        this.f40293k = interfaceC25623t0;
        this.f40294l = interfaceC25623t1;
        this.f40295x = interfaceC25623t2;
        this.f40296y = interfaceC25617r1;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5555R0 interfaceC5555R0, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5555R0 it = interfaceC5555R0;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(it, "it");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(aVar, 0.0f, ExtensionsKt.m19316v(interfaceC25604n2, this.f40284a.mo31950p()), 0.0f, 0.0f, 13);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14529j, interfaceC25604n2, 0);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8152j, interfaceC25604n2);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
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
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C5642x0 c5642x0 = new C5642x0(1.0f, true);
            HashMap<String, String> map = PlaylistEditFragment.f40032e;
            PlaylistEditFragment playlistEditFragment = this.f40285b;
            C21866j c21866jM15515x1 = PlaylistEditFragment.m15515x1(playlistEditFragment, playlistEditFragment.m15525y1(), interfaceC25604n2);
            Pair pair = new Pair(new C4292f(this.f40286c), new C4292f(this.f40287d));
            InterfaceC25623t0 interfaceC25623t0 = this.f40293k;
            C1852h c1852hM3073c = C1853i.m3073c(398022984, true, new C10961b1(playlistEditFragment, interfaceC25623t0), interfaceC25604n2);
            InterfaceC6251o interfaceC6251o = this.f40289f;
            C1852h c1852hM3073c2 = C1853i.m3073c(-990435959, true, new C10965c1(playlistEditFragment, interfaceC6251o, interfaceC25623t0, this.f40294l), interfaceC25604n2);
            interfaceC25604n2.mo31810P(613155250);
            boolean zMo31797C = interfaceC25604n2.mo31797C(interfaceC6251o) | interfaceC25604n2.mo31797C(playlistEditFragment);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new C9904y(interfaceC6251o, 1, playlistEditFragment);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(613165857);
            boolean zMo31797C2 = interfaceC25604n2.mo31797C(playlistEditFragment);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            InterfaceC25623t0<Pair<Integer, Integer>> interfaceC25623t1 = this.f40295x;
            if (zMo31797C2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C6395Y(playlistEditFragment, 2, interfaceC25623t1);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A2;
            Object objM3c = C0001b.m3c(interfaceC25604n2, 613139798);
            if (objM3c == c26305a) {
                objM3c = new C10953Z0(interfaceC25623t1);
                interfaceC25604n2.mo31830t(objM3c);
            }
            InterfaceC21237p interfaceC21237p = (InterfaceC21237p) objM3c;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(613187565);
            boolean zMo31797C3 = interfaceC25604n2.mo31797C(interfaceC6251o);
            Object objMo31795A3 = interfaceC25604n2.mo31795A();
            if (zMo31797C3 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C10957a1(interfaceC6251o, 0, this.f40296y);
                interfaceC25604n2.mo31830t(objMo31795A3);
            }
            interfaceC25604n2.mo31804J();
            C24323C.m30532a(c5642x0, this.f40288e, c21866jM15515x1, c1852hM3073c, c1852hM3073c2, pair, interfaceC21222a, interfaceC21222a2, interfaceC21237p, (InterfaceC21233l) objMo31795A3, interfaceC25604n2, 100690944);
            C0953M.m1662c(C5589f1.m8208s(aVar, this.f40290g), interfaceC25604n2);
            interfaceC25604n2.mo31810P(613202618);
            if (playlistEditFragment.m15517A1().isAnthemEnabled() && !this.f40291h) {
                InterfaceC4280i interfaceC4280iM8208s = C5589f1.m8208s(aVar, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36386r);
                C21866j c21866jM15515x2 = PlaylistEditFragment.m15515x1(playlistEditFragment, playlistEditFragment.m15525y1(), interfaceC25604n2);
                C15409Y0 c15409y0 = this.f40292j;
                interfaceC25604n2.mo31810P(613221998);
                boolean zMo31797C4 = interfaceC25604n2.mo31797C(playlistEditFragment);
                Object objMo31795A4 = interfaceC25604n2.mo31795A();
                if (zMo31797C4 || objMo31795A4 == c26305a) {
                    objMo31795A4 = new C5017n(playlistEditFragment, 3);
                    interfaceC25604n2.mo31830t(objMo31795A4);
                }
                interfaceC25604n2.mo31804J();
                C24362i.m30552a(interfaceC4280iM8208s, (InterfaceC21233l) objMo31795A4, c15409y0.f52205a, c21866jM15515x2, null, interfaceC25604n2, 0, 16);
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
