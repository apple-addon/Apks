package com.apple.mediaservices.amsuikit.pageview.pagecontents;

import Gj.w;
import android.net.Uri;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0001\u001a\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0000¨\u0006\b"}, d2 = {"handleSendSMSPage", "", "pageViewContents", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "url", "", "isSendSMSURL", "", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SendSMSPageContentsKt {
    public static final void handleSendSMSPage(PageViewContents pageViewContents, String url) {
        l.g(pageViewContents, "pageViewContents");
        l.g(url, "url");
        Uri uri = Uri.parse(url);
        String queryParameter = uri.getQueryParameter("carrierId");
        if (queryParameter == null) {
            throw new AMSException(AMSException.ErrorCode.channelLinkParamsMissing, AMSException.Category.ChannelLink, "carrierId is missing in url = ".concat(url), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null);
        }
        String queryParameter2 = uri.getQueryParameter("carrierName");
        if (queryParameter2 == null) {
            throw new AMSException(AMSException.ErrorCode.channelLinkParamsMissing, AMSException.Category.ChannelLink, "carrierName is missing in url = ".concat(url), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null);
        }
        String queryParameter3 = uri.getQueryParameter("productCode");
        if (queryParameter3 == null) {
            throw new AMSException(AMSException.ErrorCode.channelLinkParamsMissing, AMSException.Category.ChannelLink, "productCode is missing in url = ".concat(url), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null);
        }
        pageViewContents.updateDisplayPage(new PageViewContents.DisplayPage.SendSMS(queryParameter3, queryParameter, queryParameter2));
    }

    public static final boolean isSendSMSURL(String url) {
        l.g(url, "url");
        String path = Uri.parse(url).getPath();
        if (path != null) {
            return w.x(path, "channel/send-sms", false);
        }
        return false;
    }
}
