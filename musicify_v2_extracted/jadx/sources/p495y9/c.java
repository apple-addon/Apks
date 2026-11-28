package p495y9;

import F9.d;
import Gj.C1150b;
import Gj.w;
import H.C1151a;
import J3.C1334e;
import Nj.C1699g;
import R8.b;
import android.net.Uri;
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
import jk.A;
import jk.C;
import jk.D;
import jk.u;
import jk.v;
import kotlin.jvm.internal.l;
import ok.f;
import p020ai.q;
import p020ai.r;
import p042bi.o;
import p042bi.p;
import p042bi.y;
import p301ob.e;
import p425ui.j;
import wk.C6716f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SimpleDateFormat f85104a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss ZZZ", Locale.US);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map<String, String> f85105b = d.a("v1", "/v1/");

    /* JADX WARN: Code duplicated, block: B:49:0x00ae  */
    public static String b(A a10, Map map) {
        String strJ0;
        String strJ1;
        String str;
        String strC = c(a10);
        if (strC.length() > 0 && l.c(a10.f61279b, "POST") && e(a10)) {
            return strC;
        }
        Object obj = map.get("headers");
        Collection collection = obj instanceof Collection ? (Collection) obj : null;
        String[] strArr = collection != null ? (String[]) collection.toArray(new String[0]) : null;
        if (strArr == null || strArr.length == 0) {
            strJ0 = "";
        } else {
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str2 : strArr) {
                String strD = a10.f61280c.d(str2);
                String string = strD != null ? Gj.A.k0(strD).toString() : null;
                if (string == null) {
                    string = "";
                }
                arrayList.add(string);
            }
            strJ0 = p042bi.v.j0(arrayList, "", null, null, null, 62);
        }
        Object obj2 = map.get(SearchStorePageResponse.FIELDS);
        Collection collection2 = obj2 instanceof Collection ? (Collection) obj2 : null;
        String[] strArr2 = collection2 != null ? (String[]) collection2.toArray(new String[0]) : null;
        u uVar = a10.f61278a;
        if (strArr2 == null || strArr2.length == 0) {
            strJ1 = "";
        } else {
            ArrayList arrayList2 = new ArrayList(strArr2.length);
            for (String name : strArr2) {
                uVar.getClass();
                l.g(name, "name");
                ArrayList arrayList3 = uVar.f61458g;
                if (arrayList3 == null) {
                    str = null;
                    break;
                }
                p425ui.d dVarM = j.m(2, j.n(0, arrayList3.size()));
                int i10 = dVarM.f76976a;
                int i11 = dVarM.f76977b;
                int i12 = dVarM.f76978c;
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
                String string2 = str != null ? Gj.A.k0(str).toString() : null;
                if (string2 == null) {
                    string2 = "";
                }
                arrayList2.add(string2);
            }
            strJ1 = p042bi.v.j0(arrayList2, "", null, null, null, 62);
        }
        Object obj3 = map.get("path");
        return C1334e.a(strJ0, strJ1, l.c(obj3 instanceof Boolean ? (Boolean) obj3 : null, Boolean.TRUE) ? uVar.b() : "");
    }

    public static String c(A a10) {
        C c10 = a10.f61281d;
        if (c10 == null) {
            return "";
        }
        try {
            C6716f c6716f = new C6716f();
            c10.c(c6716f);
            return new String(c6716f.n(c6716f.f82414b), C1150b.f5517b);
        } catch (Exception unused) {
            return "";
        }
    }

    public static Map d(u uVar) {
        BagConfig bagConfigB = C1151a.b();
        Bag bag = bagConfigB != null ? bagConfigB.getBag() : null;
        ArrayList<String> arrayListV = o.v("signed-actions");
        ArrayList arrayList = uVar.f61457f;
        int size = arrayList.size();
        List listT = arrayList;
        if (size >= 2) {
            String str = (String) p042bi.v.l0(arrayList);
            String strB = uVar.b();
            listT = w.E(strB, "/v1/me/social/", false) ? o.t("/v1/me/social/", str) : w.E(strB, "/v1/social/", false) ? o.t("/v1/social/", str) : o.t(F9.j.c("/", p042bi.v.j0(p042bi.v.W(arrayList), "/", null, null, null, 62), "/"), str);
        }
        arrayListV.addAll(listT);
        ArrayList arrayList2 = new ArrayList(p.A(arrayListV, 10));
        for (String str2 : arrayListV) {
            String str3 = f85105b.get(str2);
            if (str3 != null && str3.length() != 0) {
                str2 = str3;
            }
            arrayList2.add(str2);
        }
        arrayList2.toString();
        if (bag != null) {
            return (Map) bag.valueFromPath(y.f36259a, (String[]) arrayList2.toArray(new String[0]));
        }
        return null;
    }

    public static boolean e(A a10) {
        Bag bag;
        Object objA;
        BagConfig bagConfigB = C1151a.b();
        if (bagConfigB == null || (bag = bagConfigB.getBag()) == null) {
            return false;
        }
        Map map = (Map) bag.valueFromPath((Object) null, "sign-sap-request");
        if (map == null) {
            return false;
        }
        try {
            objA = Uri.parse(a10.f61278a.f61460i);
        } catch (Throwable th2) {
            objA = r.a(th2);
        }
        Uri uri = (Uri) (objA instanceof q.a ? null : objA);
        if (uri == null) {
            return false;
        }
        new e(D1.v.e().h().f64311b);
        return e.i(uri, map);
    }

    /* JADX INFO: Removed unreachable split cross block B:46:0x00d5 */
    /* JADX WARN: Code duplicated, block: B:27:0x0096 A[PHI: r6
      0x0096: PHI (r6v20 java.lang.String) = (r6v19 java.lang.String), (r6v23 java.lang.String) binds: [B:36:0x00bc, B:25:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // jk.v
    public final D a(f fVar) throws IOException {
        String str;
        System.currentTimeMillis();
        BagConfig bagConfigLastBagConfig = D1.v.e().d().lastBagConfig();
        A aB = fVar.f67438e;
        if (bagConfigLastBagConfig != null && bagConfigLastBagConfig.getHasSignedActions()) {
            String str2 = aB.f61279b;
            if ((str2.contentEquals("GET") || str2.contentEquals("POST") || str2.contentEquals("PUT") || str2.contentEquals("DELETE") || str2.contentEquals("PATCH")) && d(aB.f61278a) != null) {
                A.a aVarB = aB.b();
                String str3 = f85104a.format(new Date());
                l.f(str3, "format(...)");
                aVarB.a(AppleHeaderName.XRequestTimeStamp, str3);
                aB = aVarB.b();
                Map mapD = d(aB.f61278a);
                String str4 = "";
                p108ei.f fVar2 = p108ei.f.f57341a;
                String str5 = null;
                try {
                    if (mapD != null && !mapD.isEmpty()) {
                        Objects.toString(mapD.keySet());
                        str = (String) C1699g.d(fVar2, new b(b(aB, mapD), null));
                        if (str != null) {
                            str4 = str;
                        }
                        str5 = str4;
                    } else if (l.c(aB.f61279b, "POST") && e(aB)) {
                        String strC = c(aB);
                        if (strC.length() > 0) {
                            str = (String) C1699g.d(fVar2, new b(strC, null));
                            if (str != null) {
                                str4 = str;
                            }
                            str5 = str4;
                        }
                    }
                } catch (b unused) {
                }
                if (str5 != null && str5.length() != 0) {
                    A.a aVarB2 = aB.b();
                    aVarB2.a(AppleHeaderName.XAppleActionSignature, str5);
                    aB = aVarB2.b();
                }
            }
        }
        D dB = fVar.b(aB);
        u uVar = dB.f61293a.f61278a;
        System.currentTimeMillis();
        return dB;
    }
}
