package com.apple.mediaservices.amsuikit.pageview;

import ai.C8537n;
import android.content.Context;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.dialoghandling.DialogRequest;
import com.apple.mediaservices.amskit.dialoghandling.DialogResult;
import com.apple.mediaservices.amskit.idms.IdMSBagService;
import com.apple.mediaservices.amsuikit.AMSUIMetricsEvent;
import com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p067D1.C0770y;
import p118F9.C1364j;
import p170I.C2060J0;
import p292Nj.C4042B;
import p292Nj.InterfaceC4052G;
import p660gk.C18831z;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\b\u0007\u0018\u00002\u00020\u0001:\u0002MNBi\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012&\b\u0002\u0010\u000f\u001a \b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011BÙ\u0001\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\u0006\u0010%\u001a\u00020$\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010&\u001a\u00020\u0006\u0012\b\b\u0002\u0010(\u001a\u00020'\u0012&\b\u0002\u0010\u000f\u001a \b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010)BÇ\u0001\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u0012\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t\u0012\u0006\u0010%\u001a\u00020$\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012&\b\u0002\u0010\u000f\u001a \b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010*J/\u00101\u001a\u00020\u000b2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u000b0\tH\u0000¢\u0006\u0004\b/\u00100R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u00102\u001a\u0004\b3\u00104R+\u0010<\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u00068@@BX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u0014\u0010\u0013\u001a\u00020\u00128@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010\u0015\u001a\u00020\u00148@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0014\u0010\u0017\u001a\u00020\u00168@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR\u0014\u0010\u0019\u001a\u00020\u00188@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001c8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR\u0014\u0010\u001f\u001a\u00020\u001e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0014\u0010!\u001a\u00020 8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bI\u0010JR\"\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bK\u0010L¨\u0006O"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;", TtmlNode.TAG_STYLE, "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "pageViewContext", "", "allowDismiss", "enableBackButton", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "", "onClose", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "beforeModalClose", "<init>", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;ZZLoi/l;Loi/p;)V", "Landroid/content/Context;", "context", "LNj/G;", "scope", "Lcom/apple/mediaservices/amskit/AMSKit;", "amsKit", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "Lcom/apple/mediaservices/amskit/idms/IdMSBagService;", "idMSBagService", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "account", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "Lcom/apple/mediaservices/amsuikit/pageview/Platform;", "platform", "Lcom/apple/mediaservices/amsuikit/AMSUIMetricsEvent;", "onMetricsEvent", "Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;", "pageViewStateHandler", "enableExperimentalWebContainers", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;", "webContainerOptions", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Loi/l;Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;ZZZLcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;Loi/p;)V", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle;Landroid/content/Context;LNj/G;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/bag/BagService;Lcom/apple/mediaservices/amskit/idms/IdMSBagService;Lcom/apple/mediaservices/amskit/accounts/MediaAccount;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Lcom/apple/mediaservices/amsuikit/pageview/Platform;Loi/l;Loi/l;Lcom/apple/mediaservices/amsuikit/pageview/IPageViewStateHandler;ZZLoi/p;)V", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "metricsOverlay", "Lgk/z;", "builderAction", "handleClickMetricsEvent$AMSUIKit_release", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;Loi/l;)V", "handleClickMetricsEvent", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "getPageViewContext$AMSUIKit_release", "()Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "<set-?>", "isMainDialogComplete$delegate", "Lz0/t0;", "isMainDialogComplete$AMSUIKit_release", "()Z", "setMainDialogComplete", "(Z)V", "isMainDialogComplete", "getContext$AMSUIKit_release", "()Landroid/content/Context;", "getScope$AMSUIKit_release", "()LNj/G;", "getAmsKit$AMSUIKit_release", "()Lcom/apple/mediaservices/amskit/AMSKit;", "getBagService$AMSUIKit_release", "()Lcom/apple/mediaservices/amskit/bag/BagService;", "getAccount$AMSUIKit_release", "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "getBundleInfo$AMSUIKit_release", "()Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "getPlatform$AMSUIKit_release", "()Lcom/apple/mediaservices/amsuikit/pageview/Platform;", "getOnMetricsEvent$AMSUIKit_release", "()Loi/l;", "WebContainerOptions", "Dialog", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PageViewState {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: isMainDialogComplete$delegate, reason: from kotlin metadata */
    private final InterfaceC25623t0 isMainDialogComplete;
    private final PageViewContext pageViewContext;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$WebContainerOptions;", "", "userAgentOverride", "", "pageData", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "<init>", "(Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "getUserAgentOverride", "()Ljava/lang/String;", "getPageData", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class WebContainerOptions {
        public static final int $stable = 8;
        private final AMSAnyMap pageData;
        private final String userAgentOverride;

        /* JADX WARN: Multi-variable type inference failed */
        public WebContainerOptions() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ WebContainerOptions copy$default(WebContainerOptions webContainerOptions, String str, AMSAnyMap aMSAnyMap, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = webContainerOptions.userAgentOverride;
            }
            if ((i10 & 2) != 0) {
                aMSAnyMap = webContainerOptions.pageData;
            }
            return webContainerOptions.copy(str, aMSAnyMap);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUserAgentOverride() {
            return this.userAgentOverride;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final AMSAnyMap getPageData() {
            return this.pageData;
        }

        public final WebContainerOptions copy(String userAgentOverride, AMSAnyMap pageData) {
            return new WebContainerOptions(userAgentOverride, pageData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WebContainerOptions)) {
                return false;
            }
            WebContainerOptions webContainerOptions = (WebContainerOptions) other;
            return C19981l.m26521c(this.userAgentOverride, webContainerOptions.userAgentOverride) && C19981l.m26521c(this.pageData, webContainerOptions.pageData);
        }

        public final AMSAnyMap getPageData() {
            return this.pageData;
        }

        public final String getUserAgentOverride() {
            return this.userAgentOverride;
        }

        public int hashCode() {
            String str = this.userAgentOverride;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            AMSAnyMap aMSAnyMap = this.pageData;
            return iHashCode + (aMSAnyMap != null ? aMSAnyMap.hashCode() : 0);
        }

        public String toString() {
            return "WebContainerOptions(userAgentOverride=" + this.userAgentOverride + ", pageData=" + this.pageData + ')';
        }

        public WebContainerOptions(String str, AMSAnyMap aMSAnyMap) {
            this.userAgentOverride = str;
            this.pageData = aMSAnyMap;
        }

        public /* synthetic */ WebContainerOptions(String str, AMSAnyMap aMSAnyMap, int i10, C19976g c19976g) {
            this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : aMSAnyMap);
        }
    }

    @UnstableWebContainersAPI
    public PageViewState(PageViewStyle style, PageViewContext pageViewContext, boolean z10, boolean z11, InterfaceC21233l<? super PageViewResult, Unit> onClose, InterfaceC21237p<? super PageViewResult, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p) {
        C19981l.m26525g(style, "style");
        C19981l.m26525g(pageViewContext, "pageViewContext");
        C19981l.m26525g(onClose, "onClose");
        this.pageViewContext = pageViewContext;
        this.isMainDialogComplete = C0558f.m1093h(Boolean.FALSE);
        style.toString();
        PageViewContents.Companion companion = PageViewContents.INSTANCE;
        PageViewContents pageViewContentsLoading = companion.loading();
        ModalBottomSheetState.Modal<PageViewContents, PageViewResult> modalCreateModal = pageViewContext.getModalState().createModal(pageViewContentsLoading, z10, z11, onClose, interfaceC21237p != null ? new ModalBottomSheetState.BeforeModalClose<>(pageViewContext.getScope(), interfaceC21237p) : null);
        PageViewContents.Companion.FromStyleResult fromStyleResultFromStyle = companion.fromStyle(style, pageViewContext, pageViewContentsLoading, modalCreateModal);
        if (fromStyleResultFromStyle instanceof PageViewContents.Companion.FromStyleResult.Contents) {
            pageViewContext.getModalState().addModal(modalCreateModal);
        } else {
            if (!(fromStyleResultFromStyle instanceof PageViewContents.Companion.FromStyleResult.Dialog)) {
                throw new C8537n();
            }
            pageViewContext.handleDialog(PageViewStateKt.createUIDialog(((PageViewContents.Companion.FromStyleResult.Dialog) fromStyleResultFromStyle).getDialogRequest(), z10, z11, new C0770y(onClose, 2, this)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(PageViewResult it) {
        C19981l.m26525g(it, "it");
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(PageViewResult it) {
        C19981l.m26525g(it, "it");
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$3(InterfaceC21233l interfaceC21233l, PageViewState pageViewState, PageViewResult pageViewResult) {
        C19981l.m26525g(pageViewResult, "pageViewResult");
        interfaceC21233l.invoke(pageViewResult);
        pageViewState.setMainDialogComplete(true);
        return Unit.f64582a;
    }

    public static /* synthetic */ void handleClickMetricsEvent$AMSUIKit_release$default(PageViewState pageViewState, AMSAnyMap aMSAnyMap, InterfaceC21233l interfaceC21233l, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aMSAnyMap = null;
        }
        pageViewState.handleClickMetricsEvent$AMSUIKit_release(aMSAnyMap, interfaceC21233l);
    }

    private final void setMainDialogComplete(boolean z10) {
        this.isMainDialogComplete.setValue(Boolean.valueOf(z10));
    }

    public final MediaAccount getAccount$AMSUIKit_release() {
        return this.pageViewContext.getAccount();
    }

    public final AMSKit getAmsKit$AMSUIKit_release() {
        return this.pageViewContext.getAmsKit();
    }

    public final BagService getBagService$AMSUIKit_release() {
        return this.pageViewContext.getBagService();
    }

    public final AndroidBundleInfo getBundleInfo$AMSUIKit_release() {
        return this.pageViewContext.getBundleInfo();
    }

    public final Context getContext$AMSUIKit_release() {
        return this.pageViewContext.getContext();
    }

    public final InterfaceC21233l<AMSUIMetricsEvent, Unit> getOnMetricsEvent$AMSUIKit_release() {
        return this.pageViewContext.getOnMetricsEvent();
    }

    /* JADX INFO: renamed from: getPageViewContext$AMSUIKit_release, reason: from getter */
    public final PageViewContext getPageViewContext() {
        return this.pageViewContext;
    }

    public final Platform getPlatform$AMSUIKit_release() {
        return this.pageViewContext.getPlatform();
    }

    public final InterfaceC4052G getScope$AMSUIKit_release() {
        return this.pageViewContext.getScope();
    }

    public final void handleClickMetricsEvent$AMSUIKit_release(AMSAnyMap metricsOverlay, InterfaceC21233l<? super C18831z, Unit> builderAction) {
        C19981l.m26525g(builderAction, "builderAction");
        InterfaceC21233l<AMSUIMetricsEvent, Unit> onMetricsEvent = this.pageViewContext.getOnMetricsEvent();
        if (onMetricsEvent == null) {
            return;
        }
        onMetricsEvent.invoke(new AMSUIMetricsEvent.Click(metricsOverlay, builderAction));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean isMainDialogComplete$AMSUIKit_release() {
        return ((Boolean) this.isMainDialogComplete.getValue()).booleanValue();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0081\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\u0018\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\"\u0010\u0013\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014JJ\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b$\u0010\u0011R)\u0010\u000b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\n0\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010%\u001a\u0004\b&\u0010\u0014¨\u0006'"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;", "", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "dialogRequest", "", "allowDismiss", "enableBackButton", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogResult;", "", "onComplete", "<init>", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;ZZLoi/l;)V", "component1", "()Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "component2", "()Z", "component3", "component4", "()Loi/l;", "copy", "(Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;ZZLoi/l;)Lcom/apple/mediaservices/amsuikit/pageview/PageViewState$Dialog;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/mediaservices/amskit/dialoghandling/DialogRequest;", "getDialogRequest", "Z", "getAllowDismiss", "getEnableBackButton", "Loi/l;", "getOnComplete", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class Dialog {
        public static final int $stable = 8;
        private final boolean allowDismiss;
        private final DialogRequest dialogRequest;
        private final boolean enableBackButton;
        private final InterfaceC21233l<Expected<DialogResult>, Unit> onComplete;

        /* JADX WARN: Multi-variable type inference failed */
        public Dialog(DialogRequest dialogRequest, boolean z10, boolean z11, InterfaceC21233l<? super Expected<DialogResult>, Unit> onComplete) {
            C19981l.m26525g(dialogRequest, "dialogRequest");
            C19981l.m26525g(onComplete, "onComplete");
            this.dialogRequest = dialogRequest;
            this.allowDismiss = z10;
            this.enableBackButton = z11;
            this.onComplete = onComplete;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Dialog copy$default(Dialog dialog, DialogRequest dialogRequest, boolean z10, boolean z11, InterfaceC21233l interfaceC21233l, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                dialogRequest = dialog.dialogRequest;
            }
            if ((i10 & 2) != 0) {
                z10 = dialog.allowDismiss;
            }
            if ((i10 & 4) != 0) {
                z11 = dialog.enableBackButton;
            }
            if ((i10 & 8) != 0) {
                interfaceC21233l = dialog.onComplete;
            }
            return dialog.copy(dialogRequest, z10, z11, interfaceC21233l);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DialogRequest getDialogRequest() {
            return this.dialogRequest;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getAllowDismiss() {
            return this.allowDismiss;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getEnableBackButton() {
            return this.enableBackButton;
        }

        public final InterfaceC21233l<Expected<DialogResult>, Unit> component4() {
            return this.onComplete;
        }

        public final Dialog copy(DialogRequest dialogRequest, boolean allowDismiss, boolean enableBackButton, InterfaceC21233l<? super Expected<DialogResult>, Unit> onComplete) {
            C19981l.m26525g(dialogRequest, "dialogRequest");
            C19981l.m26525g(onComplete, "onComplete");
            return new Dialog(dialogRequest, allowDismiss, enableBackButton, onComplete);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Dialog)) {
                return false;
            }
            Dialog dialog = (Dialog) other;
            return C19981l.m26521c(this.dialogRequest, dialog.dialogRequest) && this.allowDismiss == dialog.allowDismiss && this.enableBackButton == dialog.enableBackButton && C19981l.m26521c(this.onComplete, dialog.onComplete);
        }

        public final boolean getAllowDismiss() {
            return this.allowDismiss;
        }

        public final DialogRequest getDialogRequest() {
            return this.dialogRequest;
        }

        public final boolean getEnableBackButton() {
            return this.enableBackButton;
        }

        public final InterfaceC21233l<Expected<DialogResult>, Unit> getOnComplete() {
            return this.onComplete;
        }

        public int hashCode() {
            return this.onComplete.hashCode() + C1364j.m2296b(C1364j.m2296b(this.dialogRequest.hashCode() * 31, 31, this.allowDismiss), 31, this.enableBackButton);
        }

        public String toString() {
            return "Dialog(dialogRequest=" + this.dialogRequest + ", allowDismiss=" + this.allowDismiss + ", enableBackButton=" + this.enableBackButton + ", onComplete=" + this.onComplete + ')';
        }

        public /* synthetic */ Dialog(DialogRequest dialogRequest, boolean z10, boolean z11, InterfaceC21233l interfaceC21233l, int i10, C19976g c19976g) {
            this(dialogRequest, (i10 & 2) != 0 ? true : z10, (i10 & 4) != 0 ? true : z11, interfaceC21233l);
        }
    }

    public /* synthetic */ PageViewState(PageViewStyle pageViewStyle, PageViewContext pageViewContext, boolean z10, boolean z11, InterfaceC21233l interfaceC21233l, InterfaceC21237p interfaceC21237p, int i10, C19976g c19976g) {
        this(pageViewStyle, pageViewContext, (i10 & 4) != 0 ? true : z10, (i10 & 8) != 0 ? true : z11, interfaceC21233l, (i10 & 32) != 0 ? null : interfaceC21237p);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PageViewState(PageViewStyle pageViewStyle, Context context, InterfaceC4052G interfaceC4052G, AMSKit aMSKit, BagService bagService, IdMSBagService idMSBagService, MediaAccount mediaAccount, AndroidBundleInfo androidBundleInfo, Platform platform, InterfaceC21233l interfaceC21233l, InterfaceC21233l interfaceC21233l2, IPageViewStateHandler iPageViewStateHandler, boolean z10, boolean z11, boolean z12, WebContainerOptions webContainerOptions, InterfaceC21237p interfaceC21237p, int i10, C19976g c19976g) {
        WebContainerOptions webContainerOptions2;
        String str = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        MediaAccount mediaAccount2 = (i10 & 64) != 0 ? null : mediaAccount;
        AndroidBundleInfo bundleInfo = (i10 & 128) != 0 ? aMSKit.getBundleInfo() : androidBundleInfo;
        InterfaceC21233l c2060j0 = (i10 & 512) != 0 ? new C2060J0(7) : interfaceC21233l;
        boolean z13 = (i10 & 4096) != 0 ? true : z10;
        boolean z14 = (i10 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? true : z11;
        if ((32768 & i10) != 0) {
            webContainerOptions2 = new WebContainerOptions(str, objArr2 == true ? 1 : 0, 3, objArr == true ? 1 : 0);
        } else {
            webContainerOptions2 = webContainerOptions;
        }
        this(pageViewStyle, context, interfaceC4052G, aMSKit, bagService, idMSBagService, mediaAccount2, bundleInfo, platform, (InterfaceC21233l<? super PageViewResult, Unit>) c2060j0, (InterfaceC21233l<? super AMSUIMetricsEvent, Unit>) interfaceC21233l2, iPageViewStateHandler, z13, z14, z12, webContainerOptions2, (InterfaceC21237p<? super PageViewResult, ? super Continuation<? super Unit>, ? extends Object>) ((i10 & C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? null : interfaceC21237p));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @UnstableWebContainersAPI
    public PageViewState(PageViewStyle style, Context context, InterfaceC4052G scope, AMSKit amsKit, BagService bagService, IdMSBagService idMSBagService, MediaAccount mediaAccount, AndroidBundleInfo bundleInfo, Platform platform, InterfaceC21233l<? super PageViewResult, Unit> onClose, InterfaceC21233l<? super AMSUIMetricsEvent, Unit> interfaceC21233l, IPageViewStateHandler pageViewStateHandler, boolean z10, boolean z11, boolean z12, WebContainerOptions webContainerOptions, InterfaceC21237p<? super PageViewResult, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p) {
        this(style, new PageViewContext(context, scope, amsKit, bagService, idMSBagService, mediaAccount, bundleInfo, platform, interfaceC21233l, pageViewStateHandler, z12, webContainerOptions, new ModalBottomSheetState(null, z10, z11, onClose)), z10, z11, onClose, interfaceC21237p);
        C19981l.m26525g(style, "style");
        C19981l.m26525g(context, "context");
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(amsKit, "amsKit");
        C19981l.m26525g(bagService, "bagService");
        C19981l.m26525g(idMSBagService, "idMSBagService");
        C19981l.m26525g(bundleInfo, "bundleInfo");
        C19981l.m26525g(platform, "platform");
        C19981l.m26525g(onClose, "onClose");
        C19981l.m26525g(pageViewStateHandler, "pageViewStateHandler");
        C19981l.m26525g(webContainerOptions, "webContainerOptions");
    }

    public /* synthetic */ PageViewState(PageViewStyle pageViewStyle, Context context, InterfaceC4052G interfaceC4052G, AMSKit aMSKit, BagService bagService, IdMSBagService idMSBagService, MediaAccount mediaAccount, AndroidBundleInfo androidBundleInfo, Platform platform, InterfaceC21233l interfaceC21233l, InterfaceC21233l interfaceC21233l2, IPageViewStateHandler iPageViewStateHandler, boolean z10, boolean z11, InterfaceC21237p interfaceC21237p, int i10, C19976g c19976g) {
        this(pageViewStyle, context, interfaceC4052G, aMSKit, bagService, idMSBagService, (i10 & 64) != 0 ? null : mediaAccount, (i10 & 128) != 0 ? aMSKit.getBundleInfo() : androidBundleInfo, platform, (i10 & 512) != 0 ? new C4042B(7) : interfaceC21233l, interfaceC21233l2, iPageViewStateHandler, (i10 & 4096) != 0 ? true : z10, (i10 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? true : z11, (i10 & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0 ? null : interfaceC21237p);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PageViewState(PageViewStyle style, Context context, InterfaceC4052G scope, AMSKit amsKit, BagService bagService, IdMSBagService idMSBagService, MediaAccount mediaAccount, AndroidBundleInfo bundleInfo, Platform platform, InterfaceC21233l<? super PageViewResult, Unit> onClose, InterfaceC21233l<? super AMSUIMetricsEvent, Unit> interfaceC21233l, IPageViewStateHandler pageViewStateHandler, boolean z10, boolean z11, InterfaceC21237p<? super PageViewResult, ? super Continuation<? super Unit>, ? extends Object> interfaceC21237p) {
        this(style, new PageViewContext(context, scope, amsKit, bagService, idMSBagService, mediaAccount, bundleInfo, platform, interfaceC21233l, pageViewStateHandler, false, new WebContainerOptions(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0), new ModalBottomSheetState(null, z10, z11, onClose)), z10, z11, onClose, interfaceC21237p);
        C19981l.m26525g(style, "style");
        C19981l.m26525g(context, "context");
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(amsKit, "amsKit");
        C19981l.m26525g(bagService, "bagService");
        C19981l.m26525g(idMSBagService, "idMSBagService");
        C19981l.m26525g(bundleInfo, "bundleInfo");
        C19981l.m26525g(platform, "platform");
        C19981l.m26525g(onClose, "onClose");
        C19981l.m26525g(pageViewStateHandler, "pageViewStateHandler");
    }
}
