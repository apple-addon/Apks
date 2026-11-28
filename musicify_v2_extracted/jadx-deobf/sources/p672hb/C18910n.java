package p672hb;

import com.apple.android.music.R;
import com.apple.android.music.social.fragments.C15165o;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p116F7.C1324g;
import p212K.C2980U;
import p212K.C3058w;
import p228Kf.C3300f;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5642x0;
import p397T.C6218a;
import p438V0.C6981a0;
import p438V0.C7017y;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9922g;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p888u1.C23398c;
import p888u1.C23401f;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: hb.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C18910n {
    /* JADX INFO: renamed from: a */
    public static final void m25130a(InterfaceC21222a<Unit> onLyricsClicked, InterfaceC25604n interfaceC25604n, int i10) {
        C19981l.m26525g(onLyricsClicked, "onLyricsClicked");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1428883116);
        int i11 = (c25613qMo31819i.mo31797C(onLyricsClicked) ? 4 : 2) | i10;
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(C5589f1.m8197h(C5589f1.m8194e(aVar, 1.0f), C18909m.f60719a, 0.0f, 2), ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36235k);
            C25519E1 c25519e1 = C5068n.f17225d;
            InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(interfaceC4280iM5179f, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36208r, C6981a0.f23513a);
            c25613qMo31819i.mo31810P(105605344);
            boolean z10 = (i11 & 14) == 4;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C1324g(onLyricsClicked, 8);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C2980U.m4801c(interfaceC4280iM4886b, false, null, null, (InterfaceC21222a) objMo31795A, 15), C18909m.f60720b, 0.0f, 2);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C23984R1.m30321b(C23398c.m29691a(R.drawable.songcredits_lyrics_stroke, c25613qMo31819i, 6), null, null, C7017y.f23612i, c25613qMo31819i, 3128, 4);
            C0953M.m1662c(C5589f1.m8208s(aVar, C18909m.f60721c), c25613qMo31819i);
            C23995S5.m30325b(C4303q.m6520s(c25613qMo31819i, R.string.view_lyrics), null, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36258l.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 0, 131066);
            c25613qMo31819i = c25613qMo31819i;
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C0953M.m1662c(new C5642x0(1.0f, true), c25613qMo31819i);
            C23984R1.m30322c(C23401f.m29694b(R.drawable.ic_chevron_bold_asset, c25613qMo31819i, 54), null, null, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36163C, c25613qMo31819i, 48, 4);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C15165o(i10, onLyricsClicked);
        }
    }
}
