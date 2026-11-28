package p950x9;

import ai.C8541r;
import android.os.Looper;
import bi.C10056H;
import bi.C10083v;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import p000A.C0001b;
import p006A6.C0087m;
import p118F9.C1364j;
import p118F9.C1365k;
import p149Gj.C1708A;
import p196J4.C2802w1;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p721jk.C19575D;
import p972y9.C25345k;
import p972y9.InterfaceC25342h;

/* JADX INFO: renamed from: x9.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24929D implements InterfaceC25342h {

    /* JADX INFO: renamed from: a */
    public C25345k f84917a;

    /* JADX WARN: Code duplicated, block: B:67:0x016c  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01a4, code lost:
    
        if (r3 == r5) goto L77;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [int, java.lang.Object] */
    @Override // p972y9.InterfaceC25342h
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31107a(Long l, String str, String str2, String str3, List list, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C25058u c25058u;
        C25009d1 c25009d1;
        String str4;
        String str5;
        C19575D c19575d;
        Object obj;
        if (abstractC18775c instanceof C25058u) {
            c25058u = (C25058u) abstractC18775c;
            int i10 = c25058u.f85464f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25058u.f85464f = i10 - Integer.MIN_VALUE;
            } else {
                c25058u = new C25058u(this, abstractC18775c);
            }
        } else {
            c25058u = new C25058u(this, abstractC18775c);
        }
        Object objM6224f = c25058u.f85462d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r10 = c25058u.f85464f;
        try {
            try {
                if (r10 == 0) {
                    C8541r.m11034b(objM6224f);
                    LinkedHashMap linkedHashMapM14321B = C10056H.m14321B(linkedHashMap);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        linkedHashMapM14321B.put("ids", (String) it.next());
                    }
                    c25009d1 = C25009d1.f85258a;
                    String strM2297c = C1364j.m2297c("/v1/editorial/", str3, "/editorial-items");
                    String strM5e = C0001b.m5e("GET ", strM2297c);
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
                    c25058u.f85459a = c25009d1;
                    c25058u.f85460b = "GET";
                    c25058u.f85461c = strM5e;
                    c25058u.f85464f = 1;
                    objM6224f = this.f84917a.m31386a(strM2297c, "GET", false, linkedHashMap2, linkedHashMapM14321B, null, c25058u);
                    if (objM6224f != enumC18475a) {
                        str4 = "GET";
                        str5 = strM5e;
                    }
                    return enumC18475a;
                }
                if (r10 == 1) {
                    str5 = (String) c25058u.f85461c;
                    String str6 = c25058u.f85460b;
                    C25009d1 c25009d2 = (C25009d1) c25058u.f85459a;
                    C8541r.m11034b(objM6224f);
                    c25009d1 = c25009d2;
                    str4 = str6;
                } else {
                    if (r10 == 2) {
                        c19575d = (C19575D) c25058u.f85461c;
                        str4 = c25058u.f85460b;
                        c25009d1 = (C25009d1) c25058u.f85459a;
                        C8541r.m11034b(objM6224f);
                        if ("POST".equals(str4) || Looper.myLooper() != Looper.getMainLooper()) {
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
                        c25058u.f85459a = objM6224f;
                        c25058u.f85460b = null;
                        c25058u.f85461c = null;
                        c25058u.f85464f = 3;
                        Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25058u);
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
                        th = (Throwable) c25058u.f85459a;
                        C8541r.m11034b(objM6224f);
                        throw th;
                    }
                    obj = c25058u.f85459a;
                    C8541r.m11034b(objM6224f);
                }
                return obj;
                c19575d = (C19575D) objM6224f;
                Integer num = c19575d != null ? new Integer(c19575d.f62885d) : null;
                C7858c c7858c2 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                C25055t c25055t = new C25055t(c19575d, str5, num, null);
                c25058u.f85459a = c25009d1;
                c25058u.f85460b = str4;
                c25058u.f85461c = c19575d;
                c25058u.f85464f = 2;
                objM6224f = C4101g.m6224f(executorC7857b2, c25055t, c25058u);
                if (objM6224f != enumC18475a) {
                    if ("POST".equals(str4)) {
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
                c25058u.f85459a = th;
                c25058u.f85460b = null;
                c25058u.f85461c = null;
                c25058u.f85464f = 4;
                objM6224f = C4101g.m6224f(executorC7857b3, c25012e2, c25058u);
            } else if (str != 0) {
                str.close();
            }
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x015a  */
    /* JADX WARN: Code duplicated, block: B:78:0x0172  */
    /* JADX WARN: Code duplicated, block: B:85:0x019e  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0196, code lost:
    
        if (r3 == r4) goto L82;
     */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    @Override // p972y9.InterfaceC25342h
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31108b(Long l, String str, String str2, String str3, String str4, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C24920A c24920a;
        String str5;
        String str6;
        int i10;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C24920A) {
            c24920a = (C24920A) abstractC18775c;
            int i11 = c24920a.f84877f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c24920a.f84877f = i11 - Integer.MIN_VALUE;
            } else {
                c24920a = new C24920A(this, abstractC18775c);
            }
        } else {
            c24920a = new C24920A(this, abstractC18775c);
        }
        C24920A c24920a2 = c24920a;
        Object objM6224f = c24920a2.f84875d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c24920a2.f84877f;
        Integer num2 = null;
        if (i12 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM4655d = C2802w1.m4655d("/v1/catalog/", str3, "/", str4);
            String strM5e = C0001b.m5e("GET ", strM4655d);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (l != null && l.longValue() > 0) {
                linkedHashMap2.put(AppleHeaderName.XDsid, l.toString());
            }
            if (str != null && !C1708A.m2860Q(str)) {
                linkedHashMap2.put(AppleHeaderName.UserAgent, str);
            }
            if (str2 != null && !C1708A.m2860Q(str2)) {
                linkedHashMap2.put("Authorization", str2);
            }
            c25009d2.getClass();
            c24920a2.f84872a = c25009d2;
            c24920a2.f84873b = "GET";
            c24920a2.f84874c = strM5e;
            c24920a2.f84877f = 1;
            str5 = "GET";
            str6 = strM5e;
            i10 = 2;
            Object objM31386a = this.f84917a.m31386a(strM4655d, str5, false, linkedHashMap2, linkedHashMap, null, c24920a2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                c19575d = (C19575D) c24920a2.f84874c;
                String str7 = c24920a2.f84873b;
                c25009d1 = (C25009d1) c24920a2.f84872a;
                try {
                    C8541r.m11034b(objM6224f);
                    str5 = str7;
                    num2 = num2;
                    if ("POST".equals(str5) || Looper.myLooper() != Looper.getMainLooper()) {
                        if (c19575d != null) {
                            c19575d.close();
                        }
                        return objM6224f;
                    }
                    c25009d1.getClass();
                    C25009d1 c25009d3 = C25009d1.f85258a;
                    C7858c c7858c = C4087Y.f13770a;
                    ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                    C25012e1 c25012e1 = new C25012e1(c19575d, num2);
                    c24920a2.f84872a = objM6224f;
                    c24920a2.f84873b = num2;
                    c24920a2.f84874c = num2;
                    c24920a2.f84877f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24920a2);
                    if (objM6224f2 != enumC18475a) {
                        Object obj2 = objM6224f;
                        objM6224f = objM6224f2;
                        obj = obj2;
                    }
                    return enumC18475a;
                } catch (Exception e10) {
                    e = e10;
                    str5 = str7;
                    r10 = num2;
                    try {
                        c25009d1.getClass();
                        C25009d1 c25009d4 = C25009d1.f85258a;
                        e.getMessage();
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        if (!"POST".equals(str5) && Looper.myLooper() == Looper.getMainLooper()) {
                            c25009d1.getClass();
                            C25009d1 c25009d5 = C25009d1.f85258a;
                            C7858c c7858c2 = C4087Y.f13770a;
                            ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                            C25012e1 c25012e2 = new C25012e1(c19575d, r10);
                            c24920a2.f84872a = th;
                            c24920a2.f84873b = r10;
                            c24920a2.f84874c = r10;
                            c24920a2.f84877f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c24920a2);
                        } else if (c19575d != null) {
                            c19575d.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str5 = str7;
                    r10 = num2;
                    if (!"POST".equals(str5)) {
                    }
                    if (c19575d != null) {
                        c19575d.close();
                    }
                    throw th;
                }
            }
            if (i12 != 3) {
                if (i12 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) c24920a2.f84872a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c24920a2.f84872a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str8 = (String) c24920a2.f84874c;
        String str9 = c24920a2.f84873b;
        C25009d1 c25009d6 = (C25009d1) c24920a2.f84872a;
        C8541r.m11034b(objM6224f);
        str5 = str9;
        c25009d1 = c25009d6;
        str6 = str8;
        i10 = 2;
        C19575D c19575d2 = (C19575D) objM6224f;
        if (c19575d2 != null) {
            try {
                num = new Integer(c19575d2.f62885d);
            } catch (Exception e11) {
                e = e11;
                c19575d = c19575d2;
                c25009d1.getClass();
                C25009d1 c25009d7 = C25009d1.f85258a;
                e.getMessage();
                throw e;
            } catch (Throwable th4) {
                th = th4;
                c19575d = c19575d2;
                if (!"POST".equals(str5)) {
                }
                if (c19575d != null) {
                    c19575d.close();
                }
                throw th;
            }
        } else {
            num = num2;
        }
        C7858c c7858c3 = C4087Y.f13770a;
        ExecutorC7857b executorC7857b3 = ExecutorC7857b.f26834b;
        C25073z c25073z = new C25073z(c19575d2, str6, num, num2);
        c24920a2.f84872a = c25009d1;
        c24920a2.f84873b = str5;
        c24920a2.f84874c = c19575d2;
        c24920a2.f84877f = i10;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c25073z, c24920a2);
        if (objM6224f3 != enumC18475a) {
            c19575d = c19575d2;
            objM6224f = objM6224f3;
            if ("POST".equals(str5)) {
            }
            if (c19575d != null) {
                c19575d.close();
            }
            return objM6224f;
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x015f  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0197, code lost:
    
        if (r3 == r5) goto L73;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [int, java.lang.Object] */
    @Override // p972y9.InterfaceC25342h
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31109c(Long l, String str, String str2, String str3, String str4, String str5, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C25064w c25064w;
        C25009d1 c25009d1;
        String str6;
        String str7;
        C19575D c19575d;
        Object obj;
        if (abstractC18775c instanceof C25064w) {
            c25064w = (C25064w) abstractC18775c;
            int i10 = c25064w.f85491f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25064w.f85491f = i10 - Integer.MIN_VALUE;
            } else {
                c25064w = new C25064w(this, abstractC18775c);
            }
        } else {
            c25064w = new C25064w(this, abstractC18775c);
        }
        Object objM6224f = c25064w.f85489d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r10 = c25064w.f85491f;
        try {
            try {
                if (r10 == 0) {
                    C8541r.m11034b(objM6224f);
                    Map mapM14328w = C10056H.m14328w(linkedHashMap, new Pair("ids", str5));
                    c25009d1 = C25009d1.f85258a;
                    String strM4655d = C2802w1.m4655d("/v1/catalog/", str3, "/", str4);
                    String strM5e = C0001b.m5e("GET ", strM4655d);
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
                    c25064w.f85486a = c25009d1;
                    c25064w.f85487b = "GET";
                    c25064w.f85488c = strM5e;
                    c25064w.f85491f = 1;
                    objM6224f = this.f84917a.m31386a(strM4655d, "GET", false, linkedHashMap2, mapM14328w, null, c25064w);
                    if (objM6224f != enumC18475a) {
                        str6 = "GET";
                        str7 = strM5e;
                    }
                    return enumC18475a;
                }
                if (r10 == 1) {
                    str7 = (String) c25064w.f85488c;
                    String str8 = c25064w.f85487b;
                    C25009d1 c25009d2 = (C25009d1) c25064w.f85486a;
                    C8541r.m11034b(objM6224f);
                    c25009d1 = c25009d2;
                    str6 = str8;
                } else {
                    if (r10 == 2) {
                        c19575d = (C19575D) c25064w.f85488c;
                        str6 = c25064w.f85487b;
                        c25009d1 = (C25009d1) c25064w.f85486a;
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
                        c25064w.f85486a = objM6224f;
                        c25064w.f85487b = null;
                        c25064w.f85488c = null;
                        c25064w.f85491f = 3;
                        Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25064w);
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
                        th = (Throwable) c25064w.f85486a;
                        C8541r.m11034b(objM6224f);
                        throw th;
                    }
                    obj = c25064w.f85486a;
                    C8541r.m11034b(objM6224f);
                }
                return obj;
                c19575d = (C19575D) objM6224f;
                Integer num = c19575d != null ? new Integer(c19575d.f62885d) : null;
                C7858c c7858c2 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                C25061v c25061v = new C25061v(c19575d, str7, num, null);
                c25064w.f85486a = c25009d1;
                c25064w.f85487b = str6;
                c25064w.f85488c = c19575d;
                c25064w.f85491f = 2;
                objM6224f = C4101g.m6224f(executorC7857b2, c25061v, c25064w);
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
                c25064w.f85486a = th;
                c25064w.f85487b = null;
                c25064w.f85488c = null;
                c25064w.f85491f = 4;
                objM6224f = C4101g.m6224f(executorC7857b3, c25012e2, c25064w);
            } else if (str != 0) {
                str.close();
            }
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0158  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0190, code lost:
    
        if (r3 == r5) goto L74;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [int, java.lang.Object] */
    @Override // p972y9.InterfaceC25342h
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31110d(Long l, String str, String str2, String str3, String str4, String str5, String str6, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C25070y c25070y;
        String str7;
        C25009d1 c25009d1;
        String str8;
        String str9;
        C19575D c19575d;
        Object obj;
        if (abstractC18775c instanceof C25070y) {
            c25070y = (C25070y) abstractC18775c;
            int i10 = c25070y.f85518f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25070y.f85518f = i10 - Integer.MIN_VALUE;
            } else {
                c25070y = new C25070y(this, abstractC18775c);
            }
        } else {
            c25070y = new C25070y(this, abstractC18775c);
        }
        Object objM6224f = c25070y.f85516d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r10 = c25070y.f85518f;
        try {
            try {
                if (r10 == 0) {
                    C8541r.m11034b(objM6224f);
                    C25009d1 c25009d2 = C25009d1.f85258a;
                    String strM2299c = C1365k.m2299c(C0087m.m226b("/v1/catalog/", str3, "/", str4, "/"), str5, "/", str6);
                    String strM5e = C0001b.m5e("GET ", strM2299c);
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
                    c25009d2.getClass();
                    c25070y.f85513a = c25009d2;
                    str7 = "GET";
                    c25070y.f85514b = "GET";
                    c25070y.f85515c = strM5e;
                    c25070y.f85518f = 1;
                    Object objM31386a = this.f84917a.m31386a(strM2299c, "GET", false, linkedHashMap2, linkedHashMap, null, c25070y);
                    if (objM31386a != enumC18475a) {
                        c25009d1 = c25009d2;
                        objM6224f = objM31386a;
                        str8 = strM5e;
                    }
                    return enumC18475a;
                }
                if (r10 == 1) {
                    str8 = (String) c25070y.f85515c;
                    str7 = c25070y.f85514b;
                    C25009d1 c25009d3 = (C25009d1) c25070y.f85513a;
                    C8541r.m11034b(objM6224f);
                    c25009d1 = c25009d3;
                } else {
                    if (r10 == 2) {
                        c19575d = (C19575D) c25070y.f85515c;
                        str9 = c25070y.f85514b;
                        c25009d1 = (C25009d1) c25070y.f85513a;
                        C8541r.m11034b(objM6224f);
                        if ("POST".equals(str9) || Looper.myLooper() != Looper.getMainLooper()) {
                            if (c19575d != null) {
                                c19575d.close();
                            }
                            return objM6224f;
                        }
                        c25009d1.getClass();
                        C25009d1 c25009d4 = C25009d1.f85258a;
                        C7858c c7858c = C4087Y.f13770a;
                        ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                        C25012e1 c25012e1 = new C25012e1(c19575d, null);
                        c25070y.f85513a = objM6224f;
                        c25070y.f85514b = null;
                        c25070y.f85515c = null;
                        c25070y.f85518f = 3;
                        Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25070y);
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
                        th = (Throwable) c25070y.f85513a;
                        C8541r.m11034b(objM6224f);
                        throw th;
                    }
                    obj = c25070y.f85513a;
                    C8541r.m11034b(objM6224f);
                }
                return obj;
                str9 = str7;
                c19575d = (C19575D) objM6224f;
                Integer num = c19575d != null ? new Integer(c19575d.f62885d) : null;
                C7858c c7858c2 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                C25067x c25067x = new C25067x(c19575d, str8, num, null);
                c25070y.f85513a = c25009d1;
                c25070y.f85514b = str9;
                c25070y.f85515c = c19575d;
                c25070y.f85518f = 2;
                objM6224f = C4101g.m6224f(executorC7857b2, c25067x, c25070y);
                if (objM6224f != enumC18475a) {
                    if ("POST".equals(str9)) {
                    }
                    if (c19575d != null) {
                        c19575d.close();
                    }
                    return objM6224f;
                }
            } catch (Exception e10) {
                r10.getClass();
                C25009d1 c25009d5 = C25009d1.f85258a;
                e10.getMessage();
                throw e10;
            }
        } catch (Throwable th2) {
            th = th2;
            if ("POST".equals(str2) && Looper.myLooper() == Looper.getMainLooper()) {
                r10.getClass();
                C25009d1 c25009d6 = C25009d1.f85258a;
                C7858c c7858c3 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b3 = ExecutorC7857b.f26834b;
                C25012e1 c25012e2 = new C25012e1(str, null);
                c25070y.f85513a = th;
                c25070y.f85514b = null;
                c25070y.f85515c = null;
                c25070y.f85518f = 4;
                objM6224f = C4101g.m6224f(executorC7857b3, c25012e2, c25070y);
            } else if (str != 0) {
                str.close();
            }
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:81:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01ab, code lost:
    
        if (r3 == r4) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ef, code lost:
    
        if (r3 == r4) goto L85;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v6, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Integer] */
    @Override // p972y9.InterfaceC25342h
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31111e(Long l, String str, String str2, String str3, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, AbstractC18775c abstractC18775c) throws Throwable {
        C24926C c24926c;
        String str4;
        String str5;
        ?? r10;
        int i10;
        C25009d1 c25009d1;
        C19575D c19575d;
        String str6;
        ?? num;
        Object objM6224f;
        ?? r11;
        if (abstractC18775c instanceof C24926C) {
            c24926c = (C24926C) abstractC18775c;
            int i11 = c24926c.f84904f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c24926c.f84904f = i11 - Integer.MIN_VALUE;
            } else {
                c24926c = new C24926C(this, abstractC18775c);
            }
        } else {
            c24926c = new C24926C(this, abstractC18775c);
        }
        C24926C c24926c2 = c24926c;
        Object objM6224f2 = c24926c2.f84902d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c24926c2.f84904f;
        if (i12 == 0) {
            C8541r.m11034b(objM6224f2);
            C25009d1 c25009d2 = C25009d1.f85258a;
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                arrayList.add("ids[" + entry.getKey() + "]=" + C10083v.m14454j0((Iterable) entry.getValue(), ",", null, null, null, 62));
            }
            String strM4655d = C2802w1.m4655d("/v1/catalog/", str3, "?", C10083v.m14454j0(arrayList, "&", null, null, null, 62));
            String strM5e = C0001b.m5e("GET ", strM4655d);
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            if (l != null && l.longValue() > 0) {
                linkedHashMap3.put(AppleHeaderName.XDsid, l.toString());
            }
            if (str != null && !C1708A.m2860Q(str)) {
                linkedHashMap3.put(AppleHeaderName.UserAgent, str);
            }
            if (str2 != null && !C1708A.m2860Q(str2)) {
                linkedHashMap3.put("Authorization", str2);
            }
            c25009d2.getClass();
            C25009d1 c25009d3 = C25009d1.f85258a;
            c24926c2.f84899a = c25009d2;
            c24926c2.f84900b = "GET";
            c24926c2.f84901c = strM5e;
            c24926c2.f84904f = 1;
            str4 = "GET";
            str5 = strM5e;
            r10 = 0;
            i10 = 2;
            Object objM31386a = this.f84917a.m31386a(strM4655d, str4, false, linkedHashMap3, linkedHashMap2, null, c24926c2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f2 = objM31386a;
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                C19575D c19575d2 = (C19575D) c24926c2.f84901c;
                str6 = c24926c2.f84900b;
                c25009d1 = (C25009d1) c24926c2.f84899a;
                try {
                    C8541r.m11034b(objM6224f2);
                    objM6224f = objM6224f2;
                    c19575d = c19575d2;
                    r11 = 0;
                    if ("POST".equals(str6) || Looper.myLooper() != Looper.getMainLooper()) {
                        if (c19575d != null) {
                            c19575d.close();
                        }
                        return objM6224f;
                    }
                    c25009d1.getClass();
                    C25009d1 c25009d4 = C25009d1.f85258a;
                    C7858c c7858c = C4087Y.f13770a;
                    ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                    C25012e1 c25012e1 = new C25012e1(c19575d, r11);
                    c24926c2.f84899a = objM6224f;
                    c24926c2.f84900b = r11;
                    c24926c2.f84901c = r11;
                    c24926c2.f84904f = 3;
                    objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24926c2);
                } catch (Exception e10) {
                    e = e10;
                    c19575d = c19575d2;
                    r10 = 0;
                    try {
                        c25009d1.getClass();
                        C25009d1 c25009d5 = C25009d1.f85258a;
                        e.getMessage();
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        if (!"POST".equals(str6) && Looper.myLooper() == Looper.getMainLooper()) {
                            c25009d1.getClass();
                            C25009d1 c25009d6 = C25009d1.f85258a;
                            C7858c c7858c2 = C4087Y.f13770a;
                            ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                            C25012e1 c25012e2 = new C25012e1(c19575d, r10);
                            c24926c2.f84899a = th;
                            c24926c2.f84900b = r10;
                            c24926c2.f84901c = r10;
                            c24926c2.f84904f = 4;
                            objM6224f2 = C4101g.m6224f(executorC7857b2, c25012e2, c24926c2);
                        } else if (c19575d != null) {
                            c19575d.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    c19575d = c19575d2;
                    r10 = 0;
                    if (!"POST".equals(str6)) {
                    }
                    if (c19575d != null) {
                        c19575d.close();
                    }
                    throw th;
                }
            } else {
                if (i12 != 3) {
                    if (i12 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = (Throwable) c24926c2.f84899a;
                    C8541r.m11034b(objM6224f2);
                    throw th;
                }
                objM6224f = c24926c2.f84899a;
                C8541r.m11034b(objM6224f2);
            }
            return objM6224f;
        }
        String str7 = (String) c24926c2.f84901c;
        String str8 = c24926c2.f84900b;
        C25009d1 c25009d7 = (C25009d1) c24926c2.f84899a;
        C8541r.m11034b(objM6224f2);
        str4 = str8;
        c25009d1 = c25009d7;
        r10 = 0;
        str5 = str7;
        i10 = 2;
        c19575d = (C19575D) objM6224f2;
        if (c19575d != null) {
            try {
                num = new Integer(c19575d.f62885d);
            } catch (Exception e11) {
                e = e11;
                str6 = str4;
                r10 = r10;
                c25009d1.getClass();
                C25009d1 c25009d8 = C25009d1.f85258a;
                e.getMessage();
                throw e;
            } catch (Throwable th4) {
                th = th4;
                str6 = str4;
                if (!"POST".equals(str6)) {
                }
                if (c19575d != null) {
                    c19575d.close();
                }
                throw th;
            }
        } else {
            num = r10;
        }
        C7858c c7858c3 = C4087Y.f13770a;
        ExecutorC7857b executorC7857b3 = ExecutorC7857b.f26834b;
        C24923B c24923b = new C24923B(c19575d, str5, num, r10);
        c24926c2.f84899a = c25009d1;
        c24926c2.f84900b = str4;
        c24926c2.f84901c = c19575d;
        c24926c2.f84904f = i10;
        objM6224f = C4101g.m6224f(executorC7857b3, c24923b, c24926c2);
        if (objM6224f != enumC18475a) {
            str6 = str4;
            r11 = r10;
            if ("POST".equals(str6)) {
            }
            if (c19575d != null) {
                c19575d.close();
            }
            return objM6224f;
        }
        return enumC18475a;
    }
}
