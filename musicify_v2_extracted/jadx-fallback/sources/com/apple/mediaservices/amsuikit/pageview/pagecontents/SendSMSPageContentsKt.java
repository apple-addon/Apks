package com.apple.mediaservices.amsuikit.pageview.pagecontents;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0001\u001a\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H\u0000¨\u0006\b"}, d2 = {"handleSendSMSPage", "", "pageViewContents", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "url", "", "isSendSMSURL", "", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SendSMSPageContentsKt {
    public static final void handleSendSMSPage(com.apple.mediaservices.amsuikit.pageview.PageViewContents r14, java.lang.String r15) {
            java.lang.String r0 = "pageViewContents"
            kotlin.jvm.internal.l.g(r14, r0)
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r15, r0)
            android.net.Uri r0 = android.net.Uri.parse(r15)
            java.lang.String r1 = "carrierId"
            java.lang.String r1 = r0.getQueryParameter(r1)
            if (r1 == 0) goto L5b
            java.lang.String r2 = "carrierName"
            java.lang.String r2 = r0.getQueryParameter(r2)
            if (r2 == 0) goto L45
            java.lang.String r3 = "productCode"
            java.lang.String r0 = r0.getQueryParameter(r3)
            if (r0 == 0) goto L2f
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$SendSMS r15 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$SendSMS
            r15.<init>(r0, r1, r2)
            r14.updateDisplayPage(r15)
            return
        L2f:
            com.apple.mediaservices.amskit.AMSException r3 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r4 = com.apple.mediaservices.amskit.AMSException.ErrorCode.channelLinkParamsMissing
            com.apple.mediaservices.amskit.AMSException$Category r5 = com.apple.mediaservices.amskit.AMSException.Category.ChannelLink
            java.lang.String r14 = "productCode is missing in url = "
            java.lang.String r6 = r14.concat(r15)
            r10 = 56
            r11 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            throw r3
        L45:
            com.apple.mediaservices.amskit.AMSException r4 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r5 = com.apple.mediaservices.amskit.AMSException.ErrorCode.channelLinkParamsMissing
            com.apple.mediaservices.amskit.AMSException$Category r6 = com.apple.mediaservices.amskit.AMSException.Category.ChannelLink
            java.lang.String r14 = "carrierName is missing in url = "
            java.lang.String r7 = r14.concat(r15)
            r11 = 56
            r12 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            throw r4
        L5b:
            com.apple.mediaservices.amskit.AMSException r5 = new com.apple.mediaservices.amskit.AMSException
            com.apple.mediaservices.amskit.AMSException$ErrorCode r6 = com.apple.mediaservices.amskit.AMSException.ErrorCode.channelLinkParamsMissing
            com.apple.mediaservices.amskit.AMSException$Category r7 = com.apple.mediaservices.amskit.AMSException.Category.ChannelLink
            java.lang.String r14 = "carrierId is missing in url = "
            java.lang.String r8 = r14.concat(r15)
            r12 = 56
            r13 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)
            throw r5
    }

    public static final boolean isSendSMSURL(java.lang.String r2) {
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.g(r2, r0)
            android.net.Uri r2 = android.net.Uri.parse(r2)
            java.lang.String r2 = r2.getPath()
            r0 = 0
            if (r2 == 0) goto L17
            java.lang.String r1 = "channel/send-sms"
            boolean r2 = Gj.w.x(r2, r1, r0)
            return r2
        L17:
            return r0
    }
}
