package com.apple.mediaservices.amsuikit.pageview;

import android.net.Uri;
import com.apple.mediaservices.amskit.AMSErrorCode;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p149Gj.EnumC1726q;
import p150H.C1787a;
import p195J3.C2448C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003JI\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006 "}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters;", "", "placement", "", "productCode", "serviceType", "subscriptionId", MVPDLinkQueryParameters.TOKEN, "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPlacement", "()Ljava/lang/String;", "getProductCode", "getServiceType", "getSubscriptionId", "getToken", "getUrl", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class ChannelLinkParameters {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String placement;
    private final String productCode;
    private final String serviceType;
    private final String subscriptionId;
    private final String token;
    private final String url;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\bJ\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¢\u0006\u0002\b\u000b¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters$Companion;", "", "<init>", "()V", "isChannelLinkURL", "", "url", "", "isChannelLinkURL$AMSUIKit_release", "parseChannelLinkParameters", "Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters;", "parseChannelLinkParameters$AMSUIKit_release", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final boolean isChannelLinkURL$AMSUIKit_release(String url) {
            C19981l.m26525g(url, "url");
            EnumC1726q option = EnumC1726q.IGNORE_CASE;
            C19981l.m26525g(option, "option");
            int iM2951a = option.m2951a();
            if ((iM2951a & 2) != 0) {
                iM2951a |= 64;
            }
            Pattern patternCompile = Pattern.compile(".*one.apple.com.*/carrier?", iM2951a);
            C19981l.m26524f(patternCompile, "compile(...)");
            int iM2951a2 = option.m2951a();
            if ((iM2951a2 & 2) != 0) {
                iM2951a2 |= 64;
            }
            Pattern patternCompile2 = Pattern.compile(".*(?:(apps|fitness|tv|music).apple|(link|connect).icloud).com/\\w+/(carrier|subscription/link)", iM2951a2);
            C19981l.m26524f(patternCompile2, "compile(...)");
            return patternCompile.matcher(url).find() || patternCompile2.matcher(url).find();
        }

        public final ChannelLinkParameters parseChannelLinkParameters$AMSUIKit_release(String url) {
            C19981l.m26525g(url, "url");
            Uri uri = Uri.parse(url);
            String queryParameter = uri.getQueryParameter(CarrierLinkQueryParameters.ADAM_ID);
            if (queryParameter == null) {
                queryParameter = uri.getQueryParameter("id");
            }
            String str = queryParameter;
            if (str == null) {
                throw new AMSException(AMSErrorCode.ChannelLink.ChannelLinkParamsMissing, "Subscription identifier not found in url = ".concat(url), "", (Throwable) null, (AMSAnyMap) null);
            }
            String queryParameter2 = uri.getQueryParameter("p");
            if (queryParameter2 == null) {
                queryParameter2 = uri.getQueryParameter("product");
            }
            String str2 = queryParameter2;
            if (str2 == null) {
                throw new AMSException(AMSErrorCode.ChannelLink.ProductCodeMissing, "Product code not found in url = ".concat(url), "", (Throwable) null, (AMSAnyMap) null);
            }
            PlacementType placementTypeFromUrl = PlacementType.INSTANCE.fromUrl(uri);
            return new ChannelLinkParameters(placementTypeFromUrl.getPlacement(), str2, placementTypeFromUrl.getServiceType(), str, uri.getQueryParameter(MVPDLinkQueryParameters.TOKEN), url);
        }

        private Companion() {
        }
    }

    public ChannelLinkParameters(String placement, String productCode, String serviceType, String subscriptionId, String str, String str2) {
        C19981l.m26525g(placement, "placement");
        C19981l.m26525g(productCode, "productCode");
        C19981l.m26525g(serviceType, "serviceType");
        C19981l.m26525g(subscriptionId, "subscriptionId");
        this.placement = placement;
        this.productCode = productCode;
        this.serviceType = serviceType;
        this.subscriptionId = subscriptionId;
        this.token = str;
        this.url = str2;
    }

    public static /* synthetic */ ChannelLinkParameters copy$default(ChannelLinkParameters channelLinkParameters, String str, String str2, String str3, String str4, String str5, String str6, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = channelLinkParameters.placement;
        }
        if ((i10 & 2) != 0) {
            str2 = channelLinkParameters.productCode;
        }
        if ((i10 & 4) != 0) {
            str3 = channelLinkParameters.serviceType;
        }
        if ((i10 & 8) != 0) {
            str4 = channelLinkParameters.subscriptionId;
        }
        if ((i10 & 16) != 0) {
            str5 = channelLinkParameters.token;
        }
        if ((i10 & 32) != 0) {
            str6 = channelLinkParameters.url;
        }
        String str7 = str5;
        String str8 = str6;
        return channelLinkParameters.copy(str, str2, str3, str4, str7, str8);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlacement() {
        return this.placement;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductCode() {
        return this.productCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getServiceType() {
        return this.serviceType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getToken() {
        return this.token;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final ChannelLinkParameters copy(String placement, String productCode, String serviceType, String subscriptionId, String token, String url) {
        C19981l.m26525g(placement, "placement");
        C19981l.m26525g(productCode, "productCode");
        C19981l.m26525g(serviceType, "serviceType");
        C19981l.m26525g(subscriptionId, "subscriptionId");
        return new ChannelLinkParameters(placement, productCode, serviceType, subscriptionId, token, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChannelLinkParameters)) {
            return false;
        }
        ChannelLinkParameters channelLinkParameters = (ChannelLinkParameters) other;
        return C19981l.m26521c(this.placement, channelLinkParameters.placement) && C19981l.m26521c(this.productCode, channelLinkParameters.productCode) && C19981l.m26521c(this.serviceType, channelLinkParameters.serviceType) && C19981l.m26521c(this.subscriptionId, channelLinkParameters.subscriptionId) && C19981l.m26521c(this.token, channelLinkParameters.token) && C19981l.m26521c(this.url, channelLinkParameters.url);
    }

    public final String getPlacement() {
        return this.placement;
    }

    public final String getProductCode() {
        return this.productCode;
    }

    public final String getServiceType() {
        return this.serviceType;
    }

    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int iM3853a = C2448C.m3853a(C2448C.m3853a(C2448C.m3853a(this.placement.hashCode() * 31, 31, this.productCode), 31, this.serviceType), 31, this.subscriptionId);
        String str = this.token;
        int iHashCode = (iM3853a + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.url;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ChannelLinkParameters(placement=");
        sb2.append(this.placement);
        sb2.append(", productCode=");
        sb2.append(this.productCode);
        sb2.append(", serviceType=");
        sb2.append(this.serviceType);
        sb2.append(", subscriptionId=");
        sb2.append(this.subscriptionId);
        sb2.append(", token=");
        sb2.append(this.token);
        sb2.append(", url=");
        return C1787a.m3020f(sb2, this.url, ')');
    }

    public /* synthetic */ ChannelLinkParameters(String str, String str2, String str3, String str4, String str5, String str6, int i10, C19976g c19976g) {
        this(str, str2, str3, str4, (i10 & 16) != 0 ? null : str5, str6);
    }
}
