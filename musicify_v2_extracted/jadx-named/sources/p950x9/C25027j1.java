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
import p149Gj.C1708A;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p721jk.AbstractC19574C;
import p721jk.C19575D;
import p972y9.C25345k;
import p972y9.InterfaceC25346l;

/* JADX INFO: renamed from: x9.j1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25027j1 implements InterfaceC25346l {

    /* JADX INFO: renamed from: a */
    public final C25345k f85328a;

    static {
        C19965G.f64588a.mo26494b(C25027j1.class).mo26515i();
    }

    public C25027j1(C25345k c25345k) {
        this.f85328a = c25345k;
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
    @Override // p972y9.InterfaceC25346l
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31172a(Long l, String str, String str2, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C25024i1 c25024i1;
        String str3;
        String str4;
        ?? r10;
        C25009d1 c25009d1;
        C19575D c19575d;
        String str5;
        ?? num;
        Object objM6224f;
        ?? r11;
        if (abstractC18775c instanceof C25024i1) {
            c25024i1 = (C25024i1) abstractC18775c;
            int i10 = c25024i1.f85321f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25024i1.f85321f = i10 - Integer.MIN_VALUE;
            } else {
                c25024i1 = new C25024i1(this, abstractC18775c);
            }
        } else {
            c25024i1 = new C25024i1(this, abstractC18775c);
        }
        C25024i1 c25024i2 = c25024i1;
        Object objM6224f2 = c25024i2.f85319d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c25024i2.f85321f;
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
            c25024i2.f85316a = c25009d2;
            c25024i2.f85317b = "GET";
            str3 = "GET /v1/me/recent/radio-stations";
            c25024i2.f85318c = "GET /v1/me/recent/radio-stations";
            c25024i2.f85321f = 1;
            str4 = "GET";
            r10 = 0;
            Object objM31386a = this.f85328a.m31386a("/v1/me/recent/radio-stations", str4, false, linkedHashMap2, linkedHashMap, null, c25024i2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f2 = objM31386a;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C19575D c19575d2 = (C19575D) c25024i2.f85318c;
                str5 = c25024i2.f85317b;
                c25009d1 = (C25009d1) c25024i2.f85316a;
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
                    c25024i2.f85316a = objM6224f;
                    c25024i2.f85317b = r11;
                    c25024i2.f85318c = r11;
                    c25024i2.f85321f = 3;
                    objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25024i2);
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
                            c25024i2.f85316a = th;
                            c25024i2.f85317b = r10;
                            c25024i2.f85318c = r10;
                            c25024i2.f85321f = 4;
                            objM6224f2 = C4101g.m6224f(executorC7857b2, c25012e2, c25024i2);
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
                    th = (Throwable) c25024i2.f85316a;
                    C8541r.m11034b(objM6224f2);
                    throw th;
                }
                objM6224f = c25024i2.f85316a;
                C8541r.m11034b(objM6224f2);
            }
            return objM6224f;
        }
        String str6 = (String) c25024i2.f85318c;
        String str7 = c25024i2.f85317b;
        C25009d1 c25009d6 = (C25009d1) c25024i2.f85316a;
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
        C25021h1 c25021h1 = new C25021h1(c19575d, str3, num, r10);
        c25024i2.f85316a = c25009d1;
        c25024i2.f85317b = str4;
        c25024i2.f85318c = c19575d;
        c25024i2.f85321f = 2;
        objM6224f = C4101g.m6224f(executorC7857b3, c25021h1, c25024i2);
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
    @Override // p972y9.InterfaceC25346l
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31173b(Long l, String str, String str2, String str3, AbstractC19574C abstractC19574C, Map map, AbstractC18775c abstractC18775c) throws Throwable {
        C25018g1 c25018g1;
        String str4;
        String str5;
        int i10;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C25018g1) {
            c25018g1 = (C25018g1) abstractC18775c;
            int i11 = c25018g1.f85294f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c25018g1.f85294f = i11 - Integer.MIN_VALUE;
            } else {
                c25018g1 = new C25018g1(this, abstractC18775c);
            }
        } else {
            c25018g1 = new C25018g1(this, abstractC18775c);
        }
        C25018g1 c25018g2 = c25018g1;
        Object objM6224f = c25018g2.f85292d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c25018g2.f85294f;
        Integer num2 = null;
        if (i12 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM5e = C0001b.m5e("/v1/me/stations/next-tracks/", str3);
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
            c25018g2.f85289a = c25009d2;
            c25018g2.f85290b = "POST";
            c25018g2.f85291c = strM5e2;
            c25018g2.f85294f = 1;
            str4 = "POST";
            str5 = strM5e2;
            i10 = 2;
            Object objM31386a = this.f85328a.m31386a(strM5e, str4, false, linkedHashMap, map, abstractC19574C, c25018g2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                c19575d = (C19575D) c25018g2.f85291c;
                String str6 = c25018g2.f85290b;
                c25009d1 = (C25009d1) c25018g2.f85289a;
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
                    c25018g2.f85289a = objM6224f;
                    c25018g2.f85290b = num2;
                    c25018g2.f85291c = num2;
                    c25018g2.f85294f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25018g2);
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
                            c25018g2.f85289a = th;
                            c25018g2.f85290b = r10;
                            c25018g2.f85291c = r10;
                            c25018g2.f85294f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c25018g2);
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
                th = (Throwable) c25018g2.f85289a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c25018g2.f85289a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str7 = (String) c25018g2.f85291c;
        String str8 = c25018g2.f85290b;
        C25009d1 c25009d6 = (C25009d1) c25018g2.f85289a;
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
        C25015f1 c25015f1 = new C25015f1(c19575d2, str5, num, num2);
        c25018g2.f85289a = c25009d1;
        c25018g2.f85290b = str4;
        c25018g2.f85291c = c19575d2;
        c25018g2.f85294f = i10;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c25015f1, c25018g2);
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
}
