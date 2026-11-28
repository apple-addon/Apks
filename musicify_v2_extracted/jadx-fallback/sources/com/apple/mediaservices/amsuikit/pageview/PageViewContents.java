package com.apple.mediaservices.amsuikit.pageview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 \u00112\u00020\u0001:\u0002\u0012\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u0005R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;", "initialPage", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;)V", "page", "", "updateDisplayPage", "Lz0/t0;", "_displayPage", "Lz0/t0;", "Lz0/D1;", "displayPage", "Lz0/D1;", "getDisplayPage", "()Lz0/D1;", "Companion", "DisplayPage", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PageViewContents {
    public static final int $stable = 0;
    public static final com.apple.mediaservices.amsuikit.pageview.PageViewContents.Companion Companion = null;
    private final p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage> _displayPage;
    private final p506z0.D1<com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage> displayPage;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e0\rJ\u0006\u0010\u000f\u001a\u00020\u000b¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion;", "", "<init>", "()V", "fromStyle", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult;", "style", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;", "pageViewContext", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "pageViewContents", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "modal", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "loading", "FromStyleResult", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult;", "", "Contents", "Dialog", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult$Contents;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult$Dialog;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public interface FromStyleResult {

            /* JADX INFO: compiled from: MusicApp */
            @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult$Contents;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class Contents implements com.apple.mediaservices.amsuikit.pageview.PageViewContents.Companion.FromStyleResult {
                public static final int $stable = 0;
                public static final com.apple.mediaservices.amsuikit.pageview.PageViewContents.Companion.FromStyleResult.Contents INSTANCE = null;

                static {
                        com.apple.mediaservices.amsuikit.pageview.PageViewContents$Companion$FromStyleResult$Contents r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$Companion$FromStyleResult$Contents
                        r0.<init>()
                        com.apple.mediaservices.amsuikit.pageview.PageViewContents.Companion.FromStyleResult.Contents.INSTANCE = r0
                        return
                }

                private Contents() {
                        r0 = this;
                        r0.<init>()
                        return
                }

                public boolean equals(java.lang.Object r2) {
                        r1 = this;
                        r0 = 1
                        if (r1 != r2) goto L4
                        return r0
                    L4:
                        boolean r1 = r2 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContents.Companion.FromStyleResult.Contents
                        if (r1 != 0) goto La
                        r1 = 0
                        return r1
                    La:
                        return r0
                }

                public int hashCode() {
                        r0 = this;
                        r0 = 1126660210(0x43277872, float:167.47049)
                        return r0
                }

                public java.lang.String toString() {
                        r0 = this;
                        java.lang.String r0 = "Contents"
                        return r0
                }
            }

            /* JADX INFO: compiled from: MusicApp */
            @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult$Dialog;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult;", "dialogRequest", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "<init>", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;)V", "getDialogRequest", "()Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class Dialog implements com.apple.mediaservices.amsuikit.pageview.PageViewContents.Companion.FromStyleResult {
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

                public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContents.Companion.FromStyleResult.Dialog copy$default(com.apple.mediaservices.amsuikit.pageview.PageViewContents.Companion.FromStyleResult.Dialog r0, com.apple.mediaservices.amskit.dialoghandling.DialogRequest r1, int r2, java.lang.Object r3) {
                        r2 = r2 & 1
                        if (r2 == 0) goto L6
                        com.apple.mediaservices.amskit.dialoghandling.DialogRequest r1 = r0.dialogRequest
                    L6:
                        com.apple.mediaservices.amsuikit.pageview.PageViewContents$Companion$FromStyleResult$Dialog r0 = r0.copy(r1)
                        return r0
                }

                public final com.apple.mediaservices.amskit.dialoghandling.DialogRequest component1() {
                        r0 = this;
                        com.apple.mediaservices.amskit.dialoghandling.DialogRequest r0 = r0.dialogRequest
                        return r0
                }

                public final com.apple.mediaservices.amsuikit.pageview.PageViewContents.Companion.FromStyleResult.Dialog copy(com.apple.mediaservices.amskit.dialoghandling.DialogRequest r1) {
                        r0 = this;
                        java.lang.String r0 = "dialogRequest"
                        kotlin.jvm.internal.l.g(r1, r0)
                        com.apple.mediaservices.amsuikit.pageview.PageViewContents$Companion$FromStyleResult$Dialog r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$Companion$FromStyleResult$Dialog
                        r0.<init>(r1)
                        return r0
                }

                public boolean equals(java.lang.Object r4) {
                        r3 = this;
                        r0 = 1
                        if (r3 != r4) goto L4
                        return r0
                    L4:
                        boolean r1 = r4 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContents.Companion.FromStyleResult.Dialog
                        r2 = 0
                        if (r1 != 0) goto La
                        return r2
                    La:
                        com.apple.mediaservices.amsuikit.pageview.PageViewContents$Companion$FromStyleResult$Dialog r4 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.Companion.FromStyleResult.Dialog) r4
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
        }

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

        public final com.apple.mediaservices.amsuikit.pageview.PageViewContents.Companion.FromStyleResult fromStyle(com.apple.mediaservices.amsuikit.pageview.PageViewStyle r1, com.apple.mediaservices.amsuikit.pageview.PageViewContext r2, com.apple.mediaservices.amsuikit.pageview.PageViewContents r3, com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState.Modal<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r4) {
                r0 = this;
                java.lang.String r0 = "style"
                kotlin.jvm.internal.l.g(r1, r0)
                java.lang.String r0 = "pageViewContext"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "pageViewContents"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "modal"
                kotlin.jvm.internal.l.g(r4, r0)
                boolean r0 = r1 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewStyle.URL
                if (r0 == 0) goto L1e
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$URL r1 = (com.apple.mediaservices.amsuikit.pageview.PageViewStyle.URL) r1
                com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt.handleURLPageStyle(r1, r2, r3, r4)
                goto L45
            L1e:
                boolean r0 = r1 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewStyle.DynamicPage
                if (r0 == 0) goto L28
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$DynamicPage r1 = (com.apple.mediaservices.amsuikit.pageview.PageViewStyle.DynamicPage) r1
                com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageContentsKt.handleDynamicPageStyle(r1, r3, r2)
                goto L45
            L28:
                boolean r0 = r1 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewStyle.ChannelLink
                if (r0 == 0) goto L32
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$ChannelLink r1 = (com.apple.mediaservices.amsuikit.pageview.PageViewStyle.ChannelLink) r1
                com.apple.mediaservices.amsuikit.pageview.pagecontents.ChannelLinkPageContentsKt.handleChannelLinkStyle(r3, r1, r2)
                goto L45
            L32:
                boolean r0 = r1 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewStyle.BagURL
                if (r0 == 0) goto L3c
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$BagURL r1 = (com.apple.mediaservices.amsuikit.pageview.PageViewStyle.BagURL) r1
                com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt.handleBagURLPageStyle(r3, r4, r1, r2)
                goto L45
            L3c:
                boolean r0 = r1 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewStyle.IdMSBagURL
                if (r0 == 0) goto L48
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$IdMSBagURL r1 = (com.apple.mediaservices.amsuikit.pageview.PageViewStyle.IdMSBagURL) r1
                com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt.handleIdMSBagURLPageStyle(r3, r4, r1, r2)
            L45:
                com.apple.mediaservices.amsuikit.pageview.PageViewContents$Companion$FromStyleResult$Contents r0 = com.apple.mediaservices.amsuikit.pageview.PageViewContents.Companion.FromStyleResult.Contents.INSTANCE
                return r0
            L48:
                boolean r0 = r1 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewStyle.Dialog
                if (r0 == 0) goto L58
                com.apple.mediaservices.amsuikit.pageview.PageViewContents$Companion$FromStyleResult$Dialog r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$Companion$FromStyleResult$Dialog
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$Dialog r1 = (com.apple.mediaservices.amsuikit.pageview.PageViewStyle.Dialog) r1
                com.apple.mediaservices.amskit.dialoghandling.DialogRequest r1 = r1.getDialogRequest()
                r0.<init>(r1)
                return r0
            L58:
                ai.n r0 = new ai.n
                r0.<init>()
                throw r0
        }

        public final com.apple.mediaservices.amsuikit.pageview.PageViewContents loading() {
                r1 = this;
                com.apple.mediaservices.amsuikit.pageview.PageViewContents r1 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents
                com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Loading r0 = com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.Loading.INSTANCE
                r1.<init>(r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0007\u0002\u0003\u0004\u0005\u0006\u0007\b\u0082\u0001\u0007\t\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;", "", "Error", "Loading", "ServiceProduct", "ServiceMultiPlatter", "SendSMS", "VerifySMS", "WebContainerRoot", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Loading;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$WebContainerRoot;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface DisplayPage {

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J6\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\fJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\u0010¨\u0006\""}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;", "", "messageID", "", "cause", "Lkotlin/Function0;", "", "onRetry", "<init>", "(ILjava/lang/Throwable;Loi/a;)V", "component1", "()I", "component2", "()Ljava/lang/Throwable;", "component3", "()Loi/a;", "copy", "(ILjava/lang/Throwable;Loi/a;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getMessageID", "Ljava/lang/Throwable;", "getCause", "Loi/a;", "getOnRetry", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Error implements com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage {
            public static final int $stable = 8;
            private final java.lang.Throwable cause;
            private final int messageID;
            private final p308oi.a<kotlin.Unit> onRetry;

            public Error(int r2, java.lang.Throwable r3, p308oi.a<kotlin.Unit> r4) {
                    r1 = this;
                    java.lang.String r0 = "cause"
                    kotlin.jvm.internal.l.g(r3, r0)
                    r1.<init>()
                    r1.messageID = r2
                    r1.cause = r3
                    r1.onRetry = r4
                    return
            }

            public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.Error copy$default(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.Error r0, int r1, java.lang.Throwable r2, p308oi.a r3, int r4, java.lang.Object r5) {
                    r5 = r4 & 1
                    if (r5 == 0) goto L6
                    int r1 = r0.messageID
                L6:
                    r5 = r4 & 2
                    if (r5 == 0) goto Lc
                    java.lang.Throwable r2 = r0.cause
                Lc:
                    r4 = r4 & 4
                    if (r4 == 0) goto L12
                    oi.a<kotlin.Unit> r3 = r0.onRetry
                L12:
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error r0 = r0.copy(r1, r2, r3)
                    return r0
            }

            public final int component1() {
                    r0 = this;
                    int r0 = r0.messageID
                    return r0
            }

            public final java.lang.Throwable component2() {
                    r0 = this;
                    java.lang.Throwable r0 = r0.cause
                    return r0
            }

            public final p308oi.a<kotlin.Unit> component3() {
                    r0 = this;
                    oi.a<kotlin.Unit> r0 = r0.onRetry
                    return r0
            }

            public final com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.Error copy(int r1, java.lang.Throwable r2, p308oi.a<kotlin.Unit> r3) {
                    r0 = this;
                    java.lang.String r0 = "cause"
                    kotlin.jvm.internal.l.g(r2, r0)
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error
                    r0.<init>(r1, r2, r3)
                    return r0
            }

            public boolean equals(java.lang.Object r5) {
                    r4 = this;
                    r0 = 1
                    if (r4 != r5) goto L4
                    return r0
                L4:
                    boolean r1 = r5 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.Error
                    r2 = 0
                    if (r1 != 0) goto La
                    return r2
                La:
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error r5 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.Error) r5
                    int r1 = r4.messageID
                    int r3 = r5.messageID
                    if (r1 == r3) goto L13
                    return r2
                L13:
                    java.lang.Throwable r1 = r4.cause
                    java.lang.Throwable r3 = r5.cause
                    boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                    if (r1 != 0) goto L1e
                    return r2
                L1e:
                    oi.a<kotlin.Unit> r4 = r4.onRetry
                    oi.a<kotlin.Unit> r5 = r5.onRetry
                    boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                    if (r4 != 0) goto L29
                    return r2
                L29:
                    return r0
            }

            public final java.lang.Throwable getCause() {
                    r0 = this;
                    java.lang.Throwable r0 = r0.cause
                    return r0
            }

            public final int getMessageID() {
                    r0 = this;
                    int r0 = r0.messageID
                    return r0
            }

            public final p308oi.a<kotlin.Unit> getOnRetry() {
                    r0 = this;
                    oi.a<kotlin.Unit> r0 = r0.onRetry
                    return r0
            }

            public int hashCode() {
                    r2 = this;
                    int r0 = r2.messageID
                    int r0 = java.lang.Integer.hashCode(r0)
                    int r0 = r0 * 31
                    java.lang.Throwable r1 = r2.cause
                    int r1 = r1.hashCode()
                    int r1 = r1 + r0
                    int r1 = r1 * 31
                    oi.a<kotlin.Unit> r2 = r2.onRetry
                    if (r2 != 0) goto L17
                    r2 = 0
                    goto L1b
                L17:
                    int r2 = r2.hashCode()
                L1b:
                    int r1 = r1 + r2
                    return r1
            }

            public java.lang.String toString() {
                    r2 = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "Error(messageID="
                    r0.<init>(r1)
                    int r1 = r2.messageID
                    r0.append(r1)
                    java.lang.String r1 = ", cause="
                    r0.append(r1)
                    java.lang.Throwable r1 = r2.cause
                    r0.append(r1)
                    java.lang.String r1 = ", onRetry="
                    r0.append(r1)
                    oi.a<kotlin.Unit> r2 = r2.onRetry
                    r0.append(r2)
                    r2 = 41
                    r0.append(r2)
                    java.lang.String r2 = r0.toString()
                    return r2
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Loading;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Loading implements com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage {
            public static final int $stable = 0;
            public static final com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.Loading INSTANCE = null;

            static {
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Loading r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Loading
                    r0.<init>()
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.Loading.INSTANCE = r0
                    return
            }

            private Loading() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public boolean equals(java.lang.Object r2) {
                    r1 = this;
                    r0 = 1
                    if (r1 != r2) goto L4
                    return r0
                L4:
                    boolean r1 = r2 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.Loading
                    if (r1 != 0) goto La
                    r1 = 0
                    return r1
                La:
                    return r0
            }

            public int hashCode() {
                    r0 = this;
                    r0 = 652894003(0x26ea5f33, float:1.6262816E-15)
                    return r0
            }

            public java.lang.String toString() {
                    r0 = this;
                    java.lang.String r0 = "Loading"
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\tR\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00140\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u001b8\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u001fR\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00140\u001b8\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b#\u0010\u001f¨\u0006$"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;", "", "productCode", "carrier", "carrierName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getProductCode", "getCarrier", "getCarrierName", "Lz0/t0;", "didAppear", "Lz0/t0;", "getDidAppear", "()Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;", "error", "getError", "isLoading", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class SendSMS implements com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage {
            public static final int $stable = 0;
            private final java.lang.String carrier;
            private final java.lang.String carrierName;
            private final p506z0.InterfaceC7000t0<java.lang.Boolean> didAppear;
            private final p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError> error;
            private final p506z0.InterfaceC7000t0<java.lang.Boolean> isLoading;
            private final java.lang.String productCode;

            public SendSMS(java.lang.String r2, java.lang.String r3, java.lang.String r4) {
                    r1 = this;
                    java.lang.String r0 = "productCode"
                    kotlin.jvm.internal.l.g(r2, r0)
                    java.lang.String r0 = "carrier"
                    kotlin.jvm.internal.l.g(r3, r0)
                    java.lang.String r0 = "carrierName"
                    kotlin.jvm.internal.l.g(r4, r0)
                    r1.<init>()
                    r1.productCode = r2
                    r1.carrier = r3
                    r1.carrierName = r4
                    java.lang.Boolean r2 = java.lang.Boolean.FALSE
                    z0.C0 r3 = C4.f.h(r2)
                    r1.didAppear = r3
                    r3 = 0
                    z0.C0 r3 = C4.f.h(r3)
                    r1.error = r3
                    z0.C0 r2 = C4.f.h(r2)
                    r1.isLoading = r2
                    return
            }

            public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.SendSMS copy$default(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.SendSMS r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, int r4, java.lang.Object r5) {
                    r5 = r4 & 1
                    if (r5 == 0) goto L6
                    java.lang.String r1 = r0.productCode
                L6:
                    r5 = r4 & 2
                    if (r5 == 0) goto Lc
                    java.lang.String r2 = r0.carrier
                Lc:
                    r4 = r4 & 4
                    if (r4 == 0) goto L12
                    java.lang.String r3 = r0.carrierName
                L12:
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$SendSMS r0 = r0.copy(r1, r2, r3)
                    return r0
            }

            public final java.lang.String component1() {
                    r0 = this;
                    java.lang.String r0 = r0.productCode
                    return r0
            }

            public final java.lang.String component2() {
                    r0 = this;
                    java.lang.String r0 = r0.carrier
                    return r0
            }

            public final java.lang.String component3() {
                    r0 = this;
                    java.lang.String r0 = r0.carrierName
                    return r0
            }

            public final com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.SendSMS copy(java.lang.String r1, java.lang.String r2, java.lang.String r3) {
                    r0 = this;
                    java.lang.String r0 = "productCode"
                    kotlin.jvm.internal.l.g(r1, r0)
                    java.lang.String r0 = "carrier"
                    kotlin.jvm.internal.l.g(r2, r0)
                    java.lang.String r0 = "carrierName"
                    kotlin.jvm.internal.l.g(r3, r0)
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$SendSMS r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$SendSMS
                    r0.<init>(r1, r2, r3)
                    return r0
            }

            public boolean equals(java.lang.Object r5) {
                    r4 = this;
                    r0 = 1
                    if (r4 != r5) goto L4
                    return r0
                L4:
                    boolean r1 = r5 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.SendSMS
                    r2 = 0
                    if (r1 != 0) goto La
                    return r2
                La:
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$SendSMS r5 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.SendSMS) r5
                    java.lang.String r1 = r4.productCode
                    java.lang.String r3 = r5.productCode
                    boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                    if (r1 != 0) goto L17
                    return r2
                L17:
                    java.lang.String r1 = r4.carrier
                    java.lang.String r3 = r5.carrier
                    boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                    if (r1 != 0) goto L22
                    return r2
                L22:
                    java.lang.String r4 = r4.carrierName
                    java.lang.String r5 = r5.carrierName
                    boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                    if (r4 != 0) goto L2d
                    return r2
                L2d:
                    return r0
            }

            public final java.lang.String getCarrier() {
                    r0 = this;
                    java.lang.String r0 = r0.carrier
                    return r0
            }

            public final java.lang.String getCarrierName() {
                    r0 = this;
                    java.lang.String r0 = r0.carrierName
                    return r0
            }

            public final p506z0.InterfaceC7000t0<java.lang.Boolean> getDidAppear() {
                    r0 = this;
                    z0.t0<java.lang.Boolean> r0 = r0.didAppear
                    return r0
            }

            public final p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError> getError() {
                    r0 = this;
                    z0.t0<com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError> r0 = r0.error
                    return r0
            }

            public final java.lang.String getProductCode() {
                    r0 = this;
                    java.lang.String r0 = r0.productCode
                    return r0
            }

            public int hashCode() {
                    r3 = this;
                    java.lang.String r0 = r3.productCode
                    int r0 = r0.hashCode()
                    r1 = 31
                    int r0 = r0 * r1
                    java.lang.String r2 = r3.carrier
                    int r0 = J3.C.a(r0, r1, r2)
                    java.lang.String r3 = r3.carrierName
                    int r3 = r3.hashCode()
                    int r3 = r3 + r0
                    return r3
            }

            public final p506z0.InterfaceC7000t0<java.lang.Boolean> isLoading() {
                    r0 = this;
                    z0.t0<java.lang.Boolean> r0 = r0.isLoading
                    return r0
            }

            public java.lang.String toString() {
                    r2 = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "SendSMS(productCode="
                    r0.<init>(r1)
                    java.lang.String r1 = r2.productCode
                    r0.append(r1)
                    java.lang.String r1 = ", carrier="
                    r0.append(r1)
                    java.lang.String r1 = r2.carrier
                    r0.append(r1)
                    java.lang.String r1 = ", carrierName="
                    r0.append(r1)
                    java.lang.String r2 = r2.carrierName
                    r1 = 41
                    java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                    return r2
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001:\u00013B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012JB\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\rJ\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\rR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u0010R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010\u0012R\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001b0%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0%8\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b*\u0010)R\u0017\u0010,\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0013\u00102\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00064"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;", "", "title", "subtitle", "", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;", "plans", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "pageMetricsOverlay", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getSubtitle", "Ljava/util/List;", "getPlans", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getPageMetricsOverlay", "Lz0/t0;", "didAppear", "Lz0/t0;", "getDidAppear", "()Lz0/t0;", "isLoading", "Lz0/r0;", "selectedPlanIndex", "Lz0/r0;", "getSelectedPlanIndex", "()Lz0/r0;", "getSelectedPlan", "()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;", "selectedPlan", "Plan", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class ServiceMultiPlatter implements com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage {
            public static final int $stable = 8;
            private final p506z0.InterfaceC7000t0<java.lang.Boolean> didAppear;
            private final p506z0.InterfaceC7000t0<java.lang.Boolean> isLoading;
            private final com.apple.mediaservices.amskit.datastorage.AMSAnyMap pageMetricsOverlay;
            private final java.util.List<com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter.Plan> plans;
            private final p506z0.InterfaceC6996r0 selectedPlanIndex;
            private final java.lang.String subtitle;
            private final java.lang.String title;

            /* JADX INFO: compiled from: MusicApp */
            @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\rHÆ\u0003Ja\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010$\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006)"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;", "", "buyParams", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "callToActionLabel", "", "clickMetricsOverlay", "disclaimer", "isDefault", "", "subtitle", "title", "externalStoreDetail", "Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;", "<init>", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;)V", "getBuyParams", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getCallToActionLabel", "()Ljava/lang/String;", "getClickMetricsOverlay", "getDisclaimer", "()Z", "getSubtitle", "getTitle", "getExternalStoreDetail", "()Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class Plan {
                public static final int $stable = 8;
                private final com.apple.mediaservices.amskit.datastorage.AMSAnyMap buyParams;
                private final java.lang.String callToActionLabel;
                private final com.apple.mediaservices.amskit.datastorage.AMSAnyMap clickMetricsOverlay;
                private final java.lang.String disclaimer;
                private final com.apple.mediaservices.amskit.purchase.ExternalStoreDetail externalStoreDetail;
                private final boolean isDefault;
                private final java.lang.String subtitle;
                private final java.lang.String title;

                public Plan(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2, java.lang.String r3, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r4, java.lang.String r5, boolean r6, java.lang.String r7, java.lang.String r8, com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r9) {
                        r1 = this;
                        java.lang.String r0 = "buyParams"
                        kotlin.jvm.internal.l.g(r2, r0)
                        java.lang.String r0 = "callToActionLabel"
                        kotlin.jvm.internal.l.g(r3, r0)
                        java.lang.String r0 = "title"
                        kotlin.jvm.internal.l.g(r8, r0)
                        r1.<init>()
                        r1.buyParams = r2
                        r1.callToActionLabel = r3
                        r1.clickMetricsOverlay = r4
                        r1.disclaimer = r5
                        r1.isDefault = r6
                        r1.subtitle = r7
                        r1.title = r8
                        r1.externalStoreDetail = r9
                        return
                }

                public /* synthetic */ Plan(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r11, java.lang.String r12, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r13, java.lang.String r14, boolean r15, java.lang.String r16, java.lang.String r17, com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r18, int r19, kotlin.jvm.internal.C5263g r20) {
                        r10 = this;
                        r0 = r19
                        r0 = r0 & 128(0x80, float:1.8E-43)
                        if (r0 == 0) goto L13
                        r0 = 0
                        r9 = r0
                    L8:
                        r1 = r10
                        r2 = r11
                        r3 = r12
                        r4 = r13
                        r5 = r14
                        r6 = r15
                        r7 = r16
                        r8 = r17
                        goto L16
                    L13:
                        r9 = r18
                        goto L8
                    L16:
                        r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
                        return
                }

                public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter.Plan copy$default(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter.Plan r0, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1, java.lang.String r2, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3, java.lang.String r4, boolean r5, java.lang.String r6, java.lang.String r7, com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r8, int r9, java.lang.Object r10) {
                        r10 = r9 & 1
                        if (r10 == 0) goto L6
                        com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r0.buyParams
                    L6:
                        r10 = r9 & 2
                        if (r10 == 0) goto Lc
                        java.lang.String r2 = r0.callToActionLabel
                    Lc:
                        r10 = r9 & 4
                        if (r10 == 0) goto L12
                        com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3 = r0.clickMetricsOverlay
                    L12:
                        r10 = r9 & 8
                        if (r10 == 0) goto L18
                        java.lang.String r4 = r0.disclaimer
                    L18:
                        r10 = r9 & 16
                        if (r10 == 0) goto L1e
                        boolean r5 = r0.isDefault
                    L1e:
                        r10 = r9 & 32
                        if (r10 == 0) goto L24
                        java.lang.String r6 = r0.subtitle
                    L24:
                        r10 = r9 & 64
                        if (r10 == 0) goto L2a
                        java.lang.String r7 = r0.title
                    L2a:
                        r9 = r9 & 128(0x80, float:1.8E-43)
                        if (r9 == 0) goto L30
                        com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r8 = r0.externalStoreDetail
                    L30:
                        r9 = r7
                        r10 = r8
                        r7 = r5
                        r8 = r6
                        r5 = r3
                        r6 = r4
                        r3 = r1
                        r4 = r2
                        r2 = r0
                        com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter$Plan r0 = r2.copy(r3, r4, r5, r6, r7, r8, r9, r10)
                        return r0
                }

                public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap component1() {
                        r0 = this;
                        com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.buyParams
                        return r0
                }

                public final java.lang.String component2() {
                        r0 = this;
                        java.lang.String r0 = r0.callToActionLabel
                        return r0
                }

                public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap component3() {
                        r0 = this;
                        com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.clickMetricsOverlay
                        return r0
                }

                public final java.lang.String component4() {
                        r0 = this;
                        java.lang.String r0 = r0.disclaimer
                        return r0
                }

                public final boolean component5() {
                        r0 = this;
                        boolean r0 = r0.isDefault
                        return r0
                }

                public final java.lang.String component6() {
                        r0 = this;
                        java.lang.String r0 = r0.subtitle
                        return r0
                }

                public final java.lang.String component7() {
                        r0 = this;
                        java.lang.String r0 = r0.title
                        return r0
                }

                public final com.apple.mediaservices.amskit.purchase.ExternalStoreDetail component8() {
                        r0 = this;
                        com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r0 = r0.externalStoreDetail
                        return r0
                }

                public final com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter.Plan copy(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r10, java.lang.String r11, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r12, java.lang.String r13, boolean r14, java.lang.String r15, java.lang.String r16, com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r17) {
                        r9 = this;
                        java.lang.String r9 = "buyParams"
                        kotlin.jvm.internal.l.g(r10, r9)
                        java.lang.String r9 = "callToActionLabel"
                        kotlin.jvm.internal.l.g(r11, r9)
                        java.lang.String r9 = "title"
                        r7 = r16
                        kotlin.jvm.internal.l.g(r7, r9)
                        com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter$Plan r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter$Plan
                        r1 = r10
                        r2 = r11
                        r3 = r12
                        r4 = r13
                        r5 = r14
                        r6 = r15
                        r8 = r17
                        r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
                        return r0
                }

                public boolean equals(java.lang.Object r5) {
                        r4 = this;
                        r0 = 1
                        if (r4 != r5) goto L4
                        return r0
                    L4:
                        boolean r1 = r5 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter.Plan
                        r2 = 0
                        if (r1 != 0) goto La
                        return r2
                    La:
                        com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter$Plan r5 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter.Plan) r5
                        com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r4.buyParams
                        com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3 = r5.buyParams
                        boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                        if (r1 != 0) goto L17
                        return r2
                    L17:
                        java.lang.String r1 = r4.callToActionLabel
                        java.lang.String r3 = r5.callToActionLabel
                        boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                        if (r1 != 0) goto L22
                        return r2
                    L22:
                        com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r4.clickMetricsOverlay
                        com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3 = r5.clickMetricsOverlay
                        boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                        if (r1 != 0) goto L2d
                        return r2
                    L2d:
                        java.lang.String r1 = r4.disclaimer
                        java.lang.String r3 = r5.disclaimer
                        boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                        if (r1 != 0) goto L38
                        return r2
                    L38:
                        boolean r1 = r4.isDefault
                        boolean r3 = r5.isDefault
                        if (r1 == r3) goto L3f
                        return r2
                    L3f:
                        java.lang.String r1 = r4.subtitle
                        java.lang.String r3 = r5.subtitle
                        boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                        if (r1 != 0) goto L4a
                        return r2
                    L4a:
                        java.lang.String r1 = r4.title
                        java.lang.String r3 = r5.title
                        boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                        if (r1 != 0) goto L55
                        return r2
                    L55:
                        com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r4 = r4.externalStoreDetail
                        com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r5 = r5.externalStoreDetail
                        boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                        if (r4 != 0) goto L60
                        return r2
                    L60:
                        return r0
                }

                public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getBuyParams() {
                        r0 = this;
                        com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.buyParams
                        return r0
                }

                public final java.lang.String getCallToActionLabel() {
                        r0 = this;
                        java.lang.String r0 = r0.callToActionLabel
                        return r0
                }

                public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getClickMetricsOverlay() {
                        r0 = this;
                        com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.clickMetricsOverlay
                        return r0
                }

                public final java.lang.String getDisclaimer() {
                        r0 = this;
                        java.lang.String r0 = r0.disclaimer
                        return r0
                }

                public final com.apple.mediaservices.amskit.purchase.ExternalStoreDetail getExternalStoreDetail() {
                        r0 = this;
                        com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r0 = r0.externalStoreDetail
                        return r0
                }

                public final java.lang.String getSubtitle() {
                        r0 = this;
                        java.lang.String r0 = r0.subtitle
                        return r0
                }

                public final java.lang.String getTitle() {
                        r0 = this;
                        java.lang.String r0 = r0.title
                        return r0
                }

                public int hashCode() {
                        r4 = this;
                        com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r4.buyParams
                        int r0 = r0.hashCode()
                        r1 = 31
                        int r0 = r0 * r1
                        java.lang.String r2 = r4.callToActionLabel
                        int r0 = J3.C.a(r0, r1, r2)
                        com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2 = r4.clickMetricsOverlay
                        r3 = 0
                        if (r2 != 0) goto L16
                        r2 = r3
                        goto L1a
                    L16:
                        int r2 = r2.hashCode()
                    L1a:
                        int r0 = r0 + r2
                        int r0 = r0 * r1
                        java.lang.String r2 = r4.disclaimer
                        if (r2 != 0) goto L22
                        r2 = r3
                        goto L26
                    L22:
                        int r2 = r2.hashCode()
                    L26:
                        int r0 = r0 + r2
                        int r0 = r0 * r1
                        boolean r2 = r4.isDefault
                        int r0 = F9.j.b(r0, r1, r2)
                        java.lang.String r2 = r4.subtitle
                        if (r2 != 0) goto L34
                        r2 = r3
                        goto L38
                    L34:
                        int r2 = r2.hashCode()
                    L38:
                        int r0 = r0 + r2
                        int r0 = r0 * r1
                        java.lang.String r2 = r4.title
                        int r0 = J3.C.a(r0, r1, r2)
                        com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r4 = r4.externalStoreDetail
                        if (r4 != 0) goto L45
                        goto L49
                    L45:
                        int r3 = r4.hashCode()
                    L49:
                        int r0 = r0 + r3
                        return r0
                }

                public final boolean isDefault() {
                        r0 = this;
                        boolean r0 = r0.isDefault
                        return r0
                }

                public java.lang.String toString() {
                        r2 = this;
                        java.lang.StringBuilder r0 = new java.lang.StringBuilder
                        java.lang.String r1 = "Plan(buyParams="
                        r0.<init>(r1)
                        com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r2.buyParams
                        r0.append(r1)
                        java.lang.String r1 = ", callToActionLabel="
                        r0.append(r1)
                        java.lang.String r1 = r2.callToActionLabel
                        r0.append(r1)
                        java.lang.String r1 = ", clickMetricsOverlay="
                        r0.append(r1)
                        com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r2.clickMetricsOverlay
                        r0.append(r1)
                        java.lang.String r1 = ", disclaimer="
                        r0.append(r1)
                        java.lang.String r1 = r2.disclaimer
                        r0.append(r1)
                        java.lang.String r1 = ", isDefault="
                        r0.append(r1)
                        boolean r1 = r2.isDefault
                        r0.append(r1)
                        java.lang.String r1 = ", subtitle="
                        r0.append(r1)
                        java.lang.String r1 = r2.subtitle
                        r0.append(r1)
                        java.lang.String r1 = ", title="
                        r0.append(r1)
                        java.lang.String r1 = r2.title
                        r0.append(r1)
                        java.lang.String r1 = ", externalStoreDetail="
                        r0.append(r1)
                        com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r2 = r2.externalStoreDetail
                        r0.append(r2)
                        r2 = 41
                        r0.append(r2)
                        java.lang.String r2 = r0.toString()
                        return r2
                }
            }

            public ServiceMultiPlatter(java.lang.String r2, java.lang.String r3, java.util.List<com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter.Plan> r4, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r5) {
                    r1 = this;
                    java.lang.String r0 = "title"
                    kotlin.jvm.internal.l.g(r2, r0)
                    java.lang.String r0 = "plans"
                    kotlin.jvm.internal.l.g(r4, r0)
                    r1.<init>()
                    r1.title = r2
                    r1.subtitle = r3
                    r1.plans = r4
                    r1.pageMetricsOverlay = r5
                    java.lang.Boolean r2 = java.lang.Boolean.FALSE
                    z0.C0 r3 = C4.f.h(r2)
                    r1.didAppear = r3
                    z0.C0 r2 = C4.f.h(r2)
                    r1.isLoading = r2
                    java.util.Iterator r2 = r4.iterator()
                    r3 = 0
                L28:
                    boolean r4 = r2.hasNext()
                    if (r4 == 0) goto L3e
                    java.lang.Object r4 = r2.next()
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter$Plan r4 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter.Plan) r4
                    boolean r4 = r4.isDefault()
                    if (r4 == 0) goto L3b
                    goto L3f
                L3b:
                    int r3 = r3 + 1
                    goto L28
                L3e:
                    r3 = -1
                L3f:
                    z0.A0 r2 = new z0.A0
                    r2.<init>(r3)
                    r1.selectedPlanIndex = r2
                    return
            }

            public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter copy$default(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter r0, java.lang.String r1, java.lang.String r2, java.util.List r3, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r4, int r5, java.lang.Object r6) {
                    r6 = r5 & 1
                    if (r6 == 0) goto L6
                    java.lang.String r1 = r0.title
                L6:
                    r6 = r5 & 2
                    if (r6 == 0) goto Lc
                    java.lang.String r2 = r0.subtitle
                Lc:
                    r6 = r5 & 4
                    if (r6 == 0) goto L12
                    java.util.List<com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter$Plan> r3 = r0.plans
                L12:
                    r5 = r5 & 8
                    if (r5 == 0) goto L18
                    com.apple.mediaservices.amskit.datastorage.AMSAnyMap r4 = r0.pageMetricsOverlay
                L18:
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter r0 = r0.copy(r1, r2, r3, r4)
                    return r0
            }

            public final java.lang.String component1() {
                    r0 = this;
                    java.lang.String r0 = r0.title
                    return r0
            }

            public final java.lang.String component2() {
                    r0 = this;
                    java.lang.String r0 = r0.subtitle
                    return r0
            }

            public final java.util.List<com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter.Plan> component3() {
                    r0 = this;
                    java.util.List<com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter$Plan> r0 = r0.plans
                    return r0
            }

            public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap component4() {
                    r0 = this;
                    com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.pageMetricsOverlay
                    return r0
            }

            public final com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter copy(java.lang.String r1, java.lang.String r2, java.util.List<com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter.Plan> r3, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r4) {
                    r0 = this;
                    java.lang.String r0 = "title"
                    kotlin.jvm.internal.l.g(r1, r0)
                    java.lang.String r0 = "plans"
                    kotlin.jvm.internal.l.g(r3, r0)
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter
                    r0.<init>(r1, r2, r3, r4)
                    return r0
            }

            public boolean equals(java.lang.Object r5) {
                    r4 = this;
                    r0 = 1
                    if (r4 != r5) goto L4
                    return r0
                L4:
                    boolean r1 = r5 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter
                    r2 = 0
                    if (r1 != 0) goto La
                    return r2
                La:
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter r5 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter) r5
                    java.lang.String r1 = r4.title
                    java.lang.String r3 = r5.title
                    boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                    if (r1 != 0) goto L17
                    return r2
                L17:
                    java.lang.String r1 = r4.subtitle
                    java.lang.String r3 = r5.subtitle
                    boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                    if (r1 != 0) goto L22
                    return r2
                L22:
                    java.util.List<com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter$Plan> r1 = r4.plans
                    java.util.List<com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter$Plan> r3 = r5.plans
                    boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                    if (r1 != 0) goto L2d
                    return r2
                L2d:
                    com.apple.mediaservices.amskit.datastorage.AMSAnyMap r4 = r4.pageMetricsOverlay
                    com.apple.mediaservices.amskit.datastorage.AMSAnyMap r5 = r5.pageMetricsOverlay
                    boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                    if (r4 != 0) goto L38
                    return r2
                L38:
                    return r0
            }

            public final p506z0.InterfaceC7000t0<java.lang.Boolean> getDidAppear() {
                    r0 = this;
                    z0.t0<java.lang.Boolean> r0 = r0.didAppear
                    return r0
            }

            public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getPageMetricsOverlay() {
                    r0 = this;
                    com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.pageMetricsOverlay
                    return r0
            }

            public final java.util.List<com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter.Plan> getPlans() {
                    r0 = this;
                    java.util.List<com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter$Plan> r0 = r0.plans
                    return r0
            }

            public final com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter.Plan getSelectedPlan() {
                    r1 = this;
                    java.util.List<com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter$Plan> r0 = r1.plans
                    z0.r0 r1 = r1.selectedPlanIndex
                    int r1 = r1.p()
                    java.lang.Object r1 = p042bi.v.e0(r1, r0)
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter$Plan r1 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceMultiPlatter.Plan) r1
                    return r1
            }

            public final p506z0.InterfaceC6996r0 getSelectedPlanIndex() {
                    r0 = this;
                    z0.r0 r0 = r0.selectedPlanIndex
                    return r0
            }

            public final java.lang.String getSubtitle() {
                    r0 = this;
                    java.lang.String r0 = r0.subtitle
                    return r0
            }

            public final java.lang.String getTitle() {
                    r0 = this;
                    java.lang.String r0 = r0.title
                    return r0
            }

            public int hashCode() {
                    r4 = this;
                    java.lang.String r0 = r4.title
                    int r0 = r0.hashCode()
                    r1 = 31
                    int r0 = r0 * r1
                    java.lang.String r2 = r4.subtitle
                    r3 = 0
                    if (r2 != 0) goto L10
                    r2 = r3
                    goto L14
                L10:
                    int r2 = r2.hashCode()
                L14:
                    int r0 = r0 + r2
                    int r0 = r0 * r1
                    java.util.List<com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter$Plan> r2 = r4.plans
                    int r0 = F9.i.d(r0, r1, r2)
                    com.apple.mediaservices.amskit.datastorage.AMSAnyMap r4 = r4.pageMetricsOverlay
                    if (r4 != 0) goto L21
                    goto L25
                L21:
                    int r3 = r4.hashCode()
                L25:
                    int r0 = r0 + r3
                    return r0
            }

            public final p506z0.InterfaceC7000t0<java.lang.Boolean> isLoading() {
                    r0 = this;
                    z0.t0<java.lang.Boolean> r0 = r0.isLoading
                    return r0
            }

            public java.lang.String toString() {
                    r2 = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "ServiceMultiPlatter(title="
                    r0.<init>(r1)
                    java.lang.String r1 = r2.title
                    r0.append(r1)
                    java.lang.String r1 = ", subtitle="
                    r0.append(r1)
                    java.lang.String r1 = r2.subtitle
                    r0.append(r1)
                    java.lang.String r1 = ", plans="
                    r0.append(r1)
                    java.util.List<com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceMultiPlatter$Plan> r1 = r2.plans
                    r0.append(r1)
                    java.lang.String r1 = ", pageMetricsOverlay="
                    r0.append(r1)
                    com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2 = r2.pageMetricsOverlay
                    r0.append(r2)
                    r2 = 41
                    r0.append(r2)
                    java.lang.String r2 = r0.toString()
                    return r2
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u000289BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J^\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0015J\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b'\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b)\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b+\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b,\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b-\u0010\u0015R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b/\u0010\u0019R\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020\"008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001f\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u000105008\u0006¢\u0006\f\n\u0004\b6\u00102\u001a\u0004\b7\u00104¨\u0006:"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;", "action", "secondaryAction", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;", "artwork", "", "title", "subtitle", "disclaimer", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "pageMetricsOverlay", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "component1", "()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;", "component2", "component3", "()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;", "component4", "()Ljava/lang/String;", "component5", "component6", "component7", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "copy", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;", "getAction", "getSecondaryAction", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;", "getArtwork", "Ljava/lang/String;", "getTitle", "getSubtitle", "getDisclaimer", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getPageMetricsOverlay", "Lz0/t0;", "didAppear", "Lz0/t0;", "getDidAppear", "()Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Transacting;", "loadingAction", "getLoadingAction", "Action", "Artwork", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class ServiceProduct implements com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage {
            public static final int $stable = 8;
            private final com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action action;
            private final com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Artwork artwork;
            private final p506z0.InterfaceC7000t0<java.lang.Boolean> didAppear;
            private final java.lang.String disclaimer;
            private final p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.Transacting> loadingAction;
            private final com.apple.mediaservices.amskit.datastorage.AMSAnyMap pageMetricsOverlay;
            private final com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action secondaryAction;
            private final java.lang.String subtitle;
            private final java.lang.String title;

            /* JADX INFO: compiled from: MusicApp */
            @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\f\r\u000e\u000fR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005\u0082\u0001\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;", "", "label", "", "getLabel", "()Ljava/lang/String;", "clickMetricsOverlay", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getClickMetricsOverlay", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "metricsActionType", "getMetricsActionType", "Transacting", "Buy", "ChannelLink", "Link", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Link;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Transacting;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public interface Action {

                /* JADX INFO: compiled from: MusicApp */
                @kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J5\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\f¨\u0006 "}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Buy;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Transacting;", "label", "", "clickMetricsOverlay", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "buyParams", "externalStoreDetail", "Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;", "<init>", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;)V", "getLabel", "()Ljava/lang/String;", "getClickMetricsOverlay", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getBuyParams", "getExternalStoreDetail", "()Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;", "metricsActionType", "getMetricsActionType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
                public static final class Buy implements com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.Transacting {
                    public static final int $stable = 8;
                    private final com.apple.mediaservices.amskit.datastorage.AMSAnyMap buyParams;
                    private final com.apple.mediaservices.amskit.datastorage.AMSAnyMap clickMetricsOverlay;
                    private final com.apple.mediaservices.amskit.purchase.ExternalStoreDetail externalStoreDetail;
                    private final java.lang.String label;
                    private final java.lang.String metricsActionType;

                    public Buy(java.lang.String r2, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r4, com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r5) {
                            r1 = this;
                            java.lang.String r0 = "label"
                            kotlin.jvm.internal.l.g(r2, r0)
                            java.lang.String r0 = "buyParams"
                            kotlin.jvm.internal.l.g(r4, r0)
                            r1.<init>()
                            r1.label = r2
                            r1.clickMetricsOverlay = r3
                            r1.buyParams = r4
                            r1.externalStoreDetail = r5
                            java.lang.String r2 = "buy"
                            r1.metricsActionType = r2
                            return
                    }

                    public /* synthetic */ Buy(java.lang.String r1, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3, com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r4, int r5, kotlin.jvm.internal.C5263g r6) {
                            r0 = this;
                            r5 = r5 & 8
                            if (r5 == 0) goto L5
                            r4 = 0
                        L5:
                            r0.<init>(r1, r2, r3, r4)
                            return
                    }

                    public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.Buy copy$default(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.Buy r0, java.lang.String r1, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3, com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r4, int r5, java.lang.Object r6) {
                            r6 = r5 & 1
                            if (r6 == 0) goto L6
                            java.lang.String r1 = r0.label
                        L6:
                            r6 = r5 & 2
                            if (r6 == 0) goto Lc
                            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2 = r0.clickMetricsOverlay
                        Lc:
                            r6 = r5 & 4
                            if (r6 == 0) goto L12
                            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3 = r0.buyParams
                        L12:
                            r5 = r5 & 8
                            if (r5 == 0) goto L18
                            com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r4 = r0.externalStoreDetail
                        L18:
                            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action$Buy r0 = r0.copy(r1, r2, r3, r4)
                            return r0
                    }

                    public final java.lang.String component1() {
                            r0 = this;
                            java.lang.String r0 = r0.label
                            return r0
                    }

                    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap component2() {
                            r0 = this;
                            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.clickMetricsOverlay
                            return r0
                    }

                    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap component3() {
                            r0 = this;
                            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.buyParams
                            return r0
                    }

                    public final com.apple.mediaservices.amskit.purchase.ExternalStoreDetail component4() {
                            r0 = this;
                            com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r0 = r0.externalStoreDetail
                            return r0
                    }

                    public final com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.Buy copy(java.lang.String r1, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3, com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r4) {
                            r0 = this;
                            java.lang.String r0 = "label"
                            kotlin.jvm.internal.l.g(r1, r0)
                            java.lang.String r0 = "buyParams"
                            kotlin.jvm.internal.l.g(r3, r0)
                            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action$Buy r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action$Buy
                            r0.<init>(r1, r2, r3, r4)
                            return r0
                    }

                    public boolean equals(java.lang.Object r5) {
                            r4 = this;
                            r0 = 1
                            if (r4 != r5) goto L4
                            return r0
                        L4:
                            boolean r1 = r5 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.Buy
                            r2 = 0
                            if (r1 != 0) goto La
                            return r2
                        La:
                            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action$Buy r5 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.Buy) r5
                            java.lang.String r1 = r4.label
                            java.lang.String r3 = r5.label
                            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                            if (r1 != 0) goto L17
                            return r2
                        L17:
                            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r4.clickMetricsOverlay
                            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3 = r5.clickMetricsOverlay
                            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                            if (r1 != 0) goto L22
                            return r2
                        L22:
                            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r4.buyParams
                            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3 = r5.buyParams
                            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                            if (r1 != 0) goto L2d
                            return r2
                        L2d:
                            com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r4 = r4.externalStoreDetail
                            com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r5 = r5.externalStoreDetail
                            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                            if (r4 != 0) goto L38
                            return r2
                        L38:
                            return r0
                    }

                    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getBuyParams() {
                            r0 = this;
                            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.buyParams
                            return r0
                    }

                    @Override // com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action
                    public com.apple.mediaservices.amskit.datastorage.AMSAnyMap getClickMetricsOverlay() {
                            r0 = this;
                            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.clickMetricsOverlay
                            return r0
                    }

                    public final com.apple.mediaservices.amskit.purchase.ExternalStoreDetail getExternalStoreDetail() {
                            r0 = this;
                            com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r0 = r0.externalStoreDetail
                            return r0
                    }

                    @Override // com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action
                    public java.lang.String getLabel() {
                            r0 = this;
                            java.lang.String r0 = r0.label
                            return r0
                    }

                    @Override // com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action
                    public java.lang.String getMetricsActionType() {
                            r0 = this;
                            java.lang.String r0 = r0.metricsActionType
                            return r0
                    }

                    public int hashCode() {
                            r3 = this;
                            java.lang.String r0 = r3.label
                            int r0 = r0.hashCode()
                            int r0 = r0 * 31
                            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r3.clickMetricsOverlay
                            r2 = 0
                            if (r1 != 0) goto Lf
                            r1 = r2
                            goto L13
                        Lf:
                            int r1 = r1.hashCode()
                        L13:
                            int r0 = r0 + r1
                            int r0 = r0 * 31
                            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r3.buyParams
                            int r1 = r1.hashCode()
                            int r1 = r1 + r0
                            int r1 = r1 * 31
                            com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r3 = r3.externalStoreDetail
                            if (r3 != 0) goto L24
                            goto L28
                        L24:
                            int r2 = r3.hashCode()
                        L28:
                            int r1 = r1 + r2
                            return r1
                    }

                    public java.lang.String toString() {
                            r2 = this;
                            java.lang.StringBuilder r0 = new java.lang.StringBuilder
                            java.lang.String r1 = "Buy(label="
                            r0.<init>(r1)
                            java.lang.String r1 = r2.label
                            r0.append(r1)
                            java.lang.String r1 = ", clickMetricsOverlay="
                            r0.append(r1)
                            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r2.clickMetricsOverlay
                            r0.append(r1)
                            java.lang.String r1 = ", buyParams="
                            r0.append(r1)
                            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r2.buyParams
                            r0.append(r1)
                            java.lang.String r1 = ", externalStoreDetail="
                            r0.append(r1)
                            com.apple.mediaservices.amskit.purchase.ExternalStoreDetail r2 = r2.externalStoreDetail
                            r0.append(r2)
                            r2 = 41
                            r0.append(r2)
                            java.lang.String r2 = r0.toString()
                            return r2
                    }
                }

                /* JADX INFO: compiled from: MusicApp */
                @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$ChannelLink;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Transacting;", "label", "", "clickMetricsOverlay", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "linkParams", "productCode", "<init>", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getClickMetricsOverlay", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getLinkParams", "getProductCode", "metricsActionType", "getMetricsActionType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
                public static final class ChannelLink implements com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.Transacting {
                    public static final int $stable = 8;
                    private final com.apple.mediaservices.amskit.datastorage.AMSAnyMap clickMetricsOverlay;
                    private final java.lang.String label;
                    private final java.lang.String linkParams;
                    private final java.lang.String metricsActionType;
                    private final java.lang.String productCode;

                    public ChannelLink(java.lang.String r2, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3, java.lang.String r4, java.lang.String r5) {
                            r1 = this;
                            java.lang.String r0 = "label"
                            kotlin.jvm.internal.l.g(r2, r0)
                            java.lang.String r0 = "linkParams"
                            kotlin.jvm.internal.l.g(r4, r0)
                            java.lang.String r0 = "productCode"
                            kotlin.jvm.internal.l.g(r5, r0)
                            r1.<init>()
                            r1.label = r2
                            r1.clickMetricsOverlay = r3
                            r1.linkParams = r4
                            r1.productCode = r5
                            java.lang.String r2 = "carrier-link"
                            r1.metricsActionType = r2
                            return
                    }

                    public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.ChannelLink copy$default(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.ChannelLink r0, java.lang.String r1, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2, java.lang.String r3, java.lang.String r4, int r5, java.lang.Object r6) {
                            r6 = r5 & 1
                            if (r6 == 0) goto L6
                            java.lang.String r1 = r0.label
                        L6:
                            r6 = r5 & 2
                            if (r6 == 0) goto Lc
                            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2 = r0.clickMetricsOverlay
                        Lc:
                            r6 = r5 & 4
                            if (r6 == 0) goto L12
                            java.lang.String r3 = r0.linkParams
                        L12:
                            r5 = r5 & 8
                            if (r5 == 0) goto L18
                            java.lang.String r4 = r0.productCode
                        L18:
                            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action$ChannelLink r0 = r0.copy(r1, r2, r3, r4)
                            return r0
                    }

                    public final java.lang.String component1() {
                            r0 = this;
                            java.lang.String r0 = r0.label
                            return r0
                    }

                    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap component2() {
                            r0 = this;
                            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.clickMetricsOverlay
                            return r0
                    }

                    public final java.lang.String component3() {
                            r0 = this;
                            java.lang.String r0 = r0.linkParams
                            return r0
                    }

                    public final java.lang.String component4() {
                            r0 = this;
                            java.lang.String r0 = r0.productCode
                            return r0
                    }

                    public final com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.ChannelLink copy(java.lang.String r1, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2, java.lang.String r3, java.lang.String r4) {
                            r0 = this;
                            java.lang.String r0 = "label"
                            kotlin.jvm.internal.l.g(r1, r0)
                            java.lang.String r0 = "linkParams"
                            kotlin.jvm.internal.l.g(r3, r0)
                            java.lang.String r0 = "productCode"
                            kotlin.jvm.internal.l.g(r4, r0)
                            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action$ChannelLink r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action$ChannelLink
                            r0.<init>(r1, r2, r3, r4)
                            return r0
                    }

                    public boolean equals(java.lang.Object r5) {
                            r4 = this;
                            r0 = 1
                            if (r4 != r5) goto L4
                            return r0
                        L4:
                            boolean r1 = r5 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.ChannelLink
                            r2 = 0
                            if (r1 != 0) goto La
                            return r2
                        La:
                            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action$ChannelLink r5 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.ChannelLink) r5
                            java.lang.String r1 = r4.label
                            java.lang.String r3 = r5.label
                            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                            if (r1 != 0) goto L17
                            return r2
                        L17:
                            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r4.clickMetricsOverlay
                            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3 = r5.clickMetricsOverlay
                            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                            if (r1 != 0) goto L22
                            return r2
                        L22:
                            java.lang.String r1 = r4.linkParams
                            java.lang.String r3 = r5.linkParams
                            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                            if (r1 != 0) goto L2d
                            return r2
                        L2d:
                            java.lang.String r4 = r4.productCode
                            java.lang.String r5 = r5.productCode
                            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                            if (r4 != 0) goto L38
                            return r2
                        L38:
                            return r0
                    }

                    @Override // com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action
                    public com.apple.mediaservices.amskit.datastorage.AMSAnyMap getClickMetricsOverlay() {
                            r0 = this;
                            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.clickMetricsOverlay
                            return r0
                    }

                    @Override // com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action
                    public java.lang.String getLabel() {
                            r0 = this;
                            java.lang.String r0 = r0.label
                            return r0
                    }

                    public final java.lang.String getLinkParams() {
                            r0 = this;
                            java.lang.String r0 = r0.linkParams
                            return r0
                    }

                    @Override // com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action
                    public java.lang.String getMetricsActionType() {
                            r0 = this;
                            java.lang.String r0 = r0.metricsActionType
                            return r0
                    }

                    public final java.lang.String getProductCode() {
                            r0 = this;
                            java.lang.String r0 = r0.productCode
                            return r0
                    }

                    public int hashCode() {
                            r3 = this;
                            java.lang.String r0 = r3.label
                            int r0 = r0.hashCode()
                            r1 = 31
                            int r0 = r0 * r1
                            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2 = r3.clickMetricsOverlay
                            if (r2 != 0) goto Lf
                            r2 = 0
                            goto L13
                        Lf:
                            int r2 = r2.hashCode()
                        L13:
                            int r0 = r0 + r2
                            int r0 = r0 * r1
                            java.lang.String r2 = r3.linkParams
                            int r0 = J3.C.a(r0, r1, r2)
                            java.lang.String r3 = r3.productCode
                            int r3 = r3.hashCode()
                            int r3 = r3 + r0
                            return r3
                    }

                    public java.lang.String toString() {
                            r2 = this;
                            java.lang.StringBuilder r0 = new java.lang.StringBuilder
                            java.lang.String r1 = "ChannelLink(label="
                            r0.<init>(r1)
                            java.lang.String r1 = r2.label
                            r0.append(r1)
                            java.lang.String r1 = ", clickMetricsOverlay="
                            r0.append(r1)
                            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r2.clickMetricsOverlay
                            r0.append(r1)
                            java.lang.String r1 = ", linkParams="
                            r0.append(r1)
                            java.lang.String r1 = r2.linkParams
                            r0.append(r1)
                            java.lang.String r1 = ", productCode="
                            r0.append(r1)
                            java.lang.String r2 = r2.productCode
                            r1 = 41
                            java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                            return r2
                    }
                }

                /* JADX INFO: compiled from: MusicApp */
                @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Link;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;", "label", "", "clickMetricsOverlay", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "url", "<init>", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getClickMetricsOverlay", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getUrl", "metricsActionType", "getMetricsActionType", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
                public static final class Link implements com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action {
                    public static final int $stable = 8;
                    private final com.apple.mediaservices.amskit.datastorage.AMSAnyMap clickMetricsOverlay;
                    private final java.lang.String label;
                    private final java.lang.String metricsActionType;
                    private final java.lang.String url;

                    public Link(java.lang.String r2, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3, java.lang.String r4) {
                            r1 = this;
                            java.lang.String r0 = "label"
                            kotlin.jvm.internal.l.g(r2, r0)
                            java.lang.String r0 = "url"
                            kotlin.jvm.internal.l.g(r4, r0)
                            r1.<init>()
                            r1.label = r2
                            r1.clickMetricsOverlay = r3
                            r1.url = r4
                            java.lang.String r2 = "navigate"
                            r1.metricsActionType = r2
                            return
                    }

                    public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.Link copy$default(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.Link r0, java.lang.String r1, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2, java.lang.String r3, int r4, java.lang.Object r5) {
                            r5 = r4 & 1
                            if (r5 == 0) goto L6
                            java.lang.String r1 = r0.label
                        L6:
                            r5 = r4 & 2
                            if (r5 == 0) goto Lc
                            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2 = r0.clickMetricsOverlay
                        Lc:
                            r4 = r4 & 4
                            if (r4 == 0) goto L12
                            java.lang.String r3 = r0.url
                        L12:
                            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action$Link r0 = r0.copy(r1, r2, r3)
                            return r0
                    }

                    public final java.lang.String component1() {
                            r0 = this;
                            java.lang.String r0 = r0.label
                            return r0
                    }

                    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap component2() {
                            r0 = this;
                            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.clickMetricsOverlay
                            return r0
                    }

                    public final java.lang.String component3() {
                            r0 = this;
                            java.lang.String r0 = r0.url
                            return r0
                    }

                    public final com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.Link copy(java.lang.String r1, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2, java.lang.String r3) {
                            r0 = this;
                            java.lang.String r0 = "label"
                            kotlin.jvm.internal.l.g(r1, r0)
                            java.lang.String r0 = "url"
                            kotlin.jvm.internal.l.g(r3, r0)
                            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action$Link r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action$Link
                            r0.<init>(r1, r2, r3)
                            return r0
                    }

                    public boolean equals(java.lang.Object r5) {
                            r4 = this;
                            r0 = 1
                            if (r4 != r5) goto L4
                            return r0
                        L4:
                            boolean r1 = r5 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.Link
                            r2 = 0
                            if (r1 != 0) goto La
                            return r2
                        La:
                            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action$Link r5 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.Link) r5
                            java.lang.String r1 = r4.label
                            java.lang.String r3 = r5.label
                            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                            if (r1 != 0) goto L17
                            return r2
                        L17:
                            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r4.clickMetricsOverlay
                            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3 = r5.clickMetricsOverlay
                            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                            if (r1 != 0) goto L22
                            return r2
                        L22:
                            java.lang.String r4 = r4.url
                            java.lang.String r5 = r5.url
                            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                            if (r4 != 0) goto L2d
                            return r2
                        L2d:
                            return r0
                    }

                    @Override // com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action
                    public com.apple.mediaservices.amskit.datastorage.AMSAnyMap getClickMetricsOverlay() {
                            r0 = this;
                            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.clickMetricsOverlay
                            return r0
                    }

                    @Override // com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action
                    public java.lang.String getLabel() {
                            r0 = this;
                            java.lang.String r0 = r0.label
                            return r0
                    }

                    @Override // com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action
                    public java.lang.String getMetricsActionType() {
                            r0 = this;
                            java.lang.String r0 = r0.metricsActionType
                            return r0
                    }

                    public final java.lang.String getUrl() {
                            r0 = this;
                            java.lang.String r0 = r0.url
                            return r0
                    }

                    public int hashCode() {
                            r2 = this;
                            java.lang.String r0 = r2.label
                            int r0 = r0.hashCode()
                            int r0 = r0 * 31
                            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r2.clickMetricsOverlay
                            if (r1 != 0) goto Le
                            r1 = 0
                            goto L12
                        Le:
                            int r1 = r1.hashCode()
                        L12:
                            int r0 = r0 + r1
                            int r0 = r0 * 31
                            java.lang.String r2 = r2.url
                            int r2 = r2.hashCode()
                            int r2 = r2 + r0
                            return r2
                    }

                    public java.lang.String toString() {
                            r2 = this;
                            java.lang.StringBuilder r0 = new java.lang.StringBuilder
                            java.lang.String r1 = "Link(label="
                            r0.<init>(r1)
                            java.lang.String r1 = r2.label
                            r0.append(r1)
                            java.lang.String r1 = ", clickMetricsOverlay="
                            r0.append(r1)
                            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r2.clickMetricsOverlay
                            r0.append(r1)
                            java.lang.String r1 = ", url="
                            r0.append(r1)
                            java.lang.String r2 = r2.url
                            r1 = 41
                            java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                            return r2
                    }
                }

                /* JADX INFO: compiled from: MusicApp */
                @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Transacting;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Buy;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$ChannelLink;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
                public interface Transacting extends com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action {
                }

                com.apple.mediaservices.amskit.datastorage.AMSAnyMap getClickMetricsOverlay();

                java.lang.String getLabel();

                java.lang.String getMetricsActionType();
            }

            /* JADX INFO: compiled from: MusicApp */
            @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;", "", "phoneArtwork", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;", "tabletArtwork", "<init>", "(Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;)V", "getPhoneArtwork", "()Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;", "getTabletArtwork", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
            public static final class Artwork {
                public static final int $stable = 8;
                private final com.apple.mediaservices.amskit.marketing.MediaArtwork phoneArtwork;
                private final com.apple.mediaservices.amskit.marketing.MediaArtwork tabletArtwork;

                public Artwork(com.apple.mediaservices.amskit.marketing.MediaArtwork r2, com.apple.mediaservices.amskit.marketing.MediaArtwork r3) {
                        r1 = this;
                        java.lang.String r0 = "phoneArtwork"
                        kotlin.jvm.internal.l.g(r2, r0)
                        r1.<init>()
                        r1.phoneArtwork = r2
                        r1.tabletArtwork = r3
                        return
                }

                public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Artwork copy$default(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Artwork r0, com.apple.mediaservices.amskit.marketing.MediaArtwork r1, com.apple.mediaservices.amskit.marketing.MediaArtwork r2, int r3, java.lang.Object r4) {
                        r4 = r3 & 1
                        if (r4 == 0) goto L6
                        com.apple.mediaservices.amskit.marketing.MediaArtwork r1 = r0.phoneArtwork
                    L6:
                        r3 = r3 & 2
                        if (r3 == 0) goto Lc
                        com.apple.mediaservices.amskit.marketing.MediaArtwork r2 = r0.tabletArtwork
                    Lc:
                        com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Artwork r0 = r0.copy(r1, r2)
                        return r0
                }

                public final com.apple.mediaservices.amskit.marketing.MediaArtwork component1() {
                        r0 = this;
                        com.apple.mediaservices.amskit.marketing.MediaArtwork r0 = r0.phoneArtwork
                        return r0
                }

                public final com.apple.mediaservices.amskit.marketing.MediaArtwork component2() {
                        r0 = this;
                        com.apple.mediaservices.amskit.marketing.MediaArtwork r0 = r0.tabletArtwork
                        return r0
                }

                public final com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Artwork copy(com.apple.mediaservices.amskit.marketing.MediaArtwork r1, com.apple.mediaservices.amskit.marketing.MediaArtwork r2) {
                        r0 = this;
                        java.lang.String r0 = "phoneArtwork"
                        kotlin.jvm.internal.l.g(r1, r0)
                        com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Artwork r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Artwork
                        r0.<init>(r1, r2)
                        return r0
                }

                public boolean equals(java.lang.Object r5) {
                        r4 = this;
                        r0 = 1
                        if (r4 != r5) goto L4
                        return r0
                    L4:
                        boolean r1 = r5 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Artwork
                        r2 = 0
                        if (r1 != 0) goto La
                        return r2
                    La:
                        com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Artwork r5 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Artwork) r5
                        com.apple.mediaservices.amskit.marketing.MediaArtwork r1 = r4.phoneArtwork
                        com.apple.mediaservices.amskit.marketing.MediaArtwork r3 = r5.phoneArtwork
                        boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                        if (r1 != 0) goto L17
                        return r2
                    L17:
                        com.apple.mediaservices.amskit.marketing.MediaArtwork r4 = r4.tabletArtwork
                        com.apple.mediaservices.amskit.marketing.MediaArtwork r5 = r5.tabletArtwork
                        boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                        if (r4 != 0) goto L22
                        return r2
                    L22:
                        return r0
                }

                public final com.apple.mediaservices.amskit.marketing.MediaArtwork getPhoneArtwork() {
                        r0 = this;
                        com.apple.mediaservices.amskit.marketing.MediaArtwork r0 = r0.phoneArtwork
                        return r0
                }

                public final com.apple.mediaservices.amskit.marketing.MediaArtwork getTabletArtwork() {
                        r0 = this;
                        com.apple.mediaservices.amskit.marketing.MediaArtwork r0 = r0.tabletArtwork
                        return r0
                }

                public int hashCode() {
                        r1 = this;
                        com.apple.mediaservices.amskit.marketing.MediaArtwork r0 = r1.phoneArtwork
                        int r0 = r0.hashCode()
                        int r0 = r0 * 31
                        com.apple.mediaservices.amskit.marketing.MediaArtwork r1 = r1.tabletArtwork
                        if (r1 != 0) goto Le
                        r1 = 0
                        goto L12
                    Le:
                        int r1 = r1.hashCode()
                    L12:
                        int r0 = r0 + r1
                        return r0
                }

                public java.lang.String toString() {
                        r2 = this;
                        java.lang.StringBuilder r0 = new java.lang.StringBuilder
                        java.lang.String r1 = "Artwork(phoneArtwork="
                        r0.<init>(r1)
                        com.apple.mediaservices.amskit.marketing.MediaArtwork r1 = r2.phoneArtwork
                        r0.append(r1)
                        java.lang.String r1 = ", tabletArtwork="
                        r0.append(r1)
                        com.apple.mediaservices.amskit.marketing.MediaArtwork r2 = r2.tabletArtwork
                        r0.append(r2)
                        r2 = 41
                        r0.append(r2)
                        java.lang.String r2 = r0.toString()
                        return r2
                }
            }

            public ServiceProduct(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action r2, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action r3, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Artwork r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r8) {
                    r1 = this;
                    java.lang.String r0 = "action"
                    kotlin.jvm.internal.l.g(r2, r0)
                    java.lang.String r0 = "artwork"
                    kotlin.jvm.internal.l.g(r4, r0)
                    java.lang.String r0 = "title"
                    kotlin.jvm.internal.l.g(r5, r0)
                    r1.<init>()
                    r1.action = r2
                    r1.secondaryAction = r3
                    r1.artwork = r4
                    r1.title = r5
                    r1.subtitle = r6
                    r1.disclaimer = r7
                    r1.pageMetricsOverlay = r8
                    java.lang.Boolean r2 = java.lang.Boolean.FALSE
                    z0.C0 r2 = C4.f.h(r2)
                    r1.didAppear = r2
                    r2 = 0
                    z0.C0 r2 = C4.f.h(r2)
                    r1.loadingAction = r2
                    return
            }

            public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct copy$default(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct r0, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action r1, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action r2, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Artwork r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r7, int r8, java.lang.Object r9) {
                    r9 = r8 & 1
                    if (r9 == 0) goto L6
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action r1 = r0.action
                L6:
                    r9 = r8 & 2
                    if (r9 == 0) goto Lc
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action r2 = r0.secondaryAction
                Lc:
                    r9 = r8 & 4
                    if (r9 == 0) goto L12
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Artwork r3 = r0.artwork
                L12:
                    r9 = r8 & 8
                    if (r9 == 0) goto L18
                    java.lang.String r4 = r0.title
                L18:
                    r9 = r8 & 16
                    if (r9 == 0) goto L1e
                    java.lang.String r5 = r0.subtitle
                L1e:
                    r9 = r8 & 32
                    if (r9 == 0) goto L24
                    java.lang.String r6 = r0.disclaimer
                L24:
                    r8 = r8 & 64
                    if (r8 == 0) goto L2a
                    com.apple.mediaservices.amskit.datastorage.AMSAnyMap r7 = r0.pageMetricsOverlay
                L2a:
                    r8 = r6
                    r9 = r7
                    r6 = r4
                    r7 = r5
                    r4 = r2
                    r5 = r3
                    r2 = r0
                    r3 = r1
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct r0 = r2.copy(r3, r4, r5, r6, r7, r8, r9)
                    return r0
            }

            public final com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action component1() {
                    r0 = this;
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action r0 = r0.action
                    return r0
            }

            public final com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action component2() {
                    r0 = this;
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action r0 = r0.secondaryAction
                    return r0
            }

            public final com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Artwork component3() {
                    r0 = this;
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Artwork r0 = r0.artwork
                    return r0
            }

            public final java.lang.String component4() {
                    r0 = this;
                    java.lang.String r0 = r0.title
                    return r0
            }

            public final java.lang.String component5() {
                    r0 = this;
                    java.lang.String r0 = r0.subtitle
                    return r0
            }

            public final java.lang.String component6() {
                    r0 = this;
                    java.lang.String r0 = r0.disclaimer
                    return r0
            }

            public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap component7() {
                    r0 = this;
                    com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.pageMetricsOverlay
                    return r0
            }

            public final com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct copy(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action r9, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action r10, com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Artwork r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r15) {
                    r8 = this;
                    java.lang.String r8 = "action"
                    kotlin.jvm.internal.l.g(r9, r8)
                    java.lang.String r8 = "artwork"
                    kotlin.jvm.internal.l.g(r11, r8)
                    java.lang.String r8 = "title"
                    kotlin.jvm.internal.l.g(r12, r8)
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct
                    r1 = r9
                    r2 = r10
                    r3 = r11
                    r4 = r12
                    r5 = r13
                    r6 = r14
                    r7 = r15
                    r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                    return r0
            }

            public boolean equals(java.lang.Object r5) {
                    r4 = this;
                    r0 = 1
                    if (r4 != r5) goto L4
                    return r0
                L4:
                    boolean r1 = r5 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct
                    r2 = 0
                    if (r1 != 0) goto La
                    return r2
                La:
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct r5 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct) r5
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action r1 = r4.action
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action r3 = r5.action
                    boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                    if (r1 != 0) goto L17
                    return r2
                L17:
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action r1 = r4.secondaryAction
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action r3 = r5.secondaryAction
                    boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                    if (r1 != 0) goto L22
                    return r2
                L22:
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Artwork r1 = r4.artwork
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Artwork r3 = r5.artwork
                    boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                    if (r1 != 0) goto L2d
                    return r2
                L2d:
                    java.lang.String r1 = r4.title
                    java.lang.String r3 = r5.title
                    boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                    if (r1 != 0) goto L38
                    return r2
                L38:
                    java.lang.String r1 = r4.subtitle
                    java.lang.String r3 = r5.subtitle
                    boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                    if (r1 != 0) goto L43
                    return r2
                L43:
                    java.lang.String r1 = r4.disclaimer
                    java.lang.String r3 = r5.disclaimer
                    boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                    if (r1 != 0) goto L4e
                    return r2
                L4e:
                    com.apple.mediaservices.amskit.datastorage.AMSAnyMap r4 = r4.pageMetricsOverlay
                    com.apple.mediaservices.amskit.datastorage.AMSAnyMap r5 = r5.pageMetricsOverlay
                    boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                    if (r4 != 0) goto L59
                    return r2
                L59:
                    return r0
            }

            public final com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action getAction() {
                    r0 = this;
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action r0 = r0.action
                    return r0
            }

            public final com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Artwork getArtwork() {
                    r0 = this;
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Artwork r0 = r0.artwork
                    return r0
            }

            public final p506z0.InterfaceC7000t0<java.lang.Boolean> getDidAppear() {
                    r0 = this;
                    z0.t0<java.lang.Boolean> r0 = r0.didAppear
                    return r0
            }

            public final java.lang.String getDisclaimer() {
                    r0 = this;
                    java.lang.String r0 = r0.disclaimer
                    return r0
            }

            public final p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action.Transacting> getLoadingAction() {
                    r0 = this;
                    z0.t0<com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action$Transacting> r0 = r0.loadingAction
                    return r0
            }

            public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getPageMetricsOverlay() {
                    r0 = this;
                    com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.pageMetricsOverlay
                    return r0
            }

            public final com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action getSecondaryAction() {
                    r0 = this;
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action r0 = r0.secondaryAction
                    return r0
            }

            public final java.lang.String getSubtitle() {
                    r0 = this;
                    java.lang.String r0 = r0.subtitle
                    return r0
            }

            public final java.lang.String getTitle() {
                    r0 = this;
                    java.lang.String r0 = r0.title
                    return r0
            }

            public int hashCode() {
                    r4 = this;
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action r0 = r4.action
                    int r0 = r0.hashCode()
                    r1 = 31
                    int r0 = r0 * r1
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action r2 = r4.secondaryAction
                    r3 = 0
                    if (r2 != 0) goto L10
                    r2 = r3
                    goto L14
                L10:
                    int r2 = r2.hashCode()
                L14:
                    int r0 = r0 + r2
                    int r0 = r0 * r1
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Artwork r2 = r4.artwork
                    int r2 = r2.hashCode()
                    int r2 = r2 + r0
                    int r2 = r2 * r1
                    java.lang.String r0 = r4.title
                    int r0 = J3.C.a(r2, r1, r0)
                    java.lang.String r2 = r4.subtitle
                    if (r2 != 0) goto L2a
                    r2 = r3
                    goto L2e
                L2a:
                    int r2 = r2.hashCode()
                L2e:
                    int r0 = r0 + r2
                    int r0 = r0 * r1
                    java.lang.String r2 = r4.disclaimer
                    if (r2 != 0) goto L36
                    r2 = r3
                    goto L3a
                L36:
                    int r2 = r2.hashCode()
                L3a:
                    int r0 = r0 + r2
                    int r0 = r0 * r1
                    com.apple.mediaservices.amskit.datastorage.AMSAnyMap r4 = r4.pageMetricsOverlay
                    if (r4 != 0) goto L41
                    goto L45
                L41:
                    int r3 = r4.hashCode()
                L45:
                    int r0 = r0 + r3
                    return r0
            }

            public java.lang.String toString() {
                    r2 = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "ServiceProduct(action="
                    r0.<init>(r1)
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action r1 = r2.action
                    r0.append(r1)
                    java.lang.String r1 = ", secondaryAction="
                    r0.append(r1)
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Action r1 = r2.secondaryAction
                    r0.append(r1)
                    java.lang.String r1 = ", artwork="
                    r0.append(r1)
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$ServiceProduct$Artwork r1 = r2.artwork
                    r0.append(r1)
                    java.lang.String r1 = ", title="
                    r0.append(r1)
                    java.lang.String r1 = r2.title
                    r0.append(r1)
                    java.lang.String r1 = ", subtitle="
                    r0.append(r1)
                    java.lang.String r1 = r2.subtitle
                    r0.append(r1)
                    java.lang.String r1 = ", disclaimer="
                    r0.append(r1)
                    java.lang.String r1 = r2.disclaimer
                    r0.append(r1)
                    java.lang.String r1 = ", pageMetricsOverlay="
                    r0.append(r1)
                    com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2 = r2.pageMetricsOverlay
                    r0.append(r2)
                    r2 = 41
                    r0.append(r2)
                    java.lang.String r2 = r0.toString()
                    return r2
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJB\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001f\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b \u0010\u000bR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00180!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001f\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0!8\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010%R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00180!8\u0006¢\u0006\f\n\u0004\b)\u0010#\u001a\u0004\b)\u0010%R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00180!8\u0006¢\u0006\f\n\u0004\b*\u0010#\u001a\u0004\b*\u0010%¨\u0006+"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;", "", "msisdn", "productCode", "sessionId", "carrierName", "carrier", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMsisdn", "getProductCode", "getSessionId", "getCarrierName", "getCarrier", "Lz0/t0;", "didAppear", "Lz0/t0;", "getDidAppear", "()Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;", "error", "getError", "isContinueLoading", "isResendCodeLoading", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class VerifySMS implements com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage {
            public static final int $stable = 0;
            private final java.lang.String carrier;
            private final java.lang.String carrierName;
            private final p506z0.InterfaceC7000t0<java.lang.Boolean> didAppear;
            private final p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError> error;
            private final p506z0.InterfaceC7000t0<java.lang.Boolean> isContinueLoading;
            private final p506z0.InterfaceC7000t0<java.lang.Boolean> isResendCodeLoading;
            private final java.lang.String msisdn;
            private final java.lang.String productCode;
            private final java.lang.String sessionId;

            public VerifySMS(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
                    r1 = this;
                    java.lang.String r0 = "msisdn"
                    kotlin.jvm.internal.l.g(r2, r0)
                    java.lang.String r0 = "productCode"
                    kotlin.jvm.internal.l.g(r3, r0)
                    java.lang.String r0 = "sessionId"
                    kotlin.jvm.internal.l.g(r4, r0)
                    java.lang.String r0 = "carrierName"
                    kotlin.jvm.internal.l.g(r5, r0)
                    java.lang.String r0 = "carrier"
                    kotlin.jvm.internal.l.g(r6, r0)
                    r1.<init>()
                    r1.msisdn = r2
                    r1.productCode = r3
                    r1.sessionId = r4
                    r1.carrierName = r5
                    r1.carrier = r6
                    java.lang.Boolean r2 = java.lang.Boolean.FALSE
                    z0.C0 r3 = C4.f.h(r2)
                    r1.didAppear = r3
                    r3 = 0
                    z0.C0 r3 = C4.f.h(r3)
                    r1.error = r3
                    z0.C0 r3 = C4.f.h(r2)
                    r1.isContinueLoading = r3
                    z0.C0 r2 = C4.f.h(r2)
                    r1.isResendCodeLoading = r2
                    return
            }

            public static /* synthetic */ com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS copy$default(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, int r6, java.lang.Object r7) {
                    r7 = r6 & 1
                    if (r7 == 0) goto L6
                    java.lang.String r1 = r0.msisdn
                L6:
                    r7 = r6 & 2
                    if (r7 == 0) goto Lc
                    java.lang.String r2 = r0.productCode
                Lc:
                    r7 = r6 & 4
                    if (r7 == 0) goto L12
                    java.lang.String r3 = r0.sessionId
                L12:
                    r7 = r6 & 8
                    if (r7 == 0) goto L18
                    java.lang.String r4 = r0.carrierName
                L18:
                    r6 = r6 & 16
                    if (r6 == 0) goto L1e
                    java.lang.String r5 = r0.carrier
                L1e:
                    r6 = r4
                    r7 = r5
                    r4 = r2
                    r5 = r3
                    r2 = r0
                    r3 = r1
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r0 = r2.copy(r3, r4, r5, r6, r7)
                    return r0
            }

            public final java.lang.String component1() {
                    r0 = this;
                    java.lang.String r0 = r0.msisdn
                    return r0
            }

            public final java.lang.String component2() {
                    r0 = this;
                    java.lang.String r0 = r0.productCode
                    return r0
            }

            public final java.lang.String component3() {
                    r0 = this;
                    java.lang.String r0 = r0.sessionId
                    return r0
            }

            public final java.lang.String component4() {
                    r0 = this;
                    java.lang.String r0 = r0.carrierName
                    return r0
            }

            public final java.lang.String component5() {
                    r0 = this;
                    java.lang.String r0 = r0.carrier
                    return r0
            }

            public final com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS copy(java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11) {
                    r6 = this;
                    java.lang.String r6 = "msisdn"
                    kotlin.jvm.internal.l.g(r7, r6)
                    java.lang.String r6 = "productCode"
                    kotlin.jvm.internal.l.g(r8, r6)
                    java.lang.String r6 = "sessionId"
                    kotlin.jvm.internal.l.g(r9, r6)
                    java.lang.String r6 = "carrierName"
                    kotlin.jvm.internal.l.g(r10, r6)
                    java.lang.String r6 = "carrier"
                    kotlin.jvm.internal.l.g(r11, r6)
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS
                    r1 = r7
                    r2 = r8
                    r3 = r9
                    r4 = r10
                    r5 = r11
                    r0.<init>(r1, r2, r3, r4, r5)
                    return r0
            }

            public boolean equals(java.lang.Object r5) {
                    r4 = this;
                    r0 = 1
                    if (r4 != r5) goto L4
                    return r0
                L4:
                    boolean r1 = r5 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS
                    r2 = 0
                    if (r1 != 0) goto La
                    return r2
                La:
                    com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$VerifySMS r5 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.VerifySMS) r5
                    java.lang.String r1 = r4.msisdn
                    java.lang.String r3 = r5.msisdn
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
                    java.lang.String r1 = r4.sessionId
                    java.lang.String r3 = r5.sessionId
                    boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                    if (r1 != 0) goto L2d
                    return r2
                L2d:
                    java.lang.String r1 = r4.carrierName
                    java.lang.String r3 = r5.carrierName
                    boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                    if (r1 != 0) goto L38
                    return r2
                L38:
                    java.lang.String r4 = r4.carrier
                    java.lang.String r5 = r5.carrier
                    boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                    if (r4 != 0) goto L43
                    return r2
                L43:
                    return r0
            }

            public final java.lang.String getCarrier() {
                    r0 = this;
                    java.lang.String r0 = r0.carrier
                    return r0
            }

            public final java.lang.String getCarrierName() {
                    r0 = this;
                    java.lang.String r0 = r0.carrierName
                    return r0
            }

            public final p506z0.InterfaceC7000t0<java.lang.Boolean> getDidAppear() {
                    r0 = this;
                    z0.t0<java.lang.Boolean> r0 = r0.didAppear
                    return r0
            }

            public final p506z0.InterfaceC7000t0<com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError> getError() {
                    r0 = this;
                    z0.t0<com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError> r0 = r0.error
                    return r0
            }

            public final java.lang.String getMsisdn() {
                    r0 = this;
                    java.lang.String r0 = r0.msisdn
                    return r0
            }

            public final java.lang.String getProductCode() {
                    r0 = this;
                    java.lang.String r0 = r0.productCode
                    return r0
            }

            public final java.lang.String getSessionId() {
                    r0 = this;
                    java.lang.String r0 = r0.sessionId
                    return r0
            }

            public int hashCode() {
                    r3 = this;
                    java.lang.String r0 = r3.msisdn
                    int r0 = r0.hashCode()
                    r1 = 31
                    int r0 = r0 * r1
                    java.lang.String r2 = r3.productCode
                    int r0 = J3.C.a(r0, r1, r2)
                    java.lang.String r2 = r3.sessionId
                    int r0 = J3.C.a(r0, r1, r2)
                    java.lang.String r2 = r3.carrierName
                    int r0 = J3.C.a(r0, r1, r2)
                    java.lang.String r3 = r3.carrier
                    int r3 = r3.hashCode()
                    int r3 = r3 + r0
                    return r3
            }

            public final p506z0.InterfaceC7000t0<java.lang.Boolean> isContinueLoading() {
                    r0 = this;
                    z0.t0<java.lang.Boolean> r0 = r0.isContinueLoading
                    return r0
            }

            public final p506z0.InterfaceC7000t0<java.lang.Boolean> isResendCodeLoading() {
                    r0 = this;
                    z0.t0<java.lang.Boolean> r0 = r0.isResendCodeLoading
                    return r0
            }

            public java.lang.String toString() {
                    r2 = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "VerifySMS(msisdn="
                    r0.<init>(r1)
                    java.lang.String r1 = r2.msisdn
                    r0.append(r1)
                    java.lang.String r1 = ", productCode="
                    r0.append(r1)
                    java.lang.String r1 = r2.productCode
                    r0.append(r1)
                    java.lang.String r1 = ", sessionId="
                    r0.append(r1)
                    java.lang.String r1 = r2.sessionId
                    r0.append(r1)
                    java.lang.String r1 = ", carrierName="
                    r0.append(r1)
                    java.lang.String r1 = r2.carrierName
                    r0.append(r1)
                    java.lang.String r1 = ", carrier="
                    r0.append(r1)
                    java.lang.String r2 = r2.carrier
                    r1 = 41
                    java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                    return r2
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$WebContainerRoot;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;", "owner", "", "view", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "<init>", "(Ljava/lang/Object;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)V", "getOwner", "()Ljava/lang/Object;", "getView", "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class WebContainerRoot implements com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage {
            public static final int $stable = 8;
            private final java.lang.Object owner;
            private final com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView view;

            public WebContainerRoot(java.lang.Object r2, com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r3) {
                    r1 = this;
                    java.lang.String r0 = "owner"
                    kotlin.jvm.internal.l.g(r2, r0)
                    java.lang.String r0 = "view"
                    kotlin.jvm.internal.l.g(r3, r0)
                    r1.<init>()
                    r1.owner = r2
                    r1.view = r3
                    return
            }

            public final java.lang.Object getOwner() {
                    r0 = this;
                    java.lang.Object r0 = r0.owner
                    return r0
            }

            public final com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView getView() {
                    r0 = this;
                    com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r0 = r0.view
                    return r0
            }
        }
    }

    static {
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$Companion r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amsuikit.pageview.PageViewContents.Companion = r0
            return
    }

    public PageViewContents(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage r2) {
            r1 = this;
            java.lang.String r0 = "initialPage"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            z0.C0 r2 = C4.f.h(r2)
            r1._displayPage = r2
            r1.displayPage = r2
            return
    }

    public final p506z0.D1<com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage> getDisplayPage() {
            r0 = this;
            z0.D1<com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage> r0 = r0.displayPage
            return r0
    }

    public final void updateDisplayPage(com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage r2) {
            r1 = this;
            java.lang.String r0 = "page"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2 instanceof com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.Error
            if (r0 == 0) goto L13
            r2.toString()
            r0 = r2
            com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error r0 = (com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.Error) r0
            r0.getCause()
            goto L16
        L13:
            r2.toString()
        L16:
            z0.t0<com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage> r1 = r1._displayPage
            r1.setValue(r2)
            return
    }
}
