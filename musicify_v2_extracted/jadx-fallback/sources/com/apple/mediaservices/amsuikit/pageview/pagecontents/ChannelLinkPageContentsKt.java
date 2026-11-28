package com.apple.mediaservices.amsuikit.pageview.pagecontents;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001\u001a \u0010\b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\u000b"}, d2 = {"handleChannelLinkStyle", "", "pageViewContents", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "style", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$ChannelLink;", "pageViewContext", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "handleChannelLinkPage", "url", "", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChannelLinkPageContentsKt {
    public static /* synthetic */ kotlin.Unit a(com.apple.mediaservices.amsuikit.pageview.PageViewContents r0, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage r1) {
            kotlin.Unit r0 = handleChannelLinkStyle$lambda$0(r0, r1)
            return r0
    }

    public static final void handleChannelLinkPage(com.apple.mediaservices.amsuikit.pageview.PageViewContents r2, java.lang.String r3, com.apple.mediaservices.amsuikit.pageview.PageViewContext r4) {
            java.lang.String r0 = "pageViewContents"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "pageViewContext"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters$Companion r0 = com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters.Companion     // Catch: com.apple.mediaservices.amskit.AMSException -> L1e
            com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters r3 = r0.parseChannelLinkParameters$AMSUIKit_release(r3)     // Catch: com.apple.mediaservices.amskit.AMSException -> L1e
            com.apple.mediaservices.amsuikit.pageview.PageViewStyle$ChannelLink r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewStyle$ChannelLink     // Catch: com.apple.mediaservices.amskit.AMSException -> L1e
            r0.<init>(r3)     // Catch: com.apple.mediaservices.amskit.AMSException -> L1e
            handleChannelLinkStyle(r2, r0, r4)     // Catch: com.apple.mediaservices.amskit.AMSException -> L1e
            return
        L1e:
            r3 = move-exception
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error r4 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error
            int r0 = com.apple.applemediaservices.amsuikit.R.string.subscription_not_found
            r1 = 0
            r4.<init>(r0, r3, r1)
            r2.updateDisplayPage(r4)
            return
    }

    public static final void handleChannelLinkStyle(com.apple.mediaservices.amsuikit.pageview.PageViewContents r8, com.apple.mediaservices.amsuikit.pageview.PageViewStyle.ChannelLink r9, com.apple.mediaservices.amsuikit.pageview.PageViewContext r10) {
            java.lang.String r0 = "pageViewContents"
            kotlin.jvm.internal.l.g(r8, r0)
            java.lang.String r0 = "style"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "pageViewContext"
            kotlin.jvm.internal.l.g(r10, r0)
            com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters r9 = r9.getChannelLinkParameters()
            java.lang.String r0 = r9.getProductCode()
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "productCode"
            r1.<init>(r2, r0)
            java.lang.String r0 = r9.getSubscriptionId()
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.String r3 = "subscriptionId"
            r2.<init>(r3, r0)
            kotlin.Pair[] r0 = new kotlin.Pair[]{r1, r2}
            java.util.ArrayList r2 = p042bi.o.v(r0)
            java.lang.String r0 = r9.getToken()
            if (r0 == 0) goto L45
            java.lang.String r0 = r9.getToken()
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r3 = "token"
            r1.<init>(r3, r0)
            r2.add(r1)
        L45:
            java.lang.String r4 = r9.getPlacement()
            java.lang.String r5 = r9.getServiceType()
            java.lang.String r6 = r9.getUrl()
            R4.n r7 = new R4.n
            r9 = 10
            r7.<init>(r8, r9)
            r3 = 0
            r1 = r10
            com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt.handleMarketingItemPage(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    private static final kotlin.Unit handleChannelLinkStyle$lambda$0(com.apple.mediaservices.amsuikit.pageview.PageViewContents r1, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage r2) {
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.updateDisplayPage(r2)
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
