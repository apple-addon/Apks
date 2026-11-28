package p972y9;

import ai.C8540q;
import ai.C8541r;
import android.net.Uri;
import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import bi.C10086y;
import com.apple.android.music.model.SearchStorePageResponse;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p118F9.C1358d;
import p118F9.C1364j;
import p149Gj.C1708A;
import p149Gj.C1711b;
import p149Gj.C1732w;
import p150H.C1787a;
import p195J3.C2495e;
import p292Nj.C4101g;
import p365R8.C5043b;
import p625ei.C18311f;
import p721jk.AbstractC19574C;
import p721jk.C19572A;
import p721jk.C19575D;
import p721jk.C19600u;
import p721jk.InterfaceC19601v;
import p796ob.C21172e;
import p805ok.C21259f;
import p902ui.C23533d;
import p902ui.C23539j;
import p939wk.C24742f;

/* JADX INFO: renamed from: y9.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25337c implements InterfaceC19601v {

    /* JADX INFO: renamed from: a */
    public static final SimpleDateFormat f86996a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss ZZZ", Locale.US);

    /* JADX INFO: renamed from: b */
    public static final Map<String, String> f86997b = C1358d.m2285a("v1", "/v1/");

    /* JADX WARN: Code duplicated, block: B:49:0x00ae  */
    /* JADX INFO: renamed from: b */
    public static String m31380b(C19572A c19572a, Map map) {
        String strM14454j0;
        String strM14454j1;
        String str;
        String strM31381c = m31381c(c19572a);
        if (strM31381c.length() > 0 && C19981l.m26521c(c19572a.f62868b, "POST") && m31383e(c19572a)) {
            return strM31381c;
        }
        Object obj = map.get("headers");
        Collection collection = obj instanceof Collection ? (Collection) obj : null;
        String[] strArr = collection != null ? (String[]) collection.toArray(new String[0]) : null;
        if (strArr == null || strArr.length == 0) {
            strM14454j0 = "";
        } else {
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str2 : strArr) {
                String strM26022d = c19572a.f62869c.m26022d(str2);
                String string = strM26022d != null ? C1708A.m2880k0(strM26022d).toString() : null;
                if (string == null) {
                    string = "";
                }
                arrayList.add(string);
            }
            strM14454j0 = C10083v.m14454j0(arrayList, "", null, null, null, 62);
        }
        Object obj2 = map.get(SearchStorePageResponse.FIELDS);
        Collection collection2 = obj2 instanceof Collection ? (Collection) obj2 : null;
        String[] strArr2 = collection2 != null ? (String[]) collection2.toArray(new String[0]) : null;
        C19600u c19600u = c19572a.f62867a;
        if (strArr2 == null || strArr2.length == 0) {
            strM14454j1 = "";
        } else {
            ArrayList arrayList2 = new ArrayList(strArr2.length);
            for (String name : strArr2) {
                c19600u.getClass();
                C19981l.m26525g(name, "name");
                ArrayList arrayList3 = c19600u.f63053g;
                if (arrayList3 == null) {
                    str = null;
                    break;
                }
                C23533d c23533dM29865m = C23539j.m29865m(2, C23539j.m29866n(0, arrayList3.size()));
                int i10 = c23533dM29865m.f78732a;
                int i11 = c23533dM29865m.f78733b;
                int i12 = c23533dM29865m.f78734c;
                if ((i12 <= 0 || i10 > i11) && (i12 >= 0 || i11 > i10)) {
                    str = null;
                    break;
                }
                while (true) {
                    if (name.equals(arrayList3.get(i10))) {
                        str = (String) arrayList3.get(i10 + 1);
                        break;
                    }
                    if (i10 == i11) {
                        str = null;
                        break;
                    }
                    i10 += i12;
                }
                String string2 = str != null ? C1708A.m2880k0(str).toString() : null;
                if (string2 == null) {
                    string2 = "";
                }
                arrayList2.add(string2);
            }
            strM14454j1 = C10083v.m14454j0(arrayList2, "", null, null, null, 62);
        }
        Object obj3 = map.get("path");
        return C2495e.m3980a(strM14454j0, strM14454j1, C19981l.m26521c(obj3 instanceof Boolean ? (Boolean) obj3 : null, Boolean.TRUE) ? c19600u.m26039b() : "");
    }

    /* JADX INFO: renamed from: c */
    public static String m31381c(C19572A c19572a) {
        AbstractC19574C abstractC19574C = c19572a.f62870d;
        if (abstractC19574C == null) {
            return "";
        }
        try {
            C24742f c24742f = new C24742f();
            abstractC19574C.mo347c(c24742f);
            return new String(c24742f.m30802n(c24742f.f84259b), C1711b.f5563b);
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: d */
    public static Map m31382d(C19600u c19600u) {
        BagConfig bagConfigM3016b = C1787a.m3016b();
        Bag bag = bagConfigM3016b != null ? bagConfigM3016b.getBag() : null;
        ArrayList<String> arrayListM14392v = C10076o.m14392v("signed-actions");
        ArrayList arrayList = c19600u.f63052f;
        int size = arrayList.size();
        List listM14390t = arrayList;
        if (size >= 2) {
            String str = (String) C10083v.m14456l0(arrayList);
            String strM26039b = c19600u.m26039b();
            listM14390t = C1732w.m2973E(strM26039b, "/v1/me/social/", false) ? C10076o.m14390t("/v1/me/social/", str) : C1732w.m2973E(strM26039b, "/v1/social/", false) ? C10076o.m14390t("/v1/social/", str) : C10076o.m14390t(C1364j.m2297c("/", C10083v.m14454j0(C10083v.m14441W(arrayList), "/", null, null, null, 62), "/"), str);
        }
        arrayListM14392v.addAll(listM14390t);
        ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayListM14392v, 10));
        for (String str2 : arrayListM14392v) {
            String str3 = f86997b.get(str2);
            if (str3 != null && str3.length() != 0) {
                str2 = str3;
            }
            arrayList2.add(str2);
        }
        arrayList2.toString();
        if (bag != null) {
            return (Map) bag.valueFromPath(C10086y.f36820a, (String[]) arrayList2.toArray(new String[0]));
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m31383e(C19572A c19572a) {
        Bag bag;
        Object objM11033a;
        BagConfig bagConfigM3016b = C1787a.m3016b();
        if (bagConfigM3016b == null || (bag = bagConfigM3016b.getBag()) == null) {
            return false;
        }
        Map map = (Map) bag.valueFromPath((Object) null, "sign-sap-request");
        if (map == null) {
            return false;
        }
        try {
            objM11033a = Uri.parse(c19572a.f62867a.f63055i);
        } catch (Throwable th2) {
            objM11033a = C8541r.m11033a(th2);
        }
        Uri uri = (Uri) (objM11033a instanceof C8540q.a ? null : objM11033a);
        if (uri == null) {
            return false;
        }
        new C21172e(C0767v.m1394e().m26796h().f65953b);
        return C21172e.m27866i(uri, map);
    }

    /* JADX INFO: Removed unreachable split cross block B:46:0x00d5 */
    /* JADX WARN: Code duplicated, block: B:27:0x0096 A[PHI: r6
      0x0096: PHI (r6v20 java.lang.String) = (r6v19 java.lang.String), (r6v23 java.lang.String) binds: [B:36:0x00bc, B:25:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p721jk.InterfaceC19601v
    /* JADX INFO: renamed from: a */
    public final C19575D mo26056a(C21259f c21259f) throws IOException {
        String str;
        System.currentTimeMillis();
        BagConfig bagConfigLastBagConfig = C0767v.m1394e().m26792d().lastBagConfig();
        C19572A c19572aM25964b = c21259f.f69116e;
        if (bagConfigLastBagConfig != null && bagConfigLastBagConfig.getHasSignedActions()) {
            String str2 = c19572aM25964b.f62868b;
            if ((str2.contentEquals("GET") || str2.contentEquals("POST") || str2.contentEquals("PUT") || str2.contentEquals("DELETE") || str2.contentEquals("PATCH")) && m31382d(c19572aM25964b.f62867a) != null) {
                C19572A.a aVarM25962b = c19572aM25964b.m25962b();
                String str3 = f86996a.format(new Date());
                C19981l.m26524f(str3, "format(...)");
                aVarM25962b.m25963a(AppleHeaderName.XRequestTimeStamp, str3);
                c19572aM25964b = aVarM25962b.m25964b();
                Map mapM31382d = m31382d(c19572aM25964b.f62867a);
                String str4 = "";
                C18311f c18311f = C18311f.f58862a;
                String str5 = null;
                try {
                    if (mapM31382d != null && !mapM31382d.isEmpty()) {
                        Objects.toString(mapM31382d.keySet());
                        str = (String) C4101g.m6222d(c18311f, new C25336b(m31380b(c19572aM25964b, mapM31382d), null));
                        if (str != null) {
                            str4 = str;
                        }
                        str5 = str4;
                    } else if (C19981l.m26521c(c19572aM25964b.f62868b, "POST") && m31383e(c19572aM25964b)) {
                        String strM31381c = m31381c(c19572aM25964b);
                        if (strM31381c.length() > 0) {
                            str = (String) C4101g.m6222d(c18311f, new C25336b(strM31381c, null));
                            if (str != null) {
                                str4 = str;
                            }
                            str5 = str4;
                        }
                    }
                } catch (C5043b unused) {
                }
                if (str5 != null && str5.length() != 0) {
                    C19572A.a aVarM25962b2 = c19572aM25964b.m25962b();
                    aVarM25962b2.m25963a(AppleHeaderName.XAppleActionSignature, str5);
                    c19572aM25964b = aVarM25962b2.m25964b();
                }
            }
        }
        C19575D c19575dMo26058b = c21259f.mo26058b(c19572aM25964b);
        C19600u c19600u = c19575dMo26058b.f62882a.f62867a;
        System.currentTimeMillis();
        return c19575dMo26058b;
    }
}
