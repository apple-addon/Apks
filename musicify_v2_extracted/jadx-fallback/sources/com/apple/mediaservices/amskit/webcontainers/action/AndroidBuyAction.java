package com.apple.mediaservices.amskit.webcontainers.action;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u0010\u001a\"\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0018\u00010\nj\u0004\u0018\u0001`\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/action/AndroidBuyAction;", "", "<init>", "()V", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "LQj/j0;", "Ljava/lang/ref/WeakReference;", "Landroid/content/Context;", "activityContextHint", "Lkotlin/Function2;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "Lcom/apple/mediaservices/amskit/webcontainers/WebClientContext;", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebAction;", "Lcom/apple/mediaservices/amskit/webcontainers/WebActionFactory;", "makeFactory", "(Lcom/apple/mediaservices/amskit/AMSKit;LQj/j0;)Loi/p;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidBuyAction {
    public static final com.apple.mediaservices.amskit.webcontainers.action.AndroidBuyAction INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.mediaservices.amskit.BillingMode[] r0 = com.apple.mediaservices.amskit.BillingMode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.mediaservices.amskit.BillingMode r1 = com.apple.mediaservices.amskit.BillingMode.PlayStore     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.mediaservices.amskit.BillingMode r1 = com.apple.mediaservices.amskit.BillingMode.Apple     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.mediaservices.amskit.BillingMode r1 = com.apple.mediaservices.amskit.BillingMode.None     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.mediaservices.amskit.webcontainers.action.AndroidBuyAction.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            com.apple.mediaservices.amskit.webcontainers.action.AndroidBuyAction r0 = new com.apple.mediaservices.amskit.webcontainers.action.AndroidBuyAction
            r0.<init>()
            com.apple.mediaservices.amskit.webcontainers.action.AndroidBuyAction.INSTANCE = r0
            return
    }

    private AndroidBuyAction() {
            r0 = this;
            r0.<init>()
            return
    }

    public final p308oi.p<com.apple.mediaservices.amskit.datastorage.AMSAnyMap, com.apple.mediaservices.amskit.webcontainers.WebClientContext, com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.webcontainers.IWebAction>> makeFactory(com.apple.mediaservices.amskit.AMSKit r2, Qj.j0<java.lang.ref.WeakReference<android.content.Context>> r3) {
            r1 = this;
            java.lang.String r1 = "amsKit"
            kotlin.jvm.internal.l.g(r2, r1)
            java.lang.String r1 = "activityContextHint"
            kotlin.jvm.internal.l.g(r3, r1)
            com.apple.mediaservices.amskit.AndroidOptions r1 = r2.getAndroidOptions$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.BillingMode r1 = r1.getBillingMode()
            int[] r0 = com.apple.mediaservices.amskit.webcontainers.action.AndroidBuyAction.WhenMappings.$EnumSwitchMapping$0
            int r1 = r1.ordinal()
            r1 = r0[r1]
            r0 = 1
            if (r1 == r0) goto L32
            r2 = 2
            if (r1 == r2) goto L2b
            r2 = 3
            if (r1 != r2) goto L25
            r1 = 0
            return r1
        L25:
            ai.n r1 = new ai.n
            r1.<init>()
            throw r1
        L2b:
            com.apple.mediaservices.amskit.webcontainers.action.AppleBuyAction$Companion r1 = com.apple.mediaservices.amskit.webcontainers.action.AppleBuyAction.Companion
            oi.p r1 = r1.makeFactory()
            return r1
        L32:
            com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction$Companion r1 = com.apple.mediaservices.amskit.webcontainers.action.PlayStoreBuyAction.Companion
            oi.p r1 = r1.makeFactory(r2, r3)
            return r1
    }
}
