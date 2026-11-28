package com.apple.mediaservices.amsuikit.pageview.pagecontents;

import android.net.Uri;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1732w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0001\u001a\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0000¨\u0006\b"}, m26487d2 = {"handleSendSMSPage", "", "pageViewContents", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "url", "", "isSendSMSURL", "", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SendSMSPageContentsKt {
    public static final void handleSendSMSPage(PageViewContents pageViewContents, String url) {
        C19981l.m26525g(pageViewContents, "pageViewContents");
        C19981l.m26525g(url, "url");
        Uri uri = Uri.parse(url);
        String queryParameter = uri.getQueryParameter("carrierId");
        if (queryParameter == null) {
            throw new AMSException(AMSException.ErrorCode.channelLinkParamsMissing, AMSException.Category.ChannelLink, "carrierId is missing in url = ".concat(url), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null);
        }
        String queryParameter2 = uri.getQueryParameter("carrierName");
        if (queryParameter2 == null) {
            throw new AMSException(AMSException.ErrorCode.channelLinkParamsMissing, AMSException.Category.ChannelLink, "carrierName is missing in url = ".concat(url), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null);
        }
        String queryParameter3 = uri.getQueryParameter("productCode");
        if (queryParameter3 == null) {
            throw new AMSException(AMSException.ErrorCode.channelLinkParamsMissing, AMSException.Category.ChannelLink, "productCode is missing in url = ".concat(url), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null);
        }
        pageViewContents.updateDisplayPage(new PageViewContents.DisplayPage.SendSMS(queryParameter3, queryParameter, queryParameter2));
    }

    public static final boolean isSendSMSURL(String url) {
        C19981l.m26525g(url, "url");
        String path = Uri.parse(url).getPath();
        if (path != null) {
            return C1732w.m2979x(path, "channel/send-sms", false);
        }
        return false;
    }
}
