package com.apple.mediaservices.amsuikit.pageview.pagecontents;

import bi.C10076o;
import com.apple.applemediaservices.amsuikit.C15686R;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters;
import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.PageViewContext;
import com.apple.mediaservices.amsuikit.pageview.PageViewStyle;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p361R4.C5017n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001\u001a \u0010\b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\u000b"}, m26487d2 = {"handleChannelLinkStyle", "", "pageViewContents", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", TtmlNode.TAG_STYLE, "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$ChannelLink;", "pageViewContext", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "handleChannelLinkPage", "url", "", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ChannelLinkPageContentsKt {
    public static final void handleChannelLinkPage(PageViewContents pageViewContents, String url, PageViewContext pageViewContext) {
        C19981l.m26525g(pageViewContents, "pageViewContents");
        C19981l.m26525g(url, "url");
        C19981l.m26525g(pageViewContext, "pageViewContext");
        try {
            handleChannelLinkStyle(pageViewContents, new PageViewStyle.ChannelLink(ChannelLinkParameters.INSTANCE.parseChannelLinkParameters$AMSUIKit_release(url)), pageViewContext);
        } catch (AMSException e10) {
            pageViewContents.updateDisplayPage(new PageViewContents.DisplayPage.Error(C15686R.string.subscription_not_found, e10, null));
        }
    }

    public static final void handleChannelLinkStyle(PageViewContents pageViewContents, PageViewStyle.ChannelLink style, PageViewContext pageViewContext) {
        C19981l.m26525g(pageViewContents, "pageViewContents");
        C19981l.m26525g(style, "style");
        C19981l.m26525g(pageViewContext, "pageViewContext");
        ChannelLinkParameters channelLinkParameters = style.getChannelLinkParameters();
        ArrayList arrayListM14392v = C10076o.m14392v(new Pair("productCode", channelLinkParameters.getProductCode()), new Pair("subscriptionId", channelLinkParameters.getSubscriptionId()));
        if (channelLinkParameters.getToken() != null) {
            arrayListM14392v.add(new Pair(MVPDLinkQueryParameters.TOKEN, channelLinkParameters.getToken()));
        }
        MarketingItemPageContentsKt.handleMarketingItemPage(pageViewContext, arrayListM14392v, null, channelLinkParameters.getPlacement(), channelLinkParameters.getServiceType(), channelLinkParameters.getUrl(), new C5017n(pageViewContents, 10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleChannelLinkStyle$lambda$0(PageViewContents pageViewContents, PageViewContents.DisplayPage it) {
        C19981l.m26525g(it, "it");
        pageViewContents.updateDisplayPage(it);
        return Unit.f64582a;
    }
}
