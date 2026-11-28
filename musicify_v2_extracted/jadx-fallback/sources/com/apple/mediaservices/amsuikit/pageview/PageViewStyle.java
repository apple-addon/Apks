package com.apple.mediaservices.amsuikit.pageview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;", "", "BagURL", "IdMSBagURL", "URL", "DynamicPage", "ChannelLink", "Dialog", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$BagURL;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$ChannelLink;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$Dialog;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$DynamicPage;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$IdMSBagURL;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$URL;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PageViewStyle {

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$BagURL;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;", "key", "", "<init>", "(Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BagURL implements com.apple.mediaservices.amsuikit.pageview.PageViewStyle {
        public static final int $stable = 0;
        private final java.lang.String key;

        public BagURL(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.key = r2
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewStyle.BagURL copy$default(com.apple.mediaservices.amsuikit.pageview.PageViewStyle.BagURL r0, java.lang.String r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                java.lang.String r1 = r0.key
            L6:
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$BagURL r0 = r0.copy(r1)
                return r0
        }

        public final java.lang.String component1() {
                r0 = this;
                java.lang.String r0 = r0.key
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.PageViewStyle.BagURL copy(java.lang.String r1) {
                r0 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$BagURL r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewStyle$BagURL
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewStyle.BagURL
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$BagURL r4 = (com.apple.mediaservices.amsuikit.pageview.PageViewStyle.BagURL) r4
                java.lang.String r3 = r3.key
                java.lang.String r4 = r4.key
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final java.lang.String getKey() {
                r0 = this;
                java.lang.String r0 = r0.key
                return r0
        }

        public int hashCode() {
                r0 = this;
                java.lang.String r0 = r0.key
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "BagURL(key="
                r0.<init>(r1)
                java.lang.String r2 = r2.key
                r1 = 41
                java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$ChannelLink;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;", "channelLinkParameters", "Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters;", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters;)V", "getChannelLinkParameters", "()Lcom/apple/mediaservices/amsuikit/pageview/ChannelLinkParameters;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ChannelLink implements com.apple.mediaservices.amsuikit.pageview.PageViewStyle {
        public static final int $stable = 0;
        private final com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters channelLinkParameters;

        public ChannelLink(com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters r2) {
                r1 = this;
                java.lang.String r0 = "channelLinkParameters"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.channelLinkParameters = r2
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewStyle.ChannelLink copy$default(com.apple.mediaservices.amsuikit.pageview.PageViewStyle.ChannelLink r0, com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters r1 = r0.channelLinkParameters
            L6:
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$ChannelLink r0 = r0.copy(r1)
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters component1() {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters r0 = r0.channelLinkParameters
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.PageViewStyle.ChannelLink copy(com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters r1) {
                r0 = this;
                java.lang.String r0 = "channelLinkParameters"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$ChannelLink r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewStyle$ChannelLink
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewStyle.ChannelLink
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$ChannelLink r4 = (com.apple.mediaservices.amsuikit.pageview.PageViewStyle.ChannelLink) r4
                com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters r3 = r3.channelLinkParameters
                com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters r4 = r4.channelLinkParameters
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters getChannelLinkParameters() {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters r0 = r0.channelLinkParameters
                return r0
        }

        public int hashCode() {
                r0 = this;
                com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters r0 = r0.channelLinkParameters
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "ChannelLink(channelLinkParameters="
                r0.<init>(r1)
                com.apple.mediaservices.amsuikit.pageview.ChannelLinkParameters r2 = r2.channelLinkParameters
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$Dialog;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;", "dialogRequest", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "<init>", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;)V", "getDialogRequest", "()Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Dialog implements com.apple.mediaservices.amsuikit.pageview.PageViewStyle {
        public static final int $stable = 8;
        private final com.apple.mediaservices.amskit.dialoghandling.DialogRequest dialogRequest;

        public Dialog(com.apple.mediaservices.amskit.dialoghandling.DialogRequest r2) {
                r1 = this;
                java.lang.String r0 = "dialogRequest"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.dialogRequest = r2
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewStyle.Dialog copy$default(com.apple.mediaservices.amsuikit.pageview.PageViewStyle.Dialog r0, com.apple.mediaservices.amskit.dialoghandling.DialogRequest r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                com.apple.mediaservices.amskit.dialoghandling.DialogRequest r1 = r0.dialogRequest
            L6:
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$Dialog r0 = r0.copy(r1)
                return r0
        }

        public final com.apple.mediaservices.amskit.dialoghandling.DialogRequest component1() {
                r0 = this;
                com.apple.mediaservices.amskit.dialoghandling.DialogRequest r0 = r0.dialogRequest
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.PageViewStyle.Dialog copy(com.apple.mediaservices.amskit.dialoghandling.DialogRequest r1) {
                r0 = this;
                java.lang.String r0 = "dialogRequest"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$Dialog r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewStyle$Dialog
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewStyle.Dialog
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$Dialog r4 = (com.apple.mediaservices.amsuikit.pageview.PageViewStyle.Dialog) r4
                com.apple.mediaservices.amskit.dialoghandling.DialogRequest r3 = r3.dialogRequest
                com.apple.mediaservices.amskit.dialoghandling.DialogRequest r4 = r4.dialogRequest
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final com.apple.mediaservices.amskit.dialoghandling.DialogRequest getDialogRequest() {
                r0 = this;
                com.apple.mediaservices.amskit.dialoghandling.DialogRequest r0 = r0.dialogRequest
                return r0
        }

        public int hashCode() {
                r0 = this;
                com.apple.mediaservices.amskit.dialoghandling.DialogRequest r0 = r0.dialogRequest
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Dialog(dialogRequest="
                r0.<init>(r1)
                com.apple.mediaservices.amskit.dialoghandling.DialogRequest r2 = r2.dialogRequest
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$DynamicPage;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;", "gotoString", "", "<init>", "(Ljava/lang/String;)V", "getGotoString", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DynamicPage implements com.apple.mediaservices.amsuikit.pageview.PageViewStyle {
        public static final int $stable = 0;
        private final java.lang.String gotoString;

        public DynamicPage(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "gotoString"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.gotoString = r2
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewStyle.DynamicPage copy$default(com.apple.mediaservices.amsuikit.pageview.PageViewStyle.DynamicPage r0, java.lang.String r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                java.lang.String r1 = r0.gotoString
            L6:
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$DynamicPage r0 = r0.copy(r1)
                return r0
        }

        public final java.lang.String component1() {
                r0 = this;
                java.lang.String r0 = r0.gotoString
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.PageViewStyle.DynamicPage copy(java.lang.String r1) {
                r0 = this;
                java.lang.String r0 = "gotoString"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$DynamicPage r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewStyle$DynamicPage
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewStyle.DynamicPage
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$DynamicPage r4 = (com.apple.mediaservices.amsuikit.pageview.PageViewStyle.DynamicPage) r4
                java.lang.String r3 = r3.gotoString
                java.lang.String r4 = r4.gotoString
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final java.lang.String getGotoString() {
                r0 = this;
                java.lang.String r0 = r0.gotoString
                return r0
        }

        public int hashCode() {
                r0 = this;
                java.lang.String r0 = r0.gotoString
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "DynamicPage(gotoString="
                r0.<init>(r1)
                java.lang.String r2 = r2.gotoString
                r1 = 41
                java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$IdMSBagURL;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;", "key", "", "<init>", "(Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class IdMSBagURL implements com.apple.mediaservices.amsuikit.pageview.PageViewStyle {
        public static final int $stable = 0;
        private final java.lang.String key;

        public IdMSBagURL(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.key = r2
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewStyle.IdMSBagURL copy$default(com.apple.mediaservices.amsuikit.pageview.PageViewStyle.IdMSBagURL r0, java.lang.String r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                java.lang.String r1 = r0.key
            L6:
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$IdMSBagURL r0 = r0.copy(r1)
                return r0
        }

        public final java.lang.String component1() {
                r0 = this;
                java.lang.String r0 = r0.key
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.PageViewStyle.IdMSBagURL copy(java.lang.String r1) {
                r0 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$IdMSBagURL r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewStyle$IdMSBagURL
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewStyle.IdMSBagURL
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$IdMSBagURL r4 = (com.apple.mediaservices.amsuikit.pageview.PageViewStyle.IdMSBagURL) r4
                java.lang.String r3 = r3.key
                java.lang.String r4 = r4.key
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final java.lang.String getKey() {
                r0 = this;
                java.lang.String r0 = r0.key
                return r0
        }

        public int hashCode() {
                r0 = this;
                java.lang.String r0 = r0.key
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "IdMSBagURL(key="
                r0.<init>(r1)
                java.lang.String r2 = r2.key
                r1 = 41
                java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$URL;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;", "url", "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class URL implements com.apple.mediaservices.amsuikit.pageview.PageViewStyle {
        public static final int $stable = 0;
        private final java.lang.String url;

        public URL(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "url"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.url = r2
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewStyle.URL copy$default(com.apple.mediaservices.amsuikit.pageview.PageViewStyle.URL r0, java.lang.String r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                java.lang.String r1 = r0.url
            L6:
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$URL r0 = r0.copy(r1)
                return r0
        }

        public final java.lang.String component1() {
                r0 = this;
                java.lang.String r0 = r0.url
                return r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.PageViewStyle.URL copy(java.lang.String r1) {
                r0 = this;
                java.lang.String r0 = "url"
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$URL r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewStyle$URL
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewStyle.URL
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$URL r4 = (com.apple.mediaservices.amsuikit.pageview.PageViewStyle.URL) r4
                java.lang.String r3 = r3.url
                java.lang.String r4 = r4.url
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final java.lang.String getUrl() {
                r0 = this;
                java.lang.String r0 = r0.url
                return r0
        }

        public int hashCode() {
                r0 = this;
                java.lang.String r0 = r0.url
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "URL(url="
                r0.<init>(r1)
                java.lang.String r2 = r2.url
                r1 = 41
                java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                return r2
        }
    }
}
