package com.apple.android.music.settings2.fragment;

import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p032Ba.C0280C;
import p067D1.AbstractC0751f;
import p067D1.C0759n;
import p067D1.C0760o;
import p067D1.C0761p;
import p131G1.C1483c;
import p149Gj.C1715f;
import p212K.C3018i1;
import p214K1.C3069a;
import p214K1.C3077i;
import p214K1.C3080l;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5641x;
import p377S.C5647z;
import p389Sb.C6157v;
import p438V0.C6989e0;
import p508Yb.AbstractC7972f;
import p568bc.C9916a;
import p568bc.C9922g;
import p568bc.C9927l;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p920w0.C23995S5;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25654L;
import p985z1.C25660S;
import p985z1.C25672c;
import p985z1.C25683n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/settings2/fragment/DiagnosticsFragment;", "LYb/f;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DiagnosticsFragment extends AbstractC7972f {
    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-867244980);
        int i11 = C25672c.f88263e;
        String string = getString(R.string.diagnostics_about_text);
        C19981l.m26524f(string, "getString(...)");
        C25519E1 c25519e1 = C5068n.f17225d;
        C25672c c25672cM32031a = C25683n.m32031a(string, new C25660S(new C25654L(((C9916a) interfaceC25604n.mo31835y(c25519e1)).f36170J, 0L, (C0761p) null, (C0759n) null, (C0760o) null, (AbstractC0751f) null, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, C3077i.f9988c, (C6989e0) null, 61438), 14), 4);
        C20704w c20704wM2927m = C1715f.m2927m(interfaceC25604n);
        InterfaceC4280i interfaceC4280iM4850c = C3018i1.m4850c(C1715f.m2925k(InterfaceC4280i.a.f14547a, c20704wM2927m, 0.0f, 6), C3018i1.m4849b(interfaceC25604n), true, true);
        C6157v.f20766a.getClass();
        InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C5550O0.m8147e(interfaceC4280iM4850c, C6157v.m8445e(false, 0.0f, interfaceC25604n, C13449BR.showMoreOptionsButton, 2)), ((C9927l) interfaceC25604n.mo31835y(C5068n.f17224c)).f36370b, 0.0f, 2);
        C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n, 0);
        int iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8150h, interfaceC25604n);
        InterfaceC21000g.f68439I.getClass();
        C20956E.a aVar = InterfaceC21000g.a.f68441b;
        if (interfaceC25604n.mo31821k() == null) {
            C4060K.m6155g();
            throw null;
        }
        interfaceC25604n.mo31801G();
        if (interfaceC25604n.mo31817g()) {
            interfaceC25604n.mo31802H(aVar);
        } else {
            interfaceC25604n.mo31828r();
        }
        C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n);
        C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n);
        C25528H1.m31690a(interfaceC25604n, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
        C25528H1.m31691b(interfaceC25604n, InterfaceC21000g.a.f68447h);
        C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n);
        C0280C c0280c = C0280C.f970a;
        String string2 = getString(R.string.diagnostics_about_title);
        C19981l.m26524f(string2, "getString(...)");
        c0280c.m530d(string2, 0, interfaceC25604n, C13449BR.showDescription, 2);
        C23995S5.m30326c(c25672cM32031a, null, ((C9916a) interfaceC25604n.mo31835y(c25519e1)).f36216z, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, ((C9922g) interfaceC25604n.mo31835y(C5068n.f17226e)).f36258l.m24823d(interfaceC25604n), interfaceC25604n, 0, 0, 262138);
        interfaceC25604n.mo31831u();
        C25520F.m31681a(C5068n.f17223b.mo31680b(c20704wM2927m), C14969q.f50936a, interfaceC25604n, 56);
        interfaceC25604n.mo31804J();
    }
}
