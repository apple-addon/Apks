package p672hb;

import android.content.res.Resources;
import android.text.BidiFormatter;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.common.fragment.C11886d;
import com.apple.android.music.utils.C15564i;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p214K1.C3076h;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p389Sb.C5866G1;
import p389Sb.C6152u1;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9922g;
import p568bc.C9927l;
import p693ib.C19136d;
import p709j7.EnumC19326a;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p920w0.C23995S5;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: hb.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C18908l {
    /* JADX INFO: renamed from: a */
    public static final void m25129a(C19136d c19136d, InterfaceC21222a<Unit> onPlayButtonClicked, InterfaceC25604n interfaceC25604n, int i10) {
        C19981l.m26525g(onPlayButtonClicked, "onPlayButtonClicked");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-972196548);
        int i11 = (c25613qMo31819i.mo31797C(c19136d) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(onPlayButtonClicked) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C25519E1 c25519e1 = C5068n.f17224c;
            float f10 = ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36367F - ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(C5550O0.m8152j(aVar, 0.0f, C18907k.f60715a, 0.0f, 0.0f, 13), 1.0f);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14533n, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C5866G1.m8330a(C5550O0.m8152j(aVar, f10, 0.0f, f10, 0.0f, 10), c19136d.f61332a, null, 1.0f, ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36232h, false, EnumC19326a.SPECIFIC_RECTANGLE.m25649a(), c19136d.f61333b, null, null, R.drawable.placeholder_music_default_artwork, null, c25613qMo31819i, 3072, 6, 2852);
            c25613qMo31819i.mo31810P(-1912452765);
            String str = c19136d.f61334c;
            if (str != null) {
                C23995S5.m30325b(str, C5550O0.m8152j(aVar, 0.0f, C18907k.f60716b, 0.0f, 0.0f, 13), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 2, false, 2, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36255i.m24823d(c25613qMo31819i), c25613qMo31819i, 48, 24960, 109560);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(aVar, 0.0f, C18907k.f60717c, 0.0f, 0.0f, 13);
            c25613qMo31819i.mo31810P(934842075);
            ArrayList arrayList = new ArrayList();
            String str2 = c19136d.f61335d;
            if (str2 != null) {
                arrayList.add(str2);
            }
            String str3 = c19136d.f61336e;
            if (str3 != null) {
                arrayList.add(str3);
            }
            Date date = c19136d.f61337f;
            if (date != null) {
                C15564i c15564i = C15564i.f52666a;
                String str4 = DateFormat.getDateInstance(1, Locale.getDefault()).format(date);
                C19981l.m26524f(str4, "format(...)");
                arrayList.add(str4);
            }
            String strUnicodeWrap = BidiFormatter.getInstance(((Resources) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30410c)).getBoolean(R.bool.isrtl)).unicodeWrap(C10083v.m14454j0(arrayList, " • ", null, null, null, 62));
            C19981l.m26524f(strUnicodeWrap, "unicodeWrap(...)");
            c25613qMo31819i.m31917Y(false);
            C25519E1 c25519e2 = C5068n.f17226e;
            C23995S5.m30325b(strUnicodeWrap, interfaceC4280iM8152j, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36161A, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 2, false, 3, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36258l.m24823d(c25613qMo31819i), c25613qMo31819i, 48, 24960, 109560);
            C6152u1.m8442a(C4303q.m6520s(c25613qMo31819i, R.string.play_button), onPlayButtonClicked, C5550O0.m8152j(C5589f1.m8194e(aVar, 1.0f), f10, C18907k.f60718d, f10, 0.0f, 8), Integer.valueOf(R.drawable.button_icon_play_no_horizontal_padding), 0L, 0L, ((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36260n, false, c25613qMo31819i, (i11 & 112) | 12585984, 48);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C11886d(c19136d, onPlayButtonClicked, i10);
        }
    }
}
