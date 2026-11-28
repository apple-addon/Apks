package com.apple.mediaservices.amsuikit.pageview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JI\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006 "}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters;", "", "placement", "", "productCode", "serviceType", "subscriptionId", "token", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPlacement", "()Ljava/lang/String;", "getProductCode", "getServiceType", "getSubscriptionId", "getToken", "getUrl", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChannelLinkParameters {
    public static final int $stable = 0;
    public static final com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters.Companion Companion = null;
    private final java.lang.String placement;
    private final java.lang.String productCode;
    private final java.lang.String serviceType;
    private final java.lang.String subscriptionId;
    private final java.lang.String token;
    private final java.lang.String url;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\bJ\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters$Companion;", "", "<init>", "()V", "isChannelLinkURL", "", "url", "", "isChannelLinkURL$AMSUIKit_release", "parseChannelLinkParameters", "Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters;", "parseChannelLinkParameters$AMSUIKit_release", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final boolean isChannelLinkURL$AMSUIKit_release(java.lang.String r4) {
                r3 = this;
                java.lang.String r3 = "url"
                kotlin.jvm.internal.l.g(r4, r3)
                Gj.q r3 = Gj.q.IGNORE_CASE
                java.lang.String r0 = "option"
                kotlin.jvm.internal.l.g(r3, r0)
                int r0 = r3.a()
                r1 = r0 & 2
                if (r1 == 0) goto L16
                r0 = r0 | 64
            L16:
                java.lang.String r1 = ".*one.apple.com.*/carrier?"
                java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r1, r0)
                java.lang.String r1 = "compile(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                int r3 = r3.a()
                r2 = r3 & 2
                if (r2 == 0) goto L2b
                r3 = r3 | 64
            L2b:
                java.lang.String r2 = ".*(?:(apps|fitness|tv|music).apple|(link|connect).icloud).com/\\w+/(carrier|subscription/link)"
                java.util.regex.Pattern r3 = java.util.regex.Pattern.compile(r2, r3)
                kotlin.jvm.internal.l.f(r3, r1)
                java.util.regex.Matcher r0 = r0.matcher(r4)
                boolean r0 = r0.find()
                if (r0 != 0) goto L4b
                java.util.regex.Matcher r3 = r3.matcher(r4)
                boolean r3 = r3.find()
                if (r3 == 0) goto L49
                goto L4b
            L49:
                r3 = 0
                return r3
            L4b:
                r3 = 1
                return r3
        }

        public final com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters parseChannelLinkParameters$AMSUIKit_release(java.lang.String r9) {
                r8 = this;
                java.lang.String r8 = "url"
                kotlin.jvm.internal.l.g(r9, r8)
                android.net.Uri r8 = android.net.Uri.parse(r9)
                java.lang.String r0 = "a"
                java.lang.String r0 = r8.getQueryParameter(r0)
                if (r0 != 0) goto L17
                java.lang.String r0 = "id"
                java.lang.String r0 = r8.getQueryParameter(r0)
            L17:
                r5 = r0
                if (r5 == 0) goto L59
                java.lang.String r0 = "p"
                java.lang.String r0 = r8.getQueryParameter(r0)
                if (r0 != 0) goto L28
                java.lang.String r0 = "product"
                java.lang.String r0 = r8.getQueryParameter(r0)
            L28:
                r3 = r0
                if (r3 == 0) goto L46
                com.apple.mediaservices.amsuikit.pageview.PlacementType$Companion r0 = com.apple.mediaservices.amsuikit.pageview.PlacementType.Companion
                com.apple.mediaservices.amsuikit.pageview.PlacementType r0 = r0.fromUrl(r8)
                com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters r1 = new com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters
                java.lang.String r2 = r0.getPlacement()
                java.lang.String r4 = r0.getServiceType()
                java.lang.String r0 = "token"
                java.lang.String r6 = r8.getQueryParameter(r0)
                r7 = r9
                r1.<init>(r2, r3, r4, r5, r6, r7)
                return r1
            L46:
                r7 = r9
                com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink r1 = com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink.ProductCodeMissing
                java.lang.String r8 = "Product code not found in url = "
                java.lang.String r2 = r8.concat(r7)
                com.apple.mediaservices.amskit.AMSException r0 = new com.apple.mediaservices.amskit.AMSException
                java.lang.String r3 = ""
                r4 = 0
                r5 = 0
                r0.<init>(r1, r2, r3, r4, r5)
                throw r0
            L59:
                r7 = r9
                com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink r2 = com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink.ChannelLinkParamsMissing
                java.lang.String r8 = "Subscription identifier not found in url = "
                java.lang.String r3 = r8.concat(r7)
                com.apple.mediaservices.amskit.AMSException r1 = new com.apple.mediaservices.amskit.AMSException
                java.lang.String r4 = ""
                r5 = 0
                r6 = 0
                r1.<init>(r2, r3, r4, r5, r6)
                throw r1
        }
    }

    static {
            com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters$Companion r0 = new com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters.Companion = r0
            return
    }

    public ChannelLinkParameters(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7) {
            r1 = this;
            java.lang.String r0 = "placement"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "productCode"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "serviceType"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "subscriptionId"
            kotlin.jvm.internal.l.g(r5, r0)
            r1.<init>()
            r1.placement = r2
            r1.productCode = r3
            r1.serviceType = r4
            r1.subscriptionId = r5
            r1.token = r6
            r1.url = r7
            return
    }

    public /* synthetic */ ChannelLinkParameters(java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, int r14, kotlin.jvm.internal.C5263g r15) {
            r7 = this;
            r14 = r14 & 16
            if (r14 == 0) goto L5
            r12 = 0
        L5:
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters copy$default(com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, int r7, java.lang.Object r8) {
            r8 = r7 & 1
            if (r8 == 0) goto L6
            java.lang.String r1 = r0.placement
        L6:
            r8 = r7 & 2
            if (r8 == 0) goto Lc
            java.lang.String r2 = r0.productCode
        Lc:
            r8 = r7 & 4
            if (r8 == 0) goto L12
            java.lang.String r3 = r0.serviceType
        L12:
            r8 = r7 & 8
            if (r8 == 0) goto L18
            java.lang.String r4 = r0.subscriptionId
        L18:
            r8 = r7 & 16
            if (r8 == 0) goto L1e
            java.lang.String r5 = r0.token
        L1e:
            r7 = r7 & 32
            if (r7 == 0) goto L24
            java.lang.String r6 = r0.url
        L24:
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            r2 = r0
            com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters r0 = r2.copy(r3, r4, r5, r6, r7, r8)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.placement
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.productCode
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.serviceType
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.subscriptionId
            return r0
    }

    public final java.lang.String component5() {
            r0 = this;
            java.lang.String r0 = r0.token
            return r0
    }

    public final java.lang.String component6() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public final com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters copy(java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13) {
            r7 = this;
            java.lang.String r7 = "placement"
            kotlin.jvm.internal.l.g(r8, r7)
            java.lang.String r7 = "productCode"
            kotlin.jvm.internal.l.g(r9, r7)
            java.lang.String r7 = "serviceType"
            kotlin.jvm.internal.l.g(r10, r7)
            java.lang.String r7 = "subscriptionId"
            kotlin.jvm.internal.l.g(r11, r7)
            com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters r0 = new com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters r5 = (com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters) r5
            java.lang.String r1 = r4.placement
            java.lang.String r3 = r5.placement
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.productCode
            java.lang.String r3 = r5.productCode
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r1 = r4.serviceType
            java.lang.String r3 = r5.serviceType
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.String r1 = r4.subscriptionId
            java.lang.String r3 = r5.subscriptionId
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.String r1 = r4.token
            java.lang.String r3 = r5.token
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.lang.String r4 = r4.url
            java.lang.String r5 = r5.url
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L4e
            return r2
        L4e:
            return r0
    }

    public final java.lang.String getPlacement() {
            r0 = this;
            java.lang.String r0 = r0.placement
            return r0
    }

    public final java.lang.String getProductCode() {
            r0 = this;
            java.lang.String r0 = r0.productCode
            return r0
    }

    public final java.lang.String getServiceType() {
            r0 = this;
            java.lang.String r0 = r0.serviceType
            return r0
    }

    public final java.lang.String getSubscriptionId() {
            r0 = this;
            java.lang.String r0 = r0.subscriptionId
            return r0
    }

    public final java.lang.String getToken() {
            r0 = this;
            java.lang.String r0 = r0.token
            return r0
    }

    public final java.lang.String getUrl() {
            r0 = this;
            java.lang.String r0 = r0.url
            return r0
    }

    public int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.placement
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r4.productCode
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r4.serviceType
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r4.subscriptionId
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r2 = r4.token
            r3 = 0
            if (r2 != 0) goto L22
            r2 = r3
            goto L26
        L22:
            int r2 = r2.hashCode()
        L26:
            int r0 = r0 + r2
            int r0 = r0 * r1
            java.lang.String r4 = r4.url
            if (r4 != 0) goto L2d
            goto L31
        L2d:
            int r3 = r4.hashCode()
        L31:
            int r0 = r0 + r3
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ChannelLinkParameters(placement="
            r0.<init>(r1)
            java.lang.String r1 = r2.placement
            r0.append(r1)
            java.lang.String r1 = ", productCode="
            r0.append(r1)
            java.lang.String r1 = r2.productCode
            r0.append(r1)
            java.lang.String r1 = ", serviceType="
            r0.append(r1)
            java.lang.String r1 = r2.serviceType
            r0.append(r1)
            java.lang.String r1 = ", subscriptionId="
            r0.append(r1)
            java.lang.String r1 = r2.subscriptionId
            r0.append(r1)
            java.lang.String r1 = ", token="
            r0.append(r1)
            java.lang.String r1 = r2.token
            r0.append(r1)
            java.lang.String r1 = ", url="
            r0.append(r1)
            java.lang.String r2 = r2.url
            r1 = 41
            java.lang.String r2 = H.C1151a.f(r0, r2, r1)
            return r2
    }
}
