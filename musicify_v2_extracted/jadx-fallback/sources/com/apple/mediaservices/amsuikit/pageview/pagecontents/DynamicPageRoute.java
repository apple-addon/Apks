package com.apple.mediaservices.amsuikit.pageview.pagecontents;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/pagecontents/DynamicPageRoute;", "", "<init>", "(Ljava/lang/String;I)V", "ChannelLink", "MarketingItem", "SendSMS", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum DynamicPageRoute extends java.lang.Enum<com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute[] $VALUES = null;
    public static final com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute ChannelLink = null;
    public static final com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute MarketingItem = null;
    public static final com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute SendSMS = null;

    private static final /* synthetic */ com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute[] $values() {
            com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute r0 = com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute.ChannelLink
            com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute r1 = com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute.MarketingItem
            com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute r2 = com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute.SendSMS
            com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute[] r0 = new com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute[]{r0, r1, r2}
            return r0
    }

    static {
            com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute r0 = new com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute
            java.lang.String r1 = "ChannelLink"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute.ChannelLink = r0
            com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute r0 = new com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute
            java.lang.String r1 = "MarketingItem"
            r2 = 1
            r0.<init>(r1, r2)
            com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute.MarketingItem = r0
            com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute r0 = new com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute
            java.lang.String r1 = "SendSMS"
            r2 = 2
            r0.<init>(r1, r2)
            com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute.SendSMS = r0
            com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute[] r0 = $values()
            com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute.$ENTRIES = r0
            return
    }

    private DynamicPageRoute(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static p169hi.a<com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute> getEntries() {
            hi.a r0 = com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute.$ENTRIES
            return r0
    }

    public static com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute> r0 = com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute r1 = (com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute) r1
            return r1
    }

    public static com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute[] values() {
            com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute[] r0 = com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute[] r0 = (com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageRoute[]) r0
            return r0
    }
}
