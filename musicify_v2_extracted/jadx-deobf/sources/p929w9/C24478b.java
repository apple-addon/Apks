package p929w9;

import ai.C8541r;
import bi.C10085x;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19963E;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p039Bh.C0404b;
import p067D1.C0767v;
import p149Gj.C1708A;
import p195J3.C2454F;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p625ei.C18311f;
import p721jk.C19591l;
import p721jk.C19600u;
import p721jk.InterfaceC19592m;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: w9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24478b implements InterfaceC19592m {

    /* JADX INFO: renamed from: w9.b$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiCookieJar$loadForRequest$1", m24904f = "MediaApiCookieJar.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19600u f83091a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C24478b f83092b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C19964F<List<C19591l>> f83093c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C19600u c19600u, C24478b c24478b, C19964F<List<C19591l>> c19964f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f83091a = c19600u;
            this.f83092b = c24478b;
            this.f83093c = c19964f;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f83091a, this.f83092b, this.f83093c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Type inference failed for: r1v3, types: [T, java.util.ArrayList] */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            long jDsid = C0767v.m1394e().m26791a().dsid();
            CookieStoreInterface cookieStoreInterfaceM26793e = C0767v.m1394e().m26793e();
            C19600u c19600u = this.f83091a;
            c19600u.getClass();
            try {
                String string = new URL(c19600u.f63055i).toString();
                C19981l.m26524f(string, "toString(...)");
                String cookieForHttpHeader$default = CookieStoreInterface.DefaultImpls.getCookieForHttpHeader$default(cookieStoreInterfaceM26793e, string, jDsid, null, 4, null);
                this.f83092b.getClass();
                cookieForHttpHeader$default.getClass();
                ?? arrayList = new ArrayList();
                int length = cookieForHttpHeader$default.length();
                int i10 = 0;
                while (i10 < length) {
                    int i11 = i10;
                    while (true) {
                        if (i11 >= length) {
                            i11 = length;
                            break;
                        }
                        if (cookieForHttpHeader$default.charAt(i11) == ';') {
                            break;
                        }
                        i11++;
                    }
                    int i12 = i10;
                    while (true) {
                        if (i12 >= i11) {
                            i12 = i11;
                            break;
                        }
                        if (cookieForHttpHeader$default.charAt(i12) == '=') {
                            break;
                        }
                        i12++;
                    }
                    if (i11 == i12) {
                        break;
                    }
                    String strM30650d = C24478b.m30650d(i10, i12, cookieForHttpHeader$default);
                    C19591l c19591lM26010a = null;
                    if (strM30650d.length() != 0 && C24478b.m30649a(strM30650d) == -1) {
                        String strM30650d2 = C24478b.m30650d(i12 + 1, i11, cookieForHttpHeader$default);
                        if (C24478b.m30649a(strM30650d2) == -1) {
                            C19591l.a aVar = new C19591l.a();
                            String domain = c19600u.f63050d;
                            C19981l.m26525g(domain, "domain");
                            String strM730k = C0404b.m730k(domain);
                            if (strM730k == null) {
                                throw new IllegalArgumentException("unexpected domain: ".concat(domain));
                            }
                            aVar.f63022d = strM730k;
                            if (!C19981l.m26521c(C1708A.m2880k0(strM30650d).toString(), strM30650d)) {
                                throw new IllegalArgumentException("name is not trimmed");
                            }
                            aVar.f63019a = strM30650d;
                            if (!C19981l.m26521c(C1708A.m2880k0(strM30650d2).toString(), strM30650d2)) {
                                throw new IllegalArgumentException("value is not trimmed");
                            }
                            aVar.f63020b = strM30650d2;
                            c19591lM26010a = aVar.m26010a();
                        }
                    }
                    if (c19591lM26010a != null) {
                        arrayList.add(c19591lM26010a);
                    }
                    i10 = i11 + 1;
                }
                this.f83093c.f64587a = arrayList;
                return Unit.f64582a;
            } catch (MalformedURLException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* JADX INFO: renamed from: w9.b$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.mediaapi.network.MediaApiCookieJar$saveFromResponse$1", m24904f = "MediaApiCookieJar.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List<C19591l> f83094a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C24478b f83095b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(List<C19591l> list, C24478b c24478b, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f83094a = list;
            this.f83095b = c24478b;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f83094a, this.f83095b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object next;
            String str;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            C19963E c19963e = new C19963E();
            long jM3864b = C2454F.m3864b();
            c19963e.f64586a = jM3864b;
            long j10 = 0;
            List<C19591l> list = this.f83094a;
            C24478b c24478b = this.f83095b;
            if (jM3864b == 0) {
                Iterator<T> it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!C19981l.m26521c(((C19591l) next).f63010a, AppleHeaderName.XDsid));
                C19591l c19591l = (C19591l) next;
                if (c19591l != null && (str = c19591l.f63011b) != null) {
                    j10 = Long.parseLong(str);
                }
                c24478b.getClass();
                if (j10 != c19963e.f64586a) {
                    c19963e.f64586a = j10;
                }
            }
            CookieStoreInterface cookieStoreInterfaceM26793e = C0767v.m1394e().m26793e();
            for (C19591l c19591l2 : list) {
                c24478b.getClass();
                c19591l2.hashCode();
                cookieStoreInterfaceM26793e.setCookieFromHeaderValue(c19591l2.toString(), c19963e.f64586a);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m30649a(String str) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (C19981l.m26526h(cCharAt, 31) <= 0 || C19981l.m26526h(cCharAt, 127) >= 0) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public static String m30650d(int i10, int i11, String str) {
        while (i10 < i11 && C19981l.m26526h(str.charAt(i10), 32) <= 0) {
            i10++;
        }
        while (i10 < i11 && C19981l.m26526h(str.charAt(i11 - 1), 32) <= 0) {
            i11--;
        }
        String strSubstring = str.substring(i10, i11);
        C19981l.m26524f(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, bi.x] */
    @Override // p721jk.InterfaceC19592m
    /* JADX INFO: renamed from: b */
    public final List<C19591l> mo5745b(C19600u url) throws Throwable {
        C19981l.m26525g(url, "url");
        C19964F c19964f = new C19964F();
        c19964f.f64587a = C10085x.f36819a;
        C4101g.m6222d(C18311f.f58862a, new a(url, this, c19964f, null));
        ((List) c19964f.f64587a).size();
        return (List) c19964f.f64587a;
    }

    @Override // p721jk.InterfaceC19592m
    /* JADX INFO: renamed from: c */
    public final void mo5746c(C19600u url, List<C19591l> list) throws Throwable {
        C19981l.m26525g(url, "url");
        list.size();
        C4101g.m6222d(C18311f.f58862a, new b(list, this, null));
    }
}
