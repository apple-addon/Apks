package com.apple.mediaservices.amsuikit.pageview.authentication;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bH\u0083@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014JD\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bH\u0083@¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00150\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ:\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0087@¢\u0006\u0004\b\u001c\u0010\u000fJ&\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0087@¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask;", "", "<init>", "()V", "Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;", "options", "Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;", "type", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "", "onNeedPageView", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "performInternal", "(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/AMSException;", "rootError", "", "shouldContinueToLoudAuth", "(Lcom/apple/mediaservices/amskit/AMSException;)Z", "", "ckToken", "performCredentialsAuthentication", "(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Ljava/lang/String;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "account", "getCkToken", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)Lcom/apple/mediaservices/amskit/bindings/Expected;", "perform", "performNonInteractive", "(Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;Lcom/apple/mediaservices/amskit/authentication/AuthenticateRequest$Type;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Options", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UICredentialsAuthenticationTask {
    public static final int $stable = 0;
    public static final com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\b\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001B©\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u001a\b\u0002\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00130\u0012\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0018\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b.\u0010/J\"\u00100\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00130\u0012HÆ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b4\u00103J\u0010\u00105\u001a\u00020\u0018HÆ\u0003¢\u0006\u0004\b5\u00106J\u0012\u00107\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0018HÆ\u0003¢\u0006\u0004\b9\u00106J\u0012\u0010:\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b:\u00103JÂ\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u001a\b\u0002\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00130\u00122\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u00182\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0014HÆ\u0001¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b=\u00103J\u0010\u0010?\u001a\u00020>HÖ\u0001¢\u0006\u0004\b?\u0010@J\u001a\u0010B\u001a\u00020\u00182\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bB\u0010CR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010D\u001a\u0004\bE\u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010F\u001a\u0004\bG\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010H\u001a\u0004\bI\u0010%R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010J\u001a\u0004\bK\u0010'R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010L\u001a\u0004\bM\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010N\u001a\u0004\bO\u0010+R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010P\u001a\u0004\bQ\u0010-R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010R\u001a\u0004\bS\u0010/R)\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00130\u00128\u0006¢\u0006\f\n\u0004\b\u0015\u0010T\u001a\u0004\bU\u00101R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0016\u0010V\u001a\u0004\bW\u00103R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0017\u0010V\u001a\u0004\bX\u00103R\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010Y\u001a\u0004\bZ\u00106R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010[\u001a\u0004\b\\\u00108R\u0017\u0010\u001c\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u001c\u0010Y\u001a\u0004\b]\u00106R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010V\u001a\u0004\b^\u00103¨\u0006_"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;", "", "Landroid/content/Context;", "context", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bag", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "idMSBagService", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "account", "Lcom/apple/mediaservices/amsuikit/pageview/Platform;", "platform", "Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;", "pageViewStateHandler", "LFj/i;", "Lkotlin/Pair;", "", "additionalHTTPHeaders", "userAgent", "userAgentSuffix", "", "allowNonActivityContext", "Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "authContext", "allowDismissAgeMismatchDialog", "overrideA", "<init>", "(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;LFj/i;Ljava/lang/String;Ljava/lang/String;ZLcom/apple/mediaservices/amskit/authentication/AuthContext;ZLjava/lang/String;)V", "component1", "()Landroid/content/Context;", "component2", "()LNj/G;", "component3", "()Lcom/apple/mediaservices/amskit/AMSKit;", "component4", "()Lcom/apple/mediaservices/amskit/bag/BagService;", "component5", "()Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "component6", "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "component7", "()Lcom/apple/mediaservices/amsuikit/pageview/Platform;", "component8", "()Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;", "component9", "()LFj/i;", "component10", "()Ljava/lang/String;", "component11", "component12", "()Z", "component13", "()Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "component14", "component15", "copy", "(Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;LFj/i;Ljava/lang/String;Ljava/lang/String;ZLcom/apple/mediaservices/amskit/authentication/AuthContext;ZLjava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/authentication/UICredentialsAuthenticationTask$Options;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Landroid/content/Context;", "getContext", "LNj/G;", "getScope", "Lcom/apple/mediaservices/amskit/AMSKit;", "getAmsKit", "Lcom/apple/mediaservices/amskit/bag/BagService;", "getBag", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "getIdMSBagService", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "getAccount", "Lcom/apple/mediaservices/amsuikit/pageview/Platform;", "getPlatform", "Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;", "getPageViewStateHandler", "LFj/i;", "getAdditionalHTTPHeaders", "Ljava/lang/String;", "getUserAgent", "getUserAgentSuffix", "Z", "getAllowNonActivityContext", "Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "getAuthContext", "getAllowDismissAgeMismatchDialog", "getOverrideA", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Options {
        public static final int $stable = 8;
        private final com.apple.mediaservices.amskit.accounts.MediaAccount account;
        private final Fj.i<kotlin.Pair<java.lang.String, java.lang.String>> additionalHTTPHeaders;
        private final boolean allowDismissAgeMismatchDialog;
        private final boolean allowNonActivityContext;
        private final com.apple.mediaservices.amskit.AMSKit amsKit;
        private final com.apple.mediaservices.amskit.authentication.AuthContext authContext;
        private final com.apple.mediaservices.amskit.bag.BagService bag;
        private final android.content.Context context;
        private final com.apple.mediaservices.amskit.idms.IdMSBagService idMSBagService;
        private final java.lang.String overrideA;
        private final com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler pageViewStateHandler;
        private final com.apple.mediaservices.amsuikit.pageview.Platform platform;
        private final Nj.G scope;
        private final java.lang.String userAgent;
        private final java.lang.String userAgentSuffix;

        public Options(android.content.Context r2, Nj.G r3, com.apple.mediaservices.amskit.AMSKit r4, com.apple.mediaservices.amskit.bag.BagService r5, com.apple.mediaservices.amskit.idms.IdMSBagService r6, com.apple.mediaservices.amskit.accounts.MediaAccount r7, com.apple.mediaservices.amsuikit.pageview.Platform r8, com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler r9, Fj.i<kotlin.Pair<java.lang.String, java.lang.String>> r10, java.lang.String r11, java.lang.String r12, boolean r13, com.apple.mediaservices.amskit.authentication.AuthContext r14, boolean r15, java.lang.String r16) {
                r1 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "scope"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "amsKit"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "bag"
                kotlin.jvm.internal.l.g(r5, r0)
                java.lang.String r0 = "idMSBagService"
                kotlin.jvm.internal.l.g(r6, r0)
                java.lang.String r0 = "platform"
                kotlin.jvm.internal.l.g(r8, r0)
                java.lang.String r0 = "pageViewStateHandler"
                kotlin.jvm.internal.l.g(r9, r0)
                java.lang.String r0 = "additionalHTTPHeaders"
                kotlin.jvm.internal.l.g(r10, r0)
                r1.<init>()
                r1.context = r2
                r1.scope = r3
                r1.amsKit = r4
                r1.bag = r5
                r1.idMSBagService = r6
                r1.account = r7
                r1.platform = r8
                r1.pageViewStateHandler = r9
                r1.additionalHTTPHeaders = r10
                r1.userAgent = r11
                r1.userAgentSuffix = r12
                r1.allowNonActivityContext = r13
                r1.authContext = r14
                r1.allowDismissAgeMismatchDialog = r15
                r2 = r16
                r1.overrideA = r2
                return
        }

        public /* synthetic */ Options(android.content.Context r19, Nj.G r20, com.apple.mediaservices.amskit.AMSKit r21, com.apple.mediaservices.amskit.bag.BagService r22, com.apple.mediaservices.amskit.idms.IdMSBagService r23, com.apple.mediaservices.amskit.accounts.MediaAccount r24, com.apple.mediaservices.amsuikit.pageview.Platform r25, com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler r26, Fj.i r27, java.lang.String r28, java.lang.String r29, boolean r30, com.apple.mediaservices.amskit.authentication.AuthContext r31, boolean r32, java.lang.String r33, int r34, kotlin.jvm.internal.C5263g r35) {
                r18 = this;
                r0 = r34
                r1 = r0 & 256(0x100, float:3.59E-43)
                if (r1 == 0) goto La
                Fj.d r1 = Fj.d.f4468a
                r11 = r1
                goto Lc
            La:
                r11 = r27
            Lc:
                r1 = r0 & 512(0x200, float:7.17E-43)
                r2 = 0
                if (r1 == 0) goto L13
                r12 = r2
                goto L15
            L13:
                r12 = r28
            L15:
                r1 = r0 & 1024(0x400, float:1.435E-42)
                if (r1 == 0) goto L1b
                r13 = r2
                goto L1d
            L1b:
                r13 = r29
            L1d:
                r1 = r0 & 2048(0x800, float:2.87E-42)
                r3 = 0
                if (r1 == 0) goto L24
                r14 = r3
                goto L26
            L24:
                r14 = r30
            L26:
                r1 = r0 & 4096(0x1000, float:5.74E-42)
                if (r1 == 0) goto L2c
                r15 = r2
                goto L2e
            L2c:
                r15 = r31
            L2e:
                r1 = r0 & 8192(0x2000, float:1.148E-41)
                if (r1 == 0) goto L35
                r16 = r3
                goto L37
            L35:
                r16 = r32
            L37:
                r0 = r0 & 16384(0x4000, float:2.2959E-41)
                if (r0 == 0) goto L50
                r17 = r2
                r3 = r19
                r4 = r20
                r5 = r21
                r6 = r22
                r7 = r23
                r8 = r24
                r9 = r25
                r10 = r26
                r2 = r18
                goto L64
            L50:
                r17 = r33
                r2 = r18
                r3 = r19
                r4 = r20
                r5 = r21
                r6 = r22
                r7 = r23
                r8 = r24
                r9 = r25
                r10 = r26
            L64:
                r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.Options copy$default(com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.Options r16, android.content.Context r17, Nj.G r18, com.apple.mediaservices.amskit.AMSKit r19, com.apple.mediaservices.amskit.bag.BagService r20, com.apple.mediaservices.amskit.idms.IdMSBagService r21, com.apple.mediaservices.amskit.accounts.MediaAccount r22, com.apple.mediaservices.amsuikit.pageview.Platform r23, com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler r24, Fj.i r25, java.lang.String r26, java.lang.String r27, boolean r28, com.apple.mediaservices.amskit.authentication.AuthContext r29, boolean r30, java.lang.String r31, int r32, java.lang.Object r33) {
                r0 = r16
                r1 = r32
                r2 = r1 & 1
                if (r2 == 0) goto Lb
                android.content.Context r2 = r0.context
                goto Ld
            Lb:
                r2 = r17
            Ld:
                r3 = r1 & 2
                if (r3 == 0) goto L14
                Nj.G r3 = r0.scope
                goto L16
            L14:
                r3 = r18
            L16:
                r4 = r1 & 4
                if (r4 == 0) goto L1d
                com.apple.mediaservices.amskit.AMSKit r4 = r0.amsKit
                goto L1f
            L1d:
                r4 = r19
            L1f:
                r5 = r1 & 8
                if (r5 == 0) goto L26
                com.apple.mediaservices.amskit.bag.BagService r5 = r0.bag
                goto L28
            L26:
                r5 = r20
            L28:
                r6 = r1 & 16
                if (r6 == 0) goto L2f
                com.apple.mediaservices.amskit.idms.IdMSBagService r6 = r0.idMSBagService
                goto L31
            L2f:
                r6 = r21
            L31:
                r7 = r1 & 32
                if (r7 == 0) goto L38
                com.apple.mediaservices.amskit.accounts.MediaAccount r7 = r0.account
                goto L3a
            L38:
                r7 = r22
            L3a:
                r8 = r1 & 64
                if (r8 == 0) goto L41
                com.apple.mediaservices.amsuikit.pageview.Platform r8 = r0.platform
                goto L43
            L41:
                r8 = r23
            L43:
                r9 = r1 & 128(0x80, float:1.8E-43)
                if (r9 == 0) goto L4a
                com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler r9 = r0.pageViewStateHandler
                goto L4c
            L4a:
                r9 = r24
            L4c:
                r10 = r1 & 256(0x100, float:3.59E-43)
                if (r10 == 0) goto L53
                Fj.i<kotlin.Pair<java.lang.String, java.lang.String>> r10 = r0.additionalHTTPHeaders
                goto L55
            L53:
                r10 = r25
            L55:
                r11 = r1 & 512(0x200, float:7.17E-43)
                if (r11 == 0) goto L5c
                java.lang.String r11 = r0.userAgent
                goto L5e
            L5c:
                r11 = r26
            L5e:
                r12 = r1 & 1024(0x400, float:1.435E-42)
                if (r12 == 0) goto L65
                java.lang.String r12 = r0.userAgentSuffix
                goto L67
            L65:
                r12 = r27
            L67:
                r13 = r1 & 2048(0x800, float:2.87E-42)
                if (r13 == 0) goto L6e
                boolean r13 = r0.allowNonActivityContext
                goto L70
            L6e:
                r13 = r28
            L70:
                r14 = r1 & 4096(0x1000, float:5.74E-42)
                if (r14 == 0) goto L77
                com.apple.mediaservices.amskit.authentication.AuthContext r14 = r0.authContext
                goto L79
            L77:
                r14 = r29
            L79:
                r15 = r1 & 8192(0x2000, float:1.148E-41)
                if (r15 == 0) goto L80
                boolean r15 = r0.allowDismissAgeMismatchDialog
                goto L82
            L80:
                r15 = r30
            L82:
                r1 = r1 & 16384(0x4000, float:2.2959E-41)
                if (r1 == 0) goto La9
                java.lang.String r1 = r0.overrideA
                r32 = r1
            L8a:
                r17 = r0
                r18 = r2
                r19 = r3
                r20 = r4
                r21 = r5
                r22 = r6
                r23 = r7
                r24 = r8
                r25 = r9
                r26 = r10
                r27 = r11
                r28 = r12
                r29 = r13
                r30 = r14
                r31 = r15
                goto Lac
            La9:
                r32 = r31
                goto L8a
            Lac:
                com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$Options r0 = r17.copy(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
                return r0
        }

        public final android.content.Context component1() {
                r0 = this;
                android.content.Context r0 = r0.context
                return r0
        }

        public final java.lang.String component10() {
                r0 = this;
                java.lang.String r0 = r0.userAgent
                return r0
        }

        public final java.lang.String component11() {
                r0 = this;
                java.lang.String r0 = r0.userAgentSuffix
                return r0
        }

        public final boolean component12() {
                r0 = this;
                boolean r0 = r0.allowNonActivityContext
                return r0
        }

        public final com.apple.mediaservices.amskit.authentication.AuthContext component13() {
                r0 = this;
                com.apple.mediaservices.amskit.authentication.AuthContext r0 = r0.authContext
                return r0
        }

        public final boolean component14() {
                r0 = this;
                boolean r0 = r0.allowDismissAgeMismatchDialog
                return r0
        }

        public final java.lang.String component15() {
                r0 = this;
                java.lang.String r0 = r0.overrideA
                return r0
        }

        public final Nj.G component2() {
                r0 = this;
                Nj.G r0 = r0.scope
                return r0
        }

        public final com.apple.mediaservices.amskit.AMSKit component3() {
                r0 = this;
                com.apple.mediaservices.amskit.AMSKit r0 = r0.amsKit
                return r0
        }

        public final com.apple.mediaservices.amskit.bag.BagService component4() {
                r0 = this;
                com.apple.mediaservices.amskit.bag.BagService r0 = r0.bag
                return r0
        }

        public final com.apple.mediaservices.amskit.idms.IdMSBagService component5() {
                r0 = this;
                com.apple.mediaservices.amskit.idms.IdMSBagService r0 = r0.idMSBagService
                return r0
        }

        public final com.apple.mediaservices.amskit.accounts.MediaAccount component6() {
                r0 = this;
                com.apple.mediaservices.amskit.accounts.MediaAccount r0 = r0.account
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.Platform component7() {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.Platform r0 = r0.platform
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler component8() {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler r0 = r0.pageViewStateHandler
                return r0
        }

        public final Fj.i<kotlin.Pair<java.lang.String, java.lang.String>> component9() {
                r0 = this;
                Fj.i<kotlin.Pair<java.lang.String, java.lang.String>> r0 = r0.additionalHTTPHeaders
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.Options copy(android.content.Context r18, Nj.G r19, com.apple.mediaservices.amskit.AMSKit r20, com.apple.mediaservices.amskit.bag.BagService r21, com.apple.mediaservices.amskit.idms.IdMSBagService r22, com.apple.mediaservices.amskit.accounts.MediaAccount r23, com.apple.mediaservices.amsuikit.pageview.Platform r24, com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler r25, Fj.i<kotlin.Pair<java.lang.String, java.lang.String>> r26, java.lang.String r27, java.lang.String r28, boolean r29, com.apple.mediaservices.amskit.authentication.AuthContext r30, boolean r31, java.lang.String r32) {
                r17 = this;
                java.lang.String r0 = "context"
                r2 = r18
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "scope"
                r3 = r19
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "amsKit"
                r4 = r20
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "bag"
                r5 = r21
                kotlin.jvm.internal.l.g(r5, r0)
                java.lang.String r0 = "idMSBagService"
                r6 = r22
                kotlin.jvm.internal.l.g(r6, r0)
                java.lang.String r0 = "platform"
                r8 = r24
                kotlin.jvm.internal.l.g(r8, r0)
                java.lang.String r0 = "pageViewStateHandler"
                r9 = r25
                kotlin.jvm.internal.l.g(r9, r0)
                java.lang.String r0 = "additionalHTTPHeaders"
                r10 = r26
                kotlin.jvm.internal.l.g(r10, r0)
                com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$Options r1 = new com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$Options
                r7 = r23
                r11 = r27
                r12 = r28
                r13 = r29
                r14 = r30
                r15 = r31
                r16 = r32
                r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
                return r1
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.Options
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$Options r5 = (com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.Options) r5
                android.content.Context r1 = r4.context
                android.content.Context r3 = r5.context
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                Nj.G r1 = r4.scope
                Nj.G r3 = r5.scope
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                com.apple.mediaservices.amskit.AMSKit r1 = r4.amsKit
                com.apple.mediaservices.amskit.AMSKit r3 = r5.amsKit
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L2d
                return r2
            L2d:
                com.apple.mediaservices.amskit.bag.BagService r1 = r4.bag
                com.apple.mediaservices.amskit.bag.BagService r3 = r5.bag
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L38
                return r2
            L38:
                com.apple.mediaservices.amskit.idms.IdMSBagService r1 = r4.idMSBagService
                com.apple.mediaservices.amskit.idms.IdMSBagService r3 = r5.idMSBagService
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L43
                return r2
            L43:
                com.apple.mediaservices.amskit.accounts.MediaAccount r1 = r4.account
                com.apple.mediaservices.amskit.accounts.MediaAccount r3 = r5.account
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L4e
                return r2
            L4e:
                com.apple.mediaservices.amsuikit.pageview.Platform r1 = r4.platform
                com.apple.mediaservices.amsuikit.pageview.Platform r3 = r5.platform
                if (r1 == r3) goto L55
                return r2
            L55:
                com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler r1 = r4.pageViewStateHandler
                com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler r3 = r5.pageViewStateHandler
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L60
                return r2
            L60:
                Fj.i<kotlin.Pair<java.lang.String, java.lang.String>> r1 = r4.additionalHTTPHeaders
                Fj.i<kotlin.Pair<java.lang.String, java.lang.String>> r3 = r5.additionalHTTPHeaders
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L6b
                return r2
            L6b:
                java.lang.String r1 = r4.userAgent
                java.lang.String r3 = r5.userAgent
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L76
                return r2
            L76:
                java.lang.String r1 = r4.userAgentSuffix
                java.lang.String r3 = r5.userAgentSuffix
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L81
                return r2
            L81:
                boolean r1 = r4.allowNonActivityContext
                boolean r3 = r5.allowNonActivityContext
                if (r1 == r3) goto L88
                return r2
            L88:
                com.apple.mediaservices.amskit.authentication.AuthContext r1 = r4.authContext
                com.apple.mediaservices.amskit.authentication.AuthContext r3 = r5.authContext
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L93
                return r2
            L93:
                boolean r1 = r4.allowDismissAgeMismatchDialog
                boolean r3 = r5.allowDismissAgeMismatchDialog
                if (r1 == r3) goto L9a
                return r2
            L9a:
                java.lang.String r4 = r4.overrideA
                java.lang.String r5 = r5.overrideA
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto La5
                return r2
            La5:
                return r0
        }

        public final com.apple.mediaservices.amskit.accounts.MediaAccount getAccount() {
                r0 = this;
                com.apple.mediaservices.amskit.accounts.MediaAccount r0 = r0.account
                return r0
        }

        public final Fj.i<kotlin.Pair<java.lang.String, java.lang.String>> getAdditionalHTTPHeaders() {
                r0 = this;
                Fj.i<kotlin.Pair<java.lang.String, java.lang.String>> r0 = r0.additionalHTTPHeaders
                return r0
        }

        public final boolean getAllowDismissAgeMismatchDialog() {
                r0 = this;
                boolean r0 = r0.allowDismissAgeMismatchDialog
                return r0
        }

        public final boolean getAllowNonActivityContext() {
                r0 = this;
                boolean r0 = r0.allowNonActivityContext
                return r0
        }

        public final com.apple.mediaservices.amskit.AMSKit getAmsKit() {
                r0 = this;
                com.apple.mediaservices.amskit.AMSKit r0 = r0.amsKit
                return r0
        }

        public final com.apple.mediaservices.amskit.authentication.AuthContext getAuthContext() {
                r0 = this;
                com.apple.mediaservices.amskit.authentication.AuthContext r0 = r0.authContext
                return r0
        }

        public final com.apple.mediaservices.amskit.bag.BagService getBag() {
                r0 = this;
                com.apple.mediaservices.amskit.bag.BagService r0 = r0.bag
                return r0
        }

        public final android.content.Context getContext() {
                r0 = this;
                android.content.Context r0 = r0.context
                return r0
        }

        public final com.apple.mediaservices.amskit.idms.IdMSBagService getIdMSBagService() {
                r0 = this;
                com.apple.mediaservices.amskit.idms.IdMSBagService r0 = r0.idMSBagService
                return r0
        }

        public final java.lang.String getOverrideA() {
                r0 = this;
                java.lang.String r0 = r0.overrideA
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler getPageViewStateHandler() {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler r0 = r0.pageViewStateHandler
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.Platform getPlatform() {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.Platform r0 = r0.platform
                return r0
        }

        public final Nj.G getScope() {
                r0 = this;
                Nj.G r0 = r0.scope
                return r0
        }

        public final java.lang.String getUserAgent() {
                r0 = this;
                java.lang.String r0 = r0.userAgent
                return r0
        }

        public final java.lang.String getUserAgentSuffix() {
                r0 = this;
                java.lang.String r0 = r0.userAgentSuffix
                return r0
        }

        public int hashCode() {
                r4 = this;
                android.content.Context r0 = r4.context
                int r0 = r0.hashCode()
                r1 = 31
                int r0 = r0 * r1
                Nj.G r2 = r4.scope
                int r2 = r2.hashCode()
                int r2 = r2 + r0
                int r2 = r2 * r1
                com.apple.mediaservices.amskit.AMSKit r0 = r4.amsKit
                int r0 = r0.hashCode()
                int r0 = r0 + r2
                int r0 = r0 * r1
                com.apple.mediaservices.amskit.bag.BagService r2 = r4.bag
                int r2 = r2.hashCode()
                int r2 = r2 + r0
                int r2 = r2 * r1
                com.apple.mediaservices.amskit.idms.IdMSBagService r0 = r4.idMSBagService
                int r0 = r0.hashCode()
                int r0 = r0 + r2
                int r0 = r0 * r1
                com.apple.mediaservices.amskit.accounts.MediaAccount r2 = r4.account
                r3 = 0
                if (r2 != 0) goto L30
                r2 = r3
                goto L34
            L30:
                int r2 = r2.hashCode()
            L34:
                int r0 = r0 + r2
                int r0 = r0 * r1
                com.apple.mediaservices.amsuikit.pageview.Platform r2 = r4.platform
                int r2 = r2.hashCode()
                int r2 = r2 + r0
                int r2 = r2 * r1
                com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler r0 = r4.pageViewStateHandler
                int r0 = r0.hashCode()
                int r0 = r0 + r2
                int r0 = r0 * r1
                Fj.i<kotlin.Pair<java.lang.String, java.lang.String>> r2 = r4.additionalHTTPHeaders
                int r2 = r2.hashCode()
                int r2 = r2 + r0
                int r2 = r2 * r1
                java.lang.String r0 = r4.userAgent
                if (r0 != 0) goto L54
                r0 = r3
                goto L58
            L54:
                int r0 = r0.hashCode()
            L58:
                int r2 = r2 + r0
                int r2 = r2 * r1
                java.lang.String r0 = r4.userAgentSuffix
                if (r0 != 0) goto L60
                r0 = r3
                goto L64
            L60:
                int r0 = r0.hashCode()
            L64:
                int r2 = r2 + r0
                int r2 = r2 * r1
                boolean r0 = r4.allowNonActivityContext
                int r0 = F9.j.b(r2, r1, r0)
                com.apple.mediaservices.amskit.authentication.AuthContext r2 = r4.authContext
                if (r2 != 0) goto L72
                r2 = r3
                goto L76
            L72:
                int r2 = r2.hashCode()
            L76:
                int r0 = r0 + r2
                int r0 = r0 * r1
                boolean r2 = r4.allowDismissAgeMismatchDialog
                int r0 = F9.j.b(r0, r1, r2)
                java.lang.String r4 = r4.overrideA
                if (r4 != 0) goto L83
                goto L87
            L83:
                int r3 = r4.hashCode()
            L87:
                int r0 = r0 + r3
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Options(context="
                r0.<init>(r1)
                android.content.Context r1 = r2.context
                r0.append(r1)
                java.lang.String r1 = ", scope="
                r0.append(r1)
                Nj.G r1 = r2.scope
                r0.append(r1)
                java.lang.String r1 = ", amsKit="
                r0.append(r1)
                com.apple.mediaservices.amskit.AMSKit r1 = r2.amsKit
                r0.append(r1)
                java.lang.String r1 = ", bag="
                r0.append(r1)
                com.apple.mediaservices.amskit.bag.BagService r1 = r2.bag
                r0.append(r1)
                java.lang.String r1 = ", idMSBagService="
                r0.append(r1)
                com.apple.mediaservices.amskit.idms.IdMSBagService r1 = r2.idMSBagService
                r0.append(r1)
                java.lang.String r1 = ", account="
                r0.append(r1)
                com.apple.mediaservices.amskit.accounts.MediaAccount r1 = r2.account
                r0.append(r1)
                java.lang.String r1 = ", platform="
                r0.append(r1)
                com.apple.mediaservices.amsuikit.pageview.Platform r1 = r2.platform
                r0.append(r1)
                java.lang.String r1 = ", pageViewStateHandler="
                r0.append(r1)
                com.apple.mediaservices.amsuikit.pageview.IPageViewStateHandler r1 = r2.pageViewStateHandler
                r0.append(r1)
                java.lang.String r1 = ", additionalHTTPHeaders="
                r0.append(r1)
                Fj.i<kotlin.Pair<java.lang.String, java.lang.String>> r1 = r2.additionalHTTPHeaders
                r0.append(r1)
                java.lang.String r1 = ", userAgent="
                r0.append(r1)
                java.lang.String r1 = r2.userAgent
                r0.append(r1)
                java.lang.String r1 = ", userAgentSuffix="
                r0.append(r1)
                java.lang.String r1 = r2.userAgentSuffix
                r0.append(r1)
                java.lang.String r1 = ", allowNonActivityContext="
                r0.append(r1)
                boolean r1 = r2.allowNonActivityContext
                r0.append(r1)
                java.lang.String r1 = ", authContext="
                r0.append(r1)
                com.apple.mediaservices.amskit.authentication.AuthContext r1 = r2.authContext
                r0.append(r1)
                java.lang.String r1 = ", allowDismissAgeMismatchDialog="
                r0.append(r1)
                boolean r1 = r2.allowDismissAgeMismatchDialog
                r0.append(r1)
                java.lang.String r1 = ", overrideA="
                r0.append(r1)
                java.lang.String r2 = r2.overrideA
                r1 = 41
                java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type[] r0 = com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r1 = com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.Interactive     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r1 = com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.Silent     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.mediaservices.amskit.authentication.AuthenticateRequest$Type r1 = com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type.SilentPreferred     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$performCredentialsAuthentication$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask", f = "UICredentialsAuthenticationTask.kt", l = {175}, m = "performCredentialsAuthentication")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask this$0;

        public AnonymousClass1(com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                r6.result = r7
                int r7 = r6.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r7 = r7 | r0
                r6.label = r7
                com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask r0 = r6.this$0
                r3 = 0
                r4 = 0
                r1 = 0
                r2 = 0
                r5 = r6
                java.lang.Object r6 = com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.access$performCredentialsAuthentication(r0, r1, r2, r3, r4, r5)
                return r6
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$performInternal$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask", f = "UICredentialsAuthenticationTask.kt", l = {87, 94, 100, 104, 120}, m = "performInternal")
    public static final class C42751 extends p150gi.c {
        java.lang.Object L$0;
        java.lang.Object L$1;
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask this$0;

        public C42751(com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.C42751> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.access$performInternal(r2, r0, r0, r0, r1)
                return r1
        }
    }

    static {
            com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask r0 = new com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask
            r0.<init>()
            com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.INSTANCE = r0
            return
    }

    private UICredentialsAuthenticationTask() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.accounts.MediaAccount a(com.apple.mediaservices.amskit.authentication.AuthenticateResult r0) {
            com.apple.mediaservices.amskit.accounts.MediaAccount r0 = performCredentialsAuthentication$lambda$8(r0)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$performCredentialsAuthentication(com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask r0, com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.Options r1, java.lang.String r2, com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type r3, p308oi.l r4, kotlin.coroutines.Continuation r5) {
            java.lang.Object r0 = r0.performCredentialsAuthentication(r1, r2, r3, r4, r5)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$performInternal(com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask r0, com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.Options r1, com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type r2, p308oi.l r3, kotlin.coroutines.Continuation r4) {
            java.lang.Object r0 = r0.performInternal(r1, r2, r3, r4)
            return r0
    }

    private final com.apple.mediaservices.amskit.bindings.Expected<java.lang.String> getCkToken(com.apple.mediaservices.amskit.accounts.MediaAccount r3) throws com.apple.mediaservices.amskit.AMSException {
            r2 = this;
            r2 = 0
            if (r3 != 0) goto Lf
            com.apple.mediaservices.amskit.bindings.Expected$Failure r3 = new com.apple.mediaservices.amskit.bindings.Expected$Failure
            java.lang.String r0 = "Account is null"
            com.apple.mediaservices.amskit.AMSException r2 = getCkToken$lambda$9(r0, r2)
            r3.<init>(r2)
            return r3
        Lf:
            boolean r0 = r3.getIsLocal()
            if (r0 == 0) goto L21
            com.apple.mediaservices.amskit.bindings.Expected$Failure r3 = new com.apple.mediaservices.amskit.bindings.Expected$Failure
            java.lang.String r0 = "Account is local"
            com.apple.mediaservices.amskit.AMSException r2 = getCkToken$lambda$9(r0, r2)
            r3.<init>(r2)
            return r3
        L21:
            java.lang.String r0 = "com.apple.gs.ck"
            com.apple.mediaservices.amskit.datastorage.AMSAny r3 = r3.getProperty(r0)
            com.apple.mediaservices.amskit.datastorage.AMSAny r0 = new com.apple.mediaservices.amskit.datastorage.AMSAny
            r0.<init>(r2)
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 == 0) goto L3e
            com.apple.mediaservices.amskit.bindings.Expected$Failure r3 = new com.apple.mediaservices.amskit.bindings.Expected$Failure
            java.lang.String r0 = "Account is missing continuation key"
            com.apple.mediaservices.amskit.AMSException r2 = getCkToken$lambda$9(r0, r2)
            r3.<init>(r2)
            return r3
        L3e:
            gk.c$a r0 = gk.AbstractC5005c.f58899d     // Catch: java.lang.IllegalArgumentException -> L65 p044bk.i -> L72
            r1 = 1
            java.lang.String r2 = com.apple.mediaservices.amskit.datastorage.AMSAny.toJson$default(r3, r2, r1, r2)     // Catch: java.lang.IllegalArgumentException -> L65 p044bk.i -> L72
            gk.l r2 = r0.e(r2)     // Catch: java.lang.IllegalArgumentException -> L65 p044bk.i -> L72
            gk.B r2 = gk.m.l(r2)     // Catch: java.lang.IllegalArgumentException -> L65 p044bk.i -> L72
            boolean r3 = r2.f()     // Catch: java.lang.IllegalArgumentException -> L65 p044bk.i -> L72
            if (r3 == 0) goto L5d
            com.apple.mediaservices.amskit.bindings.Expected$Success r3 = new com.apple.mediaservices.amskit.bindings.Expected$Success     // Catch: java.lang.IllegalArgumentException -> L65 p044bk.i -> L72
            java.lang.String r2 = r2.d()     // Catch: java.lang.IllegalArgumentException -> L65 p044bk.i -> L72
            r3.<init>(r2)     // Catch: java.lang.IllegalArgumentException -> L65 p044bk.i -> L72
            return r3
        L5d:
            java.lang.String r2 = "ckToken is not a string"
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch: java.lang.IllegalArgumentException -> L65 p044bk.i -> L72
            r3.<init>(r2)     // Catch: java.lang.IllegalArgumentException -> L65 p044bk.i -> L72
            throw r3     // Catch: java.lang.IllegalArgumentException -> L65 p044bk.i -> L72
        L65:
            r2 = move-exception
            com.apple.mediaservices.amskit.bindings.Expected$Failure r3 = new com.apple.mediaservices.amskit.bindings.Expected$Failure
            java.lang.String r0 = "ck token json type is invalid"
            com.apple.mediaservices.amskit.AMSException r2 = getCkToken$lambda$9(r0, r2)
            r3.<init>(r2)
            goto L7e
        L72:
            r2 = move-exception
            com.apple.mediaservices.amskit.bindings.Expected$Failure r3 = new com.apple.mediaservices.amskit.bindings.Expected$Failure
            java.lang.String r0 = "ck token json serialization failed"
            com.apple.mediaservices.amskit.AMSException r2 = getCkToken$lambda$9(r0, r2)
            r3.<init>(r2)
        L7e:
            return r3
    }

    private static final com.apple.mediaservices.amskit.AMSException getCkToken$lambda$9(java.lang.String r10, java.lang.Throwable r11) {
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.l.g(r10, r0)
            com.apple.mediaservices.amskit.AMSException r1 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r2 = com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidArgument
            com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.Generic
            r8 = 40
            r9 = 0
            r5 = 0
            r7 = 0
            r4 = r10
            r6 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return r1
    }

    private final java.lang.Object performCredentialsAuthentication(com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.Options r6, java.lang.String r7, com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type r8, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewState, kotlin.Unit> r9, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r10) {
            r5 = this;
            boolean r0 = r10 instanceof com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r10
            com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$performCredentialsAuthentication$1 r0 = (com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$performCredentialsAuthentication$1 r0 = new com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$performCredentialsAuthentication$1
            r0.<init>(r5, r10)
        L18:
            java.lang.Object r5 = r0.result
            fi.a r10 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L30
            if (r1 != r2) goto L28
            p020ai.r.b(r5)
            goto La4
        L28:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L30:
            p020ai.r.b(r5)
            com.apple.mediaservices.amskit.accounts.MediaAccount r5 = r6.getAccount()
            if (r5 == 0) goto Lb1
            com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask$Options$Companion r5 = com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask.Options.Companion
            com.apple.mediaservices.amskit.idms.IdMSBagService r5 = r6.getIdMSBagService()
            com.apple.mediaservices.amskit.bag.BagService r1 = r6.getBag()
            com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask$OptionsBuilder r3 = new com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask$OptionsBuilder
            java.lang.String r4 = ""
            r3.<init>(r5, r1, r4)
            r3.setCanMakeAccountActive(r2)
            com.apple.mediaservices.amskit.authentication.AccountCredential r5 = new com.apple.mediaservices.amskit.authentication.AccountCredential
            com.apple.mediaservices.amskit.authentication.AccountCredential$Type r1 = com.apple.mediaservices.amskit.authentication.AccountCredential.Type.CKToken
            r5.<init>(r7, r1)
            r3.setCredential(r5)
            com.apple.mediaservices.amskit.accounts.MediaAccount r5 = r6.getAccount()
            com.apple.mediaservices.amskit.accounts.AccountIdentity r5 = r5.getIdentity()
            java.lang.String r5 = r5.getUsername()
            r3.setUserName(r5)
            Fj.i r5 = r6.getAdditionalHTTPHeaders()
            r3.withAdditionalHTTPHeaders(r5)
            java.lang.String r5 = r6.getUserAgent()
            r3.setUserAgent(r5)
            java.lang.String r5 = r6.getUserAgentSuffix()
            r3.setUserAgentSuffix(r5)
            java.lang.String r5 = r6.getOverrideA()
            if (r5 == 0) goto L84
            r3.withAOverride(r5)
        L84:
            if (r9 == 0) goto L8e
            com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler r5 = new com.apple.mediaservices.amsuikit.pageview.authentication.AuthenticationHandler
            r5.<init>(r6, r9)
            r3.setHandler(r5)
        L8e:
            r3.setType(r8)
            com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask$Options r5 = r3.build()
            com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask r7 = com.apple.mediaservices.amskit.authentication.credentials.CredentialsAuthenticateTask.INSTANCE
            com.apple.mediaservices.amskit.AMSKit r6 = r6.getAmsKit()
            r0.label = r2
            java.lang.Object r5 = r7.perform(r6, r5, r0)
            if (r5 != r10) goto La4
            return r10
        La4:
            com.apple.mediaservices.amskit.bindings.Expected r5 = (com.apple.mediaservices.amskit.bindings.Expected) r5
            Ba.q r6 = new Ba.q
            r7 = 7
            r6.<init>(r7)
            com.apple.mediaservices.amskit.bindings.Expected r5 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r5, r6)
            return r5
        Lb1:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "account should never be null here"
            r5.<init>(r6)
            throw r5
    }

    private static final com.apple.mediaservices.amskit.accounts.MediaAccount performCredentialsAuthentication$lambda$8(com.apple.mediaservices.amskit.authentication.AuthenticateResult r1) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amskit.accounts.MediaAccount r1 = r1.getAccount()
            return r1
    }

    private final java.lang.Object performInternal(com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.Options r9, com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type r10, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewState, kotlin.Unit> r11, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r12) {
            r8 = this;
            boolean r0 = r12 instanceof com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.C42751
            if (r0 == 0) goto L14
            r0 = r12
            com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$performInternal$1 r0 = (com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.C42751) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$performInternal$1 r0 = new com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$performInternal$1
            r0.<init>(r8, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.result
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.label
            r7 = 5
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L57
            if (r1 == r5) goto L53
            if (r1 == r4) goto L4f
            if (r1 == r3) goto L4b
            if (r1 == r2) goto L3d
            if (r1 != r7) goto L35
            p020ai.r.b(r12)
            return r12
        L35:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3d:
            java.lang.Object r9 = r6.L$1
            r11 = r9
            oi.l r11 = (p308oi.l) r11
            java.lang.Object r9 = r6.L$0
            com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask$Options r9 = (com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.Options) r9
            p020ai.r.b(r12)
            r1 = r8
            goto L91
        L4b:
            p020ai.r.b(r12)
            return r12
        L4f:
            p020ai.r.b(r12)
            return r12
        L53:
            p020ai.r.b(r12)
            return r12
        L57:
            p020ai.r.b(r12)
            int[] r12 = com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.WhenMappings.$EnumSwitchMapping$0
            int r1 = r10.ordinal()
            r12 = r12[r1]
            if (r12 == r5) goto L11f
            if (r12 == r4) goto Le4
            if (r12 != r3) goto Lde
            com.apple.mediaservices.amskit.accounts.MediaAccount r12 = r9.getAccount()
            com.apple.mediaservices.amskit.bindings.Expected r12 = r8.getCkToken(r12)
            boolean r1 = r12 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r1 == 0) goto Lc3
            com.apple.mediaservices.amskit.bindings.Expected$Success r12 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r12
            java.lang.Object r12 = r12.getValue()
            r3 = r12
            java.lang.String r3 = (java.lang.String) r3
            r6.L$0 = r9
            r6.L$1 = r11
            r6.label = r2
            r1 = r8
            r2 = r9
            r4 = r10
            r5 = r11
            java.lang.Object r12 = r1.performCredentialsAuthentication(r2, r3, r4, r5, r6)
            if (r12 != r0) goto L8f
            goto L129
        L8f:
            r9 = r2
            r11 = r5
        L91:
            com.apple.mediaservices.amskit.bindings.Expected r12 = (com.apple.mediaservices.amskit.bindings.Expected) r12
            boolean r8 = r12 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r8 == 0) goto L98
            return r12
        L98:
            boolean r8 = r12 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r8 == 0) goto Lbd
            r8 = r12
            com.apple.mediaservices.amskit.bindings.Expected$Failure r8 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r8
            com.apple.mediaservices.amskit.AMSException r10 = r8.getException()
            boolean r10 = r1.shouldContinueToLoudAuth(r10)
            if (r10 != 0) goto Laa
            return r12
        Laa:
            r8.getException()
            r8 = 0
            r6.L$0 = r8
            r6.L$1 = r8
            r6.label = r7
            java.lang.Object r8 = com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt.performAuthWithUI(r9, r11, r6)
            if (r8 != r0) goto Lbc
            goto L129
        Lbc:
            return r8
        Lbd:
            ai.n r8 = new ai.n
            r8.<init>()
            throw r8
        Lc3:
            r2 = r9
            r5 = r11
            boolean r8 = r12 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r8 == 0) goto Ld8
            com.apple.mediaservices.amskit.bindings.Expected$Failure r12 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r12
            r12.getException()
            r6.label = r3
            java.lang.Object r8 = com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt.performAuthWithUI(r2, r5, r6)
            if (r8 != r0) goto Ld7
            goto L129
        Ld7:
            return r8
        Ld8:
            ai.n r8 = new ai.n
            r8.<init>()
            throw r8
        Lde:
            ai.n r8 = new ai.n
            r8.<init>()
            throw r8
        Le4:
            r1 = r8
            r2 = r9
            r5 = r11
            r8 = r4
            r4 = r10
            com.apple.mediaservices.amskit.accounts.MediaAccount r9 = r2.getAccount()
            com.apple.mediaservices.amskit.bindings.Expected r9 = r1.getCkToken(r9)
            boolean r10 = r9 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
            if (r10 == 0) goto L108
            com.apple.mediaservices.amskit.bindings.Expected$Success r9 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r9
            java.lang.Object r9 = r9.getValue()
            r3 = r9
            java.lang.String r3 = (java.lang.String) r3
            r6.label = r8
            java.lang.Object r8 = r1.performCredentialsAuthentication(r2, r3, r4, r5, r6)
            if (r8 != r0) goto L107
            goto L129
        L107:
            return r8
        L108:
            boolean r8 = r9 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
            if (r8 == 0) goto L119
            com.apple.mediaservices.amskit.bindings.Expected$Failure r9 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r9
            com.apple.mediaservices.amskit.AMSException r8 = r9.getException()
            com.apple.mediaservices.amskit.bindings.Expected$Companion r9 = com.apple.mediaservices.amskit.bindings.Expected.Companion
            com.apple.mediaservices.amskit.bindings.Expected r8 = r9.failure(r8)
            return r8
        L119:
            ai.n r8 = new ai.n
            r8.<init>()
            throw r8
        L11f:
            r2 = r9
            r8 = r11
            r6.label = r5
            java.lang.Object r8 = com.apple.mediaservices.amsuikit.pageview.authentication.LoudAuthenticationKt.performAuthWithUI(r2, r8, r6)
            if (r8 != r0) goto L12a
        L129:
            return r0
        L12a:
            return r8
    }

    private final boolean shouldContinueToLoudAuth(com.apple.mediaservices.amskit.AMSException r5) {
            r4 = this;
            Fj.i r4 = com.apple.mediaservices.amskit.AMSExceptionKt.amsErrorsSequence(r5)
            java.util.Iterator r4 = r4.iterator()
        L8:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L4b
            java.lang.Object r0 = r4.next()
            com.apple.mediaservices.amskit.AMSException r0 = (com.apple.mediaservices.amskit.AMSException) r0
            if (r0 == 0) goto L8
            long r0 = r0.errorCode
            com.apple.mediaservices.amskit.AMSException$ErrorCode r2 = com.apple.mediaservices.amskit.AMSException.ErrorCode.idmsAccountLoginFailed
            int r2 = r2.value
            long r2 = (long) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L8
            Fj.i r4 = com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTaskKt.access$httpCodeSequence(r5)
            java.util.Iterator r4 = r4.iterator()
        L29:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L43
            java.lang.Object r5 = r4.next()
            r0 = r5
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1 = 500(0x1f4, float:7.0E-43)
            if (r1 > r0) goto L29
            r1 = 600(0x258, float:8.41E-43)
            if (r0 >= r1) goto L29
            goto L44
        L43:
            r5 = 0
        L44:
            java.lang.Integer r5 = (java.lang.Integer) r5
            if (r5 == 0) goto L49
            goto L4b
        L49:
            r4 = 1
            return r4
        L4b:
            r4 = 0
            return r4
    }

    public final java.lang.Object perform(com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.Options r1, com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type r2, p308oi.l<? super com.apple.mediaservices.amsuikit.pageview.PageViewState, kotlin.Unit> r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r4) {
            r0 = this;
            java.lang.Object r0 = r0.performInternal(r1, r2, r3, r4)
            return r0
    }

    public final java.lang.Object performNonInteractive(com.apple.mediaservices.amsuikit.pageview.authentication.UICredentialsAuthenticationTask.Options r2, com.apple.mediaservices.amskit.authentication.AuthenticateRequest.Type r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.accounts.MediaAccount>> r4) {
            r1 = this;
            r0 = 0
            java.lang.Object r1 = r1.performInternal(r2, r3, r0, r4)
            return r1
    }
}
