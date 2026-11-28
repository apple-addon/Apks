package com.apple.mediaservices.amskit.webcontainers;

import com.apple.mediaservices.amskit.authentication.AuthenticateRequest;
import com.apple.mediaservices.amskit.authentication.AuthenticateResult;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle;
import com.apple.mediaservices.amskit.datastorage.AMSAny;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.dialoghandling.DialogRequest;
import com.apple.mediaservices.amskit.dialoghandling.DialogResult;
import com.apple.mediaservices.amskit.network.HTTPRequest;
import com.apple.mediaservices.amskit.purchase.PurchaseTaskResult;
import com.google.android.gms.internal.measurement.C17167h0;
import java.net.URL;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001'J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0007J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\u0006\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fJ\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\u0006\u0010\u0005\u001a\u00020\u000fH¦@¢\u0006\u0002\u0010\u0010J\"\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003H¦@¢\u0006\u0002\u0010\u0013J$\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H¦@¢\u0006\u0002\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH&J\u0016\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0003H&J\b\u0010!\u001a\u00020\u001eH&J\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00032\u0006\u0010$\u001a\u00020%H¦@¢\u0006\u0002\u0010&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006(À\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;", "", "handleAuthenticateRequest", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;", "request", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;", "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleAction", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "action", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleDialogRequest", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "didResolveWithResult", "result", "(Lcom/apple/mediaservices/amskit/bindings/Expected;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleOpenUrl", "url", "Ljava/net/URL;", "type", "Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler$OpenURLType;", "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler$OpenURLType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "didEncodeNetworkRequest", "Lcom/apple/mediaservices/amskit/network/HTTPRequest;", "httpRequest", "didFinishPurchaseWithResult", "", "expected", "Lcom/apple/mediaservices/amskit/purchase/PurchaseTaskResult;", "didDismissController", "presentPrivacySplash", "Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyBundle;", "privacyIdentifier", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "OpenURLType", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface IWebHandler {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler$OpenURLType;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue$AMSKit_fullRelease", "()B", "Standard", "AttemptApp", "UniversalLink", "BypassUniversalLink", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum OpenURLType {
        Standard((byte) 0),
        AttemptApp((byte) 1),
        UniversalLink((byte) 2),
        BypassUniversalLink((byte) 3);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());
        private final byte value;

        OpenURLType(byte b10) {
            this.value = b10;
        }

        public static InterfaceC18961a<OpenURLType> getEntries() {
            return $ENTRIES;
        }

        /* JADX INFO: renamed from: getValue$AMSKit_fullRelease, reason: from getter */
        public final byte getValue() {
            return this.value;
        }
    }

    void didDismissController();

    HTTPRequest didEncodeNetworkRequest(HTTPRequest httpRequest);

    void didFinishPurchaseWithResult(Expected<PurchaseTaskResult> expected);

    Object didResolveWithResult(Expected<AMSAnyMap> expected, Continuation<? super Expected<AMSAny>> continuation);

    Object handleAction(AMSAnyMap aMSAnyMap, Continuation<? super Expected<AMSAny>> continuation);

    Object handleAuthenticateRequest(AuthenticateRequest authenticateRequest, Continuation<? super Expected<AuthenticateResult>> continuation);

    Object handleDialogRequest(DialogRequest dialogRequest, Continuation<? super Expected<DialogResult>> continuation);

    Object handleOpenUrl(URL url, OpenURLType openURLType, Continuation<? super Expected<AMSAny>> continuation);

    Object presentPrivacySplash(String str, Continuation<? super Expected<IPrivacyBundle>> continuation);
}
