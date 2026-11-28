package p950x9;

import ai.C8541r;
import android.os.Looper;
import bi.C10056H;
import bi.C10083v;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import fi.EnumC18475a;
import fk.C18523L;
import fk.C18566o0;
import gi.AbstractC18775c;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p035Bd.C0354c;
import p100Ec.C1058a;
import p118F9.C1364j;
import p128Fj.C1466o;
import p128Fj.C1468q;
import p149Gj.C1708A;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p660gk.C18823r;
import p721jk.AbstractC19574C;
import p721jk.C19573B;
import p721jk.C19575D;
import p721jk.C19602w;
import p739kk.C19958b;
import p972y9.C25345k;
import p972y9.InterfaceC25348n;

/* JADX INFO: renamed from: x9.Z1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24996Z1 implements InterfaceC25348n {

    /* JADX INFO: renamed from: a */
    public final C25345k f85210a;

    public C24996Z1(C25345k c25345k) {
        this.f85210a = c25345k;
    }

    /* JADX INFO: renamed from: o */
    public static String m31143o(List list) {
        return C1364j.m2297c("{\"data\":[", C10083v.m14454j0(list, ",", null, null, new C1058a(5), 30), "]}");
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
    @Override // p972y9.InterfaceC25348n
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31144a(Long l, String str, String str2, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C24970Q1 c24970q1;
        String str3;
        String str4;
        ?? r10;
        C25009d1 c25009d1;
        C19575D c19575d;
        String str5;
        ?? num;
        Object objM6224f;
        ?? r11;
        if (abstractC18775c instanceof C24970Q1) {
            c24970q1 = (C24970Q1) abstractC18775c;
            int i10 = c24970q1.f85095f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24970q1.f85095f = i10 - Integer.MIN_VALUE;
            } else {
                c24970q1 = new C24970Q1(this, abstractC18775c);
            }
        } else {
            c24970q1 = new C24970Q1(this, abstractC18775c);
        }
        C24970Q1 c24970q2 = c24970q1;
        Object objM6224f2 = c24970q2.f85093d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c24970q2.f85095f;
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
            c24970q2.f85090a = c25009d2;
            c24970q2.f85091b = "GET";
            str3 = "GET /v1/me/social/profile";
            c24970q2.f85092c = "GET /v1/me/social/profile";
            c24970q2.f85095f = 1;
            str4 = "GET";
            r10 = 0;
            Object objM31386a = this.f85210a.m31386a("/v1/me/social/profile", str4, false, linkedHashMap2, linkedHashMap, null, c24970q2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f2 = objM31386a;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C19575D c19575d2 = (C19575D) c24970q2.f85092c;
                str5 = c24970q2.f85091b;
                c25009d1 = (C25009d1) c24970q2.f85090a;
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
                    c24970q2.f85090a = objM6224f;
                    c24970q2.f85091b = r11;
                    c24970q2.f85092c = r11;
                    c24970q2.f85095f = 3;
                    objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24970q2);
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
                            c24970q2.f85090a = th;
                            c24970q2.f85091b = r10;
                            c24970q2.f85092c = r10;
                            c24970q2.f85095f = 4;
                            objM6224f2 = C4101g.m6224f(executorC7857b2, c25012e2, c24970q2);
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
                    th = (Throwable) c24970q2.f85090a;
                    C8541r.m11034b(objM6224f2);
                    throw th;
                }
                objM6224f = c24970q2.f85090a;
                C8541r.m11034b(objM6224f2);
            }
            return objM6224f;
        }
        String str6 = (String) c24970q2.f85092c;
        String str7 = c24970q2.f85091b;
        C25009d1 c25009d6 = (C25009d1) c24970q2.f85090a;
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
        C24967P1 c24967p1 = new C24967P1(c19575d, str3, num, r10);
        c24970q2.f85090a = c25009d1;
        c24970q2.f85091b = str4;
        c24970q2.f85092c = c19575d;
        c24970q2.f85095f = 2;
        objM6224f = C4101g.m6224f(executorC7857b3, c24967p1, c24970q2);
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

    /* JADX WARN: Code duplicated, block: B:66:0x0152  */
    /* JADX WARN: Code duplicated, block: B:77:0x016a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0196  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x014a, code lost:
    
        if (r3 == r4) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x018e, code lost:
    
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
    @Override // p972y9.InterfaceC25348n
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31145b(Long l, String str, String str2, String str3, List list, AbstractC18775c abstractC18775c) throws Throwable {
        C24975S1 c24975s1;
        String str4;
        String str5;
        ?? r10;
        C25009d1 c25009d1;
        C19575D c19575d;
        String str6;
        ?? num;
        Object objM6224f;
        ?? r11;
        if (abstractC18775c instanceof C24975S1) {
            c24975s1 = (C24975S1) abstractC18775c;
            int i10 = c24975s1.f85119f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24975s1.f85119f = i10 - Integer.MIN_VALUE;
            } else {
                c24975s1 = new C24975S1(this, abstractC18775c);
            }
        } else {
            c24975s1 = new C24975S1(this, abstractC18775c);
        }
        C24975S1 c24975s2 = c24975s1;
        Object objM6224f2 = c24975s2.f85117d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c24975s2.f85119f;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f2);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM31143o = m31143o(list);
            Pattern pattern = C19602w.f63065e;
            C19573B c19573bM25972b = AbstractC19574C.a.m25972b(strM31143o, C19602w.a.m26063b(str3));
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
            c24975s2.f85114a = c25009d2;
            c24975s2.f85115b = "DELETE";
            str4 = "DELETE /v1/me/social/profile/blocked-profiles";
            c24975s2.f85116c = "DELETE /v1/me/social/profile/blocked-profiles";
            c24975s2.f85119f = 1;
            str5 = "DELETE";
            r10 = 0;
            Object objM31386a = this.f85210a.m31386a("/v1/me/social/profile/blocked-profiles", str5, false, linkedHashMap, null, c19573bM25972b, c24975s2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f2 = objM31386a;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C19575D c19575d2 = (C19575D) c24975s2.f85116c;
                str6 = c24975s2.f85115b;
                c25009d1 = (C25009d1) c24975s2.f85114a;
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
                    c24975s2.f85114a = objM6224f;
                    c24975s2.f85115b = r11;
                    c24975s2.f85116c = r11;
                    c24975s2.f85119f = 3;
                    objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24975s2);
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
                            c24975s2.f85114a = th;
                            c24975s2.f85115b = r10;
                            c24975s2.f85116c = r10;
                            c24975s2.f85119f = 4;
                            objM6224f2 = C4101g.m6224f(executorC7857b2, c25012e2, c24975s2);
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
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = (Throwable) c24975s2.f85114a;
                    C8541r.m11034b(objM6224f2);
                    throw th;
                }
                objM6224f = c24975s2.f85114a;
                C8541r.m11034b(objM6224f2);
            }
            return objM6224f;
        }
        String str7 = (String) c24975s2.f85116c;
        String str8 = c24975s2.f85115b;
        C25009d1 c25009d6 = (C25009d1) c24975s2.f85114a;
        C8541r.m11034b(objM6224f2);
        str5 = str8;
        c25009d1 = c25009d6;
        r10 = 0;
        str4 = str7;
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
        C24972R1 c24972r1 = new C24972R1(c19575d, str4, num, r10);
        c24975s2.f85114a = c25009d1;
        c24975s2.f85115b = str5;
        c24975s2.f85116c = c19575d;
        c24975s2.f85119f = 2;
        objM6224f = C4101g.m6224f(executorC7857b3, c24972r1, c24975s2);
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

    /* JADX WARN: Code duplicated, block: B:66:0x0152  */
    /* JADX WARN: Code duplicated, block: B:77:0x016a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0196  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x014a, code lost:
    
        if (r3 == r4) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x018e, code lost:
    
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
    @Override // p972y9.InterfaceC25348n
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31146c(Long l, String str, String str2, String str3, List list, AbstractC18775c abstractC18775c) throws Throwable {
        C24940G1 c24940g1;
        String str4;
        String str5;
        ?? r10;
        C25009d1 c25009d1;
        C19575D c19575d;
        String str6;
        ?? num;
        Object objM6224f;
        ?? r11;
        if (abstractC18775c instanceof C24940G1) {
            c24940g1 = (C24940G1) abstractC18775c;
            int i10 = c24940g1.f84965f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24940g1.f84965f = i10 - Integer.MIN_VALUE;
            } else {
                c24940g1 = new C24940G1(this, abstractC18775c);
            }
        } else {
            c24940g1 = new C24940G1(this, abstractC18775c);
        }
        C24940G1 c24940g2 = c24940g1;
        Object objM6224f2 = c24940g2.f84963d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c24940g2.f84965f;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f2);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM31143o = m31143o(list);
            Pattern pattern = C19602w.f63065e;
            C19573B c19573bM25972b = AbstractC19574C.a.m25972b(strM31143o, C19602w.a.m26063b(str3));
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
            c24940g2.f84960a = c25009d2;
            c24940g2.f84961b = "DELETE";
            str4 = "DELETE /v1/me/social/profile/pending-followers";
            c24940g2.f84962c = "DELETE /v1/me/social/profile/pending-followers";
            c24940g2.f84965f = 1;
            str5 = "DELETE";
            r10 = 0;
            Object objM31386a = this.f85210a.m31386a("/v1/me/social/profile/pending-followers", str5, false, linkedHashMap, null, c19573bM25972b, c24940g2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f2 = objM31386a;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C19575D c19575d2 = (C19575D) c24940g2.f84962c;
                str6 = c24940g2.f84961b;
                c25009d1 = (C25009d1) c24940g2.f84960a;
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
                    c24940g2.f84960a = objM6224f;
                    c24940g2.f84961b = r11;
                    c24940g2.f84962c = r11;
                    c24940g2.f84965f = 3;
                    objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24940g2);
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
                            c24940g2.f84960a = th;
                            c24940g2.f84961b = r10;
                            c24940g2.f84962c = r10;
                            c24940g2.f84965f = 4;
                            objM6224f2 = C4101g.m6224f(executorC7857b2, c25012e2, c24940g2);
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
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = (Throwable) c24940g2.f84960a;
                    C8541r.m11034b(objM6224f2);
                    throw th;
                }
                objM6224f = c24940g2.f84960a;
                C8541r.m11034b(objM6224f2);
            }
            return objM6224f;
        }
        String str7 = (String) c24940g2.f84962c;
        String str8 = c24940g2.f84961b;
        C25009d1 c25009d6 = (C25009d1) c24940g2.f84960a;
        C8541r.m11034b(objM6224f2);
        str5 = str8;
        c25009d1 = c25009d6;
        r10 = 0;
        str4 = str7;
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
        C24937F1 c24937f1 = new C24937F1(c19575d, str4, num, r10);
        c24940g2.f84960a = c25009d1;
        c24940g2.f84961b = str5;
        c24940g2.f84962c = c19575d;
        c24940g2.f84965f = 2;
        objM6224f = C4101g.m6224f(executorC7857b3, c24937f1, c24940g2);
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

    /* JADX WARN: Code duplicated, block: B:66:0x0152  */
    /* JADX WARN: Code duplicated, block: B:77:0x016a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0196  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x014a, code lost:
    
        if (r3 == r4) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x018e, code lost:
    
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
    @Override // p972y9.InterfaceC25348n
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31147d(Long l, String str, String str2, String str3, List list, AbstractC18775c abstractC18775c) throws Throwable {
        C24928C1 c24928c1;
        String str4;
        String str5;
        ?? r10;
        C25009d1 c25009d1;
        C19575D c19575d;
        String str6;
        ?? num;
        Object objM6224f;
        ?? r11;
        if (abstractC18775c instanceof C24928C1) {
            c24928c1 = (C24928C1) abstractC18775c;
            int i10 = c24928c1.f84916f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24928c1.f84916f = i10 - Integer.MIN_VALUE;
            } else {
                c24928c1 = new C24928C1(this, abstractC18775c);
            }
        } else {
            c24928c1 = new C24928C1(this, abstractC18775c);
        }
        C24928C1 c24928c2 = c24928c1;
        Object objM6224f2 = c24928c2.f84914d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c24928c2.f84916f;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f2);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM31143o = m31143o(list);
            Pattern pattern = C19602w.f63065e;
            C19573B c19573bM25972b = AbstractC19574C.a.m25972b(strM31143o, C19602w.a.m26063b(str3));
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
            c24928c2.f84911a = c25009d2;
            c24928c2.f84912b = "DELETE";
            str4 = "DELETE /v1/me/social/profile/pending-followees";
            c24928c2.f84913c = "DELETE /v1/me/social/profile/pending-followees";
            c24928c2.f84916f = 1;
            str5 = "DELETE";
            r10 = 0;
            Object objM31386a = this.f85210a.m31386a("/v1/me/social/profile/pending-followees", str5, false, linkedHashMap, null, c19573bM25972b, c24928c2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f2 = objM31386a;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C19575D c19575d2 = (C19575D) c24928c2.f84913c;
                str6 = c24928c2.f84912b;
                c25009d1 = (C25009d1) c24928c2.f84911a;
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
                    c24928c2.f84911a = objM6224f;
                    c24928c2.f84912b = r11;
                    c24928c2.f84913c = r11;
                    c24928c2.f84916f = 3;
                    objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24928c2);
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
                            c24928c2.f84911a = th;
                            c24928c2.f84912b = r10;
                            c24928c2.f84913c = r10;
                            c24928c2.f84916f = 4;
                            objM6224f2 = C4101g.m6224f(executorC7857b2, c25012e2, c24928c2);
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
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = (Throwable) c24928c2.f84911a;
                    C8541r.m11034b(objM6224f2);
                    throw th;
                }
                objM6224f = c24928c2.f84911a;
                C8541r.m11034b(objM6224f2);
            }
            return objM6224f;
        }
        String str7 = (String) c24928c2.f84913c;
        String str8 = c24928c2.f84912b;
        C25009d1 c25009d6 = (C25009d1) c24928c2.f84911a;
        C8541r.m11034b(objM6224f2);
        str5 = str8;
        c25009d1 = c25009d6;
        r10 = 0;
        str4 = str7;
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
        C24925B1 c24925b1 = new C24925B1(c19575d, str4, num, r10);
        c24928c2.f84911a = c25009d1;
        c24928c2.f84912b = str5;
        c24928c2.f84913c = c19575d;
        c24928c2.f84916f = 2;
        objM6224f = C4101g.m6224f(executorC7857b3, c24925b1, c24928c2);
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

    /* JADX WARN: Code duplicated, block: B:66:0x0172  */
    /* JADX WARN: Code duplicated, block: B:77:0x018a  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x016a, code lost:
    
        if (r3 == r4) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01ae, code lost:
    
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
    @Override // p972y9.InterfaceC25348n
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31148e(Long l, String str, String str2, String str3, Map map, AbstractC18775c abstractC18775c) throws Throwable {
        C24993Y1 c24993y1;
        String str4;
        String str5;
        ?? r10;
        C25009d1 c25009d1;
        C19575D c19575d;
        String str6;
        ?? num;
        Object objM6224f;
        ?? r11;
        if (abstractC18775c instanceof C24993Y1) {
            c24993y1 = (C24993Y1) abstractC18775c;
            int i10 = c24993y1.f85200f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24993y1.f85200f = i10 - Integer.MIN_VALUE;
            } else {
                c24993y1 = new C24993Y1(this, abstractC18775c);
            }
        } else {
            c24993y1 = new C24993Y1(this, abstractC18775c);
        }
        C24993Y1 c24993y2 = c24993y1;
        Object objM6224f2 = c24993y2.f85198d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c24993y2.f85200f;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f2);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM2297c = C1364j.m2297c("{\"attributes\":{", C10083v.m14454j0(map.entrySet(), ",", null, null, new C1468q(6), 30), "}}");
            Pattern pattern = C19602w.f63065e;
            C19573B c19573bM25972b = AbstractC19574C.a.m25972b(strM2297c, C19602w.a.m26063b(str3));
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
            c24993y2.f85195a = c25009d2;
            c24993y2.f85196b = "PATCH";
            str4 = "PATCH /v1/me/social/profile";
            c24993y2.f85197c = "PATCH /v1/me/social/profile";
            c24993y2.f85200f = 1;
            str5 = "PATCH";
            r10 = 0;
            Object objM31386a = this.f85210a.m31386a("/v1/me/social/profile", str5, false, linkedHashMap, null, c19573bM25972b, c24993y2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f2 = objM31386a;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C19575D c19575d2 = (C19575D) c24993y2.f85197c;
                str6 = c24993y2.f85196b;
                c25009d1 = (C25009d1) c24993y2.f85195a;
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
                    c24993y2.f85195a = objM6224f;
                    c24993y2.f85196b = r11;
                    c24993y2.f85197c = r11;
                    c24993y2.f85200f = 3;
                    objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24993y2);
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
                            c24993y2.f85195a = th;
                            c24993y2.f85196b = r10;
                            c24993y2.f85197c = r10;
                            c24993y2.f85200f = 4;
                            objM6224f2 = C4101g.m6224f(executorC7857b2, c25012e2, c24993y2);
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
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = (Throwable) c24993y2.f85195a;
                    C8541r.m11034b(objM6224f2);
                    throw th;
                }
                objM6224f = c24993y2.f85195a;
                C8541r.m11034b(objM6224f2);
            }
            return objM6224f;
        }
        String str7 = (String) c24993y2.f85197c;
        String str8 = c24993y2.f85196b;
        C25009d1 c25009d6 = (C25009d1) c24993y2.f85195a;
        C8541r.m11034b(objM6224f2);
        str5 = str8;
        c25009d1 = c25009d6;
        r10 = 0;
        str4 = str7;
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
        C24990X1 c24990x1 = new C24990X1(c19575d, str4, num, r10);
        c24993y2.f85195a = c25009d1;
        c24993y2.f85196b = str5;
        c24993y2.f85197c = c19575d;
        c24993y2.f85200f = 2;
        objM6224f = C4101g.m6224f(executorC7857b3, c24990x1, c24993y2);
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

    /* JADX WARN: Code duplicated, block: B:66:0x016b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0183  */
    /* JADX WARN: Code duplicated, block: B:84:0x01af  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0163, code lost:
    
        if (r3 == r4) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a7, code lost:
    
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
    @Override // p972y9.InterfaceC25348n
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31149f(Long l, String str, String str2, String str3, AbstractC18775c abstractC18775c) throws Throwable {
        C24958M1 c24958m1;
        String str4;
        String str5;
        int i10;
        ?? r10;
        C25009d1 c25009d1;
        C19575D c19575d;
        String str6;
        ?? num;
        Object objM6224f;
        ?? r11;
        if (abstractC18775c instanceof C24958M1) {
            c24958m1 = (C24958M1) abstractC18775c;
            int i11 = c24958m1.f85046f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c24958m1.f85046f = i11 - Integer.MIN_VALUE;
            } else {
                c24958m1 = new C24958M1(this, abstractC18775c);
            }
        } else {
            c24958m1 = new C24958M1(this, abstractC18775c);
        }
        C24958M1 c24958m2 = c24958m1;
        Object objM6224f2 = c24958m2.f85044d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c24958m2.f85046f;
        if (i12 == 0) {
            C8541r.m11034b(objM6224f2);
            C25009d1 c25009d2 = C25009d1.f85258a;
            Map mapM14324s = C10056H.m14324s(new Pair("l", str3), new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "followState,pendingFollowersCount"), new Pair("include", "followers,followees,pending-followers,shared-playlists,listening-to"), new Pair("relate[playlists]", "library"));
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
            c24958m2.f85041a = c25009d2;
            c24958m2.f85042b = "GET";
            str4 = "GET /v1/me/social/profile";
            c24958m2.f85043c = "GET /v1/me/social/profile";
            c24958m2.f85046f = 1;
            str5 = "GET";
            i10 = 2;
            r10 = 0;
            Object objM31386a = this.f85210a.m31386a("/v1/me/social/profile", str5, false, linkedHashMap, mapM14324s, null, c24958m2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f2 = objM31386a;
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                C19575D c19575d2 = (C19575D) c24958m2.f85043c;
                str6 = c24958m2.f85042b;
                c25009d1 = (C25009d1) c24958m2.f85041a;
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
                    c24958m2.f85041a = objM6224f;
                    c24958m2.f85042b = r11;
                    c24958m2.f85043c = r11;
                    c24958m2.f85046f = 3;
                    objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24958m2);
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
                            c24958m2.f85041a = th;
                            c24958m2.f85042b = r10;
                            c24958m2.f85043c = r10;
                            c24958m2.f85046f = 4;
                            objM6224f2 = C4101g.m6224f(executorC7857b2, c25012e2, c24958m2);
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
                    th = (Throwable) c24958m2.f85041a;
                    C8541r.m11034b(objM6224f2);
                    throw th;
                }
                objM6224f = c24958m2.f85041a;
                C8541r.m11034b(objM6224f2);
            }
            return objM6224f;
        }
        String str7 = (String) c24958m2.f85043c;
        String str8 = c24958m2.f85042b;
        C25009d1 c25009d6 = (C25009d1) c24958m2.f85041a;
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
        C24955L1 c24955l1 = new C24955L1(c19575d, str4, num, r10);
        c24958m2.f85041a = c25009d1;
        c24958m2.f85042b = str5;
        c24958m2.f85043c = c19575d;
        c24958m2.f85046f = i10;
        objM6224f = C4101g.m6224f(executorC7857b3, c24955l1, c24958m2);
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

    /* JADX WARN: Code duplicated, block: B:66:0x0152  */
    /* JADX WARN: Code duplicated, block: B:77:0x016a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0196  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x014a, code lost:
    
        if (r3 == r4) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x018e, code lost:
    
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
    @Override // p972y9.InterfaceC25348n
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31150g(Long l, String str, String str2, String str3, List list, AbstractC18775c abstractC18775c) throws Throwable {
        C24922A1 c24922a1;
        String str4;
        String str5;
        ?? r10;
        C25009d1 c25009d1;
        C19575D c19575d;
        String str6;
        ?? num;
        Object objM6224f;
        ?? r11;
        if (abstractC18775c instanceof C24922A1) {
            c24922a1 = (C24922A1) abstractC18775c;
            int i10 = c24922a1.f84889f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24922a1.f84889f = i10 - Integer.MIN_VALUE;
            } else {
                c24922a1 = new C24922A1(this, abstractC18775c);
            }
        } else {
            c24922a1 = new C24922A1(this, abstractC18775c);
        }
        C24922A1 c24922a2 = c24922a1;
        Object objM6224f2 = c24922a2.f84887d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c24922a2.f84889f;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f2);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM31143o = m31143o(list);
            Pattern pattern = C19602w.f63065e;
            C19573B c19573bM25972b = AbstractC19574C.a.m25972b(strM31143o, C19602w.a.m26063b(str3));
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
            c24922a2.f84884a = c25009d2;
            c24922a2.f84885b = "POST";
            str4 = "POST /v1/me/social/profile/blocked-profiles";
            c24922a2.f84886c = "POST /v1/me/social/profile/blocked-profiles";
            c24922a2.f84889f = 1;
            str5 = "POST";
            r10 = 0;
            Object objM31386a = this.f85210a.m31386a("/v1/me/social/profile/blocked-profiles", str5, false, linkedHashMap, null, c19573bM25972b, c24922a2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f2 = objM31386a;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C19575D c19575d2 = (C19575D) c24922a2.f84886c;
                str6 = c24922a2.f84885b;
                c25009d1 = (C25009d1) c24922a2.f84884a;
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
                    c24922a2.f84884a = objM6224f;
                    c24922a2.f84885b = r11;
                    c24922a2.f84886c = r11;
                    c24922a2.f84889f = 3;
                    objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24922a2);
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
                            c24922a2.f84884a = th;
                            c24922a2.f84885b = r10;
                            c24922a2.f84886c = r10;
                            c24922a2.f84889f = 4;
                            objM6224f2 = C4101g.m6224f(executorC7857b2, c25012e2, c24922a2);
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
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = (Throwable) c24922a2.f84884a;
                    C8541r.m11034b(objM6224f2);
                    throw th;
                }
                objM6224f = c24922a2.f84884a;
                C8541r.m11034b(objM6224f2);
            }
            return objM6224f;
        }
        String str7 = (String) c24922a2.f84886c;
        String str8 = c24922a2.f84885b;
        C25009d1 c25009d6 = (C25009d1) c24922a2.f84884a;
        C8541r.m11034b(objM6224f2);
        str5 = str8;
        c25009d1 = c25009d6;
        r10 = 0;
        str4 = str7;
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
        C25075z1 c25075z1 = new C25075z1(c19575d, str4, num, r10);
        c24922a2.f84884a = c25009d1;
        c24922a2.f84885b = str5;
        c24922a2.f84886c = c19575d;
        c24922a2.f84889f = 2;
        objM6224f = C4101g.m6224f(executorC7857b3, c25075z1, c24922a2);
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

    /* JADX WARN: Code duplicated, block: B:66:0x0165  */
    /* JADX WARN: Code duplicated, block: B:77:0x017d  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x015d, code lost:
    
        if (r3 == r4) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a1, code lost:
    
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
    @Override // p972y9.InterfaceC25348n
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31151h(Long l, String str, String str2, String str3, HashMap map, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C24934E1 c24934e1;
        String str4;
        String str5;
        ?? r10;
        C25009d1 c25009d1;
        C19575D c19575d;
        String str6;
        ?? num;
        Object objM6224f;
        ?? r11;
        if (abstractC18775c instanceof C24934E1) {
            c24934e1 = (C24934E1) abstractC18775c;
            int i10 = c24934e1.f84938f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24934e1.f84938f = i10 - Integer.MIN_VALUE;
            } else {
                c24934e1 = new C24934E1(this, abstractC18775c);
            }
        } else {
            c24934e1 = new C24934E1(this, abstractC18775c);
        }
        C24934E1 c24934e2 = c24934e1;
        Object objM6224f2 = c24934e2.f84936d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c24934e2.f84938f;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f2);
            C25009d1 c25009d2 = C25009d1.f85258a;
            C18823r c18823r = C25009d1.a.f85259a;
            c18823r.getClass();
            String strM25053d = c18823r.m25053d(new C18523L(C18566o0.f59891a, Attributes.INSTANCE.serializer()), linkedHashMap);
            Pattern pattern = C19602w.f63065e;
            C19573B c19573bM25972b = AbstractC19574C.a.m25972b(strM25053d, C19602w.a.m26063b(str3));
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
            c24934e2.f84933a = c25009d2;
            c24934e2.f84934b = "PATCH";
            str4 = "PATCH /v1/me/social/profile";
            c24934e2.f84935c = "PATCH /v1/me/social/profile";
            c24934e2.f84938f = 1;
            str5 = "PATCH";
            r10 = 0;
            Object objM31386a = this.f85210a.m31386a("/v1/me/social/profile", str5, false, linkedHashMap2, map, c19573bM25972b, c24934e2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f2 = objM31386a;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C19575D c19575d2 = (C19575D) c24934e2.f84935c;
                str6 = c24934e2.f84934b;
                c25009d1 = (C25009d1) c24934e2.f84933a;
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
                    c24934e2.f84933a = objM6224f;
                    c24934e2.f84934b = r11;
                    c24934e2.f84935c = r11;
                    c24934e2.f84938f = 3;
                    objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24934e2);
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
                            c24934e2.f84933a = th;
                            c24934e2.f84934b = r10;
                            c24934e2.f84935c = r10;
                            c24934e2.f84938f = 4;
                            objM6224f2 = C4101g.m6224f(executorC7857b2, c25012e2, c24934e2);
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
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = (Throwable) c24934e2.f84933a;
                    C8541r.m11034b(objM6224f2);
                    throw th;
                }
                objM6224f = c24934e2.f84933a;
                C8541r.m11034b(objM6224f2);
            }
            return objM6224f;
        }
        String str7 = (String) c24934e2.f84935c;
        String str8 = c24934e2.f84934b;
        C25009d1 c25009d6 = (C25009d1) c24934e2.f84933a;
        C8541r.m11034b(objM6224f2);
        str5 = str8;
        c25009d1 = c25009d6;
        r10 = 0;
        str4 = str7;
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
        C24931D1 c24931d1 = new C24931D1(c19575d, str4, num, r10);
        c24934e2.f84933a = c25009d1;
        c24934e2.f84934b = str5;
        c24934e2.f84935c = c19575d;
        c24934e2.f84938f = 2;
        objM6224f = C4101g.m6224f(executorC7857b3, c24931d1, c24934e2);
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

    /* JADX WARN: Code duplicated, block: B:66:0x0152  */
    /* JADX WARN: Code duplicated, block: B:77:0x016a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0196  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x014a, code lost:
    
        if (r3 == r4) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x018e, code lost:
    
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
    @Override // p972y9.InterfaceC25348n
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31152i(Long l, String str, String str2, String str3, List list, AbstractC18775c abstractC18775c) throws Throwable {
        C25072y1 c25072y1;
        String str4;
        String str5;
        ?? r10;
        C25009d1 c25009d1;
        C19575D c19575d;
        String str6;
        ?? num;
        Object objM6224f;
        ?? r11;
        if (abstractC18775c instanceof C25072y1) {
            c25072y1 = (C25072y1) abstractC18775c;
            int i10 = c25072y1.f85530f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25072y1.f85530f = i10 - Integer.MIN_VALUE;
            } else {
                c25072y1 = new C25072y1(this, abstractC18775c);
            }
        } else {
            c25072y1 = new C25072y1(this, abstractC18775c);
        }
        C25072y1 c25072y2 = c25072y1;
        Object objM6224f2 = c25072y2.f85528d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c25072y2.f85530f;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f2);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM31143o = m31143o(list);
            Pattern pattern = C19602w.f63065e;
            C19573B c19573bM25972b = AbstractC19574C.a.m25972b(strM31143o, C19602w.a.m26063b(str3));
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
            c25072y2.f85525a = c25009d2;
            c25072y2.f85526b = "POST";
            str4 = "POST /v1/me/social/profile/followers";
            c25072y2.f85527c = "POST /v1/me/social/profile/followers";
            c25072y2.f85530f = 1;
            str5 = "POST";
            r10 = 0;
            Object objM31386a = this.f85210a.m31386a("/v1/me/social/profile/followers", str5, false, linkedHashMap, null, c19573bM25972b, c25072y2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f2 = objM31386a;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C19575D c19575d2 = (C19575D) c25072y2.f85527c;
                str6 = c25072y2.f85526b;
                c25009d1 = (C25009d1) c25072y2.f85525a;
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
                    c25072y2.f85525a = objM6224f;
                    c25072y2.f85526b = r11;
                    c25072y2.f85527c = r11;
                    c25072y2.f85530f = 3;
                    objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25072y2);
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
                            c25072y2.f85525a = th;
                            c25072y2.f85526b = r10;
                            c25072y2.f85527c = r10;
                            c25072y2.f85530f = 4;
                            objM6224f2 = C4101g.m6224f(executorC7857b2, c25012e2, c25072y2);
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
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = (Throwable) c25072y2.f85525a;
                    C8541r.m11034b(objM6224f2);
                    throw th;
                }
                objM6224f = c25072y2.f85525a;
                C8541r.m11034b(objM6224f2);
            }
            return objM6224f;
        }
        String str7 = (String) c25072y2.f85527c;
        String str8 = c25072y2.f85526b;
        C25009d1 c25009d6 = (C25009d1) c25072y2.f85525a;
        C8541r.m11034b(objM6224f2);
        str5 = str8;
        c25009d1 = c25009d6;
        r10 = 0;
        str4 = str7;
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
        C25069x1 c25069x1 = new C25069x1(c19575d, str4, num, r10);
        c25072y2.f85525a = c25009d1;
        c25072y2.f85526b = str5;
        c25072y2.f85527c = c19575d;
        c25072y2.f85530f = 2;
        objM6224f = C4101g.m6224f(executorC7857b3, c25069x1, c25072y2);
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

    /* JADX WARN: Code duplicated, block: B:66:0x0152  */
    /* JADX WARN: Code duplicated, block: B:77:0x016a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0196  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x014a, code lost:
    
        if (r3 == r4) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x018e, code lost:
    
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
    @Override // p972y9.InterfaceC25348n
    /* JADX INFO: renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31153j(Long l, String str, String str2, String str3, List list, AbstractC18775c abstractC18775c) throws Throwable {
        C24952K1 c24952k1;
        String str4;
        String str5;
        ?? r10;
        C25009d1 c25009d1;
        C19575D c19575d;
        String str6;
        ?? num;
        Object objM6224f;
        ?? r11;
        if (abstractC18775c instanceof C24952K1) {
            c24952k1 = (C24952K1) abstractC18775c;
            int i10 = c24952k1.f85019f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24952k1.f85019f = i10 - Integer.MIN_VALUE;
            } else {
                c24952k1 = new C24952K1(this, abstractC18775c);
            }
        } else {
            c24952k1 = new C24952K1(this, abstractC18775c);
        }
        C24952K1 c24952k2 = c24952k1;
        Object objM6224f2 = c24952k2.f85017d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c24952k2.f85019f;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f2);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM31143o = m31143o(list);
            Pattern pattern = C19602w.f63065e;
            C19573B c19573bM25972b = AbstractC19574C.a.m25972b(strM31143o, C19602w.a.m26063b(str3));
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
            c24952k2.f85014a = c25009d2;
            c24952k2.f85015b = "POST";
            str4 = "POST /v1/me/social/profile/followees";
            c24952k2.f85016c = "POST /v1/me/social/profile/followees";
            c24952k2.f85019f = 1;
            str5 = "POST";
            r10 = 0;
            Object objM31386a = this.f85210a.m31386a("/v1/me/social/profile/followees", str5, false, linkedHashMap, null, c19573bM25972b, c24952k2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f2 = objM31386a;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C19575D c19575d2 = (C19575D) c24952k2.f85016c;
                str6 = c24952k2.f85015b;
                c25009d1 = (C25009d1) c24952k2.f85014a;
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
                    c24952k2.f85014a = objM6224f;
                    c24952k2.f85015b = r11;
                    c24952k2.f85016c = r11;
                    c24952k2.f85019f = 3;
                    objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24952k2);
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
                            c24952k2.f85014a = th;
                            c24952k2.f85015b = r10;
                            c24952k2.f85016c = r10;
                            c24952k2.f85019f = 4;
                            objM6224f2 = C4101g.m6224f(executorC7857b2, c25012e2, c24952k2);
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
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = (Throwable) c24952k2.f85014a;
                    C8541r.m11034b(objM6224f2);
                    throw th;
                }
                objM6224f = c24952k2.f85014a;
                C8541r.m11034b(objM6224f2);
            }
            return objM6224f;
        }
        String str7 = (String) c24952k2.f85016c;
        String str8 = c24952k2.f85015b;
        C25009d1 c25009d6 = (C25009d1) c24952k2.f85014a;
        C8541r.m11034b(objM6224f2);
        str5 = str8;
        c25009d1 = c25009d6;
        r10 = 0;
        str4 = str7;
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
        C24949J1 c24949j1 = new C24949J1(c19575d, str4, num, r10);
        c24952k2.f85014a = c25009d1;
        c24952k2.f85015b = str5;
        c24952k2.f85016c = c19575d;
        c24952k2.f85019f = 2;
        objM6224f = C4101g.m6224f(executorC7857b3, c24949j1, c24952k2);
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

    /* JADX WARN: Code duplicated, block: B:66:0x016c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0184  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a8, code lost:
    
        if (r4 == r5) goto L81;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.Object, java.lang.String, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // p972y9.InterfaceC25348n
    /* JADX INFO: renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31154k(Long l, String str, String str2, byte[] bArr, AbstractC18775c abstractC18775c) throws Throwable {
        C24946I1 c24946i1;
        C25009d1 c25009d1;
        String str3;
        String str4;
        int i10;
        ?? r10;
        int i11;
        Object objM31386a;
        C19575D c19575d;
        ?? num;
        C25009d1 c25009d2;
        ?? r11;
        Object obj;
        if (abstractC18775c instanceof C24946I1) {
            c24946i1 = (C24946I1) abstractC18775c;
            int i12 = c24946i1.f84992f;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c24946i1.f84992f = i12 - Integer.MIN_VALUE;
            } else {
                c24946i1 = new C24946I1(this, abstractC18775c);
            }
        } else {
            c24946i1 = new C24946I1(this, abstractC18775c);
        }
        C24946I1 c24946i2 = c24946i1;
        Object objM6224f = c24946i2.f84990d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i13 = c24946i2.f84992f;
        if (i13 == 0) {
            C8541r.m11034b(objM6224f);
            c25009d1 = C25009d1.f85258a;
            Pattern pattern = C19602w.f63065e;
            C19602w c19602wM26063b = C19602w.a.m26063b(AppleHeaderName.ContentTypeApplicationJson);
            int length = bArr.length;
            C19981l.m26525g(bArr, "<this>");
            C19958b.m26461c(bArr.length, 0, length);
            C19573B c19573b = new C19573B(length, c19602wM26063b, bArr);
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
            c25009d1.getClass();
            c24946i2.f84987a = c25009d1;
            str3 = "POST";
            c24946i2.f84988b = "POST";
            str4 = "POST /v1/me/social/recommended-friends/find";
            c24946i2.f84989c = "POST /v1/me/social/recommended-friends/find";
            c24946i2.f84992f = 1;
            i10 = 2;
            r10 = 0;
            i11 = 4;
            objM31386a = this.f85210a.m31386a("/v1/me/social/recommended-friends/find", "POST", false, linkedHashMap, null, c19573b, c24946i2);
            if (objM31386a != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i13 != 1) {
            if (i13 == 2) {
                c19575d = (C19575D) c24946i2.f84989c;
                String str5 = c24946i2.f84988b;
                c25009d2 = (C25009d1) c24946i2.f84987a;
                try {
                    C8541r.m11034b(objM6224f);
                    str3 = str5;
                    r11 = 0;
                    if ("POST".equals(str3) || Looper.myLooper() != Looper.getMainLooper()) {
                        if (c19575d != null) {
                            c19575d.close();
                        }
                        return objM6224f;
                    }
                    c25009d2.getClass();
                    C25009d1 c25009d3 = C25009d1.f85258a;
                    C7858c c7858c = C4087Y.f13770a;
                    ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                    C25012e1 c25012e1 = new C25012e1(c19575d, r11);
                    c24946i2.f84987a = objM6224f;
                    c24946i2.f84988b = r11;
                    c24946i2.f84989c = r11;
                    c24946i2.f84992f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24946i2);
                    if (objM6224f2 != enumC18475a) {
                        Object obj2 = objM6224f;
                        objM6224f = objM6224f2;
                        obj = obj2;
                    }
                    return enumC18475a;
                } catch (Exception e10) {
                    e = e10;
                    str3 = str5;
                    c25009d1 = c25009d2;
                    i11 = 4;
                    r10 = 0;
                    try {
                        c25009d1.getClass();
                        C25009d1 c25009d4 = C25009d1.f85258a;
                        e.getMessage();
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        if (!"POST".equals(str3) && Looper.myLooper() == Looper.getMainLooper()) {
                            c25009d1.getClass();
                            C25009d1 c25009d5 = C25009d1.f85258a;
                            C7858c c7858c2 = C4087Y.f13770a;
                            ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                            C25012e1 c25012e2 = new C25012e1(c19575d, r10);
                            c24946i2.f84987a = th;
                            c24946i2.f84988b = r10;
                            c24946i2.f84989c = r10;
                            c24946i2.f84992f = i11;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c24946i2);
                        } else if (c19575d != null) {
                            c19575d.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str3 = str5;
                    c25009d1 = c25009d2;
                    i11 = 4;
                    r10 = 0;
                    if (!"POST".equals(str3)) {
                    }
                    if (c19575d != null) {
                        c19575d.close();
                    }
                    throw th;
                }
            }
            if (i13 != 3) {
                if (i13 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) c24946i2.f84987a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c24946i2.f84987a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str6 = (String) c24946i2.f84989c;
        String str7 = c24946i2.f84988b;
        C25009d1 c25009d6 = (C25009d1) c24946i2.f84987a;
        C8541r.m11034b(objM6224f);
        str4 = str6;
        i10 = 2;
        str3 = str7;
        objM31386a = objM6224f;
        i11 = 4;
        c25009d1 = c25009d6;
        r10 = 0;
        C19575D c19575d2 = (C19575D) objM31386a;
        if (c19575d2 != null) {
            try {
                num = new Integer(c19575d2.f62885d);
            } catch (Exception e11) {
                e = e11;
                c19575d = c19575d2;
                r10 = r10;
                c25009d1.getClass();
                C25009d1 c25009d7 = C25009d1.f85258a;
                e.getMessage();
                throw e;
            } catch (Throwable th4) {
                th = th4;
                c19575d = c19575d2;
                if (!"POST".equals(str3)) {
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
        C24943H1 c24943h1 = new C24943H1(c19575d2, str4, num, r10);
        c24946i2.f84987a = c25009d1;
        c24946i2.f84988b = str3;
        c24946i2.f84989c = c19575d2;
        c24946i2.f84992f = i10;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c24943h1, c24946i2);
        if (objM6224f3 != enumC18475a) {
            c25009d2 = c25009d1;
            c19575d = c19575d2;
            objM6224f = objM6224f3;
            r11 = r10;
            if ("POST".equals(str3)) {
            }
            if (c19575d != null) {
                c19575d.close();
            }
            return objM6224f;
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x017c  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01b4, code lost:
    
        if (r3 == r5) goto L74;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [int, java.lang.Object] */
    @Override // p972y9.InterfaceC25348n
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31155l(Long l, String str, String str2, String str3, String str4, String str5, AbstractC18775c abstractC18775c) throws Throwable {
        C24964O1 c24964o1;
        String str6;
        C25009d1 c25009d1;
        String str7;
        String str8;
        C19575D c19575d;
        Object obj;
        if (abstractC18775c instanceof C24964O1) {
            c24964o1 = (C24964O1) abstractC18775c;
            int i10 = c24964o1.f85073f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24964o1.f85073f = i10 - Integer.MIN_VALUE;
            } else {
                c24964o1 = new C24964O1(this, abstractC18775c);
            }
        } else {
            c24964o1 = new C24964O1(this, abstractC18775c);
        }
        Object objM6224f = c24964o1.f85071d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r10 = c24964o1.f85073f;
        try {
            try {
                if (r10 == 0) {
                    C8541r.m11034b(objM6224f);
                    C25009d1 c25009d2 = C25009d1.f85258a;
                    String strM2297c = C1364j.m2297c("/v1/social/", str3, "/social-profiles");
                    Map mapM14324s = C10056H.m14324s(new Pair("l", str5), new Pair("ids", str4), new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, SocialProfileRoomViewModel.ATTRIBUTE_FOLLOW_STATE), new Pair("include", "followers,followees,shared-playlists,listening-to"));
                    String strM5e = C0001b.m5e("GET ", strM2297c);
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
                    c25009d2.getClass();
                    c24964o1.f85068a = c25009d2;
                    str6 = "GET";
                    c24964o1.f85069b = "GET";
                    c24964o1.f85070c = strM5e;
                    c24964o1.f85073f = 1;
                    Object objM31386a = this.f85210a.m31386a(strM2297c, "GET", false, linkedHashMap, mapM14324s, null, c24964o1);
                    if (objM31386a != enumC18475a) {
                        c25009d1 = c25009d2;
                        objM6224f = objM31386a;
                        str7 = strM5e;
                    }
                    return enumC18475a;
                }
                if (r10 == 1) {
                    str7 = (String) c24964o1.f85070c;
                    str6 = c24964o1.f85069b;
                    C25009d1 c25009d3 = (C25009d1) c24964o1.f85068a;
                    C8541r.m11034b(objM6224f);
                    c25009d1 = c25009d3;
                } else {
                    if (r10 == 2) {
                        c19575d = (C19575D) c24964o1.f85070c;
                        str8 = c24964o1.f85069b;
                        c25009d1 = (C25009d1) c24964o1.f85068a;
                        C8541r.m11034b(objM6224f);
                        if ("POST".equals(str8) || Looper.myLooper() != Looper.getMainLooper()) {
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
                        c24964o1.f85068a = objM6224f;
                        c24964o1.f85069b = null;
                        c24964o1.f85070c = null;
                        c24964o1.f85073f = 3;
                        Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24964o1);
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
                        th = (Throwable) c24964o1.f85068a;
                        C8541r.m11034b(objM6224f);
                        throw th;
                    }
                    obj = c24964o1.f85068a;
                    C8541r.m11034b(objM6224f);
                }
                return obj;
                str8 = str6;
                c19575d = (C19575D) objM6224f;
                Integer num = c19575d != null ? new Integer(c19575d.f62885d) : null;
                C7858c c7858c2 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                C24961N1 c24961n1 = new C24961N1(c19575d, str7, num, null);
                c24964o1.f85068a = c25009d1;
                c24964o1.f85069b = str8;
                c24964o1.f85070c = c19575d;
                c24964o1.f85073f = 2;
                objM6224f = C4101g.m6224f(executorC7857b2, c24961n1, c24964o1);
                if (objM6224f != enumC18475a) {
                    if ("POST".equals(str8)) {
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
                c24964o1.f85068a = th;
                c24964o1.f85069b = null;
                c24964o1.f85070c = null;
                c24964o1.f85073f = 4;
                objM6224f = C4101g.m6224f(executorC7857b3, c25012e2, c24964o1);
            } else if (str != 0) {
                str.close();
            }
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0156  */
    /* JADX WARN: Code duplicated, block: B:77:0x016e  */
    /* JADX WARN: Code duplicated, block: B:84:0x019a  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x014e, code lost:
    
        if (r3 == r4) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0192, code lost:
    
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
    @Override // p972y9.InterfaceC25348n
    /* JADX INFO: renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31156m(Long l, String str, String str2, String str3, String str4, AbstractC18775c abstractC18775c) throws Throwable {
        C24981U1 c24981u1;
        String str5;
        String str6;
        ?? r10;
        C25009d1 c25009d1;
        C19575D c19575d;
        String str7;
        ?? num;
        Object objM6224f;
        ?? r11;
        if (abstractC18775c instanceof C24981U1) {
            c24981u1 = (C24981U1) abstractC18775c;
            int i10 = c24981u1.f85146f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24981u1.f85146f = i10 - Integer.MIN_VALUE;
            } else {
                c24981u1 = new C24981U1(this, abstractC18775c);
            }
        } else {
            c24981u1 = new C24981U1(this, abstractC18775c);
        }
        C24981U1 c24981u2 = c24981u1;
        Object objM6224f2 = c24981u2.f85144d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c24981u2.f85146f;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f2);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM31143o = m31143o(C0354c.m568l(str4));
            Pattern pattern = C19602w.f63065e;
            C19573B c19573bM25972b = AbstractC19574C.a.m25972b(strM31143o, C19602w.a.m26063b(str3));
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
            c24981u2.f85141a = c25009d2;
            c24981u2.f85142b = "DELETE";
            str5 = "DELETE /v1/me/social/profile/followees";
            c24981u2.f85143c = "DELETE /v1/me/social/profile/followees";
            c24981u2.f85146f = 1;
            str6 = "DELETE";
            r10 = 0;
            Object objM31386a = this.f85210a.m31386a("/v1/me/social/profile/followees", str6, false, linkedHashMap, null, c19573bM25972b, c24981u2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f2 = objM31386a;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C19575D c19575d2 = (C19575D) c24981u2.f85143c;
                str7 = c24981u2.f85142b;
                c25009d1 = (C25009d1) c24981u2.f85141a;
                try {
                    C8541r.m11034b(objM6224f2);
                    objM6224f = objM6224f2;
                    c19575d = c19575d2;
                    r11 = 0;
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
                    C25012e1 c25012e1 = new C25012e1(c19575d, r11);
                    c24981u2.f85141a = objM6224f;
                    c24981u2.f85142b = r11;
                    c24981u2.f85143c = r11;
                    c24981u2.f85146f = 3;
                    objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24981u2);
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
                        if (!"POST".equals(str7) && Looper.myLooper() == Looper.getMainLooper()) {
                            c25009d1.getClass();
                            C25009d1 c25009d5 = C25009d1.f85258a;
                            C7858c c7858c2 = C4087Y.f13770a;
                            ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                            C25012e1 c25012e2 = new C25012e1(c19575d, r10);
                            c24981u2.f85141a = th;
                            c24981u2.f85142b = r10;
                            c24981u2.f85143c = r10;
                            c24981u2.f85146f = 4;
                            objM6224f2 = C4101g.m6224f(executorC7857b2, c25012e2, c24981u2);
                        } else if (c19575d != null) {
                            c19575d.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    c19575d = c19575d2;
                    r10 = 0;
                    if (!"POST".equals(str7)) {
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
                    th = (Throwable) c24981u2.f85141a;
                    C8541r.m11034b(objM6224f2);
                    throw th;
                }
                objM6224f = c24981u2.f85141a;
                C8541r.m11034b(objM6224f2);
            }
            return objM6224f;
        }
        String str8 = (String) c24981u2.f85143c;
        String str9 = c24981u2.f85142b;
        C25009d1 c25009d6 = (C25009d1) c24981u2.f85141a;
        C8541r.m11034b(objM6224f2);
        str6 = str9;
        c25009d1 = c25009d6;
        r10 = 0;
        str5 = str8;
        c19575d = (C19575D) objM6224f2;
        if (c19575d != null) {
            try {
                num = new Integer(c19575d.f62885d);
            } catch (Exception e11) {
                e = e11;
                str7 = str6;
                r10 = r10;
                c25009d1.getClass();
                C25009d1 c25009d7 = C25009d1.f85258a;
                e.getMessage();
                throw e;
            } catch (Throwable th4) {
                th = th4;
                str7 = str6;
                if (!"POST".equals(str7)) {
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
        C24978T1 c24978t1 = new C24978T1(c19575d, str5, num, r10);
        c24981u2.f85141a = c25009d1;
        c24981u2.f85142b = str6;
        c24981u2.f85143c = c19575d;
        c24981u2.f85146f = 2;
        objM6224f = C4101g.m6224f(executorC7857b3, c24978t1, c24981u2);
        if (objM6224f != enumC18475a) {
            str7 = str6;
            r11 = r10;
            if ("POST".equals(str7)) {
            }
            if (c19575d != null) {
                c19575d.close();
            }
            return objM6224f;
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x016f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0187  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0167, code lost:
    
        if (r3 == r4) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01ab, code lost:
    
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
    @Override // p972y9.InterfaceC25348n
    /* JADX INFO: renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo31157n(Long l, String str, String str2, String str3, List list, AbstractC18775c abstractC18775c) throws Throwable {
        C24987W1 c24987w1;
        String str4;
        String str5;
        ?? r10;
        C25009d1 c25009d1;
        C19575D c19575d;
        String str6;
        ?? num;
        Object objM6224f;
        ?? r11;
        if (abstractC18775c instanceof C24987W1) {
            c24987w1 = (C24987W1) abstractC18775c;
            int i10 = c24987w1.f85173f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c24987w1.f85173f = i10 - Integer.MIN_VALUE;
            } else {
                c24987w1 = new C24987W1(this, abstractC18775c);
            }
        } else {
            c24987w1 = new C24987W1(this, abstractC18775c);
        }
        C24987W1 c24987w2 = c24987w1;
        Object objM6224f2 = c24987w2.f85171d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c24987w2.f85173f;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f2);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM2297c = C1364j.m2297c("{\"data\":[", C10083v.m14454j0(list, ",", null, null, new C1466o(11), 30), "]}");
            Pattern pattern = C19602w.f63065e;
            C19573B c19573bM25972b = AbstractC19574C.a.m25972b(strM2297c, C19602w.a.m26063b(str3));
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
            c24987w2.f85168a = c25009d2;
            c24987w2.f85169b = "PUT";
            str4 = "PUT /v1/me/social/profile/shared-playlists";
            c24987w2.f85170c = "PUT /v1/me/social/profile/shared-playlists";
            c24987w2.f85173f = 1;
            str5 = "PUT";
            r10 = 0;
            Object objM31386a = this.f85210a.m31386a("/v1/me/social/profile/shared-playlists", str5, false, linkedHashMap, null, c19573bM25972b, c24987w2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f2 = objM31386a;
            }
            return enumC18475a;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                C19575D c19575d2 = (C19575D) c24987w2.f85170c;
                str6 = c24987w2.f85169b;
                c25009d1 = (C25009d1) c24987w2.f85168a;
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
                    c24987w2.f85168a = objM6224f;
                    c24987w2.f85169b = r11;
                    c24987w2.f85170c = r11;
                    c24987w2.f85173f = 3;
                    objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c24987w2);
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
                            c24987w2.f85168a = th;
                            c24987w2.f85169b = r10;
                            c24987w2.f85170c = r10;
                            c24987w2.f85173f = 4;
                            objM6224f2 = C4101g.m6224f(executorC7857b2, c25012e2, c24987w2);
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
                if (i11 != 3) {
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = (Throwable) c24987w2.f85168a;
                    C8541r.m11034b(objM6224f2);
                    throw th;
                }
                objM6224f = c24987w2.f85168a;
                C8541r.m11034b(objM6224f2);
            }
            return objM6224f;
        }
        String str7 = (String) c24987w2.f85170c;
        String str8 = c24987w2.f85169b;
        C25009d1 c25009d6 = (C25009d1) c24987w2.f85168a;
        C8541r.m11034b(objM6224f2);
        str5 = str8;
        c25009d1 = c25009d6;
        r10 = 0;
        str4 = str7;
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
        C24984V1 c24984v1 = new C24984V1(c19575d, str4, num, r10);
        c24987w2.f85168a = c25009d1;
        c24987w2.f85169b = str5;
        c24987w2.f85170c = c19575d;
        c24987w2.f85173f = 2;
        objM6224f = C4101g.m6224f(executorC7857b3, c24984v1, c24987w2);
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
}
