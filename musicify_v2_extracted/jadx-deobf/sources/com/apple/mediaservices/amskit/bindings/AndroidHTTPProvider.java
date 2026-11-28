package com.apple.mediaservices.amskit.bindings;

import ai.C8541r;
import com.apple.mediaservices.amskit.network.IAndroidNetworkProvider;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4054H;
import p292Nj.C4101g;
import p292Nj.EnumC4056I;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/AndroidHTTPProvider;", "Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider;", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;", "provider", "LNj/G;", "scope", "<init>", "(Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;LNj/G;)V", "Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;", "httpResponse", "Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;", "callback", "", "submitRequest", "(Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$HTTPRequest;Lcom/apple/mediaservices/amskit/bindings/IAndroidHTTPProvider$Callback;)V", "shutdown", "()V", "Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;", "getProvider", "()Lcom/apple/mediaservices/amskit/network/IAndroidNetworkProvider;", "LNj/G;", "getScope", "()LNj/G;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AndroidHTTPProvider extends IAndroidHTTPProvider {
    private final IAndroidNetworkProvider provider;
    private final InterfaceC4052G scope;

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.bindings.AndroidHTTPProvider$submitRequest$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amskit.bindings.AndroidHTTPProvider$submitRequest$1", m24904f = "AndroidHTTPProvider.kt", m24905l = {23}, m24906m = "invokeSuspend")
    public static final class C157821 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ IAndroidHTTPProvider.Callback $callback;
        final /* synthetic */ IAndroidHTTPProvider.HTTPRequest $httpResponse;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C157821(IAndroidHTTPProvider.HTTPRequest hTTPRequest, IAndroidHTTPProvider.Callback callback, Continuation<? super C157821> continuation) {
            super(2, continuation);
            this.$httpResponse = hTTPRequest;
            this.$callback = callback;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidHTTPProvider.this.new C157821(this.$httpResponse, this.$callback, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            C157821 c157821;
            Throwable th2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                try {
                    C4054H.m6147f(AndroidHTTPProvider.this.getScope());
                    IAndroidNetworkProvider provider = AndroidHTTPProvider.this.getProvider();
                    String strUrlString = this.$httpResponse.urlString();
                    Object objMethod = this.$httpResponse.method();
                    C19981l.m26523e(objMethod, "null cannot be cast to non-null type com.apple.mediaservices.amskit.network.IAndroidNetworkProvider.HTTPMethod");
                    IAndroidNetworkProvider.HTTPMethod hTTPMethod = (IAndroidNetworkProvider.HTTPMethod) objMethod;
                    Object objHeaders = this.$httpResponse.headers();
                    C19981l.m26523e(objHeaders, "null cannot be cast to non-null type kotlin.collections.Iterable<kotlin.Pair<kotlin.String, kotlin.String>>");
                    Iterable<Pair<String, String>> iterable = (Iterable) objHeaders;
                    byte[] bArrBody = this.$httpResponse.body();
                    int iMsTimeout = this.$httpResponse.msTimeout();
                    this.label = 1;
                    c157821 = this;
                    try {
                        obj = provider.submitRequest(strUrlString, hTTPMethod, iterable, bArrBody, iMsTimeout, c157821);
                        if (obj == enumC18475a) {
                            return enumC18475a;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        th2 = th;
                        c157821.$callback.completeExceptionally(th2);
                    }
                } catch (Throwable th4) {
                    th = th4;
                    c157821 = this;
                    th2 = th;
                    c157821.$callback.completeExceptionally(th2);
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    C8541r.m11034b(obj);
                    c157821 = this;
                } catch (Throwable th5) {
                    th2 = th5;
                    c157821 = this;
                    try {
                        c157821.$callback.completeExceptionally(th2);
                    } finally {
                        c157821.$httpResponse.close();
                        c157821.$callback.close();
                    }
                }
            }
            c157821.$callback.complete((IAndroidNetworkProvider.Response) obj);
            return Unit.f64582a;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C157821) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }
    }

    public AndroidHTTPProvider(IAndroidNetworkProvider provider, InterfaceC4052G scope) {
        C19981l.m26525g(provider, "provider");
        C19981l.m26525g(scope, "scope");
        this.provider = provider;
        this.scope = scope;
    }

    public final IAndroidNetworkProvider getProvider() {
        return this.provider;
    }

    public final InterfaceC4052G getScope() {
        return this.scope;
    }

    @Override // com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider
    public void shutdown() {
        this.provider.shutdown();
    }

    @Override // com.apple.mediaservices.amskit.bindings.IAndroidHTTPProvider
    public void submitRequest(IAndroidHTTPProvider.HTTPRequest httpResponse, IAndroidHTTPProvider.Callback callback) {
        C19981l.m26525g(httpResponse, "httpResponse");
        C19981l.m26525g(callback, "callback");
        C4101g.m6221c(this.scope, null, EnumC4056I.UNDISPATCHED, new C157821(httpResponse, callback, null), 1);
    }
}
