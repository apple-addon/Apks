package p476xb;

import D1.v;
import Gj.A;
import Gj.w;
import Nj.C1699g;
import Nj.InterfaceC1721r0;
import Nj.Y;
import com.apple.android.music.commerce.fragments.J;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.l;
import p042bi.H;
import p243lb.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public static final Map<String, String> a(b bVar) {
        String str;
        String strG = Oc.c.h().g();
        if (A.F(strG, "_", false)) {
            strG = w.B(strG, "_", "-");
            if (strG.equalsIgnoreCase("zh-CN")) {
                strG = "zh-Hans";
            } else if (strG.equalsIgnoreCase("zh-TW") || strG.equalsIgnoreCase("zh-HK")) {
                strG = "zh-Hant";
            }
        }
        Pair pair = new Pair(AppleHeaderName.AcceptLanguage, strG);
        Pair pair2 = new Pair(AppleHeaderName.XAppleStoreFront, bVar.k());
        Pair pair3 = new Pair(AppleHeaderName.XDsid, String.valueOf(v.e().a().dsid()));
        Account accountActiveAccount = bVar.a().activeAccount();
        if (accountActiveAccount == null || (str = accountActiveAccount.getxToken(v.e().f())) == null) {
            str = "";
        }
        return H.s(pair, pair2, pair3, new Pair(AppleHeaderName.XToken, str));
    }

    public static final InterfaceC1721r0 b(b bVar, Map map, String xmlBody, J j10) {
        l.g(xmlBody, "xmlBody");
        Xj.c cVar = Y.f13596a;
        return C1699g.c(Nj.H.a(Xj.b.f26480b), null, null, new b(map, xmlBody, j10, null), 3);
    }
}
