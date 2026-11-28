package com.apple.mediaservices.amsuikit.pageview.endpoints;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/endpoints/BagKeys;", "", "<init>", "()V", "CHANNEL_SEND_SMS", "", "CHANNEL_VERIFY_SMS", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class BagKeys {
    public static final java.lang.String CHANNEL_SEND_SMS = "sendSMSCode";
    public static final java.lang.String CHANNEL_VERIFY_SMS = "verifySMSCode";
    public static final com.apple.mediaservices.amsuikit.pageview.endpoints.BagKeys INSTANCE = null;

    static {
            com.apple.mediaservices.amsuikit.pageview.endpoints.BagKeys r0 = new com.apple.mediaservices.amsuikit.pageview.endpoints.BagKeys
            r0.<init>()
            com.apple.mediaservices.amsuikit.pageview.endpoints.BagKeys.INSTANCE = r0
            return
    }

    private BagKeys() {
            r0 = this;
            r0.<init>()
            return
    }
}
