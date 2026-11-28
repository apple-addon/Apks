package com.google.android.gms.internal.cast;

import ai.C8541r;
import android.os.Looper;
import android.os.Parcel;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.google.android.gms.common.api.Status;
import fi.EnumC18475a;
import ge.C18732b;
import gi.AbstractC18775c;
import java.util.LinkedHashMap;
import p000A.C0001b;
import p149Gj.C1708A;
import p206Je.C2886V;
import p206Je.C2888X;
import p206Je.C2905p;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p452Ve.C7202l;
import p452Ve.InterfaceC7197g;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p582ce.C10312e;
import p721jk.C19575D;
import p750le.InterfaceC20374n;
import p950x9.C25009d1;
import p950x9.C25012e1;
import p950x9.C25057t1;
import p950x9.C25060u1;
import p972y9.C25345k;
import p997ze.C25888j;
import ye.BinderC25396b;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.g0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C16753g0 implements InterfaceC7197g, InterfaceC20374n {

    /* JADX INFO: renamed from: a */
    public final Object f54575a;

    public /* synthetic */ C16753g0(Object obj) {
        this.f54575a = obj;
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
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object m20551a(Long l, String str, String str2, String str3, LinkedHashMap linkedHashMap, AbstractC18775c abstractC18775c) throws Throwable {
        C25060u1 c25060u1;
        String str4;
        String str5;
        int i10;
        C25009d1 c25009d1;
        Integer num;
        C19575D c19575d;
        ?? r10;
        Object obj;
        if (abstractC18775c instanceof C25060u1) {
            c25060u1 = (C25060u1) abstractC18775c;
            int i11 = c25060u1.f85476f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c25060u1.f85476f = i11 - Integer.MIN_VALUE;
            } else {
                c25060u1 = new C25060u1(this, abstractC18775c);
            }
        } else {
            c25060u1 = new C25060u1(this, abstractC18775c);
        }
        C25060u1 c25060u2 = c25060u1;
        Object objM6224f = c25060u2.f85474d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c25060u2.f85476f;
        Integer num2 = null;
        if (i12 == 0) {
            C8541r.m11034b(objM6224f);
            C25009d1 c25009d2 = C25009d1.f85258a;
            String strM5e = C0001b.m5e("/v1/recommendations/", str3);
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
            c25060u2.f85471a = c25009d2;
            c25060u2.f85472b = "GET";
            c25060u2.f85473c = strM5e2;
            c25060u2.f85476f = 1;
            str4 = "GET";
            str5 = strM5e2;
            i10 = 2;
            Object objM31386a = ((C25345k) this.f54575a).m31386a(strM5e, str4, false, linkedHashMap2, linkedHashMap, null, c25060u2);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d2;
                objM6224f = objM31386a;
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                c19575d = (C19575D) c25060u2.f85473c;
                String str6 = c25060u2.f85472b;
                c25009d1 = (C25009d1) c25060u2.f85471a;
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
                    c25060u2.f85471a = objM6224f;
                    c25060u2.f85472b = num2;
                    c25060u2.f85473c = num2;
                    c25060u2.f85476f = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c25012e1, c25060u2);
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
                            c25060u2.f85471a = th;
                            c25060u2.f85472b = r10;
                            c25060u2.f85473c = r10;
                            c25060u2.f85476f = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c25012e2, c25060u2);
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
                th = (Throwable) c25060u2.f85471a;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c25060u2.f85471a;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        String str7 = (String) c25060u2.f85473c;
        String str8 = c25060u2.f85472b;
        C25009d1 c25009d6 = (C25009d1) c25060u2.f85471a;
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
        C25057t1 c25057t1 = new C25057t1(c19575d2, str5, num, num2);
        c25060u2.f85471a = c25009d1;
        c25060u2.f85472b = str4;
        c25060u2.f85473c = c19575d2;
        c25060u2.f85476f = i10;
        Object objM6224f3 = C4101g.m6224f(executorC7857b3, c25057t1, c25060u2);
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p750le.InterfaceC20374n
    public void accept(Object obj, Object obj2) {
        BinderC25396b binderC25396b = new BinderC25396b((C7202l) obj2);
        C2888X c2888x = (C2888X) ((C2886V) obj).m27411z();
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(c2888x.f9462g);
        int i10 = C2905p.f9473a;
        parcelObtain.writeStrongBinder(binderC25396b);
        C25888j c25888j = (C25888j) this.f54575a;
        parcelObtain.writeInt(1);
        c25888j.writeToParcel(parcelObtain, 0);
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            c2888x.f9461f.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain.recycle();
            parcelObtain2.recycle();
        }
    }

    @Override // p452Ve.InterfaceC7197g
    public void onSuccess(Object obj) {
        C18732b c18732b = C10312e.f37838n;
        ((C16735e0) this.f54575a).m20344a(new Status(0, null, null, null));
    }
}
