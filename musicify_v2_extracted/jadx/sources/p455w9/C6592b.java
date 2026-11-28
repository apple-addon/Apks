package p455w9;

import Bh.b;
import D1.v;
import Gj.A;
import Nj.C1699g;
import Nj.G;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.stores.interfaces.CookieStoreInterface;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jk.l;
import jk.m;
import jk.u;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.E;
import kotlin.jvm.internal.F;
import p020ai.r;
import p042bi.x;
import p108ei.f;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: w9.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6592b implements m {

    /* JADX INFO: renamed from: w9.b$a */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.mediaapi.network.MediaApiCookieJar$loadForRequest$1", f = "MediaApiCookieJar.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ u f81252a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C6592b f81253b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ F<List<l>> f81254c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(u uVar, C6592b c6592b, F<List<l>> f10, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f81252a = uVar;
            this.f81253b = c6592b;
            this.f81254c = f10;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f81252a, this.f81253b, this.f81254c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Type inference failed for: r1v3, types: [T, java.util.ArrayList] */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            long jDsid = v.e().a().dsid();
            CookieStoreInterface cookieStoreInterfaceE = v.e().e();
            u uVar = this.f81252a;
            uVar.getClass();
            try {
                String string = new URL(uVar.f61460i).toString();
                kotlin.jvm.internal.l.f(string, "toString(...)");
                String cookieForHttpHeader$default = CookieStoreInterface.DefaultImpls.getCookieForHttpHeader$default(cookieStoreInterfaceE, string, jDsid, null, 4, null);
                this.f81253b.getClass();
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
                    String strD = C6592b.d(i10, i12, cookieForHttpHeader$default);
                    l lVarA = null;
                    if (strD.length() != 0 && C6592b.a(strD) == -1) {
                        String strD2 = C6592b.d(i12 + 1, i11, cookieForHttpHeader$default);
                        if (C6592b.a(strD2) == -1) {
                            l.a aVar2 = new l.a();
                            String domain = uVar.f61455d;
                            kotlin.jvm.internal.l.g(domain, "domain");
                            String strK = b.k(domain);
                            if (strK == null) {
                                throw new IllegalArgumentException("unexpected domain: ".concat(domain));
                            }
                            aVar2.f61427d = strK;
                            if (!kotlin.jvm.internal.l.c(A.k0(strD).toString(), strD)) {
                                throw new IllegalArgumentException("name is not trimmed");
                            }
                            aVar2.f61424a = strD;
                            if (!kotlin.jvm.internal.l.c(A.k0(strD2).toString(), strD2)) {
                                throw new IllegalArgumentException("value is not trimmed");
                            }
                            aVar2.f61425b = strD2;
                            lVarA = aVar2.a();
                        }
                    }
                    if (lVarA != null) {
                        arrayList.add(lVarA);
                    }
                    i10 = i11 + 1;
                }
                this.f81254c.f62969a = arrayList;
                return Unit.f62964a;
            } catch (MalformedURLException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* JADX INFO: renamed from: w9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.mediaapi.network.MediaApiCookieJar$saveFromResponse$1", f = "MediaApiCookieJar.kt", l = {}, m = "invokeSuspend")
    public static final class C0867b extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List<l> f81255a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C6592b f81256b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0867b(List<l> list, C6592b c6592b, Continuation<? super C0867b> continuation) {
            super(2, continuation);
            this.f81255a = list;
            this.f81256b = c6592b;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0867b(this.f81255a, this.f81256b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C0867b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object next;
            String str;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            E e10 = new E();
            long jB = J3.F.b();
            e10.f62968a = jB;
            long j10 = 0;
            List<l> list = this.f81255a;
            C6592b c6592b = this.f81256b;
            if (jB == 0) {
                Iterator<T> it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!kotlin.jvm.internal.l.c(((l) next).f61415a, AppleHeaderName.XDsid));
                l lVar = (l) next;
                if (lVar != null && (str = lVar.f61416b) != null) {
                    j10 = Long.parseLong(str);
                }
                c6592b.getClass();
                if (j10 != e10.f62968a) {
                    e10.f62968a = j10;
                }
            }
            CookieStoreInterface cookieStoreInterfaceE = v.e().e();
            for (l lVar2 : list) {
                c6592b.getClass();
                lVar2.hashCode();
                cookieStoreInterfaceE.setCookieFromHeaderValue(lVar2.toString(), e10.f62968a);
            }
            return Unit.f62964a;
        }
    }

    public static int a(String str) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = str.charAt(i10);
            if (kotlin.jvm.internal.l.h(cCharAt, 31) <= 0 || kotlin.jvm.internal.l.h(cCharAt, 127) >= 0) {
                return i10;
            }
        }
        return -1;
    }

    public static String d(int i10, int i11, String str) {
        while (i10 < i11 && kotlin.jvm.internal.l.h(str.charAt(i10), 32) <= 0) {
            i10++;
        }
        while (i10 < i11 && kotlin.jvm.internal.l.h(str.charAt(i11 - 1), 32) <= 0) {
            i11--;
        }
        String strSubstring = str.substring(i10, i11);
        kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, bi.x] */
    @Override // jk.m
    public final List<l> b(u url) throws Throwable {
        kotlin.jvm.internal.l.g(url, "url");
        F f10 = new F();
        f10.f62969a = x.f36258a;
        C1699g.d(f.f57341a, new a(url, this, f10, null));
        ((List) f10.f62969a).size();
        return (List) f10.f62969a;
    }

    @Override // jk.m
    public final void c(u url, List<l> list) throws Throwable {
        kotlin.jvm.internal.l.g(url, "url");
        list.size();
        C1699g.d(f.f57341a, new C0867b(list, this, null));
    }
}
