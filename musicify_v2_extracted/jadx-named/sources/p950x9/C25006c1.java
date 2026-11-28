package p950x9;

import ai.C8541r;
import android.os.Looper;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.C19965G;
import p000A.C0001b;
import p118F9.C1358d;
import p118F9.C1364j;
import p149Gj.C1708A;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p721jk.C19573B;
import p721jk.C19575D;
import p972y9.C25345k;
import p972y9.InterfaceC25344j;

/* JADX INFO: renamed from: x9.c1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25006c1 implements InterfaceC25344j {

    /* JADX INFO: renamed from: a */
    public final C25345k f85248a;

    static {
        C19965G.f64588a.mo26494b(C25006c1.class).mo26515i();
    }

    public C25006c1(C25345k c25345k) {
        this.f85248a = c25345k;
    }

    /* JADX WARN: Code duplicated, block: B:80:0x0181  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0199  */
    /* JADX WARN: Code duplicated, block: B:98:0x01c5  */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0179, code lost:
    
        if (r3 == r4) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01bd, code lost:
    
        if (r3 == r4) goto L95;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v8, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    @Override // p972y9.InterfaceC25344j
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31163a(Long l, String str, String str2, LinkedHashMap linkedHashMap, boolean z10, AbstractC18775c abstractC18775c) throws Throwable {
        C24971R0 c24971r0;
        String str3;
        String str4;
        ?? r10;
        C25009d1 c25009d1;
        C19575D c19575d;
        String str5;
        ?? num;
        Object objM6224f;
        ?? r11;
        if (abstractC18775c instanceof C24971R0) {
            c24971r0 = (C24971R0) abstractC18775c;
            int i10 = c24971r0.f85101f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24971r0.f85101f = i10 - Integer.MIN_VALUE;
            } else {
                c24971r0 = new C24971R0(this, abstractC18775c);
            }
        } else {
            c24971r0 = new C24971R0(this, abstractC18775c);
        }
        C24971R0 c24971r1 = c24971r0;
        Object objM6224f2 = c24971r1.f85099d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c24971r1.f85101f;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f2);
            C25009d1 c25009d2 = C25009d1.f85258a;
            Map mapM2285a = z10 ? C1358d.m2285a("Cache-Control", "no-cache") : null;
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
            if (mapM2285a != null) {
                for (Map.Entry entry : mapM2285a.entrySet()) {
                    String str6 = (String) entry.getKey();
                    String str7 = (String) entry.getValue();
                    if (str7 != null && !C1708A.m2860Q(str7)) {
                        linkedHashMap2.put(str6, str7);
                    }
                }
            }
            c25009d2.getClass();
            C25009d1 c25009d3 = C25009d1.f85258a;
            c24971r1.f85096a = c25009d2;
            c24971r1.f85097b = "GET";
            str3 = "GET /v1/me/recent/played";
            c24971r1.f85098c = "GET /v1/me/recent/played";
            c24971r1.f85101f = 1;
            str4 = "GET";
            r10 = 0;
            Object objM31386a = this.f85248a.m31386a("/v1/me/recent/played", str4, false, linkedHashMap2, linkedHashMap, null, c24971r1);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f2 = objM31386a;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C19575D c19575d2 = (C19575D) c24971r1.f85098c;
                str5 = c24971r1.f85097b;
                c25009d1 = (C25009d1) c24971r1.f85096a;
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
                    C25009d1 c25009d4 = C25009d1.f85258a;
                    C7858c c7858c = C4087Y.f13770a;
                    ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                    C25012e1 c25012e1 = new C25012e1(c19575d, r11);
                    c24971r1.f85096a = objM6224f;
                    c24971r1.f85097b = r11;
                    c24971r1.f85098c = r11;
                    c24971r1.f85101f = 3;
                    objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24971r1);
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
                        if (!"POST".equals(str5) && Looper.myLooper() == Looper.getMainLooper()) {
                            c25009d1.getClass();
                            C25009d1 c25009d6 = C25009d1.f85258a;
                            C7858c c7858c2 = C4087Y.f13770a;
                            ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                            C25012e1 c25012e2 = new C25012e1(c19575d, r10);
                            c24971r1.f85096a = th;
                            c24971r1.f85097b = r10;
                            c24971r1.f85098c = r10;
                            c24971r1.f85101f = 4;
                            objM6224f2 = C4101g.m6224f(executorC7857b2, c25012e2, c24971r1);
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
                    th = (Throwable) c24971r1.f85096a;
                    C8541r.m11034b(objM6224f2);
                    throw th;
                }
                objM6224f = c24971r1.f85096a;
                C8541r.m11034b(objM6224f2);
            }
            return objM6224f;
        }
        String str8 = (String) c24971r1.f85098c;
        String str9 = c24971r1.f85097b;
        C25009d1 c25009d7 = (C25009d1) c24971r1.f85096a;
        C8541r.m11034b(objM6224f2);
        str4 = str9;
        c25009d1 = c25009d7;
        r10 = 0;
        str3 = str8;
        c19575d = (C19575D) objM6224f2;
        if (c19575d != null) {
            try {
                num = new Integer(c19575d.f62885d);
            } catch (Exception e11) {
                e = e11;
                str5 = str4;
                r10 = r10;
                c25009d1.getClass();
                C25009d1 c25009d8 = C25009d1.f85258a;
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
        C24969Q0 c24969q0 = new C24969Q0(c19575d, str3, num, r10);
        c24971r1.f85096a = c25009d1;
        c24971r1.f85097b = str4;
        c24971r1.f85098c = c19575d;
        c24971r1.f85101f = 2;
        objM6224f = C4101g.m6224f(executorC7857b3, c24969q0, c24971r1);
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
    @Override // p972y9.InterfaceC25344j
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31164b(Long l, String str, String str2, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C24989X0 c24989x0;
        String str3;
        String str4;
        ?? r10;
        C25009d1 c25009d1;
        C19575D c19575d;
        String str5;
        ?? num;
        Object objM6224f;
        ?? r11;
        if (abstractC18775c instanceof C24989X0) {
            c24989x0 = (C24989X0) abstractC18775c;
            int i10 = c24989x0.f85182f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24989x0.f85182f = i10 - Integer.MIN_VALUE;
            } else {
                c24989x0 = new C24989X0(this, abstractC18775c);
            }
        } else {
            c24989x0 = new C24989X0(this, abstractC18775c);
        }
        C24989X0 c24989x1 = c24989x0;
        Object objM6224f2 = c24989x1.f85180d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c24989x1.f85182f;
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
            c24989x1.f85177a = c25009d2;
            c24989x1.f85178b = "GET";
            str3 = "GET /v1/me/recommendations/modules";
            c24989x1.f85179c = "GET /v1/me/recommendations/modules";
            c24989x1.f85182f = 1;
            str4 = "GET";
            r10 = 0;
            Object objM31386a = this.f85248a.m31386a("/v1/me/recommendations/modules", str4, false, linkedHashMap2, linkedHashMap, null, c24989x1);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f2 = objM31386a;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C19575D c19575d2 = (C19575D) c24989x1.f85179c;
                str5 = c24989x1.f85178b;
                c25009d1 = (C25009d1) c24989x1.f85177a;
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
                    c24989x1.f85177a = objM6224f;
                    c24989x1.f85178b = r11;
                    c24989x1.f85179c = r11;
                    c24989x1.f85182f = 3;
                    objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24989x1);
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
                            c24989x1.f85177a = th;
                            c24989x1.f85178b = r10;
                            c24989x1.f85179c = r10;
                            c24989x1.f85182f = 4;
                            objM6224f2 = C4101g.m6224f(executorC7857b2, c25012e2, c24989x1);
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
                    th = (Throwable) c24989x1.f85177a;
                    C8541r.m11034b(objM6224f2);
                    throw th;
                }
                objM6224f = c24989x1.f85177a;
                C8541r.m11034b(objM6224f2);
            }
            return objM6224f;
        }
        String str6 = (String) c24989x1.f85179c;
        String str7 = c24989x1.f85178b;
        C25009d1 c25009d6 = (C25009d1) c24989x1.f85177a;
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
        C24986W0 c24986w0 = new C24986W0(c19575d, str3, num, r10);
        c24989x1.f85177a = c25009d1;
        c24989x1.f85178b = str4;
        c24989x1.f85179c = c19575d;
        c24989x1.f85182f = 2;
        objM6224f = C4101g.m6224f(executorC7857b3, c24986w0, c24989x1);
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
    @Override // p972y9.InterfaceC25344j
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31165c(Long l, String str, String str2, LinkedHashMap linkedHashMap, C19573B c19573b, AbstractC18775c abstractC18775c) throws Throwable {
        C24977T0 c24977t0;
        String str3;
        String str4;
        ?? r10;
        C25009d1 c25009d1;
        C19575D c19575d;
        String str5;
        ?? num;
        Object objM6224f;
        ?? r11;
        if (abstractC18775c instanceof C24977T0) {
            c24977t0 = (C24977T0) abstractC18775c;
            int i10 = c24977t0.f85128f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24977t0.f85128f = i10 - Integer.MIN_VALUE;
            } else {
                c24977t0 = new C24977T0(this, abstractC18775c);
            }
        } else {
            c24977t0 = new C24977T0(this, abstractC18775c);
        }
        C24977T0 c24977t1 = c24977t0;
        Object objM6224f2 = c24977t1.f85126d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c24977t1.f85128f;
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
            c24977t1.f85123a = c25009d2;
            c24977t1.f85124b = "POST";
            str3 = "POST /v1/me/recommendations/suggested";
            c24977t1.f85125c = "POST /v1/me/recommendations/suggested";
            c24977t1.f85128f = 1;
            str4 = "POST";
            r10 = 0;
            Object objM31386a = this.f85248a.m31386a("/v1/me/recommendations/suggested", str4, false, linkedHashMap2, linkedHashMap, c19573b, c24977t1);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f2 = objM31386a;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C19575D c19575d2 = (C19575D) c24977t1.f85125c;
                str5 = c24977t1.f85124b;
                c25009d1 = (C25009d1) c24977t1.f85123a;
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
                    c24977t1.f85123a = objM6224f;
                    c24977t1.f85124b = r11;
                    c24977t1.f85125c = r11;
                    c24977t1.f85128f = 3;
                    objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24977t1);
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
                            c24977t1.f85123a = th;
                            c24977t1.f85124b = r10;
                            c24977t1.f85125c = r10;
                            c24977t1.f85128f = 4;
                            objM6224f2 = C4101g.m6224f(executorC7857b2, c25012e2, c24977t1);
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
                    th = (Throwable) c24977t1.f85123a;
                    C8541r.m11034b(objM6224f2);
                    throw th;
                }
                objM6224f = c24977t1.f85123a;
                C8541r.m11034b(objM6224f2);
            }
            return objM6224f;
        }
        String str6 = (String) c24977t1.f85125c;
        String str7 = c24977t1.f85124b;
        C25009d1 c25009d6 = (C25009d1) c24977t1.f85123a;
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
        C24974S0 c24974s0 = new C24974S0(c19575d, str3, num, r10);
        c24977t1.f85123a = c25009d1;
        c24977t1.f85124b = str4;
        c24977t1.f85125c = c19575d;
        c24977t1.f85128f = 2;
        objM6224f = C4101g.m6224f(executorC7857b3, c24974s0, c24977t1);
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
    @Override // p972y9.InterfaceC25344j
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31166d(Long l, String str, String str2, String str3, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C24995Z0 c24995z0;
        String str4;
        String str5;
        int i10;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C24995Z0) {
            c24995z0 = (C24995Z0) abstractC18775c;
            int i11 = c24995z0.f85209f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c24995z0.f85209f = i11 - Integer.MIN_VALUE;
            } else {
                c24995z0 = new C24995Z0(this, abstractC18775c);
            }
        } else {
            c24995z0 = new C24995Z0(this, abstractC18775c);
        }
        C24995Z0 c24995z1 = c24995z0;
        Object objM6224f = c24995z1.f85207d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c24995z1.f85209f;
        Integer num2 = null;
        if (i12 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM2297c = C1364j.m2297c("/v1/me/recommendations/", str3, "/view/see-all");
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
            c24995z1.f85204a = c25009d2;
            c24995z1.f85205b = "GET";
            c24995z1.f85206c = strM5e;
            c24995z1.f85209f = 1;
            str4 = "GET";
            str5 = strM5e;
            i10 = 2;
            Object objM31386a = this.f85248a.m31386a(strM2297c, str4, false, linkedHashMap2, linkedHashMap, null, c24995z1);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                c19575d = (C19575D) c24995z1.f85206c;
                String str6 = c24995z1.f85205b;
                c25009d1 = (C25009d1) c24995z1.f85204a;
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
                    c24995z1.f85204a = objM6224f;
                    c24995z1.f85205b = num2;
                    c24995z1.f85206c = num2;
                    c24995z1.f85209f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24995z1);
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
                            c24995z1.f85204a = th;
                            c24995z1.f85205b = r10;
                            c24995z1.f85206c = r10;
                            c24995z1.f85209f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c24995z1);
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
                th = (Throwable) c24995z1.f85204a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c24995z1.f85204a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str7 = (String) c24995z1.f85206c;
        String str8 = c24995z1.f85205b;
        C25009d1 c25009d6 = (C25009d1) c24995z1.f85204a;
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
        C24992Y0 c24992y0 = new C24992Y0(c19575d2, str5, num, num2);
        c24995z1.f85204a = c25009d1;
        c24995z1.f85205b = str4;
        c24995z1.f85206c = c19575d2;
        c24995z1.f85209f = i10;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c24992y0, c24995z1);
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
    @Override // p972y9.InterfaceC25344j
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31167e(Long l, String str, String str2, String str3, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C25003b1 c25003b1;
        String str4;
        String str5;
        int i10;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C25003b1) {
            c25003b1 = (C25003b1) abstractC18775c;
            int i11 = c25003b1.f85238f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c25003b1.f85238f = i11 - Integer.MIN_VALUE;
            } else {
                c25003b1 = new C25003b1(this, abstractC18775c);
            }
        } else {
            c25003b1 = new C25003b1(this, abstractC18775c);
        }
        C25003b1 c25003b2 = c25003b1;
        Object objM6224f = c25003b2.f85236d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c25003b2.f85238f;
        Integer num2 = null;
        if (i12 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM5e = C0001b.m5e("/v1/me/recommendations/", str3);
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
            c25003b2.f85233a = c25009d2;
            c25003b2.f85234b = "GET";
            c25003b2.f85235c = strM5e2;
            c25003b2.f85238f = 1;
            str4 = "GET";
            str5 = strM5e2;
            i10 = 2;
            Object objM31386a = this.f85248a.m31386a(strM5e, str4, false, linkedHashMap2, linkedHashMap, null, c25003b2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                c19575d = (C19575D) c25003b2.f85235c;
                String str6 = c25003b2.f85234b;
                c25009d1 = (C25009d1) c25003b2.f85233a;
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
                    c25003b2.f85233a = objM6224f;
                    c25003b2.f85234b = num2;
                    c25003b2.f85235c = num2;
                    c25003b2.f85238f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25003b2);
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
                            c25003b2.f85233a = th;
                            c25003b2.f85234b = r10;
                            c25003b2.f85235c = r10;
                            c25003b2.f85238f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c25003b2);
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
                th = (Throwable) c25003b2.f85233a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c25003b2.f85233a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str7 = (String) c25003b2.f85235c;
        String str8 = c25003b2.f85234b;
        C25009d1 c25009d6 = (C25009d1) c25003b2.f85233a;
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
        C24999a1 c24999a1 = new C24999a1(c19575d2, str5, num, num2);
        c25003b2.f85233a = c25009d1;
        c25003b2.f85234b = str4;
        c25003b2.f85235c = c19575d2;
        c25003b2.f85238f = i10;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c24999a1, c25003b2);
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
    @Override // p972y9.InterfaceC25344j
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31168f(Long l, String str, String str2, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C24983V0 c24983v0;
        String str3;
        String str4;
        ?? r10;
        C25009d1 c25009d1;
        C19575D c19575d;
        String str5;
        ?? num;
        Object objM6224f;
        ?? r11;
        if (abstractC18775c instanceof C24983V0) {
            c24983v0 = (C24983V0) abstractC18775c;
            int i10 = c24983v0.f85155f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24983v0.f85155f = i10 - Integer.MIN_VALUE;
            } else {
                c24983v0 = new C24983V0(this, abstractC18775c);
            }
        } else {
            c24983v0 = new C24983V0(this, abstractC18775c);
        }
        C24983V0 c24983v1 = c24983v0;
        Object objM6224f2 = c24983v1.f85153d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c24983v1.f85155f;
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
            c24983v1.f85150a = c25009d2;
            c24983v1.f85151b = "GET";
            str3 = "GET /v1/me/recommendations";
            c24983v1.f85152c = "GET /v1/me/recommendations";
            c24983v1.f85155f = 1;
            str4 = "GET";
            r10 = 0;
            Object objM31386a = this.f85248a.m31386a("/v1/me/recommendations", str4, false, linkedHashMap2, linkedHashMap, null, c24983v1);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f2 = objM31386a;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C19575D c19575d2 = (C19575D) c24983v1.f85152c;
                str5 = c24983v1.f85151b;
                c25009d1 = (C25009d1) c24983v1.f85150a;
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
                    c24983v1.f85150a = objM6224f;
                    c24983v1.f85151b = r11;
                    c24983v1.f85152c = r11;
                    c24983v1.f85155f = 3;
                    objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24983v1);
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
                            c24983v1.f85150a = th;
                            c24983v1.f85151b = r10;
                            c24983v1.f85152c = r10;
                            c24983v1.f85155f = 4;
                            objM6224f2 = C4101g.m6224f(executorC7857b2, c25012e2, c24983v1);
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
                    th = (Throwable) c24983v1.f85150a;
                    C8541r.m11034b(objM6224f2);
                    throw th;
                }
                objM6224f = c24983v1.f85150a;
                C8541r.m11034b(objM6224f2);
            }
            return objM6224f;
        }
        String str6 = (String) c24983v1.f85152c;
        String str7 = c24983v1.f85151b;
        C25009d1 c25009d6 = (C25009d1) c24983v1.f85150a;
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
        C24980U0 c24980u0 = new C24980U0(c19575d, str3, num, r10);
        c24983v1.f85150a = c25009d1;
        c24983v1.f85151b = str4;
        c24983v1.f85152c = c19575d;
        c24983v1.f85155f = 2;
        objM6224f = C4101g.m6224f(executorC7857b3, c24980u0, c24983v1);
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
