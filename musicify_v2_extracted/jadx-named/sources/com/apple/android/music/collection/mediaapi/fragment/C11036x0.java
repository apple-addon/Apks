package com.apple.android.music.collection.mediaapi.fragment;

import com.apple.android.music.utils.ExtensionsKt;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p032Ba.C0304a0;
import p032Ba.C0308c0;
import p212K.C3018i1;
import p212K.C3058w;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5641x;
import p377S.C5647z;
import p377S.InterfaceC5555R0;
import p438V0.C6981a0;
import p438V0.C7017y;
import p542a3.C8389b;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.x0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11036x0 implements InterfaceC21238q<InterfaceC5555R0, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistEditCoverFragment f40501a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0<String> f40502b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f40503c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f40504d;

    public C11036x0(PlaylistEditCoverFragment playlistEditCoverFragment, InterfaceC25623t0<String> interfaceC25623t0, InterfaceC25623t0<Boolean> interfaceC25623t1, InterfaceC25623t0<Boolean> interfaceC25623t2) {
        this.f40501a = playlistEditCoverFragment;
        this.f40502b = interfaceC25623t0;
        this.f40503c = interfaceC25623t1;
        this.f40504d = interfaceC25623t2;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5555R0 interfaceC5555R0, InterfaceC25604n interfaceC25604n, Integer num) {
        int i10 = 1;
        InterfaceC5555R0 values = interfaceC5555R0;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(values, "values");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31809O(values) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C5550O0.m8147e(C3018i1.m4850c(C5550O0.m8152j(InterfaceC4280i.a.f14547a, 0.0f, values.mo8156d(), 0.0f, 0.0f, 13), C3018i1.m4849b(interfaceC25604n2), true, true), ExtensionsKt.m19299e(values, 0.0f, 38, 0.0f, 0.0f, interfaceC25604n2, 13)), C7017y.f23611h, C6981a0.f23513a);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n2, 0);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4886b, interfaceC25604n2);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n2.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n2.mo31801G();
            if (interfaceC25604n2.mo31817g()) {
                interfaceC25604n2.mo31802H(aVar);
            } else {
                interfaceC25604n2.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
            C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
            HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
            InterfaceC25623t0<String> interfaceC25623t0 = this.f40502b;
            String value = interfaceC25623t0.getValue();
            boolean zBooleanValue = this.f40503c.getValue().booleanValue();
            interfaceC25604n2.mo31810P(-1541357678);
            PlaylistEditCoverFragment playlistEditCoverFragment = this.f40501a;
            boolean zMo31797C = interfaceC25604n2.mo31797C(playlistEditCoverFragment);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new C0304a0(playlistEditCoverFragment, 4);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(-1541374067);
            boolean zMo31797C2 = interfaceC25604n2.mo31797C(playlistEditCoverFragment);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31797C2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C8389b(playlistEditCoverFragment, this.f40504d, interfaceC25623t0, i10);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            InterfaceC21233l interfaceC21233l2 = (InterfaceC21233l) objMo31795A2;
            Object objM3c = C0001b.m3c(interfaceC25604n2, -1541359864);
            if (objM3c == c26305a) {
                objM3c = new C0308c0(interfaceC25623t0, 4);
                interfaceC25604n2.mo31830t(objM3c);
            }
            interfaceC25604n2.mo31804J();
            playlistEditCoverFragment.m15508t1(value, interfaceC21233l, interfaceC21233l2, (InterfaceC21233l) objM3c, zBooleanValue, interfaceC25604n2, 24582);
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
