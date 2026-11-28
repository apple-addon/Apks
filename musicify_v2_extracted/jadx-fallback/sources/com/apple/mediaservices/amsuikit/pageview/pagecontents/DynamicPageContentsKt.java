package com.apple.mediaservices.amsuikit.pageview.pagecontents;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001\u001a \u0010\b\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\u000b"}, d2 = {"handleDynamicPageStyle", "", "style", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$DynamicPage;", "pageViewContents", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "pageViewContext", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "handleDynamicPage", "url", "", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DynamicPageContentsKt {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute[] r0 = com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute r1 = com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute.ChannelLink     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute r1 = com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute.MarketingItem     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute r1 = com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute.SendSMS     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageContentsKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    public static final void handleDynamicPage(com.apple.mediaservices.amsuikit.pageview.PageViewContents r9, java.lang.String r10, com.apple.mediaservices.amsuikit.pageview.PageViewContext r11) {
            java.lang.String r0 = "pageViewContents"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "pageViewContext"
            kotlin.jvm.internal.l.g(r11, r0)
            com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute r0 = com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRouteKt.dynamicPageRoute(r10)
            r1 = -1
            if (r0 != 0) goto L18
            r0 = r1
            goto L20
        L18:
            int[] r2 = com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageContentsKt.WhenMappings.$EnumSwitchMapping$0
            int r0 = r0.ordinal()
            r0 = r2[r0]
        L20:
            if (r0 == r1) goto L3d
            r1 = 1
            if (r0 == r1) goto L39
            r1 = 2
            if (r0 == r1) goto L35
            r11 = 3
            if (r0 != r11) goto L2f
            com.apple.mediaservices.amsuikit.pageview.pagecontents.SendSMSPageContentsKt.handleSendSMSPage(r9, r10)
            return
        L2f:
            ai.n r9 = new ai.n
            r9.<init>()
            throw r9
        L35:
            com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt.handleMarketingItemPage(r9, r10, r11)
            return
        L39:
            com.apple.mediaservices.amsuikit.pageview.pagecontents.ChannelLinkPageContentsKt.handleChannelLinkPage(r9, r10, r11)
            return
        L3d:
            com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.notSupported
            com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Generic
            java.lang.String r9 = "Dynamic page doesn't support url = "
            java.lang.String r3 = r9.concat(r10)
            r7 = 56
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            throw r0
    }

    public static final void handleDynamicPageStyle(com.apple.mediaservices.amsuikit.pageview.PageViewStyle.DynamicPage r1, com.apple.mediaservices.amsuikit.pageview.PageViewContents r2, com.apple.mediaservices.amsuikit.pageview.PageViewContext r3) {
            java.lang.String r0 = "style"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "pageViewContents"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "pageViewContext"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r1 = r1.getGotoString()
            handleDynamicPage(r2, r1, r3)
            return
    }
}
