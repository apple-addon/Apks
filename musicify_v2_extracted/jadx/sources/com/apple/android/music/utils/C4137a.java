package com.apple.android.music.utils;

import android.net.Uri;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.model.responses.affiliate.ProcessRedirectUrlResponse;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: com.apple.android.music.utils.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4137a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C4137a f51215c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List<String> f51216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f51217b;

    /* JADX INFO: renamed from: com.apple.android.music.utils.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0614a {
        public static C4137a a() {
            synchronized (kotlin.jvm.internal.G.f62970a.b(C4137a.class)) {
                try {
                    if (C4137a.f51215c == null) {
                        C4137a.f51215c = new C4137a();
                    }
                    Unit unit = Unit.f62964a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            C4137a c4137a = C4137a.f51215c;
            if (c4137a != null) {
                return c4137a;
            }
            kotlin.jvm.internal.l.m("INSTANCE");
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.utils.a$b */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.utils.AffiliateProcessor", f = "AffiliateProcessor.kt", l = {42, 59}, m = "populateRedirectParams")
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f51218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f51219b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f51220c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f51222e;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f51220c = obj;
            this.f51222e |= Integer.MIN_VALUE;
            return C4137a.this.c(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, p150gi.c cVar) throws Exception {
        C4139b c4139b;
        if (cVar instanceof C4139b) {
            c4139b = (C4139b) cVar;
            int i10 = c4139b.f51233c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c4139b.f51233c = i10 - Integer.MIN_VALUE;
            } else {
                c4139b = new C4139b(this, cVar);
            }
        } else {
            c4139b = new C4139b(this, cVar);
        }
        Object objA = c4139b.f51231a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c4139b.f51233c;
        if (i11 == 0) {
            p020ai.r.b(objA);
            D1.v.e();
            String str2 = this.f51217b;
            kotlin.jvm.internal.l.d(str2);
            c4139b.f51233c = 1;
            objA = Ab.b.a(str2, str, c4139b);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(objA);
        }
        ProcessRedirectUrlResponse processRedirectUrlResponse = (ProcessRedirectUrlResponse) objA;
        String redirectUrl = processRedirectUrlResponse.getRedirectUrl();
        processRedirectUrlResponse.getSetCookies().size();
        return redirectUrl;
    }

    public final boolean b(String str) {
        Uri uri = Uri.parse(str);
        kotlin.jvm.internal.l.f(uri, "parse(...)");
        List<String> list = this.f51216a;
        if (list == null) {
            return false;
        }
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Objects.toString(list);
        Objects.toString(queryParameterNames);
        for (String str2 : uri.getQueryParameterNames()) {
            List<String> list2 = this.f51216a;
            kotlin.jvm.internal.l.d(list2);
            if (list2.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, Continuation<? super String> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f51222e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f51222e = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objB = bVar.f51220c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = bVar.f51222e;
        try {
            if (i11 == 0) {
                p020ai.r.b(objB);
                p243lb.b bVarE = D1.v.e();
                bVar.f51218a = this;
                bVar.f51219b = str;
                bVar.f51222e = 1;
                objB = p243lb.b.b(bVarE, null, bVar, 3);
                if (objB == aVar) {
                }
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(objB);
                return objB;
            }
            str = bVar.f51219b;
            this = (C4137a) bVar.f51218a;
            p020ai.r.b(objB);
            Map mapDictionaryValueForKey = ((Bag) objB).dictionaryValueForKey("processRedirectUrl");
            if (mapDictionaryValueForKey != null) {
                this.f51217b = (String) mapDictionaryValueForKey.get("endpoint");
                this.f51216a = (List) mapDictionaryValueForKey.get("whitelistedQueryParams");
            }
            if (this.b(str)) {
                bVar.f51218a = str;
                bVar.f51219b = null;
                bVar.f51222e = 2;
                Object objA = this.a(str, bVar);
                return objA == aVar ? aVar : objA;
            }
        } catch (Exception unused) {
        }
        return str;
    }
}
