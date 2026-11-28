package p170I;

import ai.C8541r;
import android.os.Looper;
import bi.C10056H;
import com.apple.android.music.foothill.impl.C12381c;
import com.apple.mediaservices.amskit.fairplay.IFairPlayCoreProvider;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import mk.C20711d;
import p000A.C0001b;
import p149Gj.C1708A;
import p268Mf.C3724d;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p372Rf.InterfaceC5418q;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p721jk.C19575D;
import p732k9.C19862c;
import p732k9.C19863d;
import p732k9.C19864e;
import p732k9.C19865f;
import p732k9.C19866g;
import p732k9.C19867h;
import p732k9.C19868i;
import p732k9.C19869j;
import p783nk.C20919k;
import p950x9.C25009d1;
import p950x9.C25012e1;
import p972y9.C25345k;

/* JADX INFO: renamed from: I.k1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2124k1 implements InterfaceC2149t, InterfaceC5418q, IFairPlayCoreProvider {

    /* JADX INFO: renamed from: a */
    public final Object f6857a;

    public /* synthetic */ C2124k1(Object obj) {
        this.f6857a = obj;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0119  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0150, code lost:
    
        if (r1 == r2) goto L65;
     */
    /* JADX WARN: Type inference failed for: r3v0, types: [int, jk.D] */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Object] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m3500a(AbstractC18775c abstractC18775c, String str, Map map) throws Throwable {
        C19863d c19863d;
        String str2;
        String str3;
        C25009d1 c25009d1;
        C19575D c19575d;
        Object obj;
        int i10;
        ?? r10;
        if (!(abstractC18775c instanceof C19863d) || (r10 = (i10 = (c19863d = (C19863d) abstractC18775c).f64215f) & Integer.MIN_VALUE) == 0) {
            c19863d = new C19863d(this, abstractC18775c);
        } else {
            c19863d.f64215f = i10 - Integer.MIN_VALUE;
        }
        C19863d c19863d2 = c19863d;
        Object objM6224f = c19863d2.f64213d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r11 = c19863d2.f64215f;
        try {
            try {
                if (r11 == 0) {
                    C8541r.m11034b(objM6224f);
                    C25009d1 c25009d2 = C25009d1.f85258a;
                    String strM5e = C0001b.m5e("Bearer ", str);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (strM5e != null && !C1708A.m2860Q(strM5e)) {
                        linkedHashMap.put("Authorization", strM5e);
                    }
                    c25009d2.getClass();
                    c19863d2.f64210a = c25009d2;
                    c19863d2.f64211b = "GET";
                    c19863d2.f64212c = "GET /v1/token";
                    c19863d2.f64215f = 1;
                    str2 = "GET /v1/token";
                    Object objM31386a = ((C25345k) this.f6857a).m31386a("/v1/token", "GET", false, linkedHashMap, map, null, c19863d2);
                    if (objM31386a != enumC18475a) {
                        str3 = "GET";
                        c25009d1 = c25009d2;
                        objM6224f = objM31386a;
                    }
                    return enumC18475a;
                }
                if (r11 == 1) {
                    str2 = (String) c19863d2.f64212c;
                    String str4 = c19863d2.f64211b;
                    C25009d1 c25009d3 = (C25009d1) c19863d2.f64210a;
                    C8541r.m11034b(objM6224f);
                    c25009d1 = c25009d3;
                    str3 = str4;
                } else {
                    if (r11 == 2) {
                        c19575d = (C19575D) c19863d2.f64212c;
                        str3 = c19863d2.f64211b;
                        c25009d1 = (C25009d1) c19863d2.f64210a;
                        C8541r.m11034b(objM6224f);
                        if ("POST".equals(str3) || Looper.myLooper() != Looper.getMainLooper()) {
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
                        c19863d2.f64210a = objM6224f;
                        c19863d2.f64211b = null;
                        c19863d2.f64212c = null;
                        c19863d2.f64215f = 3;
                        Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c19863d2);
                        if (objM6224f2 != enumC18475a) {
                            Object obj2 = objM6224f;
                            objM6224f = objM6224f2;
                            obj = obj2;
                        }
                        return enumC18475a;
                    }
                    if (r11 != 3) {
                        if (r11 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th = (Throwable) c19863d2.f64210a;
                        C8541r.m11034b(objM6224f);
                        throw th;
                    }
                    obj = c19863d2.f64210a;
                    C8541r.m11034b(objM6224f);
                }
                return obj;
                c19575d = (C19575D) objM6224f;
                Integer num = c19575d != null ? new Integer(c19575d.f62885d) : null;
                C7858c c7858c2 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                C19862c c19862c = new C19862c(c19575d, str2, num, null);
                c19863d2.f64210a = c25009d1;
                c19863d2.f64211b = str3;
                c19863d2.f64212c = c19575d;
                c19863d2.f64215f = 2;
                objM6224f = C4101g.m6224f(executorC7857b2, c19862c, c19863d2);
                if (objM6224f != enumC18475a) {
                    if ("POST".equals(str3)) {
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
            if ("POST".equals(1) && Looper.myLooper() == Looper.getMainLooper()) {
                r10.getClass();
                C25009d1 c25009d6 = C25009d1.f85258a;
                C7858c c7858c3 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b3 = ExecutorC7857b.f26834b;
                C25012e1 c25012e2 = new C25012e1(r11, null);
                c19863d2.f64210a = th;
                c19863d2.f64211b = null;
                c19863d2.f64212c = null;
                c19863d2.f64215f = 4;
                objM6224f = C4101g.m6224f(executorC7857b3, c25012e2, c19863d2);
            } else if (r11 != 0) {
                r11.close();
            }
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x013b  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0172, code lost:
    
        if (r1 == r2) goto L65;
     */
    /* JADX WARN: Type inference failed for: r3v0, types: [int, jk.D] */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.lang.Object] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m3501b(AbstractC18775c abstractC18775c, String str, String str2, Map map) throws Throwable {
        C19865f c19865f;
        String str3;
        String str4;
        C25009d1 c25009d1;
        C19575D c19575d;
        Object obj;
        int i10;
        ?? r10;
        if (!(abstractC18775c instanceof C19865f) || (r10 = (i10 = (c19865f = (C19865f) abstractC18775c).f64224f) & Integer.MIN_VALUE) == 0) {
            c19865f = new C19865f(this, abstractC18775c);
        } else {
            c19865f.f64224f = i10 - Integer.MIN_VALUE;
        }
        C19865f c19865f2 = c19865f;
        Object objM6224f = c19865f2.f64222d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r11 = c19865f2.f64224f;
        try {
            try {
                if (r11 == 0) {
                    C8541r.m11034b(objM6224f);
                    Map mapM14328w = C10056H.m14328w(C10056H.m14328w(map, new Pair("locations", str2)), new Pair("lang", Locale.getDefault().toLanguageTag()));
                    C25009d1 c25009d2 = C25009d1.f85258a;
                    String strM5e = C0001b.m5e("Bearer ", str);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (strM5e != null && !C1708A.m2860Q(strM5e)) {
                        linkedHashMap.put("Authorization", strM5e);
                    }
                    c25009d2.getClass();
                    c19865f2.f64219a = c25009d2;
                    c19865f2.f64220b = "GET";
                    c19865f2.f64221c = "GET /v1/bulkReverseGeocode";
                    c19865f2.f64224f = 1;
                    str3 = "GET /v1/bulkReverseGeocode";
                    Object objM31386a = ((C25345k) this.f6857a).m31386a("/v1/bulkReverseGeocode", "GET", false, linkedHashMap, mapM14328w, null, c19865f2);
                    if (objM31386a != enumC18475a) {
                        str4 = "GET";
                        c25009d1 = c25009d2;
                        objM6224f = objM31386a;
                    }
                    return enumC18475a;
                }
                if (r11 == 1) {
                    str3 = (String) c19865f2.f64221c;
                    String str5 = c19865f2.f64220b;
                    C25009d1 c25009d3 = (C25009d1) c19865f2.f64219a;
                    C8541r.m11034b(objM6224f);
                    c25009d1 = c25009d3;
                    str4 = str5;
                } else {
                    if (r11 == 2) {
                        c19575d = (C19575D) c19865f2.f64221c;
                        str4 = c19865f2.f64220b;
                        c25009d1 = (C25009d1) c19865f2.f64219a;
                        C8541r.m11034b(objM6224f);
                        if ("POST".equals(str4) || Looper.myLooper() != Looper.getMainLooper()) {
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
                        c19865f2.f64219a = objM6224f;
                        c19865f2.f64220b = null;
                        c19865f2.f64221c = null;
                        c19865f2.f64224f = 3;
                        Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c19865f2);
                        if (objM6224f2 != enumC18475a) {
                            Object obj2 = objM6224f;
                            objM6224f = objM6224f2;
                            obj = obj2;
                        }
                        return enumC18475a;
                    }
                    if (r11 != 3) {
                        if (r11 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th = (Throwable) c19865f2.f64219a;
                        C8541r.m11034b(objM6224f);
                        throw th;
                    }
                    obj = c19865f2.f64219a;
                    C8541r.m11034b(objM6224f);
                }
                return obj;
                c19575d = (C19575D) objM6224f;
                Integer num = c19575d != null ? new Integer(c19575d.f62885d) : null;
                C7858c c7858c2 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                C19864e c19864e = new C19864e(c19575d, str3, num, null);
                c19865f2.f64219a = c25009d1;
                c19865f2.f64220b = str4;
                c19865f2.f64221c = c19575d;
                c19865f2.f64224f = 2;
                objM6224f = C4101g.m6224f(executorC7857b2, c19864e, c19865f2);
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
                C25009d1 c25009d5 = C25009d1.f85258a;
                e10.getMessage();
                throw e10;
            }
        } catch (Throwable th2) {
            th = th2;
            if ("POST".equals(1) && Looper.myLooper() == Looper.getMainLooper()) {
                r10.getClass();
                C25009d1 c25009d6 = C25009d1.f85258a;
                C7858c c7858c3 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b3 = ExecutorC7857b.f26834b;
                C25012e1 c25012e2 = new C25012e1(r11, null);
                c19865f2.f64219a = th;
                c19865f2.f64220b = null;
                c19865f2.f64221c = null;
                c19865f2.f64224f = 4;
                objM6224f = C4101g.m6224f(executorC7857b3, c25012e2, c19865f2);
            } else if (r11 != 0) {
                r11.close();
            }
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x013b  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0172, code lost:
    
        if (r1 == r2) goto L65;
     */
    /* JADX WARN: Type inference failed for: r3v0, types: [int, jk.D] */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.lang.Object] */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m3502c(AbstractC18775c abstractC18775c, String str, String str2, Map map) throws Throwable {
        C19867h c19867h;
        String str3;
        String str4;
        C25009d1 c25009d1;
        C19575D c19575d;
        Object obj;
        int i10;
        ?? r10;
        if (!(abstractC18775c instanceof C19867h) || (r10 = (i10 = (c19867h = (C19867h) abstractC18775c).f64233f) & Integer.MIN_VALUE) == 0) {
            c19867h = new C19867h(this, abstractC18775c);
        } else {
            c19867h.f64233f = i10 - Integer.MIN_VALUE;
        }
        C19867h c19867h2 = c19867h;
        Object objM6224f = c19867h2.f64231d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r11 = c19867h2.f64233f;
        try {
            try {
                if (r11 == 0) {
                    C8541r.m11034b(objM6224f);
                    Map mapM14328w = C10056H.m14328w(C10056H.m14328w(map, new Pair("loc", str2)), new Pair("lang", Locale.getDefault().toLanguageTag()));
                    C25009d1 c25009d2 = C25009d1.f85258a;
                    String strM5e = C0001b.m5e("Bearer ", str);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (strM5e != null && !C1708A.m2860Q(strM5e)) {
                        linkedHashMap.put("Authorization", strM5e);
                    }
                    c25009d2.getClass();
                    c19867h2.f64228a = c25009d2;
                    c19867h2.f64229b = "GET";
                    c19867h2.f64230c = "GET /v1/reverseGeocode";
                    c19867h2.f64233f = 1;
                    str3 = "GET /v1/reverseGeocode";
                    Object objM31386a = ((C25345k) this.f6857a).m31386a("/v1/reverseGeocode", "GET", false, linkedHashMap, mapM14328w, null, c19867h2);
                    if (objM31386a != enumC18475a) {
                        str4 = "GET";
                        c25009d1 = c25009d2;
                        objM6224f = objM31386a;
                    }
                    return enumC18475a;
                }
                if (r11 == 1) {
                    str3 = (String) c19867h2.f64230c;
                    String str5 = c19867h2.f64229b;
                    C25009d1 c25009d3 = (C25009d1) c19867h2.f64228a;
                    C8541r.m11034b(objM6224f);
                    c25009d1 = c25009d3;
                    str4 = str5;
                } else {
                    if (r11 == 2) {
                        c19575d = (C19575D) c19867h2.f64230c;
                        str4 = c19867h2.f64229b;
                        c25009d1 = (C25009d1) c19867h2.f64228a;
                        C8541r.m11034b(objM6224f);
                        if ("POST".equals(str4) || Looper.myLooper() != Looper.getMainLooper()) {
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
                        c19867h2.f64228a = objM6224f;
                        c19867h2.f64229b = null;
                        c19867h2.f64230c = null;
                        c19867h2.f64233f = 3;
                        Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c19867h2);
                        if (objM6224f2 != enumC18475a) {
                            Object obj2 = objM6224f;
                            objM6224f = objM6224f2;
                            obj = obj2;
                        }
                        return enumC18475a;
                    }
                    if (r11 != 3) {
                        if (r11 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th = (Throwable) c19867h2.f64228a;
                        C8541r.m11034b(objM6224f);
                        throw th;
                    }
                    obj = c19867h2.f64228a;
                    C8541r.m11034b(objM6224f);
                }
                return obj;
                c19575d = (C19575D) objM6224f;
                Integer num = c19575d != null ? new Integer(c19575d.f62885d) : null;
                C7858c c7858c2 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                C19866g c19866g = new C19866g(c19575d, str3, num, null);
                c19867h2.f64228a = c25009d1;
                c19867h2.f64229b = str4;
                c19867h2.f64230c = c19575d;
                c19867h2.f64233f = 2;
                objM6224f = C4101g.m6224f(executorC7857b2, c19866g, c19867h2);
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
                C25009d1 c25009d5 = C25009d1.f85258a;
                e10.getMessage();
                throw e10;
            }
        } catch (Throwable th2) {
            th = th2;
            if ("POST".equals(1) && Looper.myLooper() == Looper.getMainLooper()) {
                r10.getClass();
                C25009d1 c25009d6 = C25009d1.f85258a;
                C7858c c7858c3 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b3 = ExecutorC7857b.f26834b;
                C25012e1 c25012e2 = new C25012e1(r11, null);
                c19867h2.f64228a = th;
                c19867h2.f64229b = null;
                c19867h2.f64230c = null;
                c19867h2.f64233f = 4;
                objM6224f = C4101g.m6224f(executorC7857b3, c25012e2, c19867h2);
            } else if (r11 != 0) {
                r11.close();
            }
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x013b  */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0172, code lost:
    
        if (r1 == r2) goto L65;
     */
    /* JADX WARN: Type inference failed for: r3v0, types: [int, jk.D] */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.lang.Object] */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m3503d(AbstractC18775c abstractC18775c, String str, String str2, Map map) throws Throwable {
        C19869j c19869j;
        String str3;
        String str4;
        C25009d1 c25009d1;
        C19575D c19575d;
        Object obj;
        int i10;
        ?? r10;
        if (!(abstractC18775c instanceof C19869j) || (r10 = (i10 = (c19869j = (C19869j) abstractC18775c).f64242f) & Integer.MIN_VALUE) == 0) {
            c19869j = new C19869j(this, abstractC18775c);
        } else {
            c19869j.f64242f = i10 - Integer.MIN_VALUE;
        }
        C19869j c19869j2 = c19869j;
        Object objM6224f = c19869j2.f64240d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        ?? r11 = c19869j2.f64242f;
        try {
            try {
                if (r11 == 0) {
                    C8541r.m11034b(objM6224f);
                    Map mapM14328w = C10056H.m14328w(C10056H.m14328w(map, new Pair("q", str2)), new Pair("lang", Locale.getDefault().toLanguageTag()));
                    C25009d1 c25009d2 = C25009d1.f85258a;
                    String strM5e = C0001b.m5e("Bearer ", str);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (strM5e != null && !C1708A.m2860Q(strM5e)) {
                        linkedHashMap.put("Authorization", strM5e);
                    }
                    c25009d2.getClass();
                    c19869j2.f64237a = c25009d2;
                    c19869j2.f64238b = "GET";
                    c19869j2.f64239c = "GET /v1/searchAutocomplete";
                    c19869j2.f64242f = 1;
                    str3 = "GET /v1/searchAutocomplete";
                    Object objM31386a = ((C25345k) this.f6857a).m31386a("/v1/searchAutocomplete", "GET", false, linkedHashMap, mapM14328w, null, c19869j2);
                    if (objM31386a != enumC18475a) {
                        str4 = "GET";
                        c25009d1 = c25009d2;
                        objM6224f = objM31386a;
                    }
                    return enumC18475a;
                }
                if (r11 == 1) {
                    str3 = (String) c19869j2.f64239c;
                    String str5 = c19869j2.f64238b;
                    C25009d1 c25009d3 = (C25009d1) c19869j2.f64237a;
                    C8541r.m11034b(objM6224f);
                    c25009d1 = c25009d3;
                    str4 = str5;
                } else {
                    if (r11 == 2) {
                        c19575d = (C19575D) c19869j2.f64239c;
                        str4 = c19869j2.f64238b;
                        c25009d1 = (C25009d1) c19869j2.f64237a;
                        C8541r.m11034b(objM6224f);
                        if ("POST".equals(str4) || Looper.myLooper() != Looper.getMainLooper()) {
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
                        c19869j2.f64237a = objM6224f;
                        c19869j2.f64238b = null;
                        c19869j2.f64239c = null;
                        c19869j2.f64242f = 3;
                        Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c19869j2);
                        if (objM6224f2 != enumC18475a) {
                            Object obj2 = objM6224f;
                            objM6224f = objM6224f2;
                            obj = obj2;
                        }
                        return enumC18475a;
                    }
                    if (r11 != 3) {
                        if (r11 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th = (Throwable) c19869j2.f64237a;
                        C8541r.m11034b(objM6224f);
                        throw th;
                    }
                    obj = c19869j2.f64237a;
                    C8541r.m11034b(objM6224f);
                }
                return obj;
                c19575d = (C19575D) objM6224f;
                Integer num = c19575d != null ? new Integer(c19575d.f62885d) : null;
                C7858c c7858c2 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                C19868i c19868i = new C19868i(c19575d, str3, num, null);
                c19869j2.f64237a = c25009d1;
                c19869j2.f64238b = str4;
                c19869j2.f64239c = c19575d;
                c19869j2.f64242f = 2;
                objM6224f = C4101g.m6224f(executorC7857b2, c19868i, c19869j2);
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
                C25009d1 c25009d5 = C25009d1.f85258a;
                e10.getMessage();
                throw e10;
            }
        } catch (Throwable th2) {
            th = th2;
            if ("POST".equals(1) && Looper.myLooper() == Looper.getMainLooper()) {
                r10.getClass();
                C25009d1 c25009d6 = C25009d1.f85258a;
                C7858c c7858c3 = C4087Y.f13770a;
                ExecutorC7857b executorC7857b3 = ExecutorC7857b.f26834b;
                C25012e1 c25012e2 = new C25012e1(r11, null);
                c19869j2.f64237a = th;
                c19869j2.f64238b = null;
                c19869j2.f64239c = null;
                c19869j2.f64242f = 4;
                objM6224f = C4101g.m6224f(executorC7857b3, c25012e2, c19869j2);
            } else if (r11 != 0) {
                r11.close();
            }
        }
        return enumC18475a;
    }

    @Override // p170I.InterfaceC2149t
    public InterfaceC2051F get(int i10) {
        return ((C2057I[]) this.f6857a)[i10];
    }

    @Override // com.apple.mediaservices.amskit.fairplay.IFairPlayCoreProvider
    public int getDeviceType() {
        return ((C12381c) this.f6857a).m16343a();
    }

    @Override // p372Rf.InterfaceC5420s
    /* JADX INFO: renamed from: o */
    public Object mo1280o() {
        return new C3724d();
    }

    public C2124k1(int i10, TimeUnit timeUnit) {
        C19981l.m26525g(timeUnit, "timeUnit");
        this.f6857a = new C20919k(C20711d.f67291h, i10, timeUnit);
    }

    public C2124k1(float f10, float f11, AbstractC2146s abstractC2146s) {
        int iMo3515b = abstractC2146s.mo3515b();
        C2057I[] c2057iArr = new C2057I[iMo3515b];
        for (int i10 = 0; i10 < iMo3515b; i10++) {
            c2057iArr[i10] = new C2057I(f10, f11, abstractC2146s.mo3514a(i10));
        }
        this.f6857a = c2057iArr;
    }
}
