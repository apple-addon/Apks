package com.google.android.gms.internal.cast;

import ai.C8541r;
import android.os.Looper;
import bi.C10056H;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.google.android.gms.common.api.Status;
import fi.EnumC18475a;
import ge.C18732b;
import gi.AbstractC18775c;
import java.util.LinkedHashMap;
import java.util.Map;
import ke.C19921b;
import kotlin.Pair;
import p000A.C0001b;
import p118F9.C1364j;
import p149Gj.C1708A;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p452Ve.InterfaceC7196f;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p582ce.C10312e;
import p721jk.C19575D;
import p950x9.C25009d1;
import p950x9.C25012e1;
import p950x9.C25039n1;
import p950x9.C25042o1;
import p950x9.C25045p1;
import p950x9.C25048q1;
import p950x9.C25051r1;
import p950x9.C25054s1;
import p972y9.C25345k;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C16744f0 implements InterfaceC7196f {

    /* JADX INFO: renamed from: a */
    public Object f54561a;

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
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m20530a(Long l, String str, String str2, String str3, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) {
        C25042o1 c25042o1;
        String str4;
        String str5;
        int i10;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C25042o1) {
            c25042o1 = (C25042o1) abstractC18775c;
            int i11 = c25042o1.f85395f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c25042o1.f85395f = i11 - Integer.MIN_VALUE;
            } else {
                c25042o1 = new C25042o1(this, abstractC18775c);
            }
        } else {
            c25042o1 = new C25042o1(this, abstractC18775c);
        }
        C25042o1 c25042o2 = c25042o1;
        Object objM6224f = c25042o2.f85393d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c25042o2.f85395f;
        Integer num2 = null;
        if (i12 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM2297c = C1364j.m2297c("/v1/catalog/", str3, "/search/query");
            String strM5e = C0001b.m5e("GET ", strM2297c);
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
            c25042o2.f85390a = c25009d2;
            c25042o2.f85391b = "GET";
            c25042o2.f85392c = strM5e;
            c25042o2.f85395f = 1;
            str4 = "GET";
            str5 = strM5e;
            i10 = 2;
            Object objM31386a = ((C25345k) this.f54561a).m31386a(strM2297c, str4, false, linkedHashMap2, linkedHashMap, null, c25042o2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                c19575d = (C19575D) c25042o2.f85392c;
                String str6 = c25042o2.f85391b;
                c25009d1 = (C25009d1) c25042o2.f85390a;
                try {
                    C8541r.m11034b(objM6224f);
                    str4 = str6;
                    num2 = num2;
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
                    C25012e1 c25012e1 = new C25012e1(c19575d, num2);
                    c25042o2.f85390a = objM6224f;
                    c25042o2.f85391b = num2;
                    c25042o2.f85392c = num2;
                    c25042o2.f85395f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25042o2);
                    if (objM6224f2 != enumC18475a) {
                        Object obj2 = objM6224f;
                        objM6224f = objM6224f2;
                        obj = obj2;
                    }
                    return enumC18475a;
                } catch (Exception e10) {
                    e = e10;
                    str4 = str6;
                    r10 = num2;
                    try {
                        c25009d1.getClass();
                        C25009d1 c25009d4 = C25009d1.f85258a;
                        e.getMessage();
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        if (!"POST".equals(str4) && Looper.myLooper() == Looper.getMainLooper()) {
                            c25009d1.getClass();
                            C25009d1 c25009d5 = C25009d1.f85258a;
                            C7858c c7858c2 = C4087Y.f13770a;
                            ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                            C25012e1 c25012e2 = new C25012e1(c19575d, r10);
                            c25042o2.f85390a = th;
                            c25042o2.f85391b = r10;
                            c25042o2.f85392c = r10;
                            c25042o2.f85395f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c25042o2);
                        } else if (c19575d != null) {
                            c19575d.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str4 = str6;
                    r10 = num2;
                    if (!"POST".equals(str4)) {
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
                th = (Throwable) c25042o2.f85390a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c25042o2.f85390a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str7 = (String) c25042o2.f85392c;
        String str8 = c25042o2.f85391b;
        C25009d1 c25009d6 = (C25009d1) c25042o2.f85390a;
        C8541r.m11034b(objM6224f);
        str4 = str8;
        c25009d1 = c25009d6;
        str5 = str7;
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
                if (!"POST".equals(str4)) {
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
        C25039n1 c25039n1 = new C25039n1(c19575d2, str5, num, num2);
        c25042o2.f85390a = c25009d1;
        c25042o2.f85391b = str4;
        c25042o2.f85392c = c19575d2;
        c25042o2.f85395f = i10;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c25039n1, c25042o2);
        if (objM6224f3 != enumC18475a) {
            c19575d = c19575d2;
            objM6224f = objM6224f3;
            if ("POST".equals(str4)) {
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
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m20531b(Long l, String str, String str2, String str3, String str4, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C25048q1 c25048q1;
        C25009d1 c25009d1;
        String str5;
        String str6;
        C19575D c19575d;
        Object obj;
        if (abstractC18775c instanceof C25048q1) {
            c25048q1 = (C25048q1) abstractC18775c;
            int i10 = c25048q1.f85422f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25048q1.f85422f = i10 - Integer.MIN_VALUE;
            } else {
                c25048q1 = new C25048q1(this, abstractC18775c);
            }
        } else {
            c25048q1 = new C25048q1(this, abstractC18775c);
        }
        Object objM6224f = c25048q1.f85420d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r10 = c25048q1.f85422f;
        try {
            try {
                if (r10 == 0) {
                    C8541r.m11034b(objM6224f);
                    Map mapM14328w = C10056H.m14328w(linkedHashMap, new Pair("term", str4));
                    c25009d1 = C25009d1.f85258a;
                    String strM2297c = C1364j.m2297c("/v1/catalog/", str3, "/search");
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
                    c25048q1.f85417a = c25009d1;
                    c25048q1.f85418b = "GET";
                    c25048q1.f85419c = strM5e;
                    c25048q1.f85422f = 1;
                    objM6224f = ((C25345k) this.f54561a).m31386a(strM2297c, "GET", false, linkedHashMap2, mapM14328w, null, c25048q1);
                    if (objM6224f != enumC18475a) {
                        str5 = "GET";
                        str6 = strM5e;
                    }
                    return enumC18475a;
                }
                if (r10 == 1) {
                    str6 = (String) c25048q1.f85419c;
                    String str7 = c25048q1.f85418b;
                    C25009d1 c25009d2 = (C25009d1) c25048q1.f85417a;
                    C8541r.m11034b(objM6224f);
                    c25009d1 = c25009d2;
                    str5 = str7;
                } else {
                    if (r10 == 2) {
                        c19575d = (C19575D) c25048q1.f85419c;
                        str5 = c25048q1.f85418b;
                        c25009d1 = (C25009d1) c25048q1.f85417a;
                        C8541r.m11034b(objM6224f);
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
                        C25012e1 c25012e1 = new C25012e1(c19575d, null);
                        c25048q1.f85417a = objM6224f;
                        c25048q1.f85418b = null;
                        c25048q1.f85419c = null;
                        c25048q1.f85422f = 3;
                        Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25048q1);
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
                        th = (Throwable) c25048q1.f85417a;
                        C8541r.m11034b(objM6224f);
                        throw th;
                    }
                    obj = c25048q1.f85417a;
                    C8541r.m11034b(objM6224f);
                }
                return obj;
                c19575d = (C19575D) objM6224f;
                Integer num = c19575d != null ? new Integer(c19575d.f62885d) : null;
                C7858c c7858c2 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                C25045p1 c25045p1 = new C25045p1(c19575d, str6, num, null);
                c25048q1.f85417a = c25009d1;
                c25048q1.f85418b = str5;
                c25048q1.f85419c = c19575d;
                c25048q1.f85422f = 2;
                objM6224f = C4101g.m6224f(executorC7857b2, c25045p1, c25048q1);
                if (objM6224f != enumC18475a) {
                    if ("POST".equals(str5)) {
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
                c25048q1.f85417a = th;
                c25048q1.f85418b = null;
                c25048q1.f85419c = null;
                c25048q1.f85422f = 4;
                objM6224f = C4101g.m6224f(executorC7857b3, c25012e2, c25048q1);
            } else if (str != 0) {
                str.close();
            }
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
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m20532c(Long l, String str, String str2, String str3, String str4, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C25054s1 c25054s1;
        C25009d1 c25009d1;
        String str5;
        String str6;
        C19575D c19575d;
        Object obj;
        if (abstractC18775c instanceof C25054s1) {
            c25054s1 = (C25054s1) abstractC18775c;
            int i10 = c25054s1.f85449f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25054s1.f85449f = i10 - Integer.MIN_VALUE;
            } else {
                c25054s1 = new C25054s1(this, abstractC18775c);
            }
        } else {
            c25054s1 = new C25054s1(this, abstractC18775c);
        }
        Object objM6224f = c25054s1.f85447d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r10 = c25054s1.f85449f;
        try {
            try {
                if (r10 == 0) {
                    C8541r.m11034b(objM6224f);
                    Map mapM14328w = C10056H.m14328w(linkedHashMap, new Pair("term", str4));
                    c25009d1 = C25009d1.f85258a;
                    String strM2297c = C1364j.m2297c("/v1/catalog/", str3, "/search/stations");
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
                    c25054s1.f85444a = c25009d1;
                    c25054s1.f85445b = "GET";
                    c25054s1.f85446c = strM5e;
                    c25054s1.f85449f = 1;
                    objM6224f = ((C25345k) this.f54561a).m31386a(strM2297c, "GET", false, linkedHashMap2, mapM14328w, null, c25054s1);
                    if (objM6224f != enumC18475a) {
                        str5 = "GET";
                        str6 = strM5e;
                    }
                    return enumC18475a;
                }
                if (r10 == 1) {
                    str6 = (String) c25054s1.f85446c;
                    String str7 = c25054s1.f85445b;
                    C25009d1 c25009d2 = (C25009d1) c25054s1.f85444a;
                    C8541r.m11034b(objM6224f);
                    c25009d1 = c25009d2;
                    str5 = str7;
                } else {
                    if (r10 == 2) {
                        c19575d = (C19575D) c25054s1.f85446c;
                        str5 = c25054s1.f85445b;
                        c25009d1 = (C25009d1) c25054s1.f85444a;
                        C8541r.m11034b(objM6224f);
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
                        C25012e1 c25012e1 = new C25012e1(c19575d, null);
                        c25054s1.f85444a = objM6224f;
                        c25054s1.f85445b = null;
                        c25054s1.f85446c = null;
                        c25054s1.f85449f = 3;
                        Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25054s1);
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
                        th = (Throwable) c25054s1.f85444a;
                        C8541r.m11034b(objM6224f);
                        throw th;
                    }
                    obj = c25054s1.f85444a;
                    C8541r.m11034b(objM6224f);
                }
                return obj;
                c19575d = (C19575D) objM6224f;
                Integer num = c19575d != null ? new Integer(c19575d.f62885d) : null;
                C7858c c7858c2 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                C25051r1 c25051r1 = new C25051r1(c19575d, str6, num, null);
                c25054s1.f85444a = c25009d1;
                c25054s1.f85445b = str5;
                c25054s1.f85446c = c19575d;
                c25054s1.f85449f = 2;
                objM6224f = C4101g.m6224f(executorC7857b2, c25051r1, c25054s1);
                if (objM6224f != enumC18475a) {
                    if ("POST".equals(str5)) {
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
                c25054s1.f85444a = th;
                c25054s1.f85445b = null;
                c25054s1.f85446c = null;
                c25054s1.f85449f = 4;
                objM6224f = C4101g.m6224f(executorC7857b3, c25012e2, c25054s1);
            } else if (str != 0) {
                str.close();
            }
        }
        return enumC18475a;
    }

    @Override // p452Ve.InterfaceC7196f
    public void onFailure(Exception exc) {
        Status status = new Status(8, "unknown error", null, null);
        if (exc instanceof C19921b) {
            C19921b c19921b = (C19921b) exc;
            status = new Status(c19921b.f64474a.f54261a, c19921b.getMessage(), null, null);
        }
        C18732b c18732b = C10312e.f37838n;
        ((C16735e0) this.f54561a).m20344a(status);
    }
}
