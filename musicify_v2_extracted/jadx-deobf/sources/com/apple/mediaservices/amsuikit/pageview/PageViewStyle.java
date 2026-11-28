package com.apple.mediaservices.amsuikit.pageview;

import com.apple.mediaservices.amskit.dialoghandling.DialogRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;", "", "BagURL", "IdMSBagURL", "URL", "DynamicPage", "ChannelLink", "Dialog", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$BagURL;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$ChannelLink;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$Dialog;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$DynamicPage;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$IdMSBagURL;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$URL;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public interface PageViewStyle {

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$BagURL;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;", "key", "", "<init>", "(Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class BagURL implements PageViewStyle {
        public static final int $stable = 0;
        private final String key;

        public BagURL(String key) {
            C19981l.m26525g(key, "key");
            this.key = key;
        }

        public static /* synthetic */ BagURL copy$default(BagURL bagURL, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = bagURL.key;
            }
            return bagURL.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        public final BagURL copy(String key) {
            C19981l.m26525g(key, "key");
            return new BagURL(key);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BagURL) && C19981l.m26521c(this.key, ((BagURL) other).key);
        }

        public final String getKey() {
            return this.key;
        }

        public int hashCode() {
            return this.key.hashCode();
        }

        public String toString() {
            return C1787a.m3020f(new StringBuilder("BagURL(key="), this.key, ')');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$ChannelLink;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;", "channelLinkParameters", "Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters;", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters;)V", "getChannelLinkParameters", "()Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class ChannelLink implements PageViewStyle {
        public static final int $stable = 0;
        private final ChannelLinkParameters channelLinkParameters;

        public ChannelLink(ChannelLinkParameters channelLinkParameters) {
            C19981l.m26525g(channelLinkParameters, "channelLinkParameters");
            this.channelLinkParameters = channelLinkParameters;
        }

        public static /* synthetic */ ChannelLink copy$default(ChannelLink channelLink, ChannelLinkParameters channelLinkParameters, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                channelLinkParameters = channelLink.channelLinkParameters;
            }
            return channelLink.copy(channelLinkParameters);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ChannelLinkParameters getChannelLinkParameters() {
            return this.channelLinkParameters;
        }

        public final ChannelLink copy(ChannelLinkParameters channelLinkParameters) {
            C19981l.m26525g(channelLinkParameters, "channelLinkParameters");
            return new ChannelLink(channelLinkParameters);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ChannelLink) && C19981l.m26521c(this.channelLinkParameters, ((ChannelLink) other).channelLinkParameters);
        }

        public final ChannelLinkParameters getChannelLinkParameters() {
            return this.channelLinkParameters;
        }

        public int hashCode() {
            return this.channelLinkParameters.hashCode();
        }

        public String toString() {
            return "ChannelLink(channelLinkParameters=" + this.channelLinkParameters + ')';
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$Dialog;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;", "dialogRequest", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "<init>", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;)V", "getDialogRequest", "()Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class Dialog implements PageViewStyle {
        public static final int $stable = 8;
        private final DialogRequest dialogRequest;

        public Dialog(DialogRequest dialogRequest) {
            C19981l.m26525g(dialogRequest, "dialogRequest");
            this.dialogRequest = dialogRequest;
        }

        public static /* synthetic */ Dialog copy$default(Dialog dialog, DialogRequest dialogRequest, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                dialogRequest = dialog.dialogRequest;
            }
            return dialog.copy(dialogRequest);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DialogRequest getDialogRequest() {
            return this.dialogRequest;
        }

        public final Dialog copy(DialogRequest dialogRequest) {
            C19981l.m26525g(dialogRequest, "dialogRequest");
            return new Dialog(dialogRequest);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Dialog) && C19981l.m26521c(this.dialogRequest, ((Dialog) other).dialogRequest);
        }

        public final DialogRequest getDialogRequest() {
            return this.dialogRequest;
        }

        public int hashCode() {
            return this.dialogRequest.hashCode();
        }

        public String toString() {
            return "Dialog(dialogRequest=" + this.dialogRequest + ')';
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$DynamicPage;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;", "gotoString", "", "<init>", "(Ljava/lang/String;)V", "getGotoString", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class DynamicPage implements PageViewStyle {
        public static final int $stable = 0;
        private final String gotoString;

        public DynamicPage(String gotoString) {
            C19981l.m26525g(gotoString, "gotoString");
            this.gotoString = gotoString;
        }

        public static /* synthetic */ DynamicPage copy$default(DynamicPage dynamicPage, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = dynamicPage.gotoString;
            }
            return dynamicPage.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getGotoString() {
            return this.gotoString;
        }

        public final DynamicPage copy(String gotoString) {
            C19981l.m26525g(gotoString, "gotoString");
            return new DynamicPage(gotoString);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DynamicPage) && C19981l.m26521c(this.gotoString, ((DynamicPage) other).gotoString);
        }

        public final String getGotoString() {
            return this.gotoString;
        }

        public int hashCode() {
            return this.gotoString.hashCode();
        }

        public String toString() {
            return C1787a.m3020f(new StringBuilder("DynamicPage(gotoString="), this.gotoString, ')');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$IdMSBagURL;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;", "key", "", "<init>", "(Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class IdMSBagURL implements PageViewStyle {
        public static final int $stable = 0;
        private final String key;

        public IdMSBagURL(String key) {
            C19981l.m26525g(key, "key");
            this.key = key;
        }

        public static /* synthetic */ IdMSBagURL copy$default(IdMSBagURL idMSBagURL, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = idMSBagURL.key;
            }
            return idMSBagURL.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        public final IdMSBagURL copy(String key) {
            C19981l.m26525g(key, "key");
            return new IdMSBagURL(key);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IdMSBagURL) && C19981l.m26521c(this.key, ((IdMSBagURL) other).key);
        }

        public final String getKey() {
            return this.key;
        }

        public int hashCode() {
            return this.key.hashCode();
        }

        public String toString() {
            return C1787a.m3020f(new StringBuilder("IdMSBagURL(key="), this.key, ')');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$URL;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;", "url", "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class URL implements PageViewStyle {
        public static final int $stable = 0;
        private final String url;

        public URL(String url) {
            C19981l.m26525g(url, "url");
            this.url = url;
        }

        public static /* synthetic */ URL copy$default(URL url, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = url.url;
            }
            return url.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public final URL copy(String url) {
            C19981l.m26525g(url, "url");
            return new URL(url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof URL) && C19981l.m26521c(this.url, ((URL) other).url);
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        public String toString() {
            return C1787a.m3020f(new StringBuilder("URL(url="), this.url, ')');
        }
    }
}
