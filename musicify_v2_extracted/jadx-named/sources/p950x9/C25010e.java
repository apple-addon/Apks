package p950x9;

import ai.C8541r;
import android.os.Looper;
import bi.C10056H;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.C19965G;
import p149Gj.C1708A;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p721jk.C19573B;
import p721jk.C19575D;
import p972y9.C25345k;
import p972y9.InterfaceC25341g;

/* JADX INFO: renamed from: x9.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25010e implements InterfaceC25341g {

    /* JADX INFO: renamed from: a */
    public final C25345k f85260a;

    static {
        C19965G.f64588a.mo26494b(C25010e.class).mo26515i();
    }

    public C25010e(C25345k c25345k) {
        this.f85260a = c25345k;
    }

    /* JADX INFO: renamed from: c */
    public static Map m31169c(LinkedHashMap linkedHashMap) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            Pair pair = value != null ? new Pair(key, value) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        return C10056H.m14330y(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0171  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01a8, code lost:
    
        if (r3 == r5) goto L73;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [int, java.lang.Object] */
    @Override // p972y9.InterfaceC25341g
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31170a(Long l, String str, String str2, String str3, String str4, String str5, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C25001b c25001b;
        C25009d1 c25009d1;
        String str6;
        String str7;
        C19575D c19575d;
        Object obj;
        if (abstractC18775c instanceof C25001b) {
            c25001b = (C25001b) abstractC18775c;
            int i10 = c25001b.f85229f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25001b.f85229f = i10 - Integer.MIN_VALUE;
            } else {
                c25001b = new C25001b(this, abstractC18775c);
            }
        } else {
            c25001b = new C25001b(this, abstractC18775c);
        }
        Object objM6224f = c25001b.f85227d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r10 = c25001b.f85229f;
        try {
            try {
                if (r10 == 0) {
                    C8541r.m11034b(objM6224f);
                    LinkedHashMap linkedHashMapM14327v = C10056H.m14327v(C10056H.m14324s(new Pair("timezone", str3), new Pair("platform", str4), new Pair("limit", str5)), linkedHashMap);
                    c25009d1 = C25009d1.f85258a;
                    Map mapM31169c = m31169c(linkedHashMapM14327v);
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    if (l != null && l.longValue() > 0) {
                        linkedHashMap2.put(AppleHeaderName.XDsid, l.toString());
                    }
                    if (str != 0 && !C1708A.m2860Q(str)) {
                        linkedHashMap2.put(AppleHeaderName.UserAgent, str);
                    }
                    if (str2 != null && !C1708A.m2860Q(str2)) {
                        linkedHashMap2.put("Authorization", str2);
                    }
                    c25009d1.getClass();
                    c25001b.f85224a = c25009d1;
                    c25001b.f85225b = "GET";
                    c25001b.f85226c = "GET /v1/intelligence/playlists/ideas";
                    c25001b.f85229f = 1;
                    objM6224f = this.f85260a.m31386a("/v1/intelligence/playlists/ideas", "GET", false, linkedHashMap2, mapM31169c, null, c25001b);
                    if (objM6224f != enumC18475a) {
                        str6 = "GET";
                        str7 = "GET /v1/intelligence/playlists/ideas";
                    }
                    return enumC18475a;
                }
                if (r10 == 1) {
                    str7 = (String) c25001b.f85226c;
                    String str8 = c25001b.f85225b;
                    C25009d1 c25009d2 = (C25009d1) c25001b.f85224a;
                    C8541r.m11034b(objM6224f);
                    c25009d1 = c25009d2;
                    str6 = str8;
                } else {
                    if (r10 == 2) {
                        c19575d = (C19575D) c25001b.f85226c;
                        str6 = c25001b.f85225b;
                        c25009d1 = (C25009d1) c25001b.f85224a;
                        C8541r.m11034b(objM6224f);
                        if ("POST".equals(str6) || Looper.myLooper() != Looper.getMainLooper()) {
                            if (c19575d != null) {
                                c19575d.close();
                            }
                            return objM6224f;
                        }
                        c25009d1.getClass();
                        C25009d1 c25009d3 = C25009d1.f85258a;
                        C7858c c7858c = C4087Y.f13770a;
                        ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                        C25012e1 c25012e1 = new C25012e1(c19575d, null);
                        c25001b.f85224a = objM6224f;
                        c25001b.f85225b = null;
                        c25001b.f85226c = null;
                        c25001b.f85229f = 3;
                        Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25001b);
                        if (objM6224f2 != enumC18475a) {
                            Object obj2 = objM6224f;
                            objM6224f = objM6224f2;
                            obj = obj2;
                        }
                        return enumC18475a;
                    }
                    if (r10 != 3) {
                        if (r10 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th = (Throwable) c25001b.f85224a;
                        C8541r.m11034b(objM6224f);
                        throw th;
                    }
                    obj = c25001b.f85224a;
                    C8541r.m11034b(objM6224f);
                }
                return obj;
                c19575d = (C19575D) objM6224f;
                Integer num = c19575d != null ? new Integer(c19575d.f62885d) : null;
                C7858c c7858c2 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                C24997a c24997a = new C24997a(c19575d, str7, num, null);
                c25001b.f85224a = c25009d1;
                c25001b.f85225b = str6;
                c25001b.f85226c = c19575d;
                c25001b.f85229f = 2;
                objM6224f = C4101g.m6224f(executorC7857b2, c24997a, c25001b);
                if (objM6224f != enumC18475a) {
                    if ("POST".equals(str6)) {
                    }
                    if (c19575d != null) {
                        c19575d.close();
                    }
                    return objM6224f;
                }
            } catch (Exception e10) {
                r10.getClass();
                C25009d1 c25009d4 = C25009d1.f85258a;
                e10.getMessage();
                throw e10;
            }
        } catch (Throwable th2) {
            th = th2;
            if ("POST".equals(str2) && Looper.myLooper() == Looper.getMainLooper()) {
                r10.getClass();
                C25009d1 c25009d5 = C25009d1.f85258a;
                C7858c c7858c3 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b3 = ExecutorC7857b.f26834b;
                C25012e1 c25012e2 = new C25012e1(str, null);
                c25001b.f85224a = th;
                c25001b.f85225b = null;
                c25001b.f85226c = null;
                c25001b.f85229f = 4;
                objM6224f = C4101g.m6224f(executorC7857b3, c25012e2, c25001b);
            } else if (str != 0) {
                str.close();
            }
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01ec, code lost:
    
        if (r3 == r5) goto L73;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [int, java.lang.Object] */
    @Override // p972y9.InterfaceC25341g
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31171b(Long l, String str, String str2, String str3, String str4, String str5, Integer num, String str6, Map map, C19573B c19573b, AbstractC18775c abstractC18775c) throws Throwable {
        C25007d c25007d;
        C25009d1 c25009d1;
        String str7;
        String str8;
        C19575D c19575d;
        Object obj;
        if (abstractC18775c instanceof C25007d) {
            c25007d = (C25007d) abstractC18775c;
            int i10 = c25007d.f85254f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25007d.f85254f = i10 - Integer.MIN_VALUE;
            } else {
                c25007d = new C25007d(this, abstractC18775c);
            }
        } else {
            c25007d = new C25007d(this, abstractC18775c);
        }
        Object objM6224f = c25007d.f85252d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r10 = c25007d.f85254f;
        try {
            try {
                if (r10 == 0) {
                    C8541r.m11034b(objM6224f);
                    LinkedHashMap linkedHashMapM14327v = C10056H.m14327v(C10056H.m14324s(new Pair("action", str3), new Pair("types", str4), new Pair("with", String.valueOf(str5)), new Pair("id ", null), new Pair("session", null), new Pair("revision", null), new Pair("positionUUID", null), new Pair("sparseLimit", String.valueOf(num)), new Pair("platform", str6)), map);
                    c25009d1 = C25009d1.f85258a;
                    Map mapM31169c = m31169c(linkedHashMapM14327v);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (l != null && l.longValue() > 0) {
                        linkedHashMap.put(AppleHeaderName.XDsid, l.toString());
                    }
                    if (str != 0 && !C1708A.m2860Q(str)) {
                        linkedHashMap.put(AppleHeaderName.UserAgent, str);
                    }
                    if (str2 != null && !C1708A.m2860Q(str2)) {
                        linkedHashMap.put("Authorization", str2);
                    }
                    c25009d1.getClass();
                    c25007d.f85249a = c25009d1;
                    c25007d.f85250b = "POST";
                    c25007d.f85251c = "POST /v1/intelligence/playlists/edit";
                    c25007d.f85254f = 1;
                    objM6224f = this.f85260a.m31386a("/v1/intelligence/playlists/edit", "POST", false, linkedHashMap, mapM31169c, c19573b, c25007d);
                    if (objM6224f != enumC18475a) {
                        str7 = "POST";
                        str8 = "POST /v1/intelligence/playlists/edit";
                    }
                    return enumC18475a;
                }
                if (r10 == 1) {
                    str8 = (String) c25007d.f85251c;
                    String str9 = c25007d.f85250b;
                    C25009d1 c25009d2 = (C25009d1) c25007d.f85249a;
                    C8541r.m11034b(objM6224f);
                    c25009d1 = c25009d2;
                    str7 = str9;
                } else {
                    if (r10 == 2) {
                        c19575d = (C19575D) c25007d.f85251c;
                        str7 = c25007d.f85250b;
                        c25009d1 = (C25009d1) c25007d.f85249a;
                        C8541r.m11034b(objM6224f);
                        if ("POST".equals(str7) || Looper.myLooper() != Looper.getMainLooper()) {
                            if (c19575d != null) {
                                c19575d.close();
                            }
                            return objM6224f;
                        }
                        c25009d1.getClass();
                        C25009d1 c25009d3 = C25009d1.f85258a;
                        C7858c c7858c = C4087Y.f13770a;
                        ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                        C25012e1 c25012e1 = new C25012e1(c19575d, null);
                        c25007d.f85249a = objM6224f;
                        c25007d.f85250b = null;
                        c25007d.f85251c = null;
                        c25007d.f85254f = 3;
                        Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25007d);
                        if (objM6224f2 != enumC18475a) {
                            Object obj2 = objM6224f;
                            objM6224f = objM6224f2;
                            obj = obj2;
                        }
                        return enumC18475a;
                    }
                    if (r10 != 3) {
                        if (r10 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th = (Throwable) c25007d.f85249a;
                        C8541r.m11034b(objM6224f);
                        throw th;
                    }
                    obj = c25007d.f85249a;
                    C8541r.m11034b(objM6224f);
                }
                return obj;
                c19575d = (C19575D) objM6224f;
                Integer num2 = c19575d != null ? new Integer(c19575d.f62885d) : null;
                C7858c c7858c2 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                C25004c c25004c = new C25004c(c19575d, str8, num2, null);
                c25007d.f85249a = c25009d1;
                c25007d.f85250b = str7;
                c25007d.f85251c = c19575d;
                c25007d.f85254f = 2;
                objM6224f = C4101g.m6224f(executorC7857b2, c25004c, c25007d);
                if (objM6224f != enumC18475a) {
                    if ("POST".equals(str7)) {
                    }
                    if (c19575d != null) {
                        c19575d.close();
                    }
                    return objM6224f;
                }
            } catch (Exception e10) {
                r10.getClass();
                C25009d1 c25009d4 = C25009d1.f85258a;
                e10.getMessage();
                throw e10;
            }
        } catch (Throwable th2) {
            th = th2;
            if ("POST".equals(str2) && Looper.myLooper() == Looper.getMainLooper()) {
                r10.getClass();
                C25009d1 c25009d5 = C25009d1.f85258a;
                C7858c c7858c3 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b3 = ExecutorC7857b.f26834b;
                C25012e1 c25012e2 = new C25012e1(str, null);
                c25007d.f85249a = th;
                c25007d.f85250b = null;
                c25007d.f85251c = null;
                c25007d.f85254f = 4;
                objM6224f = C4101g.m6224f(executorC7857b3, c25012e2, c25007d);
            } else if (str != 0) {
                str.close();
            }
        }
        return enumC18475a;
    }
}
