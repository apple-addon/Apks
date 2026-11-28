package com.apple.android.music.storeapi.protocolactions;

import android.util.Log;
import bi.C10085x;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import gi.AbstractC18775c;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p000A.C0004e;
import p035Bd.C0354c;
import p067D1.C0767v;
import p134G4.C1505A;
import p149Gj.C1732w;
import p292Nj.C4060K;
import p952xb.C25081a;
import p952xb.C25085e;
import p952xb.InterfaceC25084d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class SetCookiesProtocolAction implements InterfaceC25084d {

    /* JADX INFO: renamed from: a */
    public final ArrayList f51959a;

    /* JADX INFO: renamed from: b */
    public final String f51960b = SetCookiesProtocolAction.class.getSimpleName();

    /* JADX INFO: compiled from: MusicApp */
    public static final class Factory extends InterfaceC25084d.b {
        @Override // p952xb.InterfaceC25084d.b
        /* JADX INFO: renamed from: a */
        public final List<InterfaceC25084d> mo19215a(Response response) {
            ArrayList arrayList = new ArrayList();
            String str = response.getHeaders().get(AppleHeaderName.ContentType);
            Map map = null;
            if (str == null || !C1732w.m2973E(str, AppleHeaderName.ContentTypeApplicationJson, true)) {
                Map<String, Object> mapM31180a = C25085e.m31180a(response);
                if (mapM31180a != null) {
                    Object obj = mapM31180a.get("set-cookies");
                    map = (Map) (obj instanceof Map ? obj : null);
                }
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        arrayList.add(new C15334a((String) entry.getKey(), (Map) entry.getValue()));
                    }
                }
            } else {
                try {
                    Map map2 = (Map) new Gson().fromJson(response.bodyAsString(), new TypeToken<Map<String, ? extends Object>>() { // from class: com.apple.android.music.storeapi.protocolactions.SetCookiesProtocolAction$Factory$create$jsonMap$1
                    }.getType());
                    Object obj2 = map2 != null ? map2.get("setCookies") : null;
                    List<Map> list = obj2 instanceof List ? (List) obj2 : null;
                    if (list != null) {
                        for (Map map3 : list) {
                            String str2 = (String) map3.get("name");
                            if (str2 != null) {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                for (Map.Entry entry2 : map3.entrySet()) {
                                    if (!C19981l.m26521c((String) entry2.getKey(), "name")) {
                                        linkedHashMap.put(entry2.getKey(), entry2.getValue());
                                    }
                                }
                                arrayList.add(new C15334a(str2, linkedHashMap));
                            }
                        }
                        Unit unit = Unit.f64582a;
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
            return !arrayList.isEmpty() ? C0354c.m568l(new SetCookiesProtocolAction(arrayList)) : C10085x.f36819a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.storeapi.protocolactions.SetCookiesProtocolAction$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15334a {

        /* JADX INFO: renamed from: a */
        public final String f51961a;

        /* JADX INFO: renamed from: b */
        public final Map<String, String> f51962b;

        public C15334a(String name, Map<String, String> attributes) {
            C19981l.m26525g(name, "name");
            C19981l.m26525g(attributes, "attributes");
            this.f51961a = name;
            this.f51962b = attributes;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C15334a)) {
                return false;
            }
            C15334a c15334a = (C15334a) obj;
            return C19981l.m26521c(this.f51961a, c15334a.f51961a) && C19981l.m26521c(this.f51962b, c15334a.f51962b);
        }

        public final int hashCode() {
            return this.f51962b.hashCode() + (this.f51961a.hashCode() * 31);
        }

        public final String toString() {
            return "CookieData(name=" + this.f51961a + ", attributes=" + this.f51962b + ")";
        }
    }

    public SetCookiesProtocolAction(ArrayList arrayList) {
        this.f51959a = arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static String m19213b(String str, Map map) {
        StringBuilder sbM32e = C0004e.m32e(str, "=");
        String str2 = (String) map.get("value");
        if (str2 == null) {
            str2 = "";
        }
        sbM32e.append(str2);
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            if (!C1732w.m2980y(str3, "value", true)) {
                if (C1732w.m2980y(str3, "isHttpOnly", true)) {
                    sbM32e.append("; HttpOnly");
                } else if (C1732w.m2980y(str3, "isSecure", true)) {
                    sbM32e.append("; secure");
                } else {
                    C1505A.m2596c(sbM32e, "; ", str3, "=", str4);
                }
            }
        }
        String string = sbM32e.toString();
        C19981l.m26524f(string, "toString(...)");
        return string;
    }

    @Override // p952xb.InterfaceC25084d
    /* JADX INFO: renamed from: a */
    public final Object mo19214a(C25081a c25081a, AbstractC18775c abstractC18775c) {
        ArrayList<C15334a> arrayList = this.f51959a;
        arrayList.size();
        CookieStoreInterface cookieStoreInterfaceM26793e = C0767v.m1394e().m26793e();
        Account accountActiveAccount = C0767v.m1394e().m26791a().activeAccount();
        long dsid = accountActiveAccount != null ? accountActiveAccount.getDsid() : 0L;
        for (C15334a c15334a : arrayList) {
            try {
                cookieStoreInterfaceM26793e.setCookieFromHeaderValue(m19213b(c15334a.f51961a, c15334a.f51962b), dsid);
            } catch (Exception e10) {
                C4060K.m6151c(Log.e(this.f51960b, C0001b.m5e("Could not parse cookie: ", c15334a.f51961a), e10));
            }
        }
        return InterfaceC25084d.a.Success;
    }

    @Override // p952xb.InterfaceC25084d
    public final InterfaceC25084d.c type() {
        return InterfaceC25084d.c.SetCookies;
    }
}
