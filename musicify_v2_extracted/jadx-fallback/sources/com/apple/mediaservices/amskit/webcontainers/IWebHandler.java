package com.apple.mediaservices.amskit.webcontainers;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001'J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0007J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\u0006\u0010\n\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\fJ\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\u0006\u0010\u0005\u001a\u00020\u000fH¦@¢\u0006\u0002\u0010\u0010J\"\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003H¦@¢\u0006\u0002\u0010\u0013J$\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H¦@¢\u0006\u0002\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u001bH&J\u0016\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0003H&J\b\u0010!\u001a\u00020\u001eH&J\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00032\u0006\u0010$\u001a\u00020%H¦@¢\u0006\u0002\u0010&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006(À\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler;", "", "handleAuthenticateRequest", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateResult;", "request", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;", "(Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleAction", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "action", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleDialogRequest", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "didResolveWithResult", "result", "(Lcom/apple/mediaservices/amskit/bindings/Expected;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleOpenUrl", "url", "Ljava/net/URL;", "type", "Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler$OpenURLType;", "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler$OpenURLType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "didEncodeNetworkRequest", "Lcom/apple/mediaservices/amskit/network/HTTPRequest;", "httpRequest", "didFinishPurchaseWithResult", "", "expected", "Lcom/apple/mediaservices/amskit/purchase/PurchaseTaskResult;", "didDismissController", "presentPrivacySplash", "Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyBundle;", "privacyIdentifier", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "OpenURLType", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IWebHandler {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/IWebHandler$OpenURLType;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue$AMSKit_fullRelease", "()B", "Standard", "AttemptApp", "UniversalLink", "BypassUniversalLink", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum OpenURLType extends java.lang.Enum<com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType AttemptApp = null;
        public static final com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType BypassUniversalLink = null;
        public static final com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType Standard = null;
        public static final com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType UniversalLink = null;
        private final byte value;

        private static final /* synthetic */ com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType[] $values() {
                com.apple.mediaservices.amskit.webcontainers.IWebHandler$OpenURLType r0 = com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType.Standard
                com.apple.mediaservices.amskit.webcontainers.IWebHandler$OpenURLType r1 = com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType.AttemptApp
                com.apple.mediaservices.amskit.webcontainers.IWebHandler$OpenURLType r2 = com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType.UniversalLink
                com.apple.mediaservices.amskit.webcontainers.IWebHandler$OpenURLType r3 = com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType.BypassUniversalLink
                com.apple.mediaservices.amskit.webcontainers.IWebHandler$OpenURLType[] r0 = new com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType[]{r0, r1, r2, r3}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.webcontainers.IWebHandler$OpenURLType r0 = new com.apple.mediaservices.amskit.webcontainers.IWebHandler$OpenURLType
                java.lang.String r1 = "Standard"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType.Standard = r0
                com.apple.mediaservices.amskit.webcontainers.IWebHandler$OpenURLType r0 = new com.apple.mediaservices.amskit.webcontainers.IWebHandler$OpenURLType
                java.lang.String r1 = "AttemptApp"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType.AttemptApp = r0
                com.apple.mediaservices.amskit.webcontainers.IWebHandler$OpenURLType r0 = new com.apple.mediaservices.amskit.webcontainers.IWebHandler$OpenURLType
                java.lang.String r1 = "UniversalLink"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType.UniversalLink = r0
                com.apple.mediaservices.amskit.webcontainers.IWebHandler$OpenURLType r0 = new com.apple.mediaservices.amskit.webcontainers.IWebHandler$OpenURLType
                java.lang.String r1 = "BypassUniversalLink"
                r2 = 3
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType.BypassUniversalLink = r0
                com.apple.mediaservices.amskit.webcontainers.IWebHandler$OpenURLType[] r0 = $values()
                com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType.$ENTRIES = r0
                return
        }

        private OpenURLType(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.webcontainers.IWebHandler$OpenURLType> r0 = com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.webcontainers.IWebHandler$OpenURLType r1 = (com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType[] values() {
                com.apple.mediaservices.amskit.webcontainers.IWebHandler$OpenURLType[] r0 = com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.webcontainers.IWebHandler$OpenURLType[] r0 = (com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType[]) r0
                return r0
        }

        public final byte getValue$AMSKit_fullRelease() {
                r0 = this;
                byte r0 = r0.value
                return r0
        }
    }

    void didDismissController();

    com.apple.mediaservices.amskit.network.HTTPRequest didEncodeNetworkRequest(com.apple.mediaservices.amskit.network.HTTPRequest r1);

    void didFinishPurchaseWithResult(com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.purchase.PurchaseTaskResult> r1);

    java.lang.Object didResolveWithResult(com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAnyMap> r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAny>> r2);

    java.lang.Object handleAction(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAny>> r2);

    java.lang.Object handleAuthenticateRequest(com.apple.mediaservices.amskit.authentication.AuthenticateRequest r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.authentication.AuthenticateResult>> r2);

    java.lang.Object handleDialogRequest(com.apple.mediaservices.amskit.dialoghandling.DialogRequest r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.dialoghandling.DialogResult>> r2);

    java.lang.Object handleOpenUrl(java.net.URL r1, com.apple.mediaservices.amskit.webcontainers.IWebHandler.OpenURLType r2, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAny>> r3);

    java.lang.Object presentPrivacySplash(java.lang.String r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.bindings.privacy.IPrivacyBundle>> r2);
}
