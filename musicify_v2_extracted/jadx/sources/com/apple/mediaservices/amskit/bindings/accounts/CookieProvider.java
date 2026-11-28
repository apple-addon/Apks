package com.apple.mediaservices.amskit.bindings.accounts;

import Fj.t;
import I.H0;
import S.Z;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.apple.mediaservices.amskit.accounts.Cookie;
import com.apple.mediaservices.amskit.accounts.ICookieProvider;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.bindings.HTTPCookieVectorTask;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0097@¢\u0006\u0002\u0010\u000bJ\"\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000eH\u0097@¢\u0006\u0002\u0010\u000fJ\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0097@¢\u0006\u0002\u0010\u0011J\u001a\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e0\u0007H\u0097@¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/CookieProvider;", "Lcom/apple/mediaservices/amskit/accounts/ICookieProvider;", "httpCookieProvider", "Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/accounts/HTTPCookieProviderImpl;)V", "addCookie", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "", "httpCookie", "Lcom/apple/mediaservices/amskit/accounts/Cookie;", "(Lcom/apple/mediaservices/amskit/accounts/Cookie;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addCookies", AccountProperties.Cookies, "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clear", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCookies", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CookieProvider implements ICookieProvider {
    private final HTTPCookieProviderImpl httpCookieProvider;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.accounts.CookieProvider$getCookies$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amskit.bindings.accounts.CookieProvider", f = "CookieProvider.kt", l = {33}, m = "getCookies")
    public static final class AnonymousClass1 extends c {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CookieProvider.this.getCookies(this);
        }
    }

    public CookieProvider(HTTPCookieProviderImpl httpCookieProvider) {
        l.g(httpCookieProvider, "httpCookieProvider");
        this.httpCookieProvider = httpCookieProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List getCookies$lambda$2(HTTPCookieVector hTTPCookieVector) {
        return t.M(t.H(hTTPCookieVector.asSequence(), new Z(4)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Cookie getCookies$lambda$2$lambda$1(HTTPCookieImpl it) {
        l.g(it, "it");
        return HTTPCookieImplKt.toJavaCookie(it);
    }

    @Override // com.apple.mediaservices.amskit.accounts.ICookieProvider
    public Object addCookie(Cookie cookie, Continuation<? super Expected<Unit>> continuation) {
        return this.httpCookieProvider.addCookie(HTTPCookieImplKt.toHTTPCookieImpl(cookie)).await(this.httpCookieProvider, continuation);
    }

    @Override // com.apple.mediaservices.amskit.accounts.ICookieProvider
    public Object addCookies(List<Cookie> list, Continuation<? super Expected<Unit>> continuation) {
        HTTPCookieVector hTTPCookieVector = new HTTPCookieVector();
        hTTPCookieVector.reserve(list.size());
        Iterator<Cookie> it = list.iterator();
        while (it.hasNext()) {
            hTTPCookieVector.emplaceBack(HTTPCookieImplKt.toHTTPCookieImpl(it.next()));
        }
        return this.httpCookieProvider.addCookies(hTTPCookieVector).await(this.httpCookieProvider, continuation);
    }

    @Override // com.apple.mediaservices.amskit.accounts.ICookieProvider
    public Object clear(Continuation<? super Expected<Unit>> continuation) {
        return this.httpCookieProvider.clear().await(this.httpCookieProvider, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.accounts.ICookieProvider
    public Object getCookies(Continuation<? super Expected<List<Cookie>>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objAwait = anonymousClass1.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            r.b(objAwait);
            HTTPCookieVectorTask cookies = this.httpCookieProvider.getCookies();
            HTTPCookieProviderImpl hTTPCookieProviderImpl = this.httpCookieProvider;
            anonymousClass1.label = 1;
            objAwait = cookies.await(hTTPCookieProviderImpl, anonymousClass1);
            if (objAwait == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objAwait);
        }
        return ExpectedKt.map((Expected) objAwait, new H0(5));
    }
}
