package com.apple.mediaservices.amsuikit.pageview.pagecontents;

import ai.C8537n;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.PageViewContext;
import com.apple.mediaservices.amsuikit.pageview.PageViewStyle;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001\u001a \u0010\b\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\u000b"}, m26487d2 = {"handleDynamicPageStyle", "", TtmlNode.TAG_STYLE, "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$DynamicPage;", "pageViewContents", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "pageViewContext", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "handleDynamicPage", "url", "", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DynamicPageContentsKt {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DynamicPageRoute.values().length];
            try {
                iArr[DynamicPageRoute.ChannelLink.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DynamicPageRoute.MarketingItem.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DynamicPageRoute.SendSMS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void handleDynamicPage(PageViewContents pageViewContents, String url, PageViewContext pageViewContext) {
        C19981l.m26525g(pageViewContents, "pageViewContents");
        C19981l.m26525g(url, "url");
        C19981l.m26525g(pageViewContext, "pageViewContext");
        DynamicPageRoute dynamicPageRoute = DynamicPageRouteKt.dynamicPageRoute(url);
        int i10 = dynamicPageRoute == null ? -1 : WhenMappings.$EnumSwitchMapping$0[dynamicPageRoute.ordinal()];
        if (i10 == -1) {
            throw new AMSException(AMSException.ErrorCode.notSupported, AMSException.Category.Generic, "Dynamic page doesn't support url = ".concat(url), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null);
        }
        if (i10 == 1) {
            ChannelLinkPageContentsKt.handleChannelLinkPage(pageViewContents, url, pageViewContext);
        } else if (i10 == 2) {
            MarketingItemPageContentsKt.handleMarketingItemPage(pageViewContents, url, pageViewContext);
        } else {
            if (i10 != 3) {
                throw new C8537n();
            }
            SendSMSPageContentsKt.handleSendSMSPage(pageViewContents, url);
        }
    }

    public static final void handleDynamicPageStyle(PageViewStyle.DynamicPage style, PageViewContents pageViewContents, PageViewContext pageViewContext) {
        C19981l.m26525g(style, "style");
        C19981l.m26525g(pageViewContents, "pageViewContents");
        C19981l.m26525g(pageViewContext, "pageViewContext");
        handleDynamicPage(pageViewContents, style.getGotoString(), pageViewContext);
    }
}
