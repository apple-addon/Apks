package p950x9;

import ai.C8541r;
import android.os.Looper;
import bi.C10056H;
import bi.C10086y;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.C19965G;
import p000A.C0001b;
import p118F9.C1364j;
import p149Gj.C1708A;
import p195J3.C2505j;
import p196J4.C2802w1;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p721jk.AbstractC19574C;
import p721jk.C19575D;
import p972y9.C25345k;
import p972y9.InterfaceC25343i;

/* JADX INFO: renamed from: x9.P0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24966P0 implements InterfaceC25343i {

    /* JADX INFO: renamed from: a */
    public final C25345k f85080a;

    static {
        C19965G.f64588a.mo26494b(C24966P0.class).mo26515i();
    }

    public C24966P0(C25345k c25345k) {
        this.f85080a = c25345k;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0145  */
    /* JADX WARN: Code duplicated, block: B:77:0x015d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0189  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x013d, code lost:
    
        if (r3 == r4) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0181, code lost:
    
        if (r3 == r4) goto L81;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v5, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31112A(Long l, String str, String str2, AbstractC19574C abstractC19574C, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C24979U c24979u;
        String str3;
        String str4;
        ?? r10;
        C25009d1 c25009d1;
        C19575D c19575d;
        String str5;
        ?? num;
        Object objM6224f;
        ?? r11;
        if (abstractC18775c instanceof C24979U) {
            c24979u = (C24979U) abstractC18775c;
            int i10 = c24979u.f85137f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24979u.f85137f = i10 - Integer.MIN_VALUE;
            } else {
                c24979u = new C24979U(this, abstractC18775c);
            }
        } else {
            c24979u = new C24979U(this, abstractC18775c);
        }
        C24979U c24979u2 = c24979u;
        Object objM6224f2 = c24979u2.f85135d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c24979u2.f85137f;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f2);
            C25009d1 c25009d2 = C25009d1.f85258a;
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
            c24979u2.f85132a = c25009d2;
            c24979u2.f85133b = "POST";
            str3 = "POST /v1/me/stations/continuous";
            c24979u2.f85134c = "POST /v1/me/stations/continuous";
            c24979u2.f85137f = 1;
            str4 = "POST";
            r10 = 0;
            Object objM31386a = this.f85080a.m31386a("/v1/me/stations/continuous", str4, false, linkedHashMap2, linkedHashMap, abstractC19574C, c24979u2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f2 = objM31386a;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C19575D c19575d2 = (C19575D) c24979u2.f85134c;
                str5 = c24979u2.f85133b;
                c25009d1 = (C25009d1) c24979u2.f85132a;
                try {
                    C8541r.m11034b(objM6224f2);
                    objM6224f = objM6224f2;
                    c19575d = c19575d2;
                    r11 = 0;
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
                    C25012e1 c25012e1 = new C25012e1(c19575d, r11);
                    c24979u2.f85132a = objM6224f;
                    c24979u2.f85133b = r11;
                    c24979u2.f85134c = r11;
                    c24979u2.f85137f = 3;
                    objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24979u2);
                } catch (Exception e10) {
                    e = e10;
                    c19575d = c19575d2;
                    r10 = 0;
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
                            c24979u2.f85132a = th;
                            c24979u2.f85133b = r10;
                            c24979u2.f85134c = r10;
                            c24979u2.f85137f = 4;
                            objM6224f2 = C4101g.m6224f(executorC7857b2, c25012e2, c24979u2);
                        } else if (c19575d != null) {
                            c19575d.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    c19575d = c19575d2;
                    r10 = 0;
                    if (!"POST".equals(str5)) {
                    }
                    if (c19575d != null) {
                        c19575d.close();
                    }
                    throw th;
                }
            } else {
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = (Throwable) c24979u2.f85132a;
                    C8541r.m11034b(objM6224f2);
                    throw th;
                }
                objM6224f = c24979u2.f85132a;
                C8541r.m11034b(objM6224f2);
            }
            return objM6224f;
        }
        String str6 = (String) c24979u2.f85134c;
        String str7 = c24979u2.f85133b;
        C25009d1 c25009d6 = (C25009d1) c24979u2.f85132a;
        C8541r.m11034b(objM6224f2);
        str4 = str7;
        c25009d1 = c25009d6;
        r10 = 0;
        str3 = str6;
        c19575d = (C19575D) objM6224f2;
        if (c19575d != null) {
            try {
                num = new Integer(c19575d.f62885d);
            } catch (Exception e11) {
                e = e11;
                str5 = str4;
                r10 = r10;
                c25009d1.getClass();
                C25009d1 c25009d7 = C25009d1.f85258a;
                e.getMessage();
                throw e;
            } catch (Throwable th4) {
                th = th4;
                str5 = str4;
                if (!"POST".equals(str5)) {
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
        C24976T c24976t = new C24976T(c19575d, str3, num, r10);
        c24979u2.f85132a = c25009d1;
        c24979u2.f85133b = str4;
        c24979u2.f85134c = c19575d;
        c24979u2.f85137f = 2;
        objM6224f = C4101g.m6224f(executorC7857b3, c24976t, c24979u2);
        if (objM6224f != enumC18475a) {
            str5 = str4;
            r11 = r10;
            if ("POST".equals(str5)) {
            }
            if (c19575d != null) {
                c19575d.close();
            }
            return objM6224f;
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0158  */
    /* JADX WARN: Code duplicated, block: B:78:0x0170  */
    /* JADX WARN: Code duplicated, block: B:85:0x019c  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0194, code lost:
    
        if (r3 == r4) goto L82;
     */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31113B(Long l, String str, String str2, String str3, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C24921A0 c24921a0;
        String str4;
        String str5;
        int i10;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C24921A0) {
            c24921a0 = (C24921A0) abstractC18775c;
            int i11 = c24921a0.f84883f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c24921a0.f84883f = i11 - Integer.MIN_VALUE;
            } else {
                c24921a0 = new C24921A0(this, abstractC18775c);
            }
        } else {
            c24921a0 = new C24921A0(this, abstractC18775c);
        }
        C24921A0 c24921a1 = c24921a0;
        Object objM6224f = c24921a1.f84881d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c24921a1.f84883f;
        Integer num2 = null;
        if (i12 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM2297c = C1364j.m2297c("/v1/social/", str3, "/social-profiles");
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
            c24921a1.f84878a = c25009d2;
            c24921a1.f84879b = "GET";
            c24921a1.f84880c = strM5e;
            c24921a1.f84883f = 1;
            str4 = "GET";
            str5 = strM5e;
            i10 = 2;
            Object objM31386a = this.f85080a.m31386a(strM2297c, str4, false, linkedHashMap2, linkedHashMap, null, c24921a1);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                c19575d = (C19575D) c24921a1.f84880c;
                String str6 = c24921a1.f84879b;
                c25009d1 = (C25009d1) c24921a1.f84878a;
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
                    c24921a1.f84878a = objM6224f;
                    c24921a1.f84879b = num2;
                    c24921a1.f84880c = num2;
                    c24921a1.f84883f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24921a1);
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
                            c24921a1.f84878a = th;
                            c24921a1.f84879b = r10;
                            c24921a1.f84880c = r10;
                            c24921a1.f84883f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c24921a1);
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
                th = (Throwable) c24921a1.f84878a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c24921a1.f84878a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str7 = (String) c24921a1.f84880c;
        String str8 = c24921a1.f84879b;
        C25009d1 c25009d6 = (C25009d1) c24921a1.f84878a;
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
        C25074z0 c25074z0 = new C25074z0(c19575d2, str5, num, num2);
        c24921a1.f84878a = c25009d1;
        c24921a1.f84879b = str4;
        c24921a1.f84880c = c19575d2;
        c24921a1.f84883f = i10;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c25074z0, c24921a1);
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

    /* JADX WARN: Code duplicated, block: B:66:0x0145  */
    /* JADX WARN: Code duplicated, block: B:77:0x015d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0189  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x013d, code lost:
    
        if (r3 == r4) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0181, code lost:
    
        if (r3 == r4) goto L81;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v5, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31114C(Long l, String str, String str2, AbstractC18775c abstractC18775c) throws Throwable {
        C24933E0 c24933e0;
        String str3;
        String str4;
        ?? r10;
        C25009d1 c25009d1;
        C19575D c19575d;
        String str5;
        ?? num;
        Object objM6224f;
        ?? r11;
        if (abstractC18775c instanceof C24933E0) {
            c24933e0 = (C24933E0) abstractC18775c;
            int i10 = c24933e0.f84932f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24933e0.f84932f = i10 - Integer.MIN_VALUE;
            } else {
                c24933e0 = new C24933E0(this, abstractC18775c);
            }
        } else {
            c24933e0 = new C24933E0(this, abstractC18775c);
        }
        C24933E0 c24933e1 = c24933e0;
        Object objM6224f2 = c24933e1.f84930d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c24933e1.f84932f;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f2);
            C25009d1 c25009d2 = C25009d1.f85258a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (l != null && l.longValue() > 0) {
                linkedHashMap.put(AppleHeaderName.XDsid, l.toString());
            }
            if (str != null && !C1708A.m2860Q(str)) {
                linkedHashMap.put(AppleHeaderName.UserAgent, str);
            }
            if (str2 != null && !C1708A.m2860Q(str2)) {
                linkedHashMap.put("Authorization", str2);
            }
            c25009d2.getClass();
            c24933e1.f84927a = c25009d2;
            c24933e1.f84928b = "GET";
            str3 = "GET /v1/me/storefront";
            c24933e1.f84929c = "GET /v1/me/storefront";
            c24933e1.f84932f = 1;
            str4 = "GET";
            r10 = 0;
            Object objM31386a = this.f85080a.m31386a("/v1/me/storefront", str4, false, linkedHashMap, null, null, c24933e1);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f2 = objM31386a;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C19575D c19575d2 = (C19575D) c24933e1.f84929c;
                str5 = c24933e1.f84928b;
                c25009d1 = (C25009d1) c24933e1.f84927a;
                try {
                    C8541r.m11034b(objM6224f2);
                    objM6224f = objM6224f2;
                    c19575d = c19575d2;
                    r11 = 0;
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
                    C25012e1 c25012e1 = new C25012e1(c19575d, r11);
                    c24933e1.f84927a = objM6224f;
                    c24933e1.f84928b = r11;
                    c24933e1.f84929c = r11;
                    c24933e1.f84932f = 3;
                    objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24933e1);
                } catch (Exception e10) {
                    e = e10;
                    c19575d = c19575d2;
                    r10 = 0;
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
                            c24933e1.f84927a = th;
                            c24933e1.f84928b = r10;
                            c24933e1.f84929c = r10;
                            c24933e1.f84932f = 4;
                            objM6224f2 = C4101g.m6224f(executorC7857b2, c25012e2, c24933e1);
                        } else if (c19575d != null) {
                            c19575d.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    c19575d = c19575d2;
                    r10 = 0;
                    if (!"POST".equals(str5)) {
                    }
                    if (c19575d != null) {
                        c19575d.close();
                    }
                    throw th;
                }
            } else {
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = (Throwable) c24933e1.f84927a;
                    C8541r.m11034b(objM6224f2);
                    throw th;
                }
                objM6224f = c24933e1.f84927a;
                C8541r.m11034b(objM6224f2);
            }
            return objM6224f;
        }
        String str6 = (String) c24933e1.f84929c;
        String str7 = c24933e1.f84928b;
        C25009d1 c25009d6 = (C25009d1) c24933e1.f84927a;
        C8541r.m11034b(objM6224f2);
        str4 = str7;
        c25009d1 = c25009d6;
        r10 = 0;
        str3 = str6;
        c19575d = (C19575D) objM6224f2;
        if (c19575d != null) {
            try {
                num = new Integer(c19575d.f62885d);
            } catch (Exception e11) {
                e = e11;
                str5 = str4;
                r10 = r10;
                c25009d1.getClass();
                C25009d1 c25009d7 = C25009d1.f85258a;
                e.getMessage();
                throw e;
            } catch (Throwable th4) {
                th = th4;
                str5 = str4;
                if (!"POST".equals(str5)) {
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
        C24930D0 c24930d0 = new C24930D0(c19575d, str3, num, r10);
        c24933e1.f84927a = c25009d1;
        c24933e1.f84928b = str4;
        c24933e1.f84929c = c19575d;
        c24933e1.f84932f = 2;
        objM6224f = C4101g.m6224f(executorC7857b3, c24930d0, c24933e1);
        if (objM6224f != enumC18475a) {
            str5 = str4;
            r11 = r10;
            if ("POST".equals(str5)) {
            }
            if (c19575d != null) {
                c19575d.close();
            }
            return objM6224f;
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0158  */
    /* JADX WARN: Code duplicated, block: B:78:0x0170  */
    /* JADX WARN: Code duplicated, block: B:85:0x019c  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0194, code lost:
    
        if (r3 == r4) goto L82;
     */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31115D(Long l, String str, String str2, String str3, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C24945I0 c24945i0;
        String str4;
        String str5;
        int i10;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C24945I0) {
            c24945i0 = (C24945I0) abstractC18775c;
            int i11 = c24945i0.f84986f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c24945i0.f84986f = i11 - Integer.MIN_VALUE;
            } else {
                c24945i0 = new C24945I0(this, abstractC18775c);
            }
        } else {
            c24945i0 = new C24945I0(this, abstractC18775c);
        }
        C24945I0 c24945i1 = c24945i0;
        Object objM6224f = c24945i1.f84984d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c24945i1.f84986f;
        Integer num2 = null;
        if (i12 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM2297c = C1364j.m2297c("/v1/catalog/", str3, "/charts");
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
            c24945i1.f84981a = c25009d2;
            c24945i1.f84982b = "GET";
            c24945i1.f84983c = strM5e;
            c24945i1.f84986f = 1;
            str4 = "GET";
            str5 = strM5e;
            i10 = 2;
            Object objM31386a = this.f85080a.m31386a(strM2297c, str4, false, linkedHashMap2, linkedHashMap, null, c24945i1);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                c19575d = (C19575D) c24945i1.f84983c;
                String str6 = c24945i1.f84982b;
                c25009d1 = (C25009d1) c24945i1.f84981a;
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
                    c24945i1.f84981a = objM6224f;
                    c24945i1.f84982b = num2;
                    c24945i1.f84983c = num2;
                    c24945i1.f84986f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24945i1);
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
                            c24945i1.f84981a = th;
                            c24945i1.f84982b = r10;
                            c24945i1.f84983c = r10;
                            c24945i1.f84986f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c24945i1);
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
                th = (Throwable) c24945i1.f84981a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c24945i1.f84981a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str7 = (String) c24945i1.f84983c;
        String str8 = c24945i1.f84982b;
        C25009d1 c25009d6 = (C25009d1) c24945i1.f84981a;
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
        C24942H0 c24942h0 = new C24942H0(c19575d2, str5, num, num2);
        c24945i1.f84981a = c25009d1;
        c24945i1.f84982b = str4;
        c24945i1.f84983c = c19575d2;
        c24945i1.f84986f = i10;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c24942h0, c24945i1);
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

    /* JADX WARN: Code duplicated, block: B:58:0x012a  */
    /* JADX WARN: Code duplicated, block: B:74:0x016c  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0122, code lost:
    
        if (r2 == r3) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0164, code lost:
    
        if (r2 == r3) goto L71;
     */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX INFO: renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m31116E(Long l, String str, AbstractC18775c abstractC18775c) throws Throwable {
        C25029k0 c25029k0;
        String str2;
        C25009d1 c25009d1;
        String str3;
        C19575D c19575d;
        Integer num;
        Object objM6224f;
        ?? r10;
        Throwable th2;
        if (abstractC18775c instanceof C25029k0) {
            c25029k0 = (C25029k0) abstractC18775c;
            int i10 = c25029k0.f85340f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25029k0.f85340f = i10 - Integer.MIN_VALUE;
            } else {
                c25029k0 = new C25029k0(this, abstractC18775c);
            }
        } else {
            c25029k0 = new C25029k0(this, abstractC18775c);
        }
        C25029k0 c25029k1 = c25029k0;
        Object objM6224f2 = c25029k1.f85338d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c25029k1.f85340f;
        Integer num2 = null;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f2);
            C25009d1 c25009d2 = C25009d1.f85258a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (l != null && l.longValue() > 0) {
                linkedHashMap.put(AppleHeaderName.XDsid, l.toString());
            }
            if (str != null && !C1708A.m2860Q(str)) {
                linkedHashMap.put(AppleHeaderName.UserAgent, str);
            }
            c25009d2.getClass();
            c25029k1.f85335a = c25009d2;
            c25029k1.f85336b = "GET";
            c25029k1.f85337c = "GET https://play.itunes.apple.com/WebObjects/MZPlay.woa/wa/getMusicSDKAuthorizationsSrv";
            c25029k1.f85340f = 1;
            str2 = "GET https://play.itunes.apple.com/WebObjects/MZPlay.woa/wa/getMusicSDKAuthorizationsSrv";
            Object objM31386a = this.f85080a.m31386a("https://play.itunes.apple.com/WebObjects/MZPlay.woa/wa/getMusicSDKAuthorizationsSrv", "GET", true, linkedHashMap, null, null, c25029k1);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f2 = objM31386a;
                str3 = "GET";
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C19575D c19575d2 = (C19575D) c25029k1.f85337c;
                str3 = c25029k1.f85336b;
                c25009d1 = (C25009d1) c25029k1.f85335a;
                try {
                    C8541r.m11034b(objM6224f2);
                    objM6224f = objM6224f2;
                    c19575d = c19575d2;
                    num2 = num2;
                    if ("POST".equals(str3) || Looper.myLooper() != Looper.getMainLooper()) {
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
                    c25029k1.f85335a = objM6224f;
                    c25029k1.f85336b = num2;
                    c25029k1.f85337c = num2;
                    c25029k1.f85340f = 3;
                    objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25029k1);
                } catch (Exception e10) {
                    e = e10;
                    c19575d = c19575d2;
                    r10 = num2;
                    c25009d1.getClass();
                    C25009d1 c25009d4 = C25009d1.f85258a;
                    e.getMessage();
                    throw e;
                } catch (Throwable th3) {
                    th2 = th3;
                    c19575d = c19575d2;
                    r10 = num2;
                    if (!"POST".equals(str3)) {
                    }
                    if (c19575d != null) {
                        c19575d.close();
                    }
                    throw th2;
                }
            } else {
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th2 = (Throwable) c25029k1.f85335a;
                    C8541r.m11034b(objM6224f2);
                    throw th2;
                }
                objM6224f = c25029k1.f85335a;
                C8541r.m11034b(objM6224f2);
            }
            return objM6224f;
        }
        str2 = (String) c25029k1.f85337c;
        String str4 = c25029k1.f85336b;
        C25009d1 c25009d5 = (C25009d1) c25029k1.f85335a;
        C8541r.m11034b(objM6224f2);
        c25009d1 = c25009d5;
        str3 = str4;
        c19575d = (C19575D) objM6224f2;
        if (c19575d != null) {
            try {
                try {
                    num = new Integer(c19575d.f62885d);
                } catch (Exception e11) {
                    e = e11;
                    c25009d1.getClass();
                    C25009d1 c25009d6 = C25009d1.f85258a;
                    e.getMessage();
                    throw e;
                }
            } catch (Throwable th4) {
                th2 = th4;
                if (!"POST".equals(str3) && Looper.myLooper() == Looper.getMainLooper()) {
                    c25009d1.getClass();
                    C25009d1 c25009d7 = C25009d1.f85258a;
                    C7858c c7858c2 = C4087Y.f13770a;
                    ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                    C25012e1 c25012e2 = new C25012e1(c19575d, r10);
                    c25029k1.f85335a = th2;
                    c25029k1.f85336b = r10;
                    c25029k1.f85337c = r10;
                    c25029k1.f85340f = 4;
                    objM6224f2 = C4101g.m6224f(executorC7857b2, c25012e2, c25029k1);
                } else if (c19575d != null) {
                    c19575d.close();
                }
                throw th2;
            }
        } else {
            num = num2;
        }
        C7858c c7858c3 = C4087Y.f13770a;
        ExecutorC7857b executorC7857b3 = ExecutorC7857b.f26834b;
        C25026j0 c25026j0 = new C25026j0(c19575d, str2, num, num2);
        c25029k1.f85335a = c25009d1;
        c25029k1.f85336b = str3;
        c25029k1.f85337c = c19575d;
        c25029k1.f85340f = 2;
        objM6224f = C4101g.m6224f(executorC7857b3, c25026j0, c25029k1);
        if (objM6224f != enumC18475a) {
            if ("POST".equals(str3)) {
            }
            if (c19575d != null) {
                c19575d.close();
            }
            return objM6224f;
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
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31117a(Long l, String str, String str2, String str3, String str4, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C24965P c24965p;
        String str5;
        String str6;
        int i10;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C24965P) {
            c24965p = (C24965P) abstractC18775c;
            int i11 = c24965p.f85079f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c24965p.f85079f = i11 - Integer.MIN_VALUE;
            } else {
                c24965p = new C24965P(this, abstractC18775c);
            }
        } else {
            c24965p = new C24965P(this, abstractC18775c);
        }
        C24965P c24965p2 = c24965p;
        Object objM6224f = c24965p2.f85077d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c24965p2.f85079f;
        Integer num2 = null;
        if (i12 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM4655d = C2802w1.m4655d("/v1/catalog/", str3, "/apple-curators/", str4);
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
            c24965p2.f85074a = c25009d2;
            c24965p2.f85075b = "GET";
            c24965p2.f85076c = strM5e;
            c24965p2.f85079f = 1;
            str5 = "GET";
            str6 = strM5e;
            i10 = 2;
            Object objM31386a = this.f85080a.m31386a(strM4655d, str5, false, linkedHashMap2, linkedHashMap, null, c24965p2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                c19575d = (C19575D) c24965p2.f85076c;
                String str7 = c24965p2.f85075b;
                c25009d1 = (C25009d1) c24965p2.f85074a;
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
                    c24965p2.f85074a = objM6224f;
                    c24965p2.f85075b = num2;
                    c24965p2.f85076c = num2;
                    c24965p2.f85079f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24965p2);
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
                            c24965p2.f85074a = th;
                            c24965p2.f85075b = r10;
                            c24965p2.f85076c = r10;
                            c24965p2.f85079f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c24965p2);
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
                th = (Throwable) c24965p2.f85074a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c24965p2.f85074a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str8 = (String) c24965p2.f85076c;
        String str9 = c24965p2.f85075b;
        C25009d1 c25009d6 = (C25009d1) c24965p2.f85074a;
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
        C24962O c24962o = new C24962O(c19575d2, str6, num, num2);
        c24965p2.f85074a = c25009d1;
        c24965p2.f85075b = str5;
        c24965p2.f85076c = c19575d2;
        c24965p2.f85079f = i10;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c24962o, c24965p2);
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

    /* JADX WARN: Code duplicated, block: B:67:0x0158  */
    /* JADX WARN: Code duplicated, block: B:78:0x0170  */
    /* JADX WARN: Code duplicated, block: B:85:0x019c  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0194, code lost:
    
        if (r3 == r4) goto L82;
     */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31118b(Long l, String str, String str2, String str3, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C24959N c24959n;
        String str4;
        String str5;
        int i10;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C24959N) {
            c24959n = (C24959N) abstractC18775c;
            int i11 = c24959n.f85052f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c24959n.f85052f = i11 - Integer.MIN_VALUE;
            } else {
                c24959n = new C24959N(this, abstractC18775c);
            }
        } else {
            c24959n = new C24959N(this, abstractC18775c);
        }
        C24959N c24959n2 = c24959n;
        Object objM6224f = c24959n2.f85050d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c24959n2.f85052f;
        Integer num2 = null;
        if (i12 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM2297c = C1364j.m2297c("/v1/catalog/", str3, "/genres");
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
            c24959n2.f85047a = c25009d2;
            c24959n2.f85048b = "GET";
            c24959n2.f85049c = strM5e;
            c24959n2.f85052f = 1;
            str4 = "GET";
            str5 = strM5e;
            i10 = 2;
            Object objM31386a = this.f85080a.m31386a(strM2297c, str4, false, linkedHashMap2, linkedHashMap, null, c24959n2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                c19575d = (C19575D) c24959n2.f85049c;
                String str6 = c24959n2.f85048b;
                c25009d1 = (C25009d1) c24959n2.f85047a;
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
                    c24959n2.f85047a = objM6224f;
                    c24959n2.f85048b = num2;
                    c24959n2.f85049c = num2;
                    c24959n2.f85052f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24959n2);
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
                            c24959n2.f85047a = th;
                            c24959n2.f85048b = r10;
                            c24959n2.f85049c = r10;
                            c24959n2.f85052f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c24959n2);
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
                th = (Throwable) c24959n2.f85047a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c24959n2.f85047a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str7 = (String) c24959n2.f85049c;
        String str8 = c24959n2.f85048b;
        C25009d1 c25009d6 = (C25009d1) c24959n2.f85047a;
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
        C24956M c24956m = new C24956M(c19575d2, str5, num, num2);
        c24959n2.f85047a = c25009d1;
        c24959n2.f85048b = str4;
        c24959n2.f85049c = c19575d2;
        c24959n2.f85052f = i10;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c24956m, c24959n2);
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

    /* JADX WARN: Code duplicated, block: B:63:0x013a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0152  */
    /* JADX WARN: Code duplicated, block: B:81:0x017e  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0176, code lost:
    
        if (r3 == r4) goto L78;
     */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31119c(String str, String str2, String str3, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C25017g0 c25017g0;
        String str4;
        String str5;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C25017g0) {
            c25017g0 = (C25017g0) abstractC18775c;
            int i10 = c25017g0.f85288f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25017g0.f85288f = i10 - Integer.MIN_VALUE;
            } else {
                c25017g0 = new C25017g0(this, abstractC18775c);
            }
        } else {
            c25017g0 = new C25017g0(this, abstractC18775c);
        }
        C25017g0 c25017g1 = c25017g0;
        Object objM6224f = c25017g1.f85286d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c25017g1.f85288f;
        Integer num2 = null;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM5e = C0001b.m5e("GET ", str3);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (str != null && !C1708A.m2860Q(str)) {
                linkedHashMap2.put(AppleHeaderName.UserAgent, str);
            }
            if (str2 != null && !C1708A.m2860Q(str2)) {
                linkedHashMap2.put("Authorization", str2);
            }
            c25009d2.getClass();
            c25017g1.f85283a = c25009d2;
            c25017g1.f85284b = "GET";
            c25017g1.f85285c = strM5e;
            c25017g1.f85288f = 1;
            str4 = "GET";
            str5 = strM5e;
            Object objM31386a = this.f85080a.m31386a(str3, str4, true, linkedHashMap2, linkedHashMap, null, c25017g1);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                c19575d = (C19575D) c25017g1.f85285c;
                String str6 = c25017g1.f85284b;
                c25009d1 = (C25009d1) c25017g1.f85283a;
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
                    c25017g1.f85283a = objM6224f;
                    c25017g1.f85284b = num2;
                    c25017g1.f85285c = num2;
                    c25017g1.f85288f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25017g1);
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
                            c25017g1.f85283a = th;
                            c25017g1.f85284b = r10;
                            c25017g1.f85285c = r10;
                            c25017g1.f85288f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c25017g1);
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
            if (i11 != 3) {
                if (i11 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) c25017g1.f85283a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c25017g1.f85283a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str7 = (String) c25017g1.f85285c;
        String str8 = c25017g1.f85284b;
        C25009d1 c25009d6 = (C25009d1) c25017g1.f85283a;
        C8541r.m11034b(objM6224f);
        str4 = str8;
        c25009d1 = c25009d6;
        str5 = str7;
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
        C25014f0 c25014f0 = new C25014f0(c19575d2, str5, num, num2);
        c25017g1.f85283a = c25009d1;
        c25017g1.f85284b = str4;
        c25017g1.f85285c = c19575d2;
        c25017g1.f85288f = 2;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c25014f0, c25017g1);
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

    /* JADX WARN: Code duplicated, block: B:66:0x0144  */
    /* JADX WARN: Code duplicated, block: B:77:0x015c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0188  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x013c, code lost:
    
        if (r3 == r4) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0180, code lost:
    
        if (r3 == r4) goto L81;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v5, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31120d(Long l, String str, String str2, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C25053s0 c25053s0;
        String str3;
        String str4;
        ?? r10;
        C25009d1 c25009d1;
        C19575D c19575d;
        String str5;
        ?? num;
        Object objM6224f;
        ?? r11;
        if (abstractC18775c instanceof C25053s0) {
            c25053s0 = (C25053s0) abstractC18775c;
            int i10 = c25053s0.f85443f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25053s0.f85443f = i10 - Integer.MIN_VALUE;
            } else {
                c25053s0 = new C25053s0(this, abstractC18775c);
            }
        } else {
            c25053s0 = new C25053s0(this, abstractC18775c);
        }
        C25053s0 c25053s1 = c25053s0;
        Object objM6224f2 = c25053s1.f85441d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c25053s1.f85443f;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f2);
            C25009d1 c25009d2 = C25009d1.f85258a;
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
            c25053s1.f85438a = c25009d2;
            c25053s1.f85439b = "GET";
            str3 = "GET /v1/play/assets";
            c25053s1.f85440c = "GET /v1/play/assets";
            c25053s1.f85443f = 1;
            str4 = "GET";
            r10 = 0;
            Object objM31386a = this.f85080a.m31386a("/v1/play/assets", str4, false, linkedHashMap2, linkedHashMap, null, c25053s1);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f2 = objM31386a;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C19575D c19575d2 = (C19575D) c25053s1.f85440c;
                str5 = c25053s1.f85439b;
                c25009d1 = (C25009d1) c25053s1.f85438a;
                try {
                    C8541r.m11034b(objM6224f2);
                    objM6224f = objM6224f2;
                    c19575d = c19575d2;
                    r11 = 0;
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
                    C25012e1 c25012e1 = new C25012e1(c19575d, r11);
                    c25053s1.f85438a = objM6224f;
                    c25053s1.f85439b = r11;
                    c25053s1.f85440c = r11;
                    c25053s1.f85443f = 3;
                    objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25053s1);
                } catch (Exception e10) {
                    e = e10;
                    c19575d = c19575d2;
                    r10 = 0;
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
                            c25053s1.f85438a = th;
                            c25053s1.f85439b = r10;
                            c25053s1.f85440c = r10;
                            c25053s1.f85443f = 4;
                            objM6224f2 = C4101g.m6224f(executorC7857b2, c25012e2, c25053s1);
                        } else if (c19575d != null) {
                            c19575d.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    c19575d = c19575d2;
                    r10 = 0;
                    if (!"POST".equals(str5)) {
                    }
                    if (c19575d != null) {
                        c19575d.close();
                    }
                    throw th;
                }
            } else {
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = (Throwable) c25053s1.f85438a;
                    C8541r.m11034b(objM6224f2);
                    throw th;
                }
                objM6224f = c25053s1.f85438a;
                C8541r.m11034b(objM6224f2);
            }
            return objM6224f;
        }
        String str6 = (String) c25053s1.f85440c;
        String str7 = c25053s1.f85439b;
        C25009d1 c25009d6 = (C25009d1) c25053s1.f85438a;
        C8541r.m11034b(objM6224f2);
        str4 = str7;
        c25009d1 = c25009d6;
        r10 = 0;
        str3 = str6;
        c19575d = (C19575D) objM6224f2;
        if (c19575d != null) {
            try {
                num = new Integer(c19575d.f62885d);
            } catch (Exception e11) {
                e = e11;
                str5 = str4;
                r10 = r10;
                c25009d1.getClass();
                C25009d1 c25009d7 = C25009d1.f85258a;
                e.getMessage();
                throw e;
            } catch (Throwable th4) {
                th = th4;
                str5 = str4;
                if (!"POST".equals(str5)) {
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
        C25050r0 c25050r0 = new C25050r0(c19575d, str3, num, r10);
        c25053s1.f85438a = c25009d1;
        c25053s1.f85439b = str4;
        c25053s1.f85440c = c19575d;
        c25053s1.f85443f = 2;
        objM6224f = C4101g.m6224f(executorC7857b3, c25050r0, c25053s1);
        if (objM6224f != enumC18475a) {
            str5 = str4;
            r11 = r10;
            if ("POST".equals(str5)) {
            }
            if (c19575d != null) {
                c19575d.close();
            }
            return objM6224f;
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x014f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0167  */
    /* JADX WARN: Code duplicated, block: B:85:0x0193  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x018b, code lost:
    
        if (r3 == r4) goto L82;
     */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31121e(Long l, String str, String str2, String str3, AbstractC18775c abstractC18775c) throws Throwable {
        C24953L c24953l;
        String str4;
        String str5;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C24953L) {
            c24953l = (C24953L) abstractC18775c;
            int i10 = c24953l.f85025f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24953l.f85025f = i10 - Integer.MIN_VALUE;
            } else {
                c24953l = new C24953L(this, abstractC18775c);
            }
        } else {
            c24953l = new C24953L(this, abstractC18775c);
        }
        C24953L c24953l2 = c24953l;
        Object objM6224f = c24953l2.f85023d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c24953l2.f85025f;
        Integer num2 = null;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM5e = C0001b.m5e("GET ", str3);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (l != null && l.longValue() > 0) {
                linkedHashMap.put(AppleHeaderName.XDsid, l.toString());
            }
            if (str != null && !C1708A.m2860Q(str)) {
                linkedHashMap.put(AppleHeaderName.UserAgent, str);
            }
            if (str2 != null && !C1708A.m2860Q(str2)) {
                linkedHashMap.put("Authorization", str2);
            }
            c25009d2.getClass();
            c24953l2.f85020a = c25009d2;
            c24953l2.f85021b = "GET";
            c24953l2.f85022c = strM5e;
            c24953l2.f85025f = 1;
            str4 = "GET";
            str5 = strM5e;
            Object objM31386a = this.f85080a.m31386a(str3, str4, true, linkedHashMap, null, null, c24953l2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                c19575d = (C19575D) c24953l2.f85022c;
                String str6 = c24953l2.f85021b;
                c25009d1 = (C25009d1) c24953l2.f85020a;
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
                    c24953l2.f85020a = objM6224f;
                    c24953l2.f85021b = num2;
                    c24953l2.f85022c = num2;
                    c24953l2.f85025f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24953l2);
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
                            c24953l2.f85020a = th;
                            c24953l2.f85021b = r10;
                            c24953l2.f85022c = r10;
                            c24953l2.f85025f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c24953l2);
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
            if (i11 != 3) {
                if (i11 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) c24953l2.f85020a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c24953l2.f85020a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str7 = (String) c24953l2.f85022c;
        String str8 = c24953l2.f85021b;
        C25009d1 c25009d6 = (C25009d1) c24953l2.f85020a;
        C8541r.m11034b(objM6224f);
        str4 = str8;
        c25009d1 = c25009d6;
        str5 = str7;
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
        C24950K c24950k = new C24950K(c19575d2, str5, num, num2);
        c24953l2.f85020a = c25009d1;
        c24953l2.f85021b = str4;
        c24953l2.f85022c = c19575d2;
        c24953l2.f85025f = 2;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c24950k, c24953l2);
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

    /* JADX WARN: Code duplicated, block: B:67:0x0159  */
    /* JADX WARN: Code duplicated, block: B:78:0x0171  */
    /* JADX WARN: Code duplicated, block: B:85:0x019d  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0195, code lost:
    
        if (r3 == r4) goto L82;
     */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31122f(Long l, String str, String str2, String str3, String str4, AbstractC18775c abstractC18775c) throws Throwable {
        C24973S c24973s;
        String str5;
        String str6;
        int i10;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C24973S) {
            c24973s = (C24973S) abstractC18775c;
            int i11 = c24973s.f85110f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c24973s.f85110f = i11 - Integer.MIN_VALUE;
            } else {
                c24973s = new C24973S(this, abstractC18775c);
            }
        } else {
            c24973s = new C24973S(this, abstractC18775c);
        }
        C24973S c24973s2 = c24973s;
        Object objM6224f = c24973s2.f85108d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c24973s2.f85110f;
        Integer num2 = null;
        if (i12 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM3999e = C2505j.m3999e("/v1/catalog/", str3, "/artists/", str4, "/default-playable-content");
            String strM5e = C0001b.m5e("GET ", strM3999e);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (l != null && l.longValue() > 0) {
                linkedHashMap.put(AppleHeaderName.XDsid, l.toString());
            }
            if (str != null && !C1708A.m2860Q(str)) {
                linkedHashMap.put(AppleHeaderName.UserAgent, str);
            }
            if (str2 != null && !C1708A.m2860Q(str2)) {
                linkedHashMap.put("Authorization", str2);
            }
            c25009d2.getClass();
            c24973s2.f85105a = c25009d2;
            c24973s2.f85106b = "GET";
            c24973s2.f85107c = strM5e;
            c24973s2.f85110f = 1;
            str5 = "GET";
            str6 = strM5e;
            i10 = 2;
            Object objM31386a = this.f85080a.m31386a(strM3999e, str5, false, linkedHashMap, null, null, c24973s2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                c19575d = (C19575D) c24973s2.f85107c;
                String str7 = c24973s2.f85106b;
                c25009d1 = (C25009d1) c24973s2.f85105a;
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
                    c24973s2.f85105a = objM6224f;
                    c24973s2.f85106b = num2;
                    c24973s2.f85107c = num2;
                    c24973s2.f85110f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24973s2);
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
                            c24973s2.f85105a = th;
                            c24973s2.f85106b = r10;
                            c24973s2.f85107c = r10;
                            c24973s2.f85110f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c24973s2);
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
                th = (Throwable) c24973s2.f85105a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c24973s2.f85105a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str8 = (String) c24973s2.f85107c;
        String str9 = c24973s2.f85106b;
        C25009d1 c25009d6 = (C25009d1) c24973s2.f85105a;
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
        C24968Q c24968q = new C24968Q(c19575d2, str6, num, num2);
        c24973s2.f85105a = c25009d1;
        c24973s2.f85106b = str5;
        c24973s2.f85107c = c19575d2;
        c24973s2.f85110f = i10;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c24968q, c24973s2);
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

    /* JADX WARN: Code duplicated, block: B:67:0x0156  */
    /* JADX WARN: Code duplicated, block: B:78:0x016e  */
    /* JADX WARN: Code duplicated, block: B:85:0x019a  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0192, code lost:
    
        if (r3 == r4) goto L82;
     */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31123g(Long l, String str, String str2, String str3, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C25011e0 c25011e0;
        String str4;
        String str5;
        int i10;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C25011e0) {
            c25011e0 = (C25011e0) abstractC18775c;
            int i11 = c25011e0.f85266f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c25011e0.f85266f = i11 - Integer.MIN_VALUE;
            } else {
                c25011e0 = new C25011e0(this, abstractC18775c);
            }
        } else {
            c25011e0 = new C25011e0(this, abstractC18775c);
        }
        C25011e0 c25011e1 = c25011e0;
        Object objM6224f = c25011e1.f85264d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c25011e1.f85266f;
        Integer num2 = null;
        if (i12 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM5e = C0001b.m5e("/v1/catalog/", str3);
            String strM5e2 = C0001b.m5e("GET ", strM5e);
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
            c25011e1.f85261a = c25009d2;
            c25011e1.f85262b = "GET";
            c25011e1.f85263c = strM5e2;
            c25011e1.f85266f = 1;
            str4 = "GET";
            str5 = strM5e2;
            i10 = 2;
            Object objM31386a = this.f85080a.m31386a(strM5e, str4, false, linkedHashMap2, linkedHashMap, null, c25011e1);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                c19575d = (C19575D) c25011e1.f85263c;
                String str6 = c25011e1.f85262b;
                c25009d1 = (C25009d1) c25011e1.f85261a;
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
                    c25011e1.f85261a = objM6224f;
                    c25011e1.f85262b = num2;
                    c25011e1.f85263c = num2;
                    c25011e1.f85266f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25011e1);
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
                            c25011e1.f85261a = th;
                            c25011e1.f85262b = r10;
                            c25011e1.f85263c = r10;
                            c25011e1.f85266f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c25011e1);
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
                th = (Throwable) c25011e1.f85261a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c25011e1.f85261a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str7 = (String) c25011e1.f85263c;
        String str8 = c25011e1.f85262b;
        C25009d1 c25009d6 = (C25009d1) c25011e1.f85261a;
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
        C25008d0 c25008d0 = new C25008d0(c19575d2, str5, num, num2);
        c25011e1.f85261a = c25009d1;
        c25011e1.f85262b = str4;
        c25011e1.f85263c = c19575d2;
        c25011e1.f85266f = i10;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c25008d0, c25011e1);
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

    /* JADX WARN: Code duplicated, block: B:67:0x0157  */
    /* JADX WARN: Code duplicated, block: B:78:0x016f  */
    /* JADX WARN: Code duplicated, block: B:85:0x019b  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0193, code lost:
    
        if (r3 == r4) goto L82;
     */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31124h(Long l, String str, String str2, String str3, AbstractC19574C abstractC19574C, C10086y c10086y, AbstractC18775c abstractC18775c) throws Throwable {
        C24941H c24941h;
        String str4;
        String str5;
        int i10;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C24941H) {
            c24941h = (C24941H) abstractC18775c;
            int i11 = c24941h.f84971f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c24941h.f84971f = i11 - Integer.MIN_VALUE;
            } else {
                c24941h = new C24941H(this, abstractC18775c);
            }
        } else {
            c24941h = new C24941H(this, abstractC18775c);
        }
        C24941H c24941h2 = c24941h;
        Object objM6224f = c24941h2.f84969d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c24941h2.f84971f;
        Integer num2 = null;
        if (i12 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM5e = C0001b.m5e("/v1/me/stations/change-station/", str3);
            String strM5e2 = C0001b.m5e("POST ", strM5e);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (l != null && l.longValue() > 0) {
                linkedHashMap.put(AppleHeaderName.XDsid, l.toString());
            }
            if (str != null && !C1708A.m2860Q(str)) {
                linkedHashMap.put(AppleHeaderName.UserAgent, str);
            }
            if (str2 != null && !C1708A.m2860Q(str2)) {
                linkedHashMap.put("Authorization", str2);
            }
            c25009d2.getClass();
            c24941h2.f84966a = c25009d2;
            c24941h2.f84967b = "POST";
            c24941h2.f84968c = strM5e2;
            c24941h2.f84971f = 1;
            str4 = "POST";
            str5 = strM5e2;
            i10 = 2;
            Object objM31386a = this.f85080a.m31386a(strM5e, str4, false, linkedHashMap, c10086y, abstractC19574C, c24941h2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                c19575d = (C19575D) c24941h2.f84968c;
                String str6 = c24941h2.f84967b;
                c25009d1 = (C25009d1) c24941h2.f84966a;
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
                    c24941h2.f84966a = objM6224f;
                    c24941h2.f84967b = num2;
                    c24941h2.f84968c = num2;
                    c24941h2.f84971f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24941h2);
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
                            c24941h2.f84966a = th;
                            c24941h2.f84967b = r10;
                            c24941h2.f84968c = r10;
                            c24941h2.f84971f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c24941h2);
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
                th = (Throwable) c24941h2.f84966a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c24941h2.f84966a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str7 = (String) c24941h2.f84968c;
        String str8 = c24941h2.f84967b;
        C25009d1 c25009d6 = (C25009d1) c24941h2.f84966a;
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
        C24938G c24938g = new C24938G(c19575d2, str5, num, num2);
        c24941h2.f84966a = c25009d1;
        c24941h2.f84967b = str4;
        c24941h2.f84968c = c19575d2;
        c24941h2.f84971f = i10;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c24938g, c24941h2);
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

    /* JADX WARN: Code duplicated, block: B:68:0x0195  */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01ce, code lost:
    
        if (r5 == r7) goto L78;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31125i(Long l, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C25047q0 c25047q0;
        C25009d1 c25009d1;
        String str9;
        String str10;
        C19575D c19575d;
        Object obj;
        if (abstractC18775c instanceof C25047q0) {
            c25047q0 = (C25047q0) abstractC18775c;
            int i10 = c25047q0.f85416f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25047q0.f85416f = i10 - Integer.MIN_VALUE;
            } else {
                c25047q0 = new C25047q0(this, abstractC18775c);
            }
        } else {
            c25047q0 = new C25047q0(this, abstractC18775c);
        }
        Object objM6224f = c25047q0.f85414d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c25047q0.f85416f;
        try {
            try {
                if (i11 == 0) {
                    C8541r.m11034b(objM6224f);
                    LinkedHashMap linkedHashMapM14321B = C10056H.m14321B(linkedHashMap);
                    linkedHashMapM14321B.putAll(C10056H.m14324s(new Pair("action", "generate-url"), new Pair("assetKind", str4), new Pair("backgroundColorScheme", str6), new Pair("colorTheme", str8)));
                    if (str5 != null) {
                        linkedHashMapM14321B.put("value", str5);
                    }
                    if (str7 != null) {
                        linkedHashMapM14321B.put("priorYearBackgroundColorScheme", str7);
                    }
                    c25009d1 = C25009d1.f85258a;
                    String strM2297c = C1364j.m2297c("/v1/me/music-summaries/", str3, "/share-asset");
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
                    c25047q0.f85411a = c25009d1;
                    c25047q0.f85412b = "GET";
                    c25047q0.f85413c = strM5e;
                    c25047q0.f85416f = 1;
                    objM6224f = this.f85080a.m31386a(strM2297c, "GET", false, linkedHashMap2, linkedHashMapM14321B, null, c25047q0);
                    if (objM6224f != enumC18475a) {
                        str9 = "GET";
                        str10 = strM5e;
                    }
                    return enumC18475a;
                }
                if (i11 == 1) {
                    str10 = (String) c25047q0.f85413c;
                    String str11 = c25047q0.f85412b;
                    C25009d1 c25009d2 = (C25009d1) c25047q0.f85411a;
                    C8541r.m11034b(objM6224f);
                    c25009d1 = c25009d2;
                    str9 = str11;
                } else {
                    if (i11 == 2) {
                        c19575d = (C19575D) c25047q0.f85413c;
                        str9 = c25047q0.f85412b;
                        c25009d1 = (C25009d1) c25047q0.f85411a;
                        C8541r.m11034b(objM6224f);
                        if ("POST".equals(str9) || Looper.myLooper() != Looper.getMainLooper()) {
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
                        c25047q0.f85411a = objM6224f;
                        c25047q0.f85412b = null;
                        c25047q0.f85413c = null;
                        c25047q0.f85416f = 3;
                        Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25047q0);
                        if (objM6224f2 != enumC18475a) {
                            Object obj2 = objM6224f;
                            objM6224f = objM6224f2;
                            obj = obj2;
                        }
                        return enumC18475a;
                    }
                    if (i11 != 3) {
                        if (i11 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th = (Throwable) c25047q0.f85411a;
                        C8541r.m11034b(objM6224f);
                        throw th;
                    }
                    obj = c25047q0.f85411a;
                    C8541r.m11034b(objM6224f);
                }
                return obj;
                c19575d = (C19575D) objM6224f;
                Integer num = c19575d != null ? new Integer(c19575d.f62885d) : null;
                C7858c c7858c2 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                C25044p0 c25044p0 = new C25044p0(c19575d, str10, num, null);
                c25047q0.f85411a = c25009d1;
                c25047q0.f85412b = str9;
                c25047q0.f85413c = c19575d;
                c25047q0.f85416f = 2;
                objM6224f = C4101g.m6224f(executorC7857b2, c25044p0, c25047q0);
                if (objM6224f != enumC18475a) {
                    if ("POST".equals(str9)) {
                    }
                    if (c19575d != null) {
                        c19575d.close();
                    }
                    return objM6224f;
                }
            } catch (Exception e10) {
                str5.getClass();
                C25009d1 c25009d4 = C25009d1.f85258a;
                e10.getMessage();
                throw e10;
            }
        } catch (Throwable th2) {
            th = th2;
            if ("POST".equals(str2) && Looper.myLooper() == Looper.getMainLooper()) {
                str5.getClass();
                C25009d1 c25009d5 = C25009d1.f85258a;
                C7858c c7858c3 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b3 = ExecutorC7857b.f26834b;
                C25012e1 c25012e2 = new C25012e1(str, null);
                c25047q0.f85411a = th;
                c25047q0.f85412b = null;
                c25047q0.f85413c = null;
                c25047q0.f85416f = 4;
                objM6224f = C4101g.m6224f(executorC7857b3, c25012e2, c25047q0);
            } else if (str != 0) {
                str.close();
            }
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x014f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0167  */
    /* JADX WARN: Code duplicated, block: B:85:0x0193  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x018b, code lost:
    
        if (r3 == r4) goto L82;
     */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31126j(Long l, String str, String str2, String str3, AbstractC18775c abstractC18775c) throws Throwable {
        C24957M0 c24957m0;
        String str4;
        String str5;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C24957M0) {
            c24957m0 = (C24957M0) abstractC18775c;
            int i10 = c24957m0.f85040f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24957m0.f85040f = i10 - Integer.MIN_VALUE;
            } else {
                c24957m0 = new C24957M0(this, abstractC18775c);
            }
        } else {
            c24957m0 = new C24957M0(this, abstractC18775c);
        }
        C24957M0 c24957m1 = c24957m0;
        Object objM6224f = c24957m1.f85038d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c24957m1.f85040f;
        Integer num2 = null;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM5e = C0001b.m5e("GET ", str3);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (l != null && l.longValue() > 0) {
                linkedHashMap.put(AppleHeaderName.XDsid, l.toString());
            }
            if (str != null && !C1708A.m2860Q(str)) {
                linkedHashMap.put(AppleHeaderName.UserAgent, str);
            }
            if (str2 != null && !C1708A.m2860Q(str2)) {
                linkedHashMap.put("Authorization", str2);
            }
            c25009d2.getClass();
            c24957m1.f85035a = c25009d2;
            c24957m1.f85036b = "GET";
            c24957m1.f85037c = strM5e;
            c24957m1.f85040f = 1;
            str4 = "GET";
            str5 = strM5e;
            Object objM31386a = this.f85080a.m31386a(str3, str4, true, linkedHashMap, null, null, c24957m1);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                c19575d = (C19575D) c24957m1.f85037c;
                String str6 = c24957m1.f85036b;
                c25009d1 = (C25009d1) c24957m1.f85035a;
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
                    c24957m1.f85035a = objM6224f;
                    c24957m1.f85036b = num2;
                    c24957m1.f85037c = num2;
                    c24957m1.f85040f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24957m1);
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
                            c24957m1.f85035a = th;
                            c24957m1.f85036b = r10;
                            c24957m1.f85037c = r10;
                            c24957m1.f85040f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c24957m1);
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
            if (i11 != 3) {
                if (i11 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) c24957m1.f85035a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c24957m1.f85035a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str7 = (String) c24957m1.f85037c;
        String str8 = c24957m1.f85036b;
        C25009d1 c25009d6 = (C25009d1) c24957m1.f85035a;
        C8541r.m11034b(objM6224f);
        str4 = str8;
        c25009d1 = c25009d6;
        str5 = str7;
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
        C24954L0 c24954l0 = new C24954L0(c19575d2, str5, num, num2);
        c24957m1.f85035a = c25009d1;
        c24957m1.f85036b = str4;
        c24957m1.f85037c = c19575d2;
        c24957m1.f85040f = 2;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c24954l0, c24957m1);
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

    /* JADX WARN: Code duplicated, block: B:63:0x015d  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0195, code lost:
    
        if (r3 == r5) goto L73;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [int, java.lang.Object] */
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31127k(Long l, String str, String str2, String str3, String str4, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C24927C0 c24927c0;
        C25009d1 c25009d1;
        String str5;
        String str6;
        C19575D c19575d;
        Object obj;
        if (abstractC18775c instanceof C24927C0) {
            c24927c0 = (C24927C0) abstractC18775c;
            int i10 = c24927c0.f84910f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24927c0.f84910f = i10 - Integer.MIN_VALUE;
            } else {
                c24927c0 = new C24927C0(this, abstractC18775c);
            }
        } else {
            c24927c0 = new C24927C0(this, abstractC18775c);
        }
        Object objM6224f = c24927c0.f84908d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r10 = c24927c0.f84910f;
        try {
            try {
                if (r10 == 0) {
                    C8541r.m11034b(objM6224f);
                    Map mapM14328w = C10056H.m14328w(linkedHashMap, new Pair("term", str4));
                    c25009d1 = C25009d1.f85258a;
                    String strM2297c = C1364j.m2297c("/v1/social/", str3, "/search");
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
                    c24927c0.f84905a = c25009d1;
                    c24927c0.f84906b = "GET";
                    c24927c0.f84907c = strM5e;
                    c24927c0.f84910f = 1;
                    objM6224f = this.f85080a.m31386a(strM2297c, "GET", false, linkedHashMap2, mapM14328w, null, c24927c0);
                    if (objM6224f != enumC18475a) {
                        str5 = "GET";
                        str6 = strM5e;
                    }
                    return enumC18475a;
                }
                if (r10 == 1) {
                    str6 = (String) c24927c0.f84907c;
                    String str7 = c24927c0.f84906b;
                    C25009d1 c25009d2 = (C25009d1) c24927c0.f84905a;
                    C8541r.m11034b(objM6224f);
                    c25009d1 = c25009d2;
                    str5 = str7;
                } else {
                    if (r10 == 2) {
                        c19575d = (C19575D) c24927c0.f84907c;
                        str5 = c24927c0.f84906b;
                        c25009d1 = (C25009d1) c24927c0.f84905a;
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
                        c24927c0.f84905a = objM6224f;
                        c24927c0.f84906b = null;
                        c24927c0.f84907c = null;
                        c24927c0.f84910f = 3;
                        Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24927c0);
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
                        th = (Throwable) c24927c0.f84905a;
                        C8541r.m11034b(objM6224f);
                        throw th;
                    }
                    obj = c24927c0.f84905a;
                    C8541r.m11034b(objM6224f);
                }
                return obj;
                c19575d = (C19575D) objM6224f;
                Integer num = c19575d != null ? new Integer(c19575d.f62885d) : null;
                C7858c c7858c2 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                C24924B0 c24924b0 = new C24924B0(c19575d, str6, num, null);
                c24927c0.f84905a = c25009d1;
                c24927c0.f84906b = str5;
                c24927c0.f84907c = c19575d;
                c24927c0.f84910f = 2;
                objM6224f = C4101g.m6224f(executorC7857b2, c24924b0, c24927c0);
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
                c24927c0.f84905a = th;
                c24927c0.f84906b = null;
                c24927c0.f84907c = null;
                c24927c0.f84910f = 4;
                objM6224f = C4101g.m6224f(executorC7857b3, c25012e2, c24927c0);
            } else if (str != 0) {
                str.close();
            }
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0150  */
    /* JADX WARN: Code duplicated, block: B:78:0x0168  */
    /* JADX WARN: Code duplicated, block: B:85:0x0194  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x018c, code lost:
    
        if (r3 == r4) goto L82;
     */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31128l(Long l, String str, String str2, String str3, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C25023i0 c25023i0;
        String str4;
        String str5;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C25023i0) {
            c25023i0 = (C25023i0) abstractC18775c;
            int i10 = c25023i0.f85315f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25023i0.f85315f = i10 - Integer.MIN_VALUE;
            } else {
                c25023i0 = new C25023i0(this, abstractC18775c);
            }
        } else {
            c25023i0 = new C25023i0(this, abstractC18775c);
        }
        C25023i0 c25023i1 = c25023i0;
        Object objM6224f = c25023i1.f85313d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c25023i1.f85315f;
        Integer num2 = null;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM5e = C0001b.m5e("GET ", str3);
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
            c25023i1.f85310a = c25009d2;
            c25023i1.f85311b = "GET";
            c25023i1.f85312c = strM5e;
            c25023i1.f85315f = 1;
            str4 = "GET";
            str5 = strM5e;
            Object objM31386a = this.f85080a.m31386a(str3, str4, true, linkedHashMap2, linkedHashMap, null, c25023i1);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                c19575d = (C19575D) c25023i1.f85312c;
                String str6 = c25023i1.f85311b;
                c25009d1 = (C25009d1) c25023i1.f85310a;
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
                    c25023i1.f85310a = objM6224f;
                    c25023i1.f85311b = num2;
                    c25023i1.f85312c = num2;
                    c25023i1.f85315f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25023i1);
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
                            c25023i1.f85310a = th;
                            c25023i1.f85311b = r10;
                            c25023i1.f85312c = r10;
                            c25023i1.f85315f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c25023i1);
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
            if (i11 != 3) {
                if (i11 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) c25023i1.f85310a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c25023i1.f85310a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str7 = (String) c25023i1.f85312c;
        String str8 = c25023i1.f85311b;
        C25009d1 c25009d6 = (C25009d1) c25023i1.f85310a;
        C8541r.m11034b(objM6224f);
        str4 = str8;
        c25009d1 = c25009d6;
        str5 = str7;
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
        C25020h0 c25020h0 = new C25020h0(c19575d2, str5, num, num2);
        c25023i1.f85310a = c25009d1;
        c25023i1.f85311b = str4;
        c25023i1.f85312c = c19575d2;
        c25023i1.f85315f = 2;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c25020h0, c25023i1);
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

    /* JADX WARN: Code duplicated, block: B:66:0x0150  */
    /* JADX WARN: Code duplicated, block: B:77:0x0168  */
    /* JADX WARN: Code duplicated, block: B:84:0x0194  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0148, code lost:
    
        if (r3 == r4) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x018c, code lost:
    
        if (r3 == r4) goto L81;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v5, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31129m(Long l, String str, String str2, String str3, AbstractC18775c abstractC18775c) throws Throwable {
        C24947J c24947j;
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
        if (abstractC18775c instanceof C24947J) {
            c24947j = (C24947J) abstractC18775c;
            int i11 = c24947j.f84998f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c24947j.f84998f = i11 - Integer.MIN_VALUE;
            } else {
                c24947j = new C24947J(this, abstractC18775c);
            }
        } else {
            c24947j = new C24947J(this, abstractC18775c);
        }
        C24947J c24947j2 = c24947j;
        Object objM6224f2 = c24947j2.f84996d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c24947j2.f84998f;
        if (i12 == 0) {
            C8541r.m11034b(objM6224f2);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM5e = C0001b.m5e("/v1/me/library/import/jobs/", str3);
            String strM5e2 = C0001b.m5e("DELETE ", strM5e);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (l != null && l.longValue() > 0) {
                linkedHashMap.put(AppleHeaderName.XDsid, l.toString());
            }
            if (str != null && !C1708A.m2860Q(str)) {
                linkedHashMap.put(AppleHeaderName.UserAgent, str);
            }
            if (str2 != null && !C1708A.m2860Q(str2)) {
                linkedHashMap.put("Authorization", str2);
            }
            c25009d2.getClass();
            c24947j2.f84993a = c25009d2;
            c24947j2.f84994b = "DELETE";
            c24947j2.f84995c = strM5e2;
            c24947j2.f84998f = 1;
            str4 = strM5e2;
            str5 = "DELETE";
            r10 = 0;
            i10 = 2;
            Object objM31386a = this.f85080a.m31386a(strM5e, str5, false, linkedHashMap, null, null, c24947j2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f2 = objM31386a;
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                C19575D c19575d2 = (C19575D) c24947j2.f84995c;
                str6 = c24947j2.f84994b;
                c25009d1 = (C25009d1) c24947j2.f84993a;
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
                    C25009d1 c25009d3 = C25009d1.f85258a;
                    C7858c c7858c = C4087Y.f13770a;
                    ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                    C25012e1 c25012e1 = new C25012e1(c19575d, r11);
                    c24947j2.f84993a = objM6224f;
                    c24947j2.f84994b = r11;
                    c24947j2.f84995c = r11;
                    c24947j2.f84998f = 3;
                    objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24947j2);
                } catch (Exception e10) {
                    e = e10;
                    c19575d = c19575d2;
                    r10 = 0;
                    try {
                        c25009d1.getClass();
                        C25009d1 c25009d4 = C25009d1.f85258a;
                        e.getMessage();
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        if (!"POST".equals(str6) && Looper.myLooper() == Looper.getMainLooper()) {
                            c25009d1.getClass();
                            C25009d1 c25009d5 = C25009d1.f85258a;
                            C7858c c7858c2 = C4087Y.f13770a;
                            ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                            C25012e1 c25012e2 = new C25012e1(c19575d, r10);
                            c24947j2.f84993a = th;
                            c24947j2.f84994b = r10;
                            c24947j2.f84995c = r10;
                            c24947j2.f84998f = 4;
                            objM6224f2 = C4101g.m6224f(executorC7857b2, c25012e2, c24947j2);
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
                    th = (Throwable) c24947j2.f84993a;
                    C8541r.m11034b(objM6224f2);
                    throw th;
                }
                objM6224f = c24947j2.f84993a;
                C8541r.m11034b(objM6224f2);
            }
            return objM6224f;
        }
        String str7 = (String) c24947j2.f84995c;
        String str8 = c24947j2.f84994b;
        C25009d1 c25009d6 = (C25009d1) c24947j2.f84993a;
        C8541r.m11034b(objM6224f2);
        str5 = str8;
        c25009d1 = c25009d6;
        r10 = 0;
        str4 = str7;
        i10 = 2;
        c19575d = (C19575D) objM6224f2;
        if (c19575d != null) {
            try {
                num = new Integer(c19575d.f62885d);
            } catch (Exception e11) {
                e = e11;
                str6 = str5;
                r10 = r10;
                c25009d1.getClass();
                C25009d1 c25009d7 = C25009d1.f85258a;
                e.getMessage();
                throw e;
            } catch (Throwable th4) {
                th = th4;
                str6 = str5;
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
        C24944I c24944i = new C24944I(c19575d, str4, num, r10);
        c24947j2.f84993a = c25009d1;
        c24947j2.f84994b = str5;
        c24947j2.f84995c = c19575d;
        c24947j2.f84998f = i10;
        objM6224f = C4101g.m6224f(executorC7857b3, c24944i, c24947j2);
        if (objM6224f != enumC18475a) {
            str6 = str5;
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

    /* JADX WARN: Code duplicated, block: B:66:0x0144  */
    /* JADX WARN: Code duplicated, block: B:77:0x015c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0188  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x013c, code lost:
    
        if (r3 == r4) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0180, code lost:
    
        if (r3 == r4) goto L81;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v5, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31130n(Long l, String str, String str2, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C25059u0 c25059u0;
        String str3;
        String str4;
        ?? r10;
        C25009d1 c25009d1;
        C19575D c19575d;
        String str5;
        ?? num;
        Object objM6224f;
        ?? r11;
        if (abstractC18775c instanceof C25059u0) {
            c25059u0 = (C25059u0) abstractC18775c;
            int i10 = c25059u0.f85470f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25059u0.f85470f = i10 - Integer.MIN_VALUE;
            } else {
                c25059u0 = new C25059u0(this, abstractC18775c);
            }
        } else {
            c25059u0 = new C25059u0(this, abstractC18775c);
        }
        C25059u0 c25059u1 = c25059u0;
        Object objM6224f2 = c25059u1.f85468d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c25059u1.f85470f;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f2);
            C25009d1 c25009d2 = C25009d1.f85258a;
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
            c25059u1.f85465a = c25009d2;
            c25059u1.f85466b = "GET";
            str3 = "GET /v1/me/recent/played/tracks";
            c25059u1.f85467c = "GET /v1/me/recent/played/tracks";
            c25059u1.f85470f = 1;
            str4 = "GET";
            r10 = 0;
            Object objM31386a = this.f85080a.m31386a("/v1/me/recent/played/tracks", str4, false, linkedHashMap2, linkedHashMap, null, c25059u1);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f2 = objM31386a;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C19575D c19575d2 = (C19575D) c25059u1.f85467c;
                str5 = c25059u1.f85466b;
                c25009d1 = (C25009d1) c25059u1.f85465a;
                try {
                    C8541r.m11034b(objM6224f2);
                    objM6224f = objM6224f2;
                    c19575d = c19575d2;
                    r11 = 0;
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
                    C25012e1 c25012e1 = new C25012e1(c19575d, r11);
                    c25059u1.f85465a = objM6224f;
                    c25059u1.f85466b = r11;
                    c25059u1.f85467c = r11;
                    c25059u1.f85470f = 3;
                    objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25059u1);
                } catch (Exception e10) {
                    e = e10;
                    c19575d = c19575d2;
                    r10 = 0;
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
                            c25059u1.f85465a = th;
                            c25059u1.f85466b = r10;
                            c25059u1.f85467c = r10;
                            c25059u1.f85470f = 4;
                            objM6224f2 = C4101g.m6224f(executorC7857b2, c25012e2, c25059u1);
                        } else if (c19575d != null) {
                            c19575d.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    c19575d = c19575d2;
                    r10 = 0;
                    if (!"POST".equals(str5)) {
                    }
                    if (c19575d != null) {
                        c19575d.close();
                    }
                    throw th;
                }
            } else {
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = (Throwable) c25059u1.f85465a;
                    C8541r.m11034b(objM6224f2);
                    throw th;
                }
                objM6224f = c25059u1.f85465a;
                C8541r.m11034b(objM6224f2);
            }
            return objM6224f;
        }
        String str6 = (String) c25059u1.f85467c;
        String str7 = c25059u1.f85466b;
        C25009d1 c25009d6 = (C25009d1) c25059u1.f85465a;
        C8541r.m11034b(objM6224f2);
        str4 = str7;
        c25009d1 = c25009d6;
        r10 = 0;
        str3 = str6;
        c19575d = (C19575D) objM6224f2;
        if (c19575d != null) {
            try {
                num = new Integer(c19575d.f62885d);
            } catch (Exception e11) {
                e = e11;
                str5 = str4;
                r10 = r10;
                c25009d1.getClass();
                C25009d1 c25009d7 = C25009d1.f85258a;
                e.getMessage();
                throw e;
            } catch (Throwable th4) {
                th = th4;
                str5 = str4;
                if (!"POST".equals(str5)) {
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
        C25056t0 c25056t0 = new C25056t0(c19575d, str3, num, r10);
        c25059u1.f85465a = c25009d1;
        c25059u1.f85466b = str4;
        c25059u1.f85467c = c19575d;
        c25059u1.f85470f = 2;
        objM6224f = C4101g.m6224f(executorC7857b3, c25056t0, c25059u1);
        if (objM6224f != enumC18475a) {
            str5 = str4;
            r11 = r10;
            if ("POST".equals(str5)) {
            }
            if (c19575d != null) {
                c19575d.close();
            }
            return objM6224f;
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0144  */
    /* JADX WARN: Code duplicated, block: B:77:0x015c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0188  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x013c, code lost:
    
        if (r3 == r4) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0180, code lost:
    
        if (r3 == r4) goto L81;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v5, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31131o(Long l, String str, String str2, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C25041o0 c25041o0;
        String str3;
        String str4;
        ?? r10;
        C25009d1 c25009d1;
        C19575D c19575d;
        String str5;
        ?? num;
        Object objM6224f;
        ?? r11;
        if (abstractC18775c instanceof C25041o0) {
            c25041o0 = (C25041o0) abstractC18775c;
            int i10 = c25041o0.f85389f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25041o0.f85389f = i10 - Integer.MIN_VALUE;
            } else {
                c25041o0 = new C25041o0(this, abstractC18775c);
            }
        } else {
            c25041o0 = new C25041o0(this, abstractC18775c);
        }
        C25041o0 c25041o1 = c25041o0;
        Object objM6224f2 = c25041o1.f85387d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c25041o1.f85389f;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f2);
            C25009d1 c25009d2 = C25009d1.f85258a;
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
            c25041o1.f85384a = c25009d2;
            c25041o1.f85385b = "GET";
            str3 = "GET /v1/me/music-summaries/search";
            c25041o1.f85386c = "GET /v1/me/music-summaries/search";
            c25041o1.f85389f = 1;
            str4 = "GET";
            r10 = 0;
            Object objM31386a = this.f85080a.m31386a("/v1/me/music-summaries/search", str4, false, linkedHashMap2, linkedHashMap, null, c25041o1);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f2 = objM31386a;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C19575D c19575d2 = (C19575D) c25041o1.f85386c;
                str5 = c25041o1.f85385b;
                c25009d1 = (C25009d1) c25041o1.f85384a;
                try {
                    C8541r.m11034b(objM6224f2);
                    objM6224f = objM6224f2;
                    c19575d = c19575d2;
                    r11 = 0;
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
                    C25012e1 c25012e1 = new C25012e1(c19575d, r11);
                    c25041o1.f85384a = objM6224f;
                    c25041o1.f85385b = r11;
                    c25041o1.f85386c = r11;
                    c25041o1.f85389f = 3;
                    objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25041o1);
                } catch (Exception e10) {
                    e = e10;
                    c19575d = c19575d2;
                    r10 = 0;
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
                            c25041o1.f85384a = th;
                            c25041o1.f85385b = r10;
                            c25041o1.f85386c = r10;
                            c25041o1.f85389f = 4;
                            objM6224f2 = C4101g.m6224f(executorC7857b2, c25012e2, c25041o1);
                        } else if (c19575d != null) {
                            c19575d.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    c19575d = c19575d2;
                    r10 = 0;
                    if (!"POST".equals(str5)) {
                    }
                    if (c19575d != null) {
                        c19575d.close();
                    }
                    throw th;
                }
            } else {
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = (Throwable) c25041o1.f85384a;
                    C8541r.m11034b(objM6224f2);
                    throw th;
                }
                objM6224f = c25041o1.f85384a;
                C8541r.m11034b(objM6224f2);
            }
            return objM6224f;
        }
        String str6 = (String) c25041o1.f85386c;
        String str7 = c25041o1.f85385b;
        C25009d1 c25009d6 = (C25009d1) c25041o1.f85384a;
        C8541r.m11034b(objM6224f2);
        str4 = str7;
        c25009d1 = c25009d6;
        r10 = 0;
        str3 = str6;
        c19575d = (C19575D) objM6224f2;
        if (c19575d != null) {
            try {
                num = new Integer(c19575d.f62885d);
            } catch (Exception e11) {
                e = e11;
                str5 = str4;
                r10 = r10;
                c25009d1.getClass();
                C25009d1 c25009d7 = C25009d1.f85258a;
                e.getMessage();
                throw e;
            } catch (Throwable th4) {
                th = th4;
                str5 = str4;
                if (!"POST".equals(str5)) {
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
        C25038n0 c25038n0 = new C25038n0(c19575d, str3, num, r10);
        c25041o1.f85384a = c25009d1;
        c25041o1.f85385b = str4;
        c25041o1.f85386c = c19575d;
        c25041o1.f85389f = 2;
        objM6224f = C4101g.m6224f(executorC7857b3, c25038n0, c25041o1);
        if (objM6224f != enumC18475a) {
            str5 = str4;
            r11 = r10;
            if ("POST".equals(str5)) {
            }
            if (c19575d != null) {
                c19575d.close();
            }
            return objM6224f;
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
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31132p(Long l, String str, String str2, String str3, String str4, Map map, AbstractC18775c abstractC18775c) throws Throwable {
        C24935F c24935f;
        String str5;
        String str6;
        int i10;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C24935F) {
            c24935f = (C24935F) abstractC18775c;
            int i11 = c24935f.f84944f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c24935f.f84944f = i11 - Integer.MIN_VALUE;
            } else {
                c24935f = new C24935F(this, abstractC18775c);
            }
        } else {
            c24935f = new C24935F(this, abstractC18775c);
        }
        C24935F c24935f2 = c24935f;
        Object objM6224f = c24935f2.f84942d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c24935f2.f84944f;
        Integer num2 = null;
        if (i12 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM4655d = C2802w1.m4655d("/v1/catalog/", str3, "/playlist-collaborations/", str4);
            String strM5e = C0001b.m5e("GET ", strM4655d);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (l != null && l.longValue() > 0) {
                linkedHashMap.put(AppleHeaderName.XDsid, l.toString());
            }
            if (str != null && !C1708A.m2860Q(str)) {
                linkedHashMap.put(AppleHeaderName.UserAgent, str);
            }
            if (str2 != null && !C1708A.m2860Q(str2)) {
                linkedHashMap.put("Authorization", str2);
            }
            c25009d2.getClass();
            c24935f2.f84939a = c25009d2;
            c24935f2.f84940b = "GET";
            c24935f2.f84941c = strM5e;
            c24935f2.f84944f = 1;
            str5 = "GET";
            str6 = strM5e;
            i10 = 2;
            Object objM31386a = this.f85080a.m31386a(strM4655d, str5, false, linkedHashMap, map, null, c24935f2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                c19575d = (C19575D) c24935f2.f84941c;
                String str7 = c24935f2.f84940b;
                c25009d1 = (C25009d1) c24935f2.f84939a;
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
                    c24935f2.f84939a = objM6224f;
                    c24935f2.f84940b = num2;
                    c24935f2.f84941c = num2;
                    c24935f2.f84944f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24935f2);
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
                            c24935f2.f84939a = th;
                            c24935f2.f84940b = r10;
                            c24935f2.f84941c = r10;
                            c24935f2.f84944f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c24935f2);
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
                th = (Throwable) c24935f2.f84939a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c24935f2.f84939a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str8 = (String) c24935f2.f84941c;
        String str9 = c24935f2.f84940b;
        C25009d1 c25009d6 = (C25009d1) c24935f2.f84939a;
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
        C24932E c24932e = new C24932E(c19575d2, str6, num, num2);
        c24935f2.f84939a = c25009d1;
        c24935f2.f84940b = str5;
        c24935f2.f84941c = c19575d2;
        c24935f2.f84944f = i10;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c24932e, c24935f2);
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
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31133q(Long l, String str, String str2, String str3, String str4, String str5, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C25065w0 c25065w0;
        C25009d1 c25009d1;
        String str6;
        String str7;
        C19575D c19575d;
        Object obj;
        if (abstractC18775c instanceof C25065w0) {
            c25065w0 = (C25065w0) abstractC18775c;
            int i10 = c25065w0.f85497f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25065w0.f85497f = i10 - Integer.MIN_VALUE;
            } else {
                c25065w0 = new C25065w0(this, abstractC18775c);
            }
        } else {
            c25065w0 = new C25065w0(this, abstractC18775c);
        }
        Object objM6224f = c25065w0.f85495d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r10 = c25065w0.f85497f;
        try {
            try {
                if (r10 == 0) {
                    C8541r.m11034b(objM6224f);
                    Map mapM14328w = C10056H.m14328w(linkedHashMap, new Pair("platform", str5));
                    c25009d1 = C25009d1.f85258a;
                    String strM4655d = C2802w1.m4655d("/v1/editorial/", str3, "/rooms/", str4);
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
                    c25065w0.f85492a = c25009d1;
                    c25065w0.f85493b = "GET";
                    c25065w0.f85494c = strM5e;
                    c25065w0.f85497f = 1;
                    objM6224f = this.f85080a.m31386a(strM4655d, "GET", false, linkedHashMap2, mapM14328w, null, c25065w0);
                    if (objM6224f != enumC18475a) {
                        str6 = "GET";
                        str7 = strM5e;
                    }
                    return enumC18475a;
                }
                if (r10 == 1) {
                    str7 = (String) c25065w0.f85494c;
                    String str8 = c25065w0.f85493b;
                    C25009d1 c25009d2 = (C25009d1) c25065w0.f85492a;
                    C8541r.m11034b(objM6224f);
                    c25009d1 = c25009d2;
                    str6 = str8;
                } else {
                    if (r10 == 2) {
                        c19575d = (C19575D) c25065w0.f85494c;
                        str6 = c25065w0.f85493b;
                        c25009d1 = (C25009d1) c25065w0.f85492a;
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
                        c25065w0.f85492a = objM6224f;
                        c25065w0.f85493b = null;
                        c25065w0.f85494c = null;
                        c25065w0.f85497f = 3;
                        Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25065w0);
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
                        th = (Throwable) c25065w0.f85492a;
                        C8541r.m11034b(objM6224f);
                        throw th;
                    }
                    obj = c25065w0.f85492a;
                    C8541r.m11034b(objM6224f);
                }
                return obj;
                c19575d = (C19575D) objM6224f;
                Integer num = c19575d != null ? new Integer(c19575d.f62885d) : null;
                C7858c c7858c2 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                C25062v0 c25062v0 = new C25062v0(c19575d, str7, num, null);
                c25065w0.f85492a = c25009d1;
                c25065w0.f85493b = str6;
                c25065w0.f85494c = c19575d;
                c25065w0.f85497f = 2;
                objM6224f = C4101g.m6224f(executorC7857b2, c25062v0, c25065w0);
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
                c25065w0.f85492a = th;
                c25065w0.f85493b = null;
                c25065w0.f85494c = null;
                c25065w0.f85497f = 4;
                objM6224f = C4101g.m6224f(executorC7857b3, c25012e2, c25065w0);
            } else if (str != 0) {
                str.close();
            }
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x016e  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01a6, code lost:
    
        if (r3 == r5) goto L73;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [int, java.lang.Object] */
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31134r(Long l, String str, String str2, String str3, String str4, String str5, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C25005c0 c25005c0;
        C25009d1 c25009d1;
        String str6;
        String str7;
        C19575D c19575d;
        Object obj;
        if (abstractC18775c instanceof C25005c0) {
            c25005c0 = (C25005c0) abstractC18775c;
            int i10 = c25005c0.f85247f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25005c0.f85247f = i10 - Integer.MIN_VALUE;
            } else {
                c25005c0 = new C25005c0(this, abstractC18775c);
            }
        } else {
            c25005c0 = new C25005c0(this, abstractC18775c);
        }
        Object objM6224f = c25005c0.f85245d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r10 = c25005c0.f85247f;
        try {
            try {
                if (r10 == 0) {
                    C8541r.m11034b(objM6224f);
                    LinkedHashMap linkedHashMapM14327v = C10056H.m14327v(linkedHashMap, C10056H.m14324s(new Pair("name", str4), new Pair("platform", str5)));
                    c25009d1 = C25009d1.f85258a;
                    String strM2297c = C1364j.m2297c("/v1/editorial/", str3, "/groupings");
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
                    c25005c0.f85242a = c25009d1;
                    c25005c0.f85243b = "GET";
                    c25005c0.f85244c = strM5e;
                    c25005c0.f85247f = 1;
                    objM6224f = this.f85080a.m31386a(strM2297c, "GET", false, linkedHashMap2, linkedHashMapM14327v, null, c25005c0);
                    if (objM6224f != enumC18475a) {
                        str6 = "GET";
                        str7 = strM5e;
                    }
                    return enumC18475a;
                }
                if (r10 == 1) {
                    str7 = (String) c25005c0.f85244c;
                    String str8 = c25005c0.f85243b;
                    C25009d1 c25009d2 = (C25009d1) c25005c0.f85242a;
                    C8541r.m11034b(objM6224f);
                    c25009d1 = c25009d2;
                    str6 = str8;
                } else {
                    if (r10 == 2) {
                        c19575d = (C19575D) c25005c0.f85244c;
                        str6 = c25005c0.f85243b;
                        c25009d1 = (C25009d1) c25005c0.f85242a;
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
                        c25005c0.f85242a = objM6224f;
                        c25005c0.f85243b = null;
                        c25005c0.f85244c = null;
                        c25005c0.f85247f = 3;
                        Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25005c0);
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
                        th = (Throwable) c25005c0.f85242a;
                        C8541r.m11034b(objM6224f);
                        throw th;
                    }
                    obj = c25005c0.f85242a;
                    C8541r.m11034b(objM6224f);
                }
                return obj;
                c19575d = (C19575D) objM6224f;
                Integer num = c19575d != null ? new Integer(c19575d.f62885d) : null;
                C7858c c7858c2 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                C25002b0 c25002b0 = new C25002b0(c19575d, str7, num, null);
                c25005c0.f85242a = c25009d1;
                c25005c0.f85243b = str6;
                c25005c0.f85244c = c19575d;
                c25005c0.f85247f = 2;
                objM6224f = C4101g.m6224f(executorC7857b2, c25002b0, c25005c0);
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
                c25005c0.f85242a = th;
                c25005c0.f85243b = null;
                c25005c0.f85244c = null;
                c25005c0.f85247f = 4;
                objM6224f = C4101g.m6224f(executorC7857b3, c25012e2, c25005c0);
            } else if (str != 0) {
                str.close();
            }
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0159  */
    /* JADX WARN: Code duplicated, block: B:78:0x0171  */
    /* JADX WARN: Code duplicated, block: B:85:0x019d  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0195, code lost:
    
        if (r3 == r4) goto L82;
     */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31135s(Long l, String str, String str2, String str3, AbstractC19574C abstractC19574C, AbstractC18775c abstractC18775c) throws Throwable {
        C24963O0 c24963o0;
        String str4;
        String str5;
        int i10;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C24963O0) {
            c24963o0 = (C24963O0) abstractC18775c;
            int i11 = c24963o0.f85067f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c24963o0.f85067f = i11 - Integer.MIN_VALUE;
            } else {
                c24963o0 = new C24963O0(this, abstractC18775c);
            }
        } else {
            c24963o0 = new C24963O0(this, abstractC18775c);
        }
        C24963O0 c24963o1 = c24963o0;
        Object objM6224f = c24963o1.f85065d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c24963o1.f85067f;
        Integer num2 = null;
        if (i12 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM2297c = C1364j.m2297c("/v1/catalog/", str3, "/concerns");
            String strM5e = C0001b.m5e("POST ", strM2297c);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (l != null && l.longValue() > 0) {
                linkedHashMap.put(AppleHeaderName.XDsid, l.toString());
            }
            if (str != null && !C1708A.m2860Q(str)) {
                linkedHashMap.put(AppleHeaderName.UserAgent, str);
            }
            if (str2 != null && !C1708A.m2860Q(str2)) {
                linkedHashMap.put("Authorization", str2);
            }
            c25009d2.getClass();
            c24963o1.f85062a = c25009d2;
            c24963o1.f85063b = "POST";
            c24963o1.f85064c = strM5e;
            c24963o1.f85067f = 1;
            str4 = "POST";
            str5 = strM5e;
            i10 = 2;
            Object objM31386a = this.f85080a.m31386a(strM2297c, str4, false, linkedHashMap, null, abstractC19574C, c24963o1);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                c19575d = (C19575D) c24963o1.f85064c;
                String str6 = c24963o1.f85063b;
                c25009d1 = (C25009d1) c24963o1.f85062a;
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
                    c24963o1.f85062a = objM6224f;
                    c24963o1.f85063b = num2;
                    c24963o1.f85064c = num2;
                    c24963o1.f85067f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24963o1);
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
                            c24963o1.f85062a = th;
                            c24963o1.f85063b = r10;
                            c24963o1.f85064c = r10;
                            c24963o1.f85067f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c24963o1);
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
                th = (Throwable) c24963o1.f85062a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c24963o1.f85062a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str7 = (String) c24963o1.f85064c;
        String str8 = c24963o1.f85063b;
        C25009d1 c25009d6 = (C25009d1) c24963o1.f85062a;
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
        C24960N0 c24960n0 = new C24960N0(c19575d2, str5, num, num2);
        c24963o1.f85062a = c25009d1;
        c24963o1.f85063b = str4;
        c24963o1.f85064c = c19575d2;
        c24963o1.f85067f = i10;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c24960n0, c24963o1);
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

    /* JADX WARN: Code duplicated, block: B:67:0x0158  */
    /* JADX WARN: Code duplicated, block: B:78:0x0170  */
    /* JADX WARN: Code duplicated, block: B:85:0x019c  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0194, code lost:
    
        if (r3 == r4) goto L82;
     */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31136t(Long l, String str, String str2, String str3, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C24951K0 c24951k0;
        String str4;
        String str5;
        int i10;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C24951K0) {
            c24951k0 = (C24951K0) abstractC18775c;
            int i11 = c24951k0.f85013f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c24951k0.f85013f = i11 - Integer.MIN_VALUE;
            } else {
                c24951k0 = new C24951K0(this, abstractC18775c);
            }
        } else {
            c24951k0 = new C24951K0(this, abstractC18775c);
        }
        C24951K0 c24951k1 = c24951k0;
        Object objM6224f = c24951k1.f85011d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c24951k1.f85013f;
        Integer num2 = null;
        if (i12 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM2297c = C1364j.m2297c("/v1/me/library/import/jobs/", str3, "/progress");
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
            c24951k1.f85008a = c25009d2;
            c24951k1.f85009b = "GET";
            c24951k1.f85010c = strM5e;
            c24951k1.f85013f = 1;
            str4 = "GET";
            str5 = strM5e;
            i10 = 2;
            Object objM31386a = this.f85080a.m31386a(strM2297c, str4, false, linkedHashMap2, linkedHashMap, null, c24951k1);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                c19575d = (C19575D) c24951k1.f85010c;
                String str6 = c24951k1.f85009b;
                c25009d1 = (C25009d1) c24951k1.f85008a;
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
                    c24951k1.f85008a = objM6224f;
                    c24951k1.f85009b = num2;
                    c24951k1.f85010c = num2;
                    c24951k1.f85013f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24951k1);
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
                            c24951k1.f85008a = th;
                            c24951k1.f85009b = r10;
                            c24951k1.f85010c = r10;
                            c24951k1.f85013f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c24951k1);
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
                th = (Throwable) c24951k1.f85008a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c24951k1.f85008a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str7 = (String) c24951k1.f85010c;
        String str8 = c24951k1.f85009b;
        C25009d1 c25009d6 = (C25009d1) c24951k1.f85008a;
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
        C24948J0 c24948j0 = new C24948J0(c19575d2, str5, num, num2);
        c24951k1.f85008a = c25009d1;
        c24951k1.f85009b = str4;
        c24951k1.f85010c = c19575d2;
        c24951k1.f85013f = i10;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c24948j0, c24951k1);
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

    /* JADX WARN: Code duplicated, block: B:67:0x0158  */
    /* JADX WARN: Code duplicated, block: B:78:0x0170  */
    /* JADX WARN: Code duplicated, block: B:85:0x019c  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0194, code lost:
    
        if (r3 == r4) goto L82;
     */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31137u(Long l, String str, String str2, String str3, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C24998a0 c24998a0;
        String str4;
        String str5;
        int i10;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C24998a0) {
            c24998a0 = (C24998a0) abstractC18775c;
            int i11 = c24998a0.f85219f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c24998a0.f85219f = i11 - Integer.MIN_VALUE;
            } else {
                c24998a0 = new C24998a0(this, abstractC18775c);
            }
        } else {
            c24998a0 = new C24998a0(this, abstractC18775c);
        }
        C24998a0 c24998a1 = c24998a0;
        Object objM6224f = c24998a1.f85217d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c24998a1.f85219f;
        Integer num2 = null;
        if (i12 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM2297c = C1364j.m2297c("/v1/concerts/", str3, "/hub");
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
            c24998a1.f85214a = c25009d2;
            c24998a1.f85215b = "GET";
            c24998a1.f85216c = strM5e;
            c24998a1.f85219f = 1;
            str4 = "GET";
            str5 = strM5e;
            i10 = 2;
            Object objM31386a = this.f85080a.m31386a(strM2297c, str4, false, linkedHashMap2, linkedHashMap, null, c24998a1);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                c19575d = (C19575D) c24998a1.f85216c;
                String str6 = c24998a1.f85215b;
                c25009d1 = (C25009d1) c24998a1.f85214a;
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
                    c24998a1.f85214a = objM6224f;
                    c24998a1.f85215b = num2;
                    c24998a1.f85216c = num2;
                    c24998a1.f85219f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24998a1);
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
                            c24998a1.f85214a = th;
                            c24998a1.f85215b = r10;
                            c24998a1.f85216c = r10;
                            c24998a1.f85219f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c24998a1);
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
                th = (Throwable) c24998a1.f85214a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c24998a1.f85214a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str7 = (String) c24998a1.f85216c;
        String str8 = c24998a1.f85215b;
        C25009d1 c25009d6 = (C25009d1) c24998a1.f85214a;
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
        C24994Z c24994z = new C24994Z(c19575d2, str5, num, num2);
        c24998a1.f85214a = c25009d1;
        c24998a1.f85215b = str4;
        c24998a1.f85216c = c19575d2;
        c24998a1.f85219f = i10;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c24994z, c24998a1);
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

    /* JADX WARN: Code duplicated, block: B:67:0x0156  */
    /* JADX WARN: Code duplicated, block: B:78:0x016e  */
    /* JADX WARN: Code duplicated, block: B:85:0x019a  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0192, code lost:
    
        if (r3 == r4) goto L82;
     */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31138v(Long l, String str, String str2, String str3, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C25035m0 c25035m0;
        String str4;
        String str5;
        int i10;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C25035m0) {
            c25035m0 = (C25035m0) abstractC18775c;
            int i11 = c25035m0.f85367f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c25035m0.f85367f = i11 - Integer.MIN_VALUE;
            } else {
                c25035m0 = new C25035m0(this, abstractC18775c);
            }
        } else {
            c25035m0 = new C25035m0(this, abstractC18775c);
        }
        C25035m0 c25035m1 = c25035m0;
        Object objM6224f = c25035m1.f85365d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c25035m1.f85367f;
        Integer num2 = null;
        if (i12 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM5e = C0001b.m5e("/v1/me/music-summaries/", str3);
            String strM5e2 = C0001b.m5e("GET ", strM5e);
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
            c25035m1.f85362a = c25009d2;
            c25035m1.f85363b = "GET";
            c25035m1.f85364c = strM5e2;
            c25035m1.f85367f = 1;
            str4 = "GET";
            str5 = strM5e2;
            i10 = 2;
            Object objM31386a = this.f85080a.m31386a(strM5e, str4, false, linkedHashMap2, linkedHashMap, null, c25035m1);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                c19575d = (C19575D) c25035m1.f85364c;
                String str6 = c25035m1.f85363b;
                c25009d1 = (C25009d1) c25035m1.f85362a;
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
                    c25035m1.f85362a = objM6224f;
                    c25035m1.f85363b = num2;
                    c25035m1.f85364c = num2;
                    c25035m1.f85367f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25035m1);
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
                            c25035m1.f85362a = th;
                            c25035m1.f85363b = r10;
                            c25035m1.f85364c = r10;
                            c25035m1.f85367f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c25035m1);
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
                th = (Throwable) c25035m1.f85362a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c25035m1.f85362a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str7 = (String) c25035m1.f85364c;
        String str8 = c25035m1.f85363b;
        C25009d1 c25009d6 = (C25009d1) c25035m1.f85362a;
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
        C25032l0 c25032l0 = new C25032l0(c19575d2, str5, num, num2);
        c25035m1.f85362a = c25009d1;
        c25035m1.f85363b = str4;
        c25035m1.f85364c = c19575d2;
        c25035m1.f85367f = i10;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c25032l0, c25035m1);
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
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31139w(Long l, String str, String str2, String str3, String str4, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C24991Y c24991y;
        String str5;
        String str6;
        int i10;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C24991Y) {
            c24991y = (C24991Y) abstractC18775c;
            int i11 = c24991y.f85191f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c24991y.f85191f = i11 - Integer.MIN_VALUE;
            } else {
                c24991y = new C24991Y(this, abstractC18775c);
            }
        } else {
            c24991y = new C24991Y(this, abstractC18775c);
        }
        C24991Y c24991y2 = c24991y;
        Object objM6224f = c24991y2.f85189d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c24991y2.f85191f;
        Integer num2 = null;
        if (i12 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM4655d = C2802w1.m4655d("/v1/catalog/", str3, "/concerts/", str4);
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
            c24991y2.f85186a = c25009d2;
            c24991y2.f85187b = "GET";
            c24991y2.f85188c = strM5e;
            c24991y2.f85191f = 1;
            str5 = "GET";
            str6 = strM5e;
            i10 = 2;
            Object objM31386a = this.f85080a.m31386a(strM4655d, str5, false, linkedHashMap2, linkedHashMap, null, c24991y2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                c19575d = (C19575D) c24991y2.f85188c;
                String str7 = c24991y2.f85187b;
                c25009d1 = (C25009d1) c24991y2.f85186a;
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
                    c24991y2.f85186a = objM6224f;
                    c24991y2.f85187b = num2;
                    c24991y2.f85188c = num2;
                    c24991y2.f85191f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24991y2);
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
                            c24991y2.f85186a = th;
                            c24991y2.f85187b = r10;
                            c24991y2.f85188c = r10;
                            c24991y2.f85191f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c24991y2);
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
                th = (Throwable) c24991y2.f85186a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c24991y2.f85186a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str8 = (String) c24991y2.f85188c;
        String str9 = c24991y2.f85187b;
        C25009d1 c25009d6 = (C25009d1) c24991y2.f85186a;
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
        C24988X c24988x = new C24988X(c19575d2, str6, num, num2);
        c24991y2.f85186a = c25009d1;
        c24991y2.f85187b = str5;
        c24991y2.f85188c = c19575d2;
        c24991y2.f85191f = i10;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c24988x, c24991y2);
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
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31140x(Long l, String str, String str2, String str3, String str4, Map map, AbstractC18775c abstractC18775c) throws Throwable {
        C24939G0 c24939g0;
        String str5;
        String str6;
        int i10;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C24939G0) {
            c24939g0 = (C24939G0) abstractC18775c;
            int i11 = c24939g0.f84959f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c24939g0.f84959f = i11 - Integer.MIN_VALUE;
            } else {
                c24939g0 = new C24939G0(this, abstractC18775c);
            }
        } else {
            c24939g0 = new C24939G0(this, abstractC18775c);
        }
        C24939G0 c24939g1 = c24939g0;
        Object objM6224f = c24939g1.f84957d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c24939g1.f84959f;
        Integer num2 = null;
        if (i12 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM3999e = C2505j.m3999e("/v1/catalog/", str3, "/songs/", str4, "/syllable-lyrics");
            String strM5e = C0001b.m5e("GET ", strM3999e);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (l != null && l.longValue() > 0) {
                linkedHashMap.put(AppleHeaderName.XDsid, l.toString());
            }
            if (str != null && !C1708A.m2860Q(str)) {
                linkedHashMap.put(AppleHeaderName.UserAgent, str);
            }
            if (str2 != null && !C1708A.m2860Q(str2)) {
                linkedHashMap.put("Authorization", str2);
            }
            c25009d2.getClass();
            c24939g1.f84954a = c25009d2;
            c24939g1.f84955b = "GET";
            c24939g1.f84956c = strM5e;
            c24939g1.f84959f = 1;
            str5 = "GET";
            str6 = strM5e;
            i10 = 2;
            Object objM31386a = this.f85080a.m31386a(strM3999e, str5, false, linkedHashMap, map, null, c24939g1);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                c19575d = (C19575D) c24939g1.f84956c;
                String str7 = c24939g1.f84955b;
                c25009d1 = (C25009d1) c24939g1.f84954a;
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
                    c24939g1.f84954a = objM6224f;
                    c24939g1.f84955b = num2;
                    c24939g1.f84956c = num2;
                    c24939g1.f84959f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24939g1);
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
                            c24939g1.f84954a = th;
                            c24939g1.f84955b = r10;
                            c24939g1.f84956c = r10;
                            c24939g1.f84959f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c24939g1);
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
                th = (Throwable) c24939g1.f84954a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c24939g1.f84954a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str8 = (String) c24939g1.f84956c;
        String str9 = c24939g1.f84955b;
        C25009d1 c25009d6 = (C25009d1) c24939g1.f84954a;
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
        C24936F0 c24936f0 = new C24936F0(c19575d2, str6, num, num2);
        c24939g1.f84954a = c25009d1;
        c24939g1.f84955b = str5;
        c24939g1.f84956c = c19575d2;
        c24939g1.f84959f = i10;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c24936f0, c24939g1);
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
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31141y(Long l, String str, String str2, String str3, String str4, Map map, AbstractC18775c abstractC18775c) throws Throwable {
        C24985W c24985w;
        String str5;
        String str6;
        int i10;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C24985W) {
            c24985w = (C24985W) abstractC18775c;
            int i11 = c24985w.f85164f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c24985w.f85164f = i11 - Integer.MIN_VALUE;
            } else {
                c24985w = new C24985W(this, abstractC18775c);
            }
        } else {
            c24985w = new C24985W(this, abstractC18775c);
        }
        C24985W c24985w2 = c24985w;
        Object objM6224f = c24985w2.f85162d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c24985w2.f85164f;
        Integer num2 = null;
        if (i12 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM4655d = C2802w1.m4655d("/v1/catalog/", str3, "/playlists/", str4);
            String strM5e = C0001b.m5e("GET ", strM4655d);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (l != null && l.longValue() > 0) {
                linkedHashMap.put(AppleHeaderName.XDsid, l.toString());
            }
            if (str != null && !C1708A.m2860Q(str)) {
                linkedHashMap.put(AppleHeaderName.UserAgent, str);
            }
            if (str2 != null && !C1708A.m2860Q(str2)) {
                linkedHashMap.put("Authorization", str2);
            }
            c25009d2.getClass();
            c24985w2.f85159a = c25009d2;
            c24985w2.f85160b = "GET";
            c24985w2.f85161c = strM5e;
            c24985w2.f85164f = 1;
            str5 = "GET";
            str6 = strM5e;
            i10 = 2;
            Object objM31386a = this.f85080a.m31386a(strM4655d, str5, false, linkedHashMap, map, null, c24985w2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                c19575d = (C19575D) c24985w2.f85161c;
                String str7 = c24985w2.f85160b;
                c25009d1 = (C25009d1) c24985w2.f85159a;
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
                    c24985w2.f85159a = objM6224f;
                    c24985w2.f85160b = num2;
                    c24985w2.f85161c = num2;
                    c24985w2.f85164f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24985w2);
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
                            c24985w2.f85159a = th;
                            c24985w2.f85160b = r10;
                            c24985w2.f85161c = r10;
                            c24985w2.f85164f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c24985w2);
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
                th = (Throwable) c24985w2.f85159a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c24985w2.f85159a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str8 = (String) c24985w2.f85161c;
        String str9 = c24985w2.f85160b;
        C25009d1 c25009d6 = (C25009d1) c24985w2.f85159a;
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
        C24982V c24982v = new C24982V(c19575d2, str6, num, num2);
        c24985w2.f85159a = c25009d1;
        c24985w2.f85160b = str5;
        c24985w2.f85161c = c19575d2;
        c24985w2.f85164f = i10;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c24982v, c24985w2);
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

    /* JADX WARN: Code duplicated, block: B:66:0x0144  */
    /* JADX WARN: Code duplicated, block: B:77:0x015c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0188  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x013c, code lost:
    
        if (r3 == r4) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0180, code lost:
    
        if (r3 == r4) goto L81;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v5, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    @Override // p972y9.InterfaceC25343i
    /* JADX INFO: renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31142z(Long l, String str, String str2, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C25071y0 c25071y0;
        String str3;
        String str4;
        ?? r10;
        C25009d1 c25009d1;
        C19575D c19575d;
        String str5;
        ?? num;
        Object objM6224f;
        ?? r11;
        if (abstractC18775c instanceof C25071y0) {
            c25071y0 = (C25071y0) abstractC18775c;
            int i10 = c25071y0.f85524f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25071y0.f85524f = i10 - Integer.MIN_VALUE;
            } else {
                c25071y0 = new C25071y0(this, abstractC18775c);
            }
        } else {
            c25071y0 = new C25071y0(this, abstractC18775c);
        }
        C25071y0 c25071y1 = c25071y0;
        Object objM6224f2 = c25071y1.f85522d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c25071y1.f85524f;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f2);
            C25009d1 c25009d2 = C25009d1.f85258a;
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
            c25071y1.f85519a = c25009d2;
            c25071y1.f85520b = "GET";
            str3 = "GET /v1/social/badging-map";
            c25071y1.f85521c = "GET /v1/social/badging-map";
            c25071y1.f85524f = 1;
            str4 = "GET";
            r10 = 0;
            Object objM31386a = this.f85080a.m31386a("/v1/social/badging-map", str4, false, linkedHashMap2, linkedHashMap, null, c25071y1);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f2 = objM31386a;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C19575D c19575d2 = (C19575D) c25071y1.f85521c;
                str5 = c25071y1.f85520b;
                c25009d1 = (C25009d1) c25071y1.f85519a;
                try {
                    C8541r.m11034b(objM6224f2);
                    objM6224f = objM6224f2;
                    c19575d = c19575d2;
                    r11 = 0;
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
                    C25012e1 c25012e1 = new C25012e1(c19575d, r11);
                    c25071y1.f85519a = objM6224f;
                    c25071y1.f85520b = r11;
                    c25071y1.f85521c = r11;
                    c25071y1.f85524f = 3;
                    objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25071y1);
                } catch (Exception e10) {
                    e = e10;
                    c19575d = c19575d2;
                    r10 = 0;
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
                            c25071y1.f85519a = th;
                            c25071y1.f85520b = r10;
                            c25071y1.f85521c = r10;
                            c25071y1.f85524f = 4;
                            objM6224f2 = C4101g.m6224f(executorC7857b2, c25012e2, c25071y1);
                        } else if (c19575d != null) {
                            c19575d.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    c19575d = c19575d2;
                    r10 = 0;
                    if (!"POST".equals(str5)) {
                    }
                    if (c19575d != null) {
                        c19575d.close();
                    }
                    throw th;
                }
            } else {
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = (Throwable) c25071y1.f85519a;
                    C8541r.m11034b(objM6224f2);
                    throw th;
                }
                objM6224f = c25071y1.f85519a;
                C8541r.m11034b(objM6224f2);
            }
            return objM6224f;
        }
        String str6 = (String) c25071y1.f85521c;
        String str7 = c25071y1.f85520b;
        C25009d1 c25009d6 = (C25009d1) c25071y1.f85519a;
        C8541r.m11034b(objM6224f2);
        str4 = str7;
        c25009d1 = c25009d6;
        r10 = 0;
        str3 = str6;
        c19575d = (C19575D) objM6224f2;
        if (c19575d != null) {
            try {
                num = new Integer(c19575d.f62885d);
            } catch (Exception e11) {
                e = e11;
                str5 = str4;
                r10 = r10;
                c25009d1.getClass();
                C25009d1 c25009d7 = C25009d1.f85258a;
                e.getMessage();
                throw e;
            } catch (Throwable th4) {
                th = th4;
                str5 = str4;
                if (!"POST".equals(str5)) {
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
        C25068x0 c25068x0 = new C25068x0(c19575d, str3, num, r10);
        c25071y1.f85519a = c25009d1;
        c25071y1.f85520b = str4;
        c25071y1.f85521c = c19575d;
        c25071y1.f85524f = 2;
        objM6224f = C4101g.m6224f(executorC7857b3, c25068x0, c25071y1);
        if (objM6224f != enumC18475a) {
            str5 = str4;
            r11 = r10;
            if ("POST".equals(str5)) {
            }
            if (c19575d != null) {
                c19575d.close();
            }
            return objM6224f;
        }
        return enumC18475a;
    }
}
