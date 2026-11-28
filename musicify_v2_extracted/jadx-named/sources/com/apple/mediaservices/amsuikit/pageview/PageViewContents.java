package com.apple.mediaservices.amsuikit.pageview;

import ai.C8537n;
import bi.C10083v;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.dialoghandling.DialogRequest;
import com.apple.mediaservices.amskit.marketing.MediaArtwork;
import com.apple.mediaservices.amskit.purchase.ExternalStoreDetail;
import com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState;
import com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError;
import com.apple.mediaservices.amsuikit.pageview.pagecontents.ChannelLinkPageContentsKt;
import com.apple.mediaservices.amsuikit.pageview.pagecontents.DynamicPageContentsKt;
import com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.messaging.Constants;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p118F9.C1363i;
import p118F9.C1364j;
import p150H.C1787a;
import p195J3.C2448C;
import p803oi.InterfaceC21222a;
import p984z0.C25506A0;
import p984z0.C25512C0;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25617r0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 \u00112\u00020\u0001:\u0002\u0012\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\u0005R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;", "initialPage", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;)V", Event.PAGE, "", "updateDisplayPage", "Lz0/t0;", "_displayPage", "Lz0/t0;", "Lz0/D1;", "displayPage", "Lz0/D1;", "getDisplayPage", "()Lz0/D1;", "Companion", "DisplayPage", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PageViewContents {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final InterfaceC25623t0<DisplayPage> _displayPage;
    private final InterfaceC25516D1<DisplayPage> displayPage;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e0\rJ\u0006\u0010\u000f\u001a\u00020\u000b¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion;", "", "<init>", "()V", "fromStyle", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult;", TtmlNode.TAG_STYLE, "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;", "pageViewContext", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "pageViewContents", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "modal", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "loading", "FromStyleResult", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult;", "", "Contents", "Dialog", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult$Contents;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult$Dialog;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public interface FromStyleResult {

            /* JADX INFO: compiled from: MusicApp */
            @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult$Contents;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
            public static final /* data */ class Contents implements FromStyleResult {
                public static final int $stable = 0;
                public static final Contents INSTANCE = new Contents();

                private Contents() {
                }

                public boolean equals(Object other) {
                    return this == other || (other instanceof Contents);
                }

                public int hashCode() {
                    return 1126660210;
                }

                public String toString() {
                    return "Contents";
                }
            }

            /* JADX INFO: compiled from: MusicApp */
            @Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult$Dialog;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$Companion$FromStyleResult;", "dialogRequest", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "<init>", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;)V", "getDialogRequest", "()Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
            public static final /* data */ class Dialog implements FromStyleResult {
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
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final FromStyleResult fromStyle(PageViewStyle style, PageViewContext pageViewContext, PageViewContents pageViewContents, ModalBottomSheetState.Modal<PageViewContents, PageViewResult> modal) {
            C19981l.m26525g(style, "style");
            C19981l.m26525g(pageViewContext, "pageViewContext");
            C19981l.m26525g(pageViewContents, "pageViewContents");
            C19981l.m26525g(modal, "modal");
            if (style instanceof PageViewStyle.URL) {
                URLPageContentsKt.handleURLPageStyle((PageViewStyle.URL) style, pageViewContext, pageViewContents, modal);
            } else if (style instanceof PageViewStyle.DynamicPage) {
                DynamicPageContentsKt.handleDynamicPageStyle((PageViewStyle.DynamicPage) style, pageViewContents, pageViewContext);
            } else if (style instanceof PageViewStyle.ChannelLink) {
                ChannelLinkPageContentsKt.handleChannelLinkStyle(pageViewContents, (PageViewStyle.ChannelLink) style, pageViewContext);
            } else if (style instanceof PageViewStyle.BagURL) {
                URLPageContentsKt.handleBagURLPageStyle(pageViewContents, modal, (PageViewStyle.BagURL) style, pageViewContext);
            } else {
                if (!(style instanceof PageViewStyle.IdMSBagURL)) {
                    if (style instanceof PageViewStyle.Dialog) {
                        return new FromStyleResult.Dialog(((PageViewStyle.Dialog) style).getDialogRequest());
                    }
                    throw new C8537n();
                }
                URLPageContentsKt.handleIdMSBagURLPageStyle(pageViewContents, modal, (PageViewStyle.IdMSBagURL) style, pageViewContext);
            }
            return FromStyleResult.Contents.INSTANCE;
        }

        public final PageViewContents loading() {
            return new PageViewContents(DisplayPage.Loading.INSTANCE);
        }

        private Companion() {
        }
    }

    public PageViewContents(DisplayPage initialPage) {
        C19981l.m26525g(initialPage, "initialPage");
        C25512C0 c25512c0M1093h = C0558f.m1093h(initialPage);
        this._displayPage = c25512c0M1093h;
        this.displayPage = c25512c0M1093h;
    }

    public final InterfaceC25516D1<DisplayPage> getDisplayPage() {
        return this.displayPage;
    }

    public final void updateDisplayPage(DisplayPage page) {
        C19981l.m26525g(page, "page");
        if (page instanceof DisplayPage.Error) {
            page.toString();
            ((DisplayPage.Error) page).getCause();
        } else {
            page.toString();
        }
        this._displayPage.setValue(page);
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\u00020\u0001:\u0007\u0002\u0003\u0004\u0005\u0006\u0007\b\u0082\u0001\u0007\t\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;", "", "Error", "Loading", "ServiceProduct", "ServiceMultiPlatter", "SendSMS", "VerifySMS", "WebContainerRoot", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Loading;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$WebContainerRoot;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public interface DisplayPage {

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J6\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\fJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\u0010¨\u0006\""}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;", "", "messageID", "", "cause", "Lkotlin/Function0;", "", "onRetry", "<init>", "(ILjava/lang/Throwable;Loi/a;)V", "component1", "()I", "component2", "()Ljava/lang/Throwable;", "component3", "()Loi/a;", "copy", "(ILjava/lang/Throwable;Loi/a;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Error;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getMessageID", "Ljava/lang/Throwable;", "getCause", "Loi/a;", "getOnRetry", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final /* data */ class Error implements DisplayPage {
            public static final int $stable = 8;
            private final Throwable cause;
            private final int messageID;
            private final InterfaceC21222a<Unit> onRetry;

            public Error(int i10, Throwable cause, InterfaceC21222a<Unit> interfaceC21222a) {
                C19981l.m26525g(cause, "cause");
                this.messageID = i10;
                this.cause = cause;
                this.onRetry = interfaceC21222a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Error copy$default(Error error, int i10, Throwable th2, InterfaceC21222a interfaceC21222a, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    i10 = error.messageID;
                }
                if ((i11 & 2) != 0) {
                    th2 = error.cause;
                }
                if ((i11 & 4) != 0) {
                    interfaceC21222a = error.onRetry;
                }
                return error.copy(i10, th2, interfaceC21222a);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getMessageID() {
                return this.messageID;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Throwable getCause() {
                return this.cause;
            }

            public final InterfaceC21222a<Unit> component3() {
                return this.onRetry;
            }

            public final Error copy(int messageID, Throwable cause, InterfaceC21222a<Unit> onRetry) {
                C19981l.m26525g(cause, "cause");
                return new Error(messageID, cause, onRetry);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                Error error = (Error) other;
                return this.messageID == error.messageID && C19981l.m26521c(this.cause, error.cause) && C19981l.m26521c(this.onRetry, error.onRetry);
            }

            public final Throwable getCause() {
                return this.cause;
            }

            public final int getMessageID() {
                return this.messageID;
            }

            public final InterfaceC21222a<Unit> getOnRetry() {
                return this.onRetry;
            }

            public int hashCode() {
                int iHashCode = (this.cause.hashCode() + (Integer.hashCode(this.messageID) * 31)) * 31;
                InterfaceC21222a<Unit> interfaceC21222a = this.onRetry;
                return iHashCode + (interfaceC21222a == null ? 0 : interfaceC21222a.hashCode());
            }

            public String toString() {
                return "Error(messageID=" + this.messageID + ", cause=" + this.cause + ", onRetry=" + this.onRetry + ')';
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$Loading;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final /* data */ class Loading implements DisplayPage {
            public static final int $stable = 0;
            public static final Loading INSTANCE = new Loading();

            private Loading() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Loading);
            }

            public int hashCode() {
                return 652894003;
            }

            public String toString() {
                return "Loading";
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\tR\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00140\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u001b8\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u001fR\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00140\u001b8\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b#\u0010\u001f¨\u0006$"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;", "", "productCode", "carrier", "carrierName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$SendSMS;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getProductCode", "getCarrier", "getCarrierName", "Lz0/t0;", "didAppear", "Lz0/t0;", "getDidAppear", "()Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;", "error", "getError", "isLoading", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final /* data */ class SendSMS implements DisplayPage {
            public static final int $stable = 0;
            private final String carrier;
            private final String carrierName;
            private final InterfaceC25623t0<Boolean> didAppear;
            private final InterfaceC25623t0<ChannelLinkError> error;
            private final InterfaceC25623t0<Boolean> isLoading;
            private final String productCode;

            public SendSMS(String productCode, String carrier, String carrierName) {
                C19981l.m26525g(productCode, "productCode");
                C19981l.m26525g(carrier, "carrier");
                C19981l.m26525g(carrierName, "carrierName");
                this.productCode = productCode;
                this.carrier = carrier;
                this.carrierName = carrierName;
                Boolean bool = Boolean.FALSE;
                this.didAppear = C0558f.m1093h(bool);
                this.error = C0558f.m1093h(null);
                this.isLoading = C0558f.m1093h(bool);
            }

            public static /* synthetic */ SendSMS copy$default(SendSMS sendSMS, String str, String str2, String str3, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = sendSMS.productCode;
                }
                if ((i10 & 2) != 0) {
                    str2 = sendSMS.carrier;
                }
                if ((i10 & 4) != 0) {
                    str3 = sendSMS.carrierName;
                }
                return sendSMS.copy(str, str2, str3);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getProductCode() {
                return this.productCode;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getCarrier() {
                return this.carrier;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getCarrierName() {
                return this.carrierName;
            }

            public final SendSMS copy(String productCode, String carrier, String carrierName) {
                C19981l.m26525g(productCode, "productCode");
                C19981l.m26525g(carrier, "carrier");
                C19981l.m26525g(carrierName, "carrierName");
                return new SendSMS(productCode, carrier, carrierName);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SendSMS)) {
                    return false;
                }
                SendSMS sendSMS = (SendSMS) other;
                return C19981l.m26521c(this.productCode, sendSMS.productCode) && C19981l.m26521c(this.carrier, sendSMS.carrier) && C19981l.m26521c(this.carrierName, sendSMS.carrierName);
            }

            public final String getCarrier() {
                return this.carrier;
            }

            public final String getCarrierName() {
                return this.carrierName;
            }

            public final InterfaceC25623t0<Boolean> getDidAppear() {
                return this.didAppear;
            }

            public final InterfaceC25623t0<ChannelLinkError> getError() {
                return this.error;
            }

            public final String getProductCode() {
                return this.productCode;
            }

            public int hashCode() {
                return this.carrierName.hashCode() + C2448C.m3853a(this.productCode.hashCode() * 31, 31, this.carrier);
            }

            public final InterfaceC25623t0<Boolean> isLoading() {
                return this.isLoading;
            }

            public String toString() {
                StringBuilder sb2 = new StringBuilder("SendSMS(productCode=");
                sb2.append(this.productCode);
                sb2.append(", carrier=");
                sb2.append(this.carrier);
                sb2.append(", carrierName=");
                return C1787a.m3020f(sb2, this.carrierName, ')');
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJB\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001f\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b \u0010\u000bR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00180!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001f\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0!8\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010%R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00180!8\u0006¢\u0006\f\n\u0004\b)\u0010#\u001a\u0004\b)\u0010%R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00180!8\u0006¢\u0006\f\n\u0004\b*\u0010#\u001a\u0004\b*\u0010%¨\u0006+"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;", "", "msisdn", "productCode", "sessionId", "carrierName", "carrier", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$VerifySMS;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMsisdn", "getProductCode", "getSessionId", "getCarrierName", "getCarrier", "Lz0/t0;", "didAppear", "Lz0/t0;", "getDidAppear", "()Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/pageview/endpoints/ChannelLinkError;", "error", "getError", "isContinueLoading", "isResendCodeLoading", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final /* data */ class VerifySMS implements DisplayPage {
            public static final int $stable = 0;
            private final String carrier;
            private final String carrierName;
            private final InterfaceC25623t0<Boolean> didAppear;
            private final InterfaceC25623t0<ChannelLinkError> error;
            private final InterfaceC25623t0<Boolean> isContinueLoading;
            private final InterfaceC25623t0<Boolean> isResendCodeLoading;
            private final String msisdn;
            private final String productCode;
            private final String sessionId;

            public VerifySMS(String msisdn, String productCode, String sessionId, String carrierName, String carrier) {
                C19981l.m26525g(msisdn, "msisdn");
                C19981l.m26525g(productCode, "productCode");
                C19981l.m26525g(sessionId, "sessionId");
                C19981l.m26525g(carrierName, "carrierName");
                C19981l.m26525g(carrier, "carrier");
                this.msisdn = msisdn;
                this.productCode = productCode;
                this.sessionId = sessionId;
                this.carrierName = carrierName;
                this.carrier = carrier;
                Boolean bool = Boolean.FALSE;
                this.didAppear = C0558f.m1093h(bool);
                this.error = C0558f.m1093h(null);
                this.isContinueLoading = C0558f.m1093h(bool);
                this.isResendCodeLoading = C0558f.m1093h(bool);
            }

            public static /* synthetic */ VerifySMS copy$default(VerifySMS verifySMS, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = verifySMS.msisdn;
                }
                if ((i10 & 2) != 0) {
                    str2 = verifySMS.productCode;
                }
                if ((i10 & 4) != 0) {
                    str3 = verifySMS.sessionId;
                }
                if ((i10 & 8) != 0) {
                    str4 = verifySMS.carrierName;
                }
                if ((i10 & 16) != 0) {
                    str5 = verifySMS.carrier;
                }
                String str6 = str5;
                String str7 = str3;
                return verifySMS.copy(str, str2, str7, str4, str6);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMsisdn() {
                return this.msisdn;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getProductCode() {
                return this.productCode;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getSessionId() {
                return this.sessionId;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getCarrierName() {
                return this.carrierName;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getCarrier() {
                return this.carrier;
            }

            public final VerifySMS copy(String msisdn, String productCode, String sessionId, String carrierName, String carrier) {
                C19981l.m26525g(msisdn, "msisdn");
                C19981l.m26525g(productCode, "productCode");
                C19981l.m26525g(sessionId, "sessionId");
                C19981l.m26525g(carrierName, "carrierName");
                C19981l.m26525g(carrier, "carrier");
                return new VerifySMS(msisdn, productCode, sessionId, carrierName, carrier);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof VerifySMS)) {
                    return false;
                }
                VerifySMS verifySMS = (VerifySMS) other;
                return C19981l.m26521c(this.msisdn, verifySMS.msisdn) && C19981l.m26521c(this.productCode, verifySMS.productCode) && C19981l.m26521c(this.sessionId, verifySMS.sessionId) && C19981l.m26521c(this.carrierName, verifySMS.carrierName) && C19981l.m26521c(this.carrier, verifySMS.carrier);
            }

            public final String getCarrier() {
                return this.carrier;
            }

            public final String getCarrierName() {
                return this.carrierName;
            }

            public final InterfaceC25623t0<Boolean> getDidAppear() {
                return this.didAppear;
            }

            public final InterfaceC25623t0<ChannelLinkError> getError() {
                return this.error;
            }

            public final String getMsisdn() {
                return this.msisdn;
            }

            public final String getProductCode() {
                return this.productCode;
            }

            public final String getSessionId() {
                return this.sessionId;
            }

            public int hashCode() {
                return this.carrier.hashCode() + C2448C.m3853a(C2448C.m3853a(C2448C.m3853a(this.msisdn.hashCode() * 31, 31, this.productCode), 31, this.sessionId), 31, this.carrierName);
            }

            public final InterfaceC25623t0<Boolean> isContinueLoading() {
                return this.isContinueLoading;
            }

            public final InterfaceC25623t0<Boolean> isResendCodeLoading() {
                return this.isResendCodeLoading;
            }

            public String toString() {
                StringBuilder sb2 = new StringBuilder("VerifySMS(msisdn=");
                sb2.append(this.msisdn);
                sb2.append(", productCode=");
                sb2.append(this.productCode);
                sb2.append(", sessionId=");
                sb2.append(this.sessionId);
                sb2.append(", carrierName=");
                sb2.append(this.carrierName);
                sb2.append(", carrier=");
                return C1787a.m3020f(sb2, this.carrier, ')');
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$WebContainerRoot;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;", "owner", "", "view", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "<init>", "(Ljava/lang/Object;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;)V", "getOwner", "()Ljava/lang/Object;", "getView", "()Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class WebContainerRoot implements DisplayPage {
            public static final int $stable = 8;
            private final Object owner;
            private final UIKitView view;

            public WebContainerRoot(Object owner, UIKitView view) {
                C19981l.m26525g(owner, "owner");
                C19981l.m26525g(view, "view");
                this.owner = owner;
                this.view = view;
            }

            public final Object getOwner() {
                return this.owner;
            }

            public final UIKitView getView() {
                return this.view;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u000289BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J^\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0015J\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b'\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b)\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b+\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b,\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b-\u0010\u0015R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010.\u001a\u0004\b/\u0010\u0019R\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020\"008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001f\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u000105008\u0006¢\u0006\f\n\u0004\b6\u00102\u001a\u0004\b7\u00104¨\u0006:"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;", "action", "secondaryAction", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;", "artwork", "", "title", "subtitle", "disclaimer", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "pageMetricsOverlay", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "component1", "()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;", "component2", "component3", "()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;", "component4", "()Ljava/lang/String;", "component5", "component6", "component7", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "copy", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;", "getAction", "getSecondaryAction", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;", "getArtwork", "Ljava/lang/String;", "getTitle", "getSubtitle", "getDisclaimer", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getPageMetricsOverlay", "Lz0/t0;", "didAppear", "Lz0/t0;", "getDidAppear", "()Lz0/t0;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Transacting;", "loadingAction", "getLoadingAction", "Action", "Artwork", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final /* data */ class ServiceProduct implements DisplayPage {
            public static final int $stable = 8;
            private final Action action;
            private final Artwork artwork;
            private final InterfaceC25623t0<Boolean> didAppear;
            private final String disclaimer;
            private final InterfaceC25623t0<Action.Transacting> loadingAction;
            private final AMSAnyMap pageMetricsOverlay;
            private final Action secondaryAction;
            private final String subtitle;
            private final String title;

            /* JADX INFO: compiled from: MusicApp */
            @Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Artwork;", "", "phoneArtwork", "Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;", "tabletArtwork", "<init>", "(Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;)V", "getPhoneArtwork", "()Lcom/apple/mediaservices/amskit/marketing/MediaArtwork;", "getTabletArtwork", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
            public static final /* data */ class Artwork {
                public static final int $stable = 8;
                private final MediaArtwork phoneArtwork;
                private final MediaArtwork tabletArtwork;

                public Artwork(MediaArtwork phoneArtwork, MediaArtwork mediaArtwork) {
                    C19981l.m26525g(phoneArtwork, "phoneArtwork");
                    this.phoneArtwork = phoneArtwork;
                    this.tabletArtwork = mediaArtwork;
                }

                public static /* synthetic */ Artwork copy$default(Artwork artwork, MediaArtwork mediaArtwork, MediaArtwork mediaArtwork2, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        mediaArtwork = artwork.phoneArtwork;
                    }
                    if ((i10 & 2) != 0) {
                        mediaArtwork2 = artwork.tabletArtwork;
                    }
                    return artwork.copy(mediaArtwork, mediaArtwork2);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final MediaArtwork getPhoneArtwork() {
                    return this.phoneArtwork;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final MediaArtwork getTabletArtwork() {
                    return this.tabletArtwork;
                }

                public final Artwork copy(MediaArtwork phoneArtwork, MediaArtwork tabletArtwork) {
                    C19981l.m26525g(phoneArtwork, "phoneArtwork");
                    return new Artwork(phoneArtwork, tabletArtwork);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Artwork)) {
                        return false;
                    }
                    Artwork artwork = (Artwork) other;
                    return C19981l.m26521c(this.phoneArtwork, artwork.phoneArtwork) && C19981l.m26521c(this.tabletArtwork, artwork.tabletArtwork);
                }

                public final MediaArtwork getPhoneArtwork() {
                    return this.phoneArtwork;
                }

                public final MediaArtwork getTabletArtwork() {
                    return this.tabletArtwork;
                }

                public int hashCode() {
                    int iHashCode = this.phoneArtwork.hashCode() * 31;
                    MediaArtwork mediaArtwork = this.tabletArtwork;
                    return iHashCode + (mediaArtwork == null ? 0 : mediaArtwork.hashCode());
                }

                public String toString() {
                    return "Artwork(phoneArtwork=" + this.phoneArtwork + ", tabletArtwork=" + this.tabletArtwork + ')';
                }
            }

            public ServiceProduct(Action action, Action action2, Artwork artwork, String title, String str, String str2, AMSAnyMap aMSAnyMap) {
                C19981l.m26525g(action, "action");
                C19981l.m26525g(artwork, "artwork");
                C19981l.m26525g(title, "title");
                this.action = action;
                this.secondaryAction = action2;
                this.artwork = artwork;
                this.title = title;
                this.subtitle = str;
                this.disclaimer = str2;
                this.pageMetricsOverlay = aMSAnyMap;
                this.didAppear = C0558f.m1093h(Boolean.FALSE);
                this.loadingAction = C0558f.m1093h(null);
            }

            public static /* synthetic */ ServiceProduct copy$default(ServiceProduct serviceProduct, Action action, Action action2, Artwork artwork, String str, String str2, String str3, AMSAnyMap aMSAnyMap, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    action = serviceProduct.action;
                }
                if ((i10 & 2) != 0) {
                    action2 = serviceProduct.secondaryAction;
                }
                if ((i10 & 4) != 0) {
                    artwork = serviceProduct.artwork;
                }
                if ((i10 & 8) != 0) {
                    str = serviceProduct.title;
                }
                if ((i10 & 16) != 0) {
                    str2 = serviceProduct.subtitle;
                }
                if ((i10 & 32) != 0) {
                    str3 = serviceProduct.disclaimer;
                }
                if ((i10 & 64) != 0) {
                    aMSAnyMap = serviceProduct.pageMetricsOverlay;
                }
                String str4 = str3;
                AMSAnyMap aMSAnyMap2 = aMSAnyMap;
                String str5 = str2;
                Artwork artwork2 = artwork;
                return serviceProduct.copy(action, action2, artwork2, str, str5, str4, aMSAnyMap2);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Action getAction() {
                return this.action;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final Action getSecondaryAction() {
                return this.secondaryAction;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final Artwork getArtwork() {
                return this.artwork;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getSubtitle() {
                return this.subtitle;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getDisclaimer() {
                return this.disclaimer;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final AMSAnyMap getPageMetricsOverlay() {
                return this.pageMetricsOverlay;
            }

            public final ServiceProduct copy(Action action, Action secondaryAction, Artwork artwork, String title, String subtitle, String disclaimer, AMSAnyMap pageMetricsOverlay) {
                C19981l.m26525g(action, "action");
                C19981l.m26525g(artwork, "artwork");
                C19981l.m26525g(title, "title");
                return new ServiceProduct(action, secondaryAction, artwork, title, subtitle, disclaimer, pageMetricsOverlay);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ServiceProduct)) {
                    return false;
                }
                ServiceProduct serviceProduct = (ServiceProduct) other;
                return C19981l.m26521c(this.action, serviceProduct.action) && C19981l.m26521c(this.secondaryAction, serviceProduct.secondaryAction) && C19981l.m26521c(this.artwork, serviceProduct.artwork) && C19981l.m26521c(this.title, serviceProduct.title) && C19981l.m26521c(this.subtitle, serviceProduct.subtitle) && C19981l.m26521c(this.disclaimer, serviceProduct.disclaimer) && C19981l.m26521c(this.pageMetricsOverlay, serviceProduct.pageMetricsOverlay);
            }

            public final Action getAction() {
                return this.action;
            }

            public final Artwork getArtwork() {
                return this.artwork;
            }

            public final InterfaceC25623t0<Boolean> getDidAppear() {
                return this.didAppear;
            }

            public final String getDisclaimer() {
                return this.disclaimer;
            }

            public final InterfaceC25623t0<Action.Transacting> getLoadingAction() {
                return this.loadingAction;
            }

            public final AMSAnyMap getPageMetricsOverlay() {
                return this.pageMetricsOverlay;
            }

            public final Action getSecondaryAction() {
                return this.secondaryAction;
            }

            public final String getSubtitle() {
                return this.subtitle;
            }

            public final String getTitle() {
                return this.title;
            }

            public int hashCode() {
                int iHashCode = this.action.hashCode() * 31;
                Action action = this.secondaryAction;
                int iM3853a = C2448C.m3853a((this.artwork.hashCode() + ((iHashCode + (action == null ? 0 : action.hashCode())) * 31)) * 31, 31, this.title);
                String str = this.subtitle;
                int iHashCode2 = (iM3853a + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.disclaimer;
                int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
                AMSAnyMap aMSAnyMap = this.pageMetricsOverlay;
                return iHashCode3 + (aMSAnyMap != null ? aMSAnyMap.hashCode() : 0);
            }

            public String toString() {
                return "ServiceProduct(action=" + this.action + ", secondaryAction=" + this.secondaryAction + ", artwork=" + this.artwork + ", title=" + this.title + ", subtitle=" + this.subtitle + ", disclaimer=" + this.disclaimer + ", pageMetricsOverlay=" + this.pageMetricsOverlay + ')';
            }

            /* JADX INFO: compiled from: MusicApp */
            @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\f\r\u000e\u000fR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005\u0082\u0001\u0002\u0010\u0011¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;", "", Constants.ScionAnalytics.PARAM_LABEL, "", "getLabel", "()Ljava/lang/String;", "clickMetricsOverlay", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getClickMetricsOverlay", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "metricsActionType", "getMetricsActionType", "Transacting", "Buy", "ChannelLink", "Link", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Link;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Transacting;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
            public interface Action {

                /* JADX INFO: compiled from: MusicApp */
                @Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u001e"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$ChannelLink;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Transacting;", Constants.ScionAnalytics.PARAM_LABEL, "", "clickMetricsOverlay", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "linkParams", "productCode", "<init>", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getClickMetricsOverlay", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getLinkParams", "getProductCode", "metricsActionType", "getMetricsActionType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
                public static final /* data */ class ChannelLink implements Transacting {
                    public static final int $stable = 8;
                    private final AMSAnyMap clickMetricsOverlay;
                    private final String label;
                    private final String linkParams;
                    private final String metricsActionType;
                    private final String productCode;

                    public ChannelLink(String label, AMSAnyMap aMSAnyMap, String linkParams, String productCode) {
                        C19981l.m26525g(label, "label");
                        C19981l.m26525g(linkParams, "linkParams");
                        C19981l.m26525g(productCode, "productCode");
                        this.label = label;
                        this.clickMetricsOverlay = aMSAnyMap;
                        this.linkParams = linkParams;
                        this.productCode = productCode;
                        this.metricsActionType = "carrier-link";
                    }

                    public static /* synthetic */ ChannelLink copy$default(ChannelLink channelLink, String str, AMSAnyMap aMSAnyMap, String str2, String str3, int i10, Object obj) {
                        if ((i10 & 1) != 0) {
                            str = channelLink.label;
                        }
                        if ((i10 & 2) != 0) {
                            aMSAnyMap = channelLink.clickMetricsOverlay;
                        }
                        if ((i10 & 4) != 0) {
                            str2 = channelLink.linkParams;
                        }
                        if ((i10 & 8) != 0) {
                            str3 = channelLink.productCode;
                        }
                        return channelLink.copy(str, aMSAnyMap, str2, str3);
                    }

                    /* JADX INFO: renamed from: component1, reason: from getter */
                    public final String getLabel() {
                        return this.label;
                    }

                    /* JADX INFO: renamed from: component2, reason: from getter */
                    public final AMSAnyMap getClickMetricsOverlay() {
                        return this.clickMetricsOverlay;
                    }

                    /* JADX INFO: renamed from: component3, reason: from getter */
                    public final String getLinkParams() {
                        return this.linkParams;
                    }

                    /* JADX INFO: renamed from: component4, reason: from getter */
                    public final String getProductCode() {
                        return this.productCode;
                    }

                    public final ChannelLink copy(String label, AMSAnyMap clickMetricsOverlay, String linkParams, String productCode) {
                        C19981l.m26525g(label, "label");
                        C19981l.m26525g(linkParams, "linkParams");
                        C19981l.m26525g(productCode, "productCode");
                        return new ChannelLink(label, clickMetricsOverlay, linkParams, productCode);
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (!(other instanceof ChannelLink)) {
                            return false;
                        }
                        ChannelLink channelLink = (ChannelLink) other;
                        return C19981l.m26521c(this.label, channelLink.label) && C19981l.m26521c(this.clickMetricsOverlay, channelLink.clickMetricsOverlay) && C19981l.m26521c(this.linkParams, channelLink.linkParams) && C19981l.m26521c(this.productCode, channelLink.productCode);
                    }

                    @Override // com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action
                    public AMSAnyMap getClickMetricsOverlay() {
                        return this.clickMetricsOverlay;
                    }

                    @Override // com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action
                    public String getLabel() {
                        return this.label;
                    }

                    public final String getLinkParams() {
                        return this.linkParams;
                    }

                    @Override // com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action
                    public String getMetricsActionType() {
                        return this.metricsActionType;
                    }

                    public final String getProductCode() {
                        return this.productCode;
                    }

                    public int hashCode() {
                        int iHashCode = this.label.hashCode() * 31;
                        AMSAnyMap aMSAnyMap = this.clickMetricsOverlay;
                        return this.productCode.hashCode() + C2448C.m3853a((iHashCode + (aMSAnyMap == null ? 0 : aMSAnyMap.hashCode())) * 31, 31, this.linkParams);
                    }

                    public String toString() {
                        StringBuilder sb2 = new StringBuilder("ChannelLink(label=");
                        sb2.append(this.label);
                        sb2.append(", clickMetricsOverlay=");
                        sb2.append(this.clickMetricsOverlay);
                        sb2.append(", linkParams=");
                        sb2.append(this.linkParams);
                        sb2.append(", productCode=");
                        return C1787a.m3020f(sb2, this.productCode, ')');
                    }
                }

                /* JADX INFO: compiled from: MusicApp */
                @Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\n¨\u0006\u001b"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Link;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;", Constants.ScionAnalytics.PARAM_LABEL, "", "clickMetricsOverlay", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "url", "<init>", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getClickMetricsOverlay", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getUrl", "metricsActionType", "getMetricsActionType", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
                public static final /* data */ class Link implements Action {
                    public static final int $stable = 8;
                    private final AMSAnyMap clickMetricsOverlay;
                    private final String label;
                    private final String metricsActionType;
                    private final String url;

                    public Link(String label, AMSAnyMap aMSAnyMap, String url) {
                        C19981l.m26525g(label, "label");
                        C19981l.m26525g(url, "url");
                        this.label = label;
                        this.clickMetricsOverlay = aMSAnyMap;
                        this.url = url;
                        this.metricsActionType = "navigate";
                    }

                    public static /* synthetic */ Link copy$default(Link link, String str, AMSAnyMap aMSAnyMap, String str2, int i10, Object obj) {
                        if ((i10 & 1) != 0) {
                            str = link.label;
                        }
                        if ((i10 & 2) != 0) {
                            aMSAnyMap = link.clickMetricsOverlay;
                        }
                        if ((i10 & 4) != 0) {
                            str2 = link.url;
                        }
                        return link.copy(str, aMSAnyMap, str2);
                    }

                    /* JADX INFO: renamed from: component1, reason: from getter */
                    public final String getLabel() {
                        return this.label;
                    }

                    /* JADX INFO: renamed from: component2, reason: from getter */
                    public final AMSAnyMap getClickMetricsOverlay() {
                        return this.clickMetricsOverlay;
                    }

                    /* JADX INFO: renamed from: component3, reason: from getter */
                    public final String getUrl() {
                        return this.url;
                    }

                    public final Link copy(String label, AMSAnyMap clickMetricsOverlay, String url) {
                        C19981l.m26525g(label, "label");
                        C19981l.m26525g(url, "url");
                        return new Link(label, clickMetricsOverlay, url);
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (!(other instanceof Link)) {
                            return false;
                        }
                        Link link = (Link) other;
                        return C19981l.m26521c(this.label, link.label) && C19981l.m26521c(this.clickMetricsOverlay, link.clickMetricsOverlay) && C19981l.m26521c(this.url, link.url);
                    }

                    @Override // com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action
                    public AMSAnyMap getClickMetricsOverlay() {
                        return this.clickMetricsOverlay;
                    }

                    @Override // com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action
                    public String getLabel() {
                        return this.label;
                    }

                    @Override // com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action
                    public String getMetricsActionType() {
                        return this.metricsActionType;
                    }

                    public final String getUrl() {
                        return this.url;
                    }

                    public int hashCode() {
                        int iHashCode = this.label.hashCode() * 31;
                        AMSAnyMap aMSAnyMap = this.clickMetricsOverlay;
                        return this.url.hashCode() + ((iHashCode + (aMSAnyMap == null ? 0 : aMSAnyMap.hashCode())) * 31);
                    }

                    public String toString() {
                        StringBuilder sb2 = new StringBuilder("Link(label=");
                        sb2.append(this.label);
                        sb2.append(", clickMetricsOverlay=");
                        sb2.append(this.clickMetricsOverlay);
                        sb2.append(", url=");
                        return C1787a.m3020f(sb2, this.url, ')');
                    }
                }

                /* JADX INFO: compiled from: MusicApp */
                @Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001\u0082\u0001\u0002\u0002\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Transacting;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Buy;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$ChannelLink;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
                public interface Transacting extends Action {
                }

                AMSAnyMap getClickMetricsOverlay();

                String getLabel();

                String getMetricsActionType();

                /* JADX INFO: compiled from: MusicApp */
                @Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003J5\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\f¨\u0006 "}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Buy;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Transacting;", Constants.ScionAnalytics.PARAM_LABEL, "", "clickMetricsOverlay", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "buyParams", "externalStoreDetail", "Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;", "<init>", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;)V", "getLabel", "()Ljava/lang/String;", "getClickMetricsOverlay", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getBuyParams", "getExternalStoreDetail", "()Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;", "metricsActionType", "getMetricsActionType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
                public static final /* data */ class Buy implements Transacting {
                    public static final int $stable = 8;
                    private final AMSAnyMap buyParams;
                    private final AMSAnyMap clickMetricsOverlay;
                    private final ExternalStoreDetail externalStoreDetail;
                    private final String label;
                    private final String metricsActionType;

                    public Buy(String label, AMSAnyMap aMSAnyMap, AMSAnyMap buyParams, ExternalStoreDetail externalStoreDetail) {
                        C19981l.m26525g(label, "label");
                        C19981l.m26525g(buyParams, "buyParams");
                        this.label = label;
                        this.clickMetricsOverlay = aMSAnyMap;
                        this.buyParams = buyParams;
                        this.externalStoreDetail = externalStoreDetail;
                        this.metricsActionType = OfferKt.BUY_OFFER;
                    }

                    public static /* synthetic */ Buy copy$default(Buy buy, String str, AMSAnyMap aMSAnyMap, AMSAnyMap aMSAnyMap2, ExternalStoreDetail externalStoreDetail, int i10, Object obj) {
                        if ((i10 & 1) != 0) {
                            str = buy.label;
                        }
                        if ((i10 & 2) != 0) {
                            aMSAnyMap = buy.clickMetricsOverlay;
                        }
                        if ((i10 & 4) != 0) {
                            aMSAnyMap2 = buy.buyParams;
                        }
                        if ((i10 & 8) != 0) {
                            externalStoreDetail = buy.externalStoreDetail;
                        }
                        return buy.copy(str, aMSAnyMap, aMSAnyMap2, externalStoreDetail);
                    }

                    /* JADX INFO: renamed from: component1, reason: from getter */
                    public final String getLabel() {
                        return this.label;
                    }

                    /* JADX INFO: renamed from: component2, reason: from getter */
                    public final AMSAnyMap getClickMetricsOverlay() {
                        return this.clickMetricsOverlay;
                    }

                    /* JADX INFO: renamed from: component3, reason: from getter */
                    public final AMSAnyMap getBuyParams() {
                        return this.buyParams;
                    }

                    /* JADX INFO: renamed from: component4, reason: from getter */
                    public final ExternalStoreDetail getExternalStoreDetail() {
                        return this.externalStoreDetail;
                    }

                    public final Buy copy(String label, AMSAnyMap clickMetricsOverlay, AMSAnyMap buyParams, ExternalStoreDetail externalStoreDetail) {
                        C19981l.m26525g(label, "label");
                        C19981l.m26525g(buyParams, "buyParams");
                        return new Buy(label, clickMetricsOverlay, buyParams, externalStoreDetail);
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (!(other instanceof Buy)) {
                            return false;
                        }
                        Buy buy = (Buy) other;
                        return C19981l.m26521c(this.label, buy.label) && C19981l.m26521c(this.clickMetricsOverlay, buy.clickMetricsOverlay) && C19981l.m26521c(this.buyParams, buy.buyParams) && C19981l.m26521c(this.externalStoreDetail, buy.externalStoreDetail);
                    }

                    public final AMSAnyMap getBuyParams() {
                        return this.buyParams;
                    }

                    @Override // com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action
                    public AMSAnyMap getClickMetricsOverlay() {
                        return this.clickMetricsOverlay;
                    }

                    public final ExternalStoreDetail getExternalStoreDetail() {
                        return this.externalStoreDetail;
                    }

                    @Override // com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action
                    public String getLabel() {
                        return this.label;
                    }

                    @Override // com.apple.mediaservices.amsuikit.pageview.PageViewContents.DisplayPage.ServiceProduct.Action
                    public String getMetricsActionType() {
                        return this.metricsActionType;
                    }

                    public int hashCode() {
                        int iHashCode = this.label.hashCode() * 31;
                        AMSAnyMap aMSAnyMap = this.clickMetricsOverlay;
                        int iHashCode2 = (this.buyParams.hashCode() + ((iHashCode + (aMSAnyMap == null ? 0 : aMSAnyMap.hashCode())) * 31)) * 31;
                        ExternalStoreDetail externalStoreDetail = this.externalStoreDetail;
                        return iHashCode2 + (externalStoreDetail != null ? externalStoreDetail.hashCode() : 0);
                    }

                    public String toString() {
                        return "Buy(label=" + this.label + ", clickMetricsOverlay=" + this.clickMetricsOverlay + ", buyParams=" + this.buyParams + ", externalStoreDetail=" + this.externalStoreDetail + ')';
                    }

                    public /* synthetic */ Buy(String str, AMSAnyMap aMSAnyMap, AMSAnyMap aMSAnyMap2, ExternalStoreDetail externalStoreDetail, int i10, C19976g c19976g) {
                        this(str, aMSAnyMap, aMSAnyMap2, (i10 & 8) != 0 ? null : externalStoreDetail);
                    }
                }
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001:\u00013B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012JB\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\rJ\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\rR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u0010R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010\u0012R\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001b0%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001b0%8\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b*\u0010)R\u0017\u0010,\u001a\u00020+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0013\u00102\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00064"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage;", "", "title", "subtitle", "", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;", "plans", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "pageMetricsOverlay", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTitle", "getSubtitle", "Ljava/util/List;", "getPlans", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getPageMetricsOverlay", "Lz0/t0;", "didAppear", "Lz0/t0;", "getDidAppear", "()Lz0/t0;", "isLoading", "Lz0/r0;", "selectedPlanIndex", "Lz0/r0;", "getSelectedPlanIndex", "()Lz0/r0;", "getSelectedPlan", "()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;", "selectedPlan", "Plan", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final /* data */ class ServiceMultiPlatter implements DisplayPage {
            public static final int $stable = 8;
            private final InterfaceC25623t0<Boolean> didAppear;
            private final InterfaceC25623t0<Boolean> isLoading;
            private final AMSAnyMap pageMetricsOverlay;
            private final List<Plan> plans;
            private final InterfaceC25617r0 selectedPlanIndex;
            private final String subtitle;
            private final String title;

            public ServiceMultiPlatter(String title, String str, List<Plan> plans, AMSAnyMap aMSAnyMap) {
                C19981l.m26525g(title, "title");
                C19981l.m26525g(plans, "plans");
                this.title = title;
                this.subtitle = str;
                this.plans = plans;
                this.pageMetricsOverlay = aMSAnyMap;
                Boolean bool = Boolean.FALSE;
                this.didAppear = C0558f.m1093h(bool);
                this.isLoading = C0558f.m1093h(bool);
                Iterator<Plan> it = plans.iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    if (it.next().isDefault()) {
                        this.selectedPlanIndex = new C25506A0(i10);
                    }
                    i10++;
                }
                i10 = -1;
                this.selectedPlanIndex = new C25506A0(i10);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ServiceMultiPlatter copy$default(ServiceMultiPlatter serviceMultiPlatter, String str, String str2, List list, AMSAnyMap aMSAnyMap, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = serviceMultiPlatter.title;
                }
                if ((i10 & 2) != 0) {
                    str2 = serviceMultiPlatter.subtitle;
                }
                if ((i10 & 4) != 0) {
                    list = serviceMultiPlatter.plans;
                }
                if ((i10 & 8) != 0) {
                    aMSAnyMap = serviceMultiPlatter.pageMetricsOverlay;
                }
                return serviceMultiPlatter.copy(str, str2, list, aMSAnyMap);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getSubtitle() {
                return this.subtitle;
            }

            public final List<Plan> component3() {
                return this.plans;
            }

            /* JADX INFO: renamed from: component4, reason: from getter */
            public final AMSAnyMap getPageMetricsOverlay() {
                return this.pageMetricsOverlay;
            }

            public final ServiceMultiPlatter copy(String title, String subtitle, List<Plan> plans, AMSAnyMap pageMetricsOverlay) {
                C19981l.m26525g(title, "title");
                C19981l.m26525g(plans, "plans");
                return new ServiceMultiPlatter(title, subtitle, plans, pageMetricsOverlay);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ServiceMultiPlatter)) {
                    return false;
                }
                ServiceMultiPlatter serviceMultiPlatter = (ServiceMultiPlatter) other;
                return C19981l.m26521c(this.title, serviceMultiPlatter.title) && C19981l.m26521c(this.subtitle, serviceMultiPlatter.subtitle) && C19981l.m26521c(this.plans, serviceMultiPlatter.plans) && C19981l.m26521c(this.pageMetricsOverlay, serviceMultiPlatter.pageMetricsOverlay);
            }

            public final InterfaceC25623t0<Boolean> getDidAppear() {
                return this.didAppear;
            }

            public final AMSAnyMap getPageMetricsOverlay() {
                return this.pageMetricsOverlay;
            }

            public final List<Plan> getPlans() {
                return this.plans;
            }

            public final Plan getSelectedPlan() {
                return (Plan) C10083v.m14449e0(this.selectedPlanIndex.mo31950p(), this.plans);
            }

            public final InterfaceC25617r0 getSelectedPlanIndex() {
                return this.selectedPlanIndex;
            }

            public final String getSubtitle() {
                return this.subtitle;
            }

            public final String getTitle() {
                return this.title;
            }

            public int hashCode() {
                int iHashCode = this.title.hashCode() * 31;
                String str = this.subtitle;
                int iM2293d = C1363i.m2293d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.plans);
                AMSAnyMap aMSAnyMap = this.pageMetricsOverlay;
                return iM2293d + (aMSAnyMap != null ? aMSAnyMap.hashCode() : 0);
            }

            public final InterfaceC25623t0<Boolean> isLoading() {
                return this.isLoading;
            }

            public String toString() {
                return "ServiceMultiPlatter(title=" + this.title + ", subtitle=" + this.subtitle + ", plans=" + this.plans + ", pageMetricsOverlay=" + this.pageMetricsOverlay + ')';
            }

            /* JADX INFO: compiled from: MusicApp */
            @Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\rHÆ\u0003Ja\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010$\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006)"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceMultiPlatter$Plan;", "", "buyParams", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "callToActionLabel", "", "clickMetricsOverlay", "disclaimer", "isDefault", "", "subtitle", "title", "externalStoreDetail", "Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;", "<init>", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;)V", "getBuyParams", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "getCallToActionLabel", "()Ljava/lang/String;", "getClickMetricsOverlay", "getDisclaimer", "()Z", "getSubtitle", "getTitle", "getExternalStoreDetail", "()Lcom/apple/mediaservices/amskit/purchase/ExternalStoreDetail;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
            public static final /* data */ class Plan {
                public static final int $stable = 8;
                private final AMSAnyMap buyParams;
                private final String callToActionLabel;
                private final AMSAnyMap clickMetricsOverlay;
                private final String disclaimer;
                private final ExternalStoreDetail externalStoreDetail;
                private final boolean isDefault;
                private final String subtitle;
                private final String title;

                public Plan(AMSAnyMap buyParams, String callToActionLabel, AMSAnyMap aMSAnyMap, String str, boolean z10, String str2, String title, ExternalStoreDetail externalStoreDetail) {
                    C19981l.m26525g(buyParams, "buyParams");
                    C19981l.m26525g(callToActionLabel, "callToActionLabel");
                    C19981l.m26525g(title, "title");
                    this.buyParams = buyParams;
                    this.callToActionLabel = callToActionLabel;
                    this.clickMetricsOverlay = aMSAnyMap;
                    this.disclaimer = str;
                    this.isDefault = z10;
                    this.subtitle = str2;
                    this.title = title;
                    this.externalStoreDetail = externalStoreDetail;
                }

                public static /* synthetic */ Plan copy$default(Plan plan, AMSAnyMap aMSAnyMap, String str, AMSAnyMap aMSAnyMap2, String str2, boolean z10, String str3, String str4, ExternalStoreDetail externalStoreDetail, int i10, Object obj) {
                    if ((i10 & 1) != 0) {
                        aMSAnyMap = plan.buyParams;
                    }
                    if ((i10 & 2) != 0) {
                        str = plan.callToActionLabel;
                    }
                    if ((i10 & 4) != 0) {
                        aMSAnyMap2 = plan.clickMetricsOverlay;
                    }
                    if ((i10 & 8) != 0) {
                        str2 = plan.disclaimer;
                    }
                    if ((i10 & 16) != 0) {
                        z10 = plan.isDefault;
                    }
                    if ((i10 & 32) != 0) {
                        str3 = plan.subtitle;
                    }
                    if ((i10 & 64) != 0) {
                        str4 = plan.title;
                    }
                    if ((i10 & 128) != 0) {
                        externalStoreDetail = plan.externalStoreDetail;
                    }
                    String str5 = str4;
                    ExternalStoreDetail externalStoreDetail2 = externalStoreDetail;
                    boolean z11 = z10;
                    String str6 = str3;
                    return plan.copy(aMSAnyMap, str, aMSAnyMap2, str2, z11, str6, str5, externalStoreDetail2);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final AMSAnyMap getBuyParams() {
                    return this.buyParams;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getCallToActionLabel() {
                    return this.callToActionLabel;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final AMSAnyMap getClickMetricsOverlay() {
                    return this.clickMetricsOverlay;
                }

                /* JADX INFO: renamed from: component4, reason: from getter */
                public final String getDisclaimer() {
                    return this.disclaimer;
                }

                /* JADX INFO: renamed from: component5, reason: from getter */
                public final boolean getIsDefault() {
                    return this.isDefault;
                }

                /* JADX INFO: renamed from: component6, reason: from getter */
                public final String getSubtitle() {
                    return this.subtitle;
                }

                /* JADX INFO: renamed from: component7, reason: from getter */
                public final String getTitle() {
                    return this.title;
                }

                /* JADX INFO: renamed from: component8, reason: from getter */
                public final ExternalStoreDetail getExternalStoreDetail() {
                    return this.externalStoreDetail;
                }

                public final Plan copy(AMSAnyMap buyParams, String callToActionLabel, AMSAnyMap clickMetricsOverlay, String disclaimer, boolean isDefault, String subtitle, String title, ExternalStoreDetail externalStoreDetail) {
                    C19981l.m26525g(buyParams, "buyParams");
                    C19981l.m26525g(callToActionLabel, "callToActionLabel");
                    C19981l.m26525g(title, "title");
                    return new Plan(buyParams, callToActionLabel, clickMetricsOverlay, disclaimer, isDefault, subtitle, title, externalStoreDetail);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Plan)) {
                        return false;
                    }
                    Plan plan = (Plan) other;
                    return C19981l.m26521c(this.buyParams, plan.buyParams) && C19981l.m26521c(this.callToActionLabel, plan.callToActionLabel) && C19981l.m26521c(this.clickMetricsOverlay, plan.clickMetricsOverlay) && C19981l.m26521c(this.disclaimer, plan.disclaimer) && this.isDefault == plan.isDefault && C19981l.m26521c(this.subtitle, plan.subtitle) && C19981l.m26521c(this.title, plan.title) && C19981l.m26521c(this.externalStoreDetail, plan.externalStoreDetail);
                }

                public final AMSAnyMap getBuyParams() {
                    return this.buyParams;
                }

                public final String getCallToActionLabel() {
                    return this.callToActionLabel;
                }

                public final AMSAnyMap getClickMetricsOverlay() {
                    return this.clickMetricsOverlay;
                }

                public final String getDisclaimer() {
                    return this.disclaimer;
                }

                public final ExternalStoreDetail getExternalStoreDetail() {
                    return this.externalStoreDetail;
                }

                public final String getSubtitle() {
                    return this.subtitle;
                }

                public final String getTitle() {
                    return this.title;
                }

                public int hashCode() {
                    int iM3853a = C2448C.m3853a(this.buyParams.hashCode() * 31, 31, this.callToActionLabel);
                    AMSAnyMap aMSAnyMap = this.clickMetricsOverlay;
                    int iHashCode = (iM3853a + (aMSAnyMap == null ? 0 : aMSAnyMap.hashCode())) * 31;
                    String str = this.disclaimer;
                    int iM2296b = C1364j.m2296b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.isDefault);
                    String str2 = this.subtitle;
                    int iM3853a2 = C2448C.m3853a((iM2296b + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.title);
                    ExternalStoreDetail externalStoreDetail = this.externalStoreDetail;
                    return iM3853a2 + (externalStoreDetail != null ? externalStoreDetail.hashCode() : 0);
                }

                public final boolean isDefault() {
                    return this.isDefault;
                }

                public String toString() {
                    return "Plan(buyParams=" + this.buyParams + ", callToActionLabel=" + this.callToActionLabel + ", clickMetricsOverlay=" + this.clickMetricsOverlay + ", disclaimer=" + this.disclaimer + ", isDefault=" + this.isDefault + ", subtitle=" + this.subtitle + ", title=" + this.title + ", externalStoreDetail=" + this.externalStoreDetail + ')';
                }

                public /* synthetic */ Plan(AMSAnyMap aMSAnyMap, String str, AMSAnyMap aMSAnyMap2, String str2, boolean z10, String str3, String str4, ExternalStoreDetail externalStoreDetail, int i10, C19976g c19976g) {
                    this(aMSAnyMap, str, aMSAnyMap2, str2, z10, str3, str4, (i10 & 128) != 0 ? null : externalStoreDetail);
                }
            }
        }
    }
}
