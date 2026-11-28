package com.apple.android.music.commerce.billing.network;

import ai.C8541r;
import android.os.Looper;
import com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse;
import com.apple.android.music.figarometrics.events.CarPlaybackEvent;
import com.apple.android.music.storeapi.model.BagConfig;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p150H.C1787a;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p721jk.C19575D;
import p721jk.C19596q;
import p721jk.C19600u;
import p950x9.C25009d1;
import p972y9.C25345k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J6\u0010\f\u001a\u00020\u000b2\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u000f"}, m26487d2 = {"Lcom/apple/android/music/commerce/billing/network/ITunesOkHttpApiImpl;", "Lcom/apple/android/music/commerce/billing/network/ITunesRetrofitApi;", "Ly9/k;", "okHttpService", "<init>", "(Ly9/k;)V", "", "", "headerParams", CarPlaybackEvent.CLIENT_ID, "scope", "Lcom/apple/android/music/commerce/billing/model/ITunesAuthBaseResponse;", "getBabyToken", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ly9/k;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ITunesOkHttpApiImpl implements ITunesRetrofitApi {
    public static final int $stable = 8;
    private final C25345k okHttpService;

    /* JADX INFO: renamed from: com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl$getBabyToken$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.android.music.commerce.billing.network.ITunesOkHttpApiImpl", m24904f = "ITunesOkHttpApiImpl.kt", m24905l = {60, 75, 78, 78}, m24906m = "getBabyToken")
    public static final class C112851 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C112851(Continuation<? super C112851> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ITunesOkHttpApiImpl.this.getBabyToken(null, null, null, this);
        }
    }

    public ITunesOkHttpApiImpl(C25345k okHttpService) {
        C19981l.m26525g(okHttpService, "okHttpService");
        this.okHttpService = okHttpService;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x019b  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:88:0x01df  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01d7, code lost:
    
        if (r3 == r4) goto L85;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.apple.android.music.commerce.billing.network.ITunesRetrofitApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getBabyToken(Map<String, String> map, String value, String value2, Continuation<? super ITunesAuthBaseResponse> continuation) throws Throwable {
        C112851 c112851;
        String directAuthorizationCodeUrl;
        String strConcat;
        Continuation continuation2;
        int i10;
        Object objM31386a;
        C25009d1 c25009d1;
        String str;
        String str2;
        C19575D c19575d;
        C25009d1 c25009d2;
        Integer num;
        String str3;
        Object obj;
        if (continuation instanceof C112851) {
            c112851 = (C112851) continuation;
            int i11 = c112851.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c112851.label = i11 - Integer.MIN_VALUE;
            } else {
                c112851 = new C112851(continuation);
            }
        } else {
            c112851 = new C112851(continuation);
        }
        C112851 c112852 = c112851;
        Object objM6224f = c112852.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c112852.label;
        if (i12 == 0) {
            C8541r.m11034b(objM6224f);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            C19981l.m26525g(value, "value");
            arrayList.add(C19600u.b.m26051a(0, 0, 91, "client_id", " \"':;<=>@[]^`{}|/\\?#&!$(),~"));
            arrayList2.add(C19600u.b.m26051a(0, 0, 91, value, " \"':;<=>@[]^`{}|/\\?#&!$(),~"));
            C19981l.m26525g(value2, "value");
            arrayList.add(C19600u.b.m26051a(0, 0, 91, "scope", " \"':;<=>@[]^`{}|/\\?#&!$(),~"));
            arrayList2.add(C19600u.b.m26051a(0, 0, 91, value2, " \"':;<=>@[]^`{}|/\\?#&!$(),~"));
            C19596q c19596q = new C19596q(arrayList, arrayList2);
            C25009d1 c25009d3 = C25009d1.f85258a;
            C25345k c25345k = this.okHttpService;
            BagConfig bagConfigM3016b = C1787a.m3016b();
            if (bagConfigM3016b == null || (directAuthorizationCodeUrl = bagConfigM3016b.getDirectAuthorizationCodeUrl()) == null) {
                directAuthorizationCodeUrl = BagConfig.DIRECT_AUTHORIZATION_CODE_URL;
            }
            String str4 = directAuthorizationCodeUrl;
            strConcat = "POST ".concat(str4);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    String value3 = entry.getValue();
                    if (value3 != null && !C1708A.m2860Q(value3)) {
                        linkedHashMap.put(key, value3);
                    }
                }
            }
            c25009d3.getClass();
            C25009d1 c25009d4 = C25009d1.f85258a;
            c112852.L$0 = c25009d3;
            c112852.L$1 = "POST";
            c112852.L$2 = strConcat;
            c112852.label = 1;
            continuation2 = null;
            i10 = 2;
            objM31386a = c25345k.m31386a(str4, "POST", true, linkedHashMap, null, c19596q, c112852);
            if (objM31386a != enumC18475a) {
                c25009d1 = c25009d3;
                str = "POST";
            }
            return enumC18475a;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                c19575d = (C19575D) c112852.L$2;
                String str5 = (String) c112852.L$1;
                c25009d2 = (C25009d1) c112852.L$0;
                try {
                    C8541r.m11034b(objM6224f);
                    str3 = str5;
                    continuation2 = null;
                    if ("POST".equals(str3) || Looper.myLooper() != Looper.getMainLooper()) {
                        if (c19575d != null) {
                            c19575d.close();
                        }
                        return objM6224f;
                    }
                    c25009d2.getClass();
                    C25009d1 c25009d5 = C25009d1.f85258a;
                    C7858c c7858c = C4087Y.f13770a;
                    ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                    C11283x50d8582f c11283x50d8582f = new C11283x50d8582f(c19575d, continuation2);
                    c112852.L$0 = objM6224f;
                    c112852.L$1 = continuation2;
                    c112852.L$2 = continuation2;
                    c112852.label = 3;
                    Object objM6224f2 = C4101g.m6224f(executorC7857b, c11283x50d8582f, c112852);
                    if (objM6224f2 != enumC18475a) {
                        Object obj2 = objM6224f;
                        objM6224f = objM6224f2;
                        obj = obj2;
                    }
                    return enumC18475a;
                } catch (Exception e10) {
                    e = e10;
                    str2 = str5;
                    continuation2 = null;
                    try {
                        c25009d2.getClass();
                        C25009d1 c25009d6 = C25009d1.f85258a;
                        e.getMessage();
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        if (!"POST".equals(str2) && Looper.myLooper() == Looper.getMainLooper()) {
                            c25009d2.getClass();
                            C25009d1 c25009d7 = C25009d1.f85258a;
                            C7858c c7858c2 = C4087Y.f13770a;
                            ExecutorC7857b executorC7857b2 = ExecutorC7857b.f26834b;
                            C11284x50d85830 c11284x50d85830 = new C11284x50d85830(c19575d, continuation2);
                            c112852.L$0 = th;
                            c112852.L$1 = continuation2;
                            c112852.L$2 = continuation2;
                            c112852.label = 4;
                            objM6224f = C4101g.m6224f(executorC7857b2, c11284x50d85830, c112852);
                        } else if (c19575d != null) {
                            c19575d.close();
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str2 = str5;
                    continuation2 = null;
                    if (!"POST".equals(str2)) {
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
                th = (Throwable) c112852.L$0;
                C8541r.m11034b(objM6224f);
                throw th;
            }
            obj = c112852.L$0;
            C8541r.m11034b(objM6224f);
            return obj;
        }
        strConcat = (String) c112852.L$2;
        str = (String) c112852.L$1;
        C25009d1 c25009d8 = (C25009d1) c112852.L$0;
        C8541r.m11034b(objM6224f);
        objM31386a = objM6224f;
        i10 = 2;
        c25009d1 = c25009d8;
        continuation2 = null;
        C19575D c19575d2 = (C19575D) objM31386a;
        if (c19575d2 != null) {
            try {
                num = new Integer(c19575d2.f62885d);
            } catch (Exception e11) {
                e = e11;
                str2 = str;
                c19575d = c19575d2;
                c25009d2 = c25009d1;
                c25009d2.getClass();
                C25009d1 c25009d9 = C25009d1.f85258a;
                e.getMessage();
                throw e;
            } catch (Throwable th4) {
                th = th4;
                str2 = str;
                c19575d = c19575d2;
                c25009d2 = c25009d1;
                if (!"POST".equals(str2)) {
                }
                if (c19575d != null) {
                    c19575d.close();
                }
                throw th;
            }
        } else {
            num = continuation2;
        }
        C7858c c7858c3 = C4087Y.f13770a;
        ExecutorC7857b executorC7857b3 = ExecutorC7857b.f26834b;
        C11282x50d8582e c11282x50d8582e = new C11282x50d8582e(c19575d2, strConcat, num, continuation2);
        c112852.L$0 = c25009d1;
        c112852.L$1 = str;
        c112852.L$2 = c19575d2;
        c112852.label = i10;
        objM6224f = C4101g.m6224f(executorC7857b3, c11282x50d8582e, c112852);
        if (objM6224f != enumC18475a) {
            str3 = str;
            c19575d = c19575d2;
            c25009d2 = c25009d1;
            if ("POST".equals(str3)) {
            }
            if (c19575d != null) {
                c19575d.close();
            }
            return objM6224f;
        }
        return enumC18475a;
    }
}
