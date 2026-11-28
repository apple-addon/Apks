package com.apple.mediaservices.amsuikit.pageview.pagecontents;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"dynamicPageRoute", "Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/DynamicPageRoute;", "url", "", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DynamicPageRouteKt {
    public static final com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute dynamicPageRoute(java.lang.String r1) {
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters$Companion r0 = com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters.Companion
            boolean r0 = r0.isChannelLinkURL$AMSUIKit_release(r1)
            if (r0 == 0) goto L10
            com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute r1 = com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute.ChannelLink
            return r1
        L10:
            boolean r0 = com.apple.mediaservices.amsuikit.pageview.pagecontents.MarketingItemPageContentsKt.isMarketingItemURL(r1)
            if (r0 == 0) goto L19
            com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute r1 = com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute.MarketingItem
            return r1
        L19:
            boolean r1 = com.apple.mediaservices.amsuikit.pageview.pagecontents.SendSMSPageContentsKt.isSendSMSURL(r1)
            if (r1 == 0) goto L22
            com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute r1 = com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute.SendSMS
            return r1
        L22:
            r1 = 0
            return r1
    }
}
