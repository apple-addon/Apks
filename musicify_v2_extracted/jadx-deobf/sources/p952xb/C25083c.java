package p952xb;

import bi.C10056H;
import com.apple.android.music.commerce.fragments.C11327J;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import lb.C20307b;
import p067D1.C0767v;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4124r0;
import p306Oc.C4446c;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;

/* JADX INFO: renamed from: xb.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C25083c {
    /* JADX INFO: renamed from: a */
    public static final Map<String, String> m31178a(C20307b c20307b) {
        String str;
        String strM26782g = C4446c.m6770h().m26782g();
        if (C1708A.m2849F(strM26782g, "_", false)) {
            strM26782g = C1732w.m2970B(strM26782g, "_", "-");
            if (strM26782g.equalsIgnoreCase("zh-CN")) {
                strM26782g = "zh-Hans";
            } else if (strM26782g.equalsIgnoreCase("zh-TW") || strM26782g.equalsIgnoreCase("zh-HK")) {
                strM26782g = "zh-Hant";
            }
        }
        Pair pair = new Pair(AppleHeaderName.AcceptLanguage, strM26782g);
        Pair pair2 = new Pair(AppleHeaderName.XAppleStoreFront, c20307b.m26799k());
        Pair pair3 = new Pair(AppleHeaderName.XDsid, String.valueOf(C0767v.m1394e().m26791a().dsid()));
        Account accountActiveAccount = c20307b.m26791a().activeAccount();
        if (accountActiveAccount == null || (str = accountActiveAccount.getxToken(C0767v.m1394e().m26794f())) == null) {
            str = "";
        }
        return C10056H.m14324s(pair, pair2, pair3, new Pair(AppleHeaderName.XToken, str));
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC4124r0 m31179b(C20307b c20307b, Map map, String xmlBody, C11327J c11327j) {
        C19981l.m26525g(xmlBody, "xmlBody");
        C7858c c7858c = C4087Y.f13770a;
        return C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new C25082b(map, xmlBody, c11327j, null), 3);
    }
}
