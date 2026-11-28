package com.apple.android.music.collection.mediaapi.fragment;

import com.apple.android.music.p586ui.modal.C15409Y0;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p032Ba.C0304a0;
import p149Gj.C1721l;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p377S.InterfaceC5512A;
import p424U5.C6637V;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p828q7.C21866j;
import p927w7.C24362i;
import p984z0.C25528H1;
import p984z0.C25555V;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25617r0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.h1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10985h1 implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistEditFragment f40326a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f40327b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f40328c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25617r0 f40329d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f40330e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C15409Y0 f40331f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC25617r0 f40332g;

    public C10985h1(PlaylistEditFragment playlistEditFragment, boolean z10, int i10, InterfaceC25617r0 interfaceC25617r0, InterfaceC25623t0<Boolean> interfaceC25623t0, C15409Y0 c15409y0, InterfaceC25617r0 interfaceC25617r1) {
        this.f40326a = playlistEditFragment;
        this.f40327b = z10;
        this.f40328c = i10;
        this.f40329d = interfaceC25617r0;
        this.f40330e = interfaceC25623t0;
        this.f40331f = c15409y0;
        this.f40332g = interfaceC25617r1;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC5512A CustomBottomSheet = interfaceC5512A;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(CustomBottomSheet, "$this$CustomBottomSheet");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            HashMap<String, String> map = PlaylistEditFragment.f40032e;
            PlaylistEditFragment playlistEditFragment = this.f40326a;
            if (playlistEditFragment.m15517A1().isAnthemEnabled() && this.f40327b && !this.f40330e.getValue().booleanValue()) {
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                InterfaceC4280i interfaceC4280iM8197h = C5589f1.m8197h(aVar, 0.0f, ExtensionsKt.m19316v(interfaceC25604n2, this.f40328c) - ExtensionsKt.m19316v(interfaceC25604n2, this.f40329d.mo31950p()), 1);
                C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n2, 0);
                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8197h, interfaceC25604n2);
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
                C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar, 1.0f);
                C21866j c21866jM15515x1 = PlaylistEditFragment.m15515x1(playlistEditFragment, playlistEditFragment.m15525y1(), interfaceC25604n2);
                C15409Y0 c15409y0 = this.f40331f;
                interfaceC25604n2.mo31810P(612934038);
                boolean zMo31797C = interfaceC25604n2.mo31797C(playlistEditFragment);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (zMo31797C || objMo31795A == c26305a) {
                    objMo31795A = new C1721l(playlistEditFragment, 2);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A;
                Object objM3c = C0001b.m3c(interfaceC25604n2, 612964887);
                InterfaceC25617r0 interfaceC25617r0 = this.f40332g;
                if (objM3c == c26305a) {
                    objM3c = new C6637V(interfaceC25617r0, 3);
                    interfaceC25604n2.mo31830t(objM3c);
                }
                interfaceC25604n2.mo31804J();
                C24362i.m30552a(interfaceC4280iM8194e, interfaceC21233l, c15409y0.f52205a, c21866jM15515x1, (InterfaceC21233l) objM3c, interfaceC25604n2, 24582, 0);
                interfaceC25604n2.mo31831u();
                Unit unit = Unit.f64582a;
                interfaceC25604n2.mo31810P(2105713021);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (objMo31795A2 == c26305a) {
                    objMo31795A2 = new C0304a0(interfaceC25617r0, 5);
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                interfaceC25604n2.mo31804J();
                C25555V.m31750c(unit, (InterfaceC21233l) objMo31795A2, interfaceC25604n2);
            }
        }
        return Unit.f64582a;
    }
}
