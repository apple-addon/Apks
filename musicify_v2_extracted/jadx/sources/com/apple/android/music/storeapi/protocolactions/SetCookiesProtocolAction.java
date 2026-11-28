package com.apple.android.music.storeapi.protocolactions;

import A.b;
import Bd.c;
import D1.v;
import G4.A;
import Gj.w;
import Nj.K;
import android.util.Log;
import com.apple.android.music.storeapi.model.Account;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.x;
import p476xb.d;
import p476xb.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class SetCookiesProtocolAction implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f50588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f50589b = SetCookiesProtocolAction.class.getSimpleName();

    /* JADX INFO: compiled from: MusicApp */
    public static final class Factory extends d.b {
        @Override // xb.d.b
        public final List<d> a(Response response) {
            ArrayList arrayList = new ArrayList();
            String str = response.getHeaders().get(AppleHeaderName.ContentType);
            Map map = null;
            if (str == null || !w.E(str, AppleHeaderName.ContentTypeApplicationJson, true)) {
                Map<String, Object> mapA = e.a(response);
                if (mapA != null) {
                    Object obj = mapA.get("set-cookies");
                    map = (Map) (obj instanceof Map ? obj : null);
                }
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        arrayList.add(new a((String) entry.getKey(), (Map) entry.getValue()));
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
                                    if (!l.c((String) entry2.getKey(), "name")) {
                                        linkedHashMap.put(entry2.getKey(), entry2.getValue());
                                    }
                                }
                                arrayList.add(new a(str2, linkedHashMap));
                            }
                        }
                        Unit unit = Unit.f62964a;
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
            return !arrayList.isEmpty() ? c.l(new SetCookiesProtocolAction(arrayList)) : x.f36258a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f50590a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map<String, String> f50591b;

        public a(String name, Map<String, String> attributes) {
            l.g(name, "name");
            l.g(attributes, "attributes");
            this.f50590a = name;
            this.f50591b = attributes;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return l.c(this.f50590a, aVar.f50590a) && l.c(this.f50591b, aVar.f50591b);
        }

        public final int hashCode() {
            return this.f50591b.hashCode() + (this.f50590a.hashCode() * 31);
        }

        public final String toString() {
            return "CookieData(name=" + this.f50590a + ", attributes=" + this.f50591b + ")";
        }
    }

    public SetCookiesProtocolAction(ArrayList arrayList) {
        this.f50588a = arrayList;
    }

    public static String b(String str, Map map) {
        StringBuilder sbE = A.e.e(str, "=");
        String str2 = (String) map.get("value");
        if (str2 == null) {
            str2 = "";
        }
        sbE.append(str2);
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            if (!w.y(str3, "value", true)) {
                if (w.y(str3, "isHttpOnly", true)) {
                    sbE.append("; HttpOnly");
                } else if (w.y(str3, "isSecure", true)) {
                    sbE.append("; secure");
                } else {
                    A.c(sbE, "; ", str3, "=", str4);
                }
            }
        }
        String string = sbE.toString();
        l.f(string, "toString(...)");
        return string;
    }

    @Override // p476xb.d
    public final Object a(p476xb.a aVar, p150gi.c cVar) {
        ArrayList<a> arrayList = this.f50588a;
        arrayList.size();
        CookieStoreInterface cookieStoreInterfaceE = v.e().e();
        Account accountActiveAccount = v.e().a().activeAccount();
        long dsid = accountActiveAccount != null ? accountActiveAccount.getDsid() : 0L;
        for (a aVar2 : arrayList) {
            try {
                cookieStoreInterfaceE.setCookieFromHeaderValue(b(aVar2.f50590a, aVar2.f50591b), dsid);
            } catch (Exception e10) {
                K.c(Log.e(this.f50589b, b.e("Could not parse cookie: ", aVar2.f50590a), e10));
            }
        }
        return d.a.Success;
    }

    @Override // p476xb.d
    public final d.c type() {
        return d.c.SetCookies;
    }
}
