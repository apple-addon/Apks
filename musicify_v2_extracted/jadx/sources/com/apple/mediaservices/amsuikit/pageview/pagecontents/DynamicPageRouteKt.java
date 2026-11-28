package com.apple.mediaservices.amsuikit.pageview.pagecontents;

import com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, d2 = {"dynamicPageRoute", "Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/DynamicPageRoute;", "url", "", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DynamicPageRouteKt {
    public static final DynamicPageRoute dynamicPageRoute(String url) {
        l.g(url, "url");
        if (ChannelLinkParameters.INSTANCE.isChannelLinkURL$AMSUIKit_release(url)) {
            return DynamicPageRoute.ChannelLink;
        }
        if (MarketingItemPageContentsKt.isMarketingItemURL(url)) {
            return DynamicPageRoute.MarketingItem;
        }
        if (SendSMSPageContentsKt.isSendSMSURL(url)) {
            return DynamicPageRoute.SendSMS;
        }
        return null;
    }
}
