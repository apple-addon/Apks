package p237L3;

import ai.C8541r;
import android.os.Looper;
import bi.C10083v;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.google.android.gms.internal.cast.C16771i0;
import dj.C18164c;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.LinkedHashMap;
import p000A.C0001b;
import p106Ei.InterfaceC1138e;
import p106Ei.InterfaceC1144h;
import p118F9.C1364j;
import p149Gj.C1708A;
import p231Ki.C3375t;
import p271Mi.EnumC3767c;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p354Qi.C4818h;
import p375Ri.C5439C;
import p375Ri.C5483z;
import p435Ui.EnumC6839B;
import p435Ui.InterfaceC6846g;
import p452Ve.C7202l;
import p452Ve.InterfaceC7196f;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p721jk.C19575D;
import p782nj.InterfaceC20897l;
import p950x9.C25009d1;
import p950x9.C25012e1;
import p950x9.C25063v1;
import p950x9.C25066w1;
import p972y9.C25345k;

/* JADX INFO: renamed from: L3.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3457p implements InterfaceC7196f {

    /* JADX INFO: renamed from: a */
    public Object f11688a;

    public /* synthetic */ C3457p(Object obj) {
        this.f11688a = obj;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC1138e m5387a(InterfaceC6846g interfaceC6846g) {
        C18164c c18164cMo5245c = interfaceC6846g.mo5245c();
        if (c18164cMo5245c == null || EnumC6839B.SOURCE != null) {
            C3375t c3375tMo5249k = interfaceC6846g.mo5249k();
            if (c3375tMo5249k != null) {
                InterfaceC1138e interfaceC1138eM5387a = m5387a(c3375tMo5249k);
                InterfaceC20897l interfaceC20897lMo1869S = interfaceC1138eM5387a != null ? interfaceC1138eM5387a.mo1869S() : null;
                InterfaceC1144h interfaceC1144hMo8065g = interfaceC20897lMo1869S != null ? interfaceC20897lMo1869S.mo8065g(interfaceC6846g.getName(), EnumC3767c.FROM_JAVA_LOADER) : null;
                if (interfaceC1144hMo8065g instanceof InterfaceC1138e) {
                    return (InterfaceC1138e) interfaceC1144hMo8065g;
                }
            } else if (c18164cMo5245c != null) {
                C5483z c5483z = (C5483z) C10083v.m14448d0(((C4818h) this.f11688a).mo1824b(c18164cMo5245c.m24169b()));
                if (c5483z != null) {
                    C5439C c5439c = c5483z.f18692l.f18618d;
                    c5439c.getClass();
                    return c5439c.m8072v(interfaceC6846g.getName(), interfaceC6846g);
                }
            }
        }
        return null;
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
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m5388b(Long l, String str, String str2, String str3, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C25066w1 c25066w1;
        String str4;
        String str5;
        int i10;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C25066w1) {
            c25066w1 = (C25066w1) abstractC18775c;
            int i11 = c25066w1.f85503f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c25066w1.f85503f = i11 - Integer.MIN_VALUE;
            } else {
                c25066w1 = new C25066w1(this, abstractC18775c);
            }
        } else {
            c25066w1 = new C25066w1(this, abstractC18775c);
        }
        C25066w1 c25066w2 = c25066w1;
        Object objM6224f = c25066w2.f85501d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c25066w2.f85503f;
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
            c25066w2.f85498a = c25009d2;
            c25066w2.f85499b = "GET";
            c25066w2.f85500c = strM5e;
            c25066w2.f85503f = 1;
            str4 = "GET";
            str5 = strM5e;
            i10 = 2;
            Object objM31386a = ((C25345k) this.f11688a).m31386a(strM2297c, str4, false, linkedHashMap2, linkedHashMap, null, c25066w2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                c19575d = (C19575D) c25066w2.f85500c;
                String str6 = c25066w2.f85499b;
                c25009d1 = (C25009d1) c25066w2.f85498a;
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
                    c25066w2.f85498a = objM6224f;
                    c25066w2.f85499b = num2;
                    c25066w2.f85500c = num2;
                    c25066w2.f85503f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25066w2);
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
                            c25066w2.f85498a = th;
                            c25066w2.f85499b = r10;
                            c25066w2.f85500c = r10;
                            c25066w2.f85503f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c25066w2);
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
                th = (Throwable) c25066w2.f85498a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c25066w2.f85498a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str7 = (String) c25066w2.f85500c;
        String str8 = c25066w2.f85499b;
        C25009d1 c25009d6 = (C25009d1) c25066w2.f85498a;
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
        C25063v1 c25063v1 = new C25063v1(c19575d2, str5, num, num2);
        c25066w2.f85498a = c25009d1;
        c25066w2.f85499b = str4;
        c25066w2.f85500c = c19575d2;
        c25066w2.f85503f = i10;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c25063v1, c25066w2);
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

    @Override // p452Ve.InterfaceC7196f
    public /* synthetic */ void onFailure(Exception exc) {
        C16771i0.f54596d.m24857b("get checkbox consent failed", new Object[0]);
        ((C7202l) this.f11688a).m9688d(Boolean.FALSE);
    }
}
