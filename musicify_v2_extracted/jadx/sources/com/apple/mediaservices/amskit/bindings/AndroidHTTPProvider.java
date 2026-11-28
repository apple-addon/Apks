package com.apple.mediaservices.amskit.bindings;

import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.I;
import com.apple.mediaservices.amskit.network.IAndroidNetworkProvider;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider;", "Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider;", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;", "provider", "LNj/G;", "scope", "<init>", "(Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;LNj/G;)V", "Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;", "httpResponse", "Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;", "callback", "", "submitRequest", "(Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;)V", "shutdown", "()V", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;", "getProvider", "()Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;", "LNj/G;", "getScope", "()LNj/G;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidHTTPProvider extends IAndroidHTTPProvider {
    private final IAndroidNetworkProvider provider;
    private final G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.AndroidHTTPProvider$submitRequest$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amskit.bindings.AndroidHTTPProvider$submitRequest$1", f = "AndroidHTTPProvider.kt", l = {23}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ IAndroidHTTPProvider.Callback $callback;
        final /* synthetic */ IAndroidHTTPProvider.HTTPRequest $httpResponse;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(IAndroidHTTPProvider.HTTPRequest hTTPRequest, IAndroidHTTPProvider.Callback callback, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$httpResponse = hTTPRequest;
            this.$callback = callback;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidHTTPProvider.this.new AnonymousClass1(this.$httpResponse, this.$callback, continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            AnonymousClass1 anonymousClass1;
            Throwable th2;
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                r.b(obj);
                try {
                    H.f(AndroidHTTPProvider.this.getScope());
                    IAndroidNetworkProvider provider = AndroidHTTPProvider.this.getProvider();
                    String strUrlString = this.$httpResponse.urlString();
                    Object objMethod = this.$httpResponse.method();
                    l.e(objMethod, "null cannot be cast to non-null type com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod");
                    IAndroidNetworkProvider.HTTPMethod hTTPMethod = (IAndroidNetworkProvider.HTTPMethod) objMethod;
                    Object objHeaders = this.$httpResponse.headers();
                    l.e(objHeaders, "null cannot be cast to non-null type kotlin.collections.Iterable<kotlin.Pair<kotlin.String, kotlin.String>>");
                    Iterable<Pair<String, String>> iterable = (Iterable) objHeaders;
                    byte[] bArrBody = this.$httpResponse.body();
                    int iMsTimeout = this.$httpResponse.msTimeout();
                    this.label = 1;
                    anonymousClass1 = this;
                    try {
                        obj = provider.submitRequest(strUrlString, hTTPMethod, iterable, bArrBody, iMsTimeout, anonymousClass1);
                        if (obj == aVar) {
                            return aVar;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        th2 = th;
                        anonymousClass1.$callback.completeExceptionally(th2);
                    }
                } catch (Throwable th4) {
                    th = th4;
                    anonymousClass1 = this;
                    th2 = th;
                    anonymousClass1.$callback.completeExceptionally(th2);
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    r.b(obj);
                    anonymousClass1 = this;
                } catch (Throwable th5) {
                    th2 = th5;
                    anonymousClass1 = this;
                    try {
                        anonymousClass1.$callback.completeExceptionally(th2);
                    } finally {
                        anonymousClass1.$httpResponse.close();
                        anonymousClass1.$callback.close();
                    }
                }
            }
            anonymousClass1.$callback.complete((IAndroidNetworkProvider.Response) obj);
            return Unit.f62964a;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }
    }

    public AndroidHTTPProvider(IAndroidNetworkProvider provider, G scope) {
        l.g(provider, "provider");
        l.g(scope, "scope");
        this.provider = provider;
        this.scope = scope;
    }

    public final IAndroidNetworkProvider getProvider() {
        return this.provider;
    }

    public final G getScope() {
        return this.scope;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider
    public void shutdown() {
        this.provider.shutdown();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider
    public void submitRequest(IAndroidHTTPProvider.HTTPRequest httpResponse, IAndroidHTTPProvider.Callback callback) {
        l.g(httpResponse, "httpResponse");
        l.g(callback, "callback");
        C1699g.c(this.scope, null, I.UNDISPATCHED, new AnonymousClass1(httpResponse, callback, null), 1);
    }
}
