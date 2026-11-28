package com.apple.mediaservices.amsuikit.pageview.pageviewcontents;

import ai.C8537n;
import ai.C8541r;
import com.apple.applemediaservices.amsuikit.C15686R;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.accounts.AccountProvider;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.webcontainers.WebViewController;
import com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState;
import com.apple.mediaservices.amsuikit.pageview.PageView;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.PageViewContext;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitViewFactory;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.net.URL;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a4\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000bH\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, m26487d2 = {"TAG", "", "handleWebContainerPage", "", "displayPage", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "modal", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "url", "pageViewContext", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class WebContainerPageContentsKt {
    private static final String TAG = "WebContainerPageContents";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerPageContentsKt$handleWebContainerPage$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerPageContentsKt$handleWebContainerPage$1", m24904f = "WebContainerPageContents.kt", m24905l = {52, 62, 63, 94, 100}, m24906m = "invokeSuspend")
    public static final class C160481 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ PageViewContents $displayPage;
        final /* synthetic */ ModalBottomSheetState.Modal<PageViewContents, PageViewResult> $modal;
        final /* synthetic */ PageViewContext $pageViewContext;
        final /* synthetic */ String $url;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C160481(PageViewContext pageViewContext, String str, PageViewContents pageViewContents, ModalBottomSheetState.Modal<PageViewContents, PageViewResult> modal, Continuation<? super C160481> continuation) {
            super(2, continuation);
            this.$pageViewContext = pageViewContext;
            this.$url = str;
            this.$displayPage = pageViewContents;
            this.$modal = modal;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(ModalBottomSheetState.Modal modal, PageViewResult pageViewResult) {
            modal.requestClose$AMSUIKit_release(pageViewResult);
            return Unit.f64582a;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C160481(this.$pageViewContext, this.$url, this.$displayPage, this.$modal, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C160481) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0049 A[PHI: r0 r1 r2
          0x0049: PHI (r0v19 com.apple.mediaservices.amskit.bag.Bag) = (r0v18 com.apple.mediaservices.amskit.bag.Bag), (r0v44 com.apple.mediaservices.amskit.bag.Bag) binds: [B:43:0x00e4, B:21:0x0047] A[DONT_GENERATE, DONT_INLINE]
          0x0049: PHI (r1v5 com.apple.mediaservices.amskit.accounts.MediaAccount) = 
          (r1v4 com.apple.mediaservices.amskit.accounts.MediaAccount)
          (r1v23 com.apple.mediaservices.amskit.accounts.MediaAccount)
         binds: [B:43:0x00e4, B:21:0x0047] A[DONT_GENERATE, DONT_INLINE]
          0x0049: PHI (r2v5 java.lang.Object) = (r2v4 java.lang.Object), (r2v12 java.lang.Object) binds: [B:43:0x00e4, B:21:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:40:0x00cb  */
        /* JADX WARN: Code duplicated, block: B:41:0x00cd  */
        /* JADX WARN: Code duplicated, block: B:44:0x00e6  */
        /* JADX WARN: Code duplicated, block: B:47:0x00f2 A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:10:0x001e, B:53:0x0185, B:55:0x018b, B:57:0x018f, B:58:0x0195, B:59:0x019a, B:60:0x019b, B:61:0x01a1, B:17:0x0035, B:50:0x0167, B:20:0x0044, B:45:0x00e8, B:47:0x00f2, B:62:0x01a2, B:63:0x01b7, B:24:0x0053, B:42:0x00ce, B:25:0x005b, B:33:0x0094, B:38:0x00b6, B:36:0x00a0, B:37:0x00b5, B:28:0x0064, B:30:0x006c), top: B:67:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:49:0x0166  */
        /* JADX WARN: Code duplicated, block: B:50:0x0167 A[Catch: all -> 0x0026, PHI: r0 r1
          0x0167: PHI (r0v30 com.apple.mediaservices.amskit.webcontainers.WebViewController) = 
          (r0v29 com.apple.mediaservices.amskit.webcontainers.WebViewController)
          (r0v46 com.apple.mediaservices.amskit.webcontainers.WebViewController)
         binds: [B:48:0x0164, B:18:0x0038] A[DONT_GENERATE, DONT_INLINE]
          0x0167: PHI (r1v18 java.lang.Object) = (r1v17 java.lang.Object), (r1v24 java.lang.Object) binds: [B:48:0x0164, B:18:0x0038] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0026, blocks: (B:10:0x001e, B:53:0x0185, B:55:0x018b, B:57:0x018f, B:58:0x0195, B:59:0x019a, B:60:0x019b, B:61:0x01a1, B:17:0x0035, B:50:0x0167, B:20:0x0044, B:45:0x00e8, B:47:0x00f2, B:62:0x01a2, B:63:0x01b7, B:24:0x0053, B:42:0x00ce, B:25:0x005b, B:33:0x0094, B:38:0x00b6, B:36:0x00a0, B:37:0x00b5, B:28:0x0064, B:30:0x006c), top: B:67:0x000e }] */
        /* JADX WARN: Code duplicated, block: B:62:0x01a2 A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:10:0x001e, B:53:0x0185, B:55:0x018b, B:57:0x018f, B:58:0x0195, B:59:0x019a, B:60:0x019b, B:61:0x01a1, B:17:0x0035, B:50:0x0167, B:20:0x0044, B:45:0x00e8, B:47:0x00f2, B:62:0x01a2, B:63:0x01b7, B:24:0x0053, B:42:0x00ce, B:25:0x005b, B:33:0x0094, B:38:0x00b6, B:36:0x00a0, B:37:0x00b5, B:28:0x0064, B:30:0x006c), top: B:67:0x000e }] */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x0182, code lost:
        
            if (r0 == r8) goto L52;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:62:0x01a2, please report this as an issue */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            MediaAccount account;
            Object localMediaAccount;
            MediaAccount mediaAccount;
            Object objCreateBag$default;
            MediaAccount mediaAccount2;
            Bag bag;
            Object objIsSupportedURL;
            Bag bag2;
            MediaAccount mediaAccount3;
            boolean zBooleanValue;
            String str;
            WebViewController webViewController;
            Object objWrapInAdaptorViewController;
            PageViewContents.DisplayPage.WebContainerRoot webContainerRoot;
            Object objLoadURL;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    account = this.$pageViewContext.getAccount();
                    if (account == null) {
                        AccountProvider accountProvider = new AccountProvider(this.$pageViewContext.getAmsKit());
                        String accountClientIdentifier = this.$pageViewContext.getAmsKit().getBundleInfo().getAccountClientIdentifier();
                        C19981l.m26524f(accountClientIdentifier, "getAccountClientIdentifier(...)");
                        this.label = 1;
                        localMediaAccount = accountProvider.getLocalMediaAccount(accountClientIdentifier, this);
                        if (localMediaAccount == enumC18475a) {
                        }
                    } else {
                        mediaAccount = account;
                        BagService bagService = this.$pageViewContext.getBagService();
                        this.L$0 = mediaAccount;
                        this.label = 2;
                        objCreateBag$default = BagService.createBag$default(bagService, null, null, false, this, 7, null);
                        if (objCreateBag$default == enumC18475a) {
                            mediaAccount2 = mediaAccount;
                            bag = (Bag) ((Expected) objCreateBag$default).getOrThrow();
                            PageView pageView = PageView.INSTANCE;
                            String str2 = this.$url;
                            this.L$0 = mediaAccount2;
                            this.L$1 = bag;
                            this.label = 3;
                            objIsSupportedURL = pageView.isSupportedURL(str2, bag, this);
                            if (objIsSupportedURL != enumC18475a) {
                                bag2 = bag;
                                mediaAccount3 = mediaAccount2;
                                zBooleanValue = ((Boolean) objIsSupportedURL).booleanValue();
                                str = this.$url;
                                if (zBooleanValue) {
                                    throw new IllegalArgumentException(("Error: url is not supported " + str).toString());
                                }
                                UIKitViewFactory uIKitViewFactory = new UIKitViewFactory(this.$pageViewContext.getContext(), this.$pageViewContext.getScope(), this.$pageViewContext.getTintColorHint(), this.$pageViewContext.getActivityContextHint(), bag2);
                                WebHandler webHandler = new WebHandler(this.$pageViewContext.getWebContainerOptions(), this.$pageViewContext.makeWebContainerPageContentsHandlerFactory());
                                webViewController = new WebViewController(this.$pageViewContext.getAmsKit(), mediaAccount3, this.$pageViewContext.getBagService(), this.$pageViewContext.getIdMSBagService(), webHandler, uIKitViewFactory, this.$pageViewContext.getScope(), this.$pageViewContext.getContext(), this.$pageViewContext.getActivityContextHint());
                                final ModalBottomSheetState.Modal<PageViewContents, PageViewResult> modal = this.$modal;
                                InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.pageview.pageviewcontents.b
                                    @Override // p803oi.InterfaceC21233l
                                    public final Object invoke(Object obj2) {
                                        return WebContainerPageContentsKt.C160481.invokeSuspend$lambda$1(modal, (PageViewResult) obj2);
                                    }
                                };
                                this.L$0 = webViewController;
                                this.L$1 = null;
                                this.label = 4;
                                objWrapInAdaptorViewController = WebContainerToAMSModalAdaptorKt.wrapInAdaptorViewController(webViewController, webHandler, interfaceC21233l, this);
                                if (objWrapInAdaptorViewController == enumC18475a) {
                                    webContainerRoot = (PageViewContents.DisplayPage.WebContainerRoot) objWrapInAdaptorViewController;
                                    URL url = new URL(this.$url);
                                    AMSAnyMap pageData = this.$pageViewContext.getWebContainerOptions().getPageData();
                                    this.L$0 = webContainerRoot;
                                    this.label = 5;
                                    objLoadURL = webViewController.loadURL(url, pageData, this);
                                }
                            }
                        }
                    }
                    return enumC18475a;
                }
                if (i10 == 1) {
                    C8541r.m11034b(obj);
                    localMediaAccount = obj;
                } else {
                    if (i10 == 2) {
                        MediaAccount mediaAccount4 = (MediaAccount) this.L$0;
                        C8541r.m11034b(obj);
                        mediaAccount2 = mediaAccount4;
                        objCreateBag$default = obj;
                        bag = (Bag) ((Expected) objCreateBag$default).getOrThrow();
                        PageView pageView2 = PageView.INSTANCE;
                        String str3 = this.$url;
                        this.L$0 = mediaAccount2;
                        this.L$1 = bag;
                        this.label = 3;
                        objIsSupportedURL = pageView2.isSupportedURL(str3, bag, this);
                        if (objIsSupportedURL != enumC18475a) {
                            bag2 = bag;
                            mediaAccount3 = mediaAccount2;
                            zBooleanValue = ((Boolean) objIsSupportedURL).booleanValue();
                            str = this.$url;
                            if (zBooleanValue) {
                                throw new IllegalArgumentException(("Error: url is not supported " + str).toString());
                            }
                            UIKitViewFactory uIKitViewFactory2 = new UIKitViewFactory(this.$pageViewContext.getContext(), this.$pageViewContext.getScope(), this.$pageViewContext.getTintColorHint(), this.$pageViewContext.getActivityContextHint(), bag2);
                            WebHandler webHandler2 = new WebHandler(this.$pageViewContext.getWebContainerOptions(), this.$pageViewContext.makeWebContainerPageContentsHandlerFactory());
                            webViewController = new WebViewController(this.$pageViewContext.getAmsKit(), mediaAccount3, this.$pageViewContext.getBagService(), this.$pageViewContext.getIdMSBagService(), webHandler2, uIKitViewFactory2, this.$pageViewContext.getScope(), this.$pageViewContext.getContext(), this.$pageViewContext.getActivityContextHint());
                            final ModalBottomSheetState.Modal modal2 = this.$modal;
                            InterfaceC21233l interfaceC21233l2 = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.pageview.pageviewcontents.b
                                @Override // p803oi.InterfaceC21233l
                                public final Object invoke(Object obj2) {
                                    return WebContainerPageContentsKt.C160481.invokeSuspend$lambda$1(modal2, (PageViewResult) obj2);
                                }
                            };
                            this.L$0 = webViewController;
                            this.L$1 = null;
                            this.label = 4;
                            objWrapInAdaptorViewController = WebContainerToAMSModalAdaptorKt.wrapInAdaptorViewController(webViewController, webHandler2, interfaceC21233l2, this);
                            if (objWrapInAdaptorViewController == enumC18475a) {
                                webContainerRoot = (PageViewContents.DisplayPage.WebContainerRoot) objWrapInAdaptorViewController;
                                URL url2 = new URL(this.$url);
                                AMSAnyMap pageData2 = this.$pageViewContext.getWebContainerOptions().getPageData();
                                this.L$0 = webContainerRoot;
                                this.label = 5;
                                objLoadURL = webViewController.loadURL(url2, pageData2, this);
                            }
                        }
                        return enumC18475a;
                    }
                    if (i10 == 3) {
                        bag = (Bag) this.L$1;
                        mediaAccount2 = (MediaAccount) this.L$0;
                        C8541r.m11034b(obj);
                        objIsSupportedURL = obj;
                        bag2 = bag;
                        mediaAccount3 = mediaAccount2;
                        zBooleanValue = ((Boolean) objIsSupportedURL).booleanValue();
                        str = this.$url;
                        if (zBooleanValue) {
                            throw new IllegalArgumentException(("Error: url is not supported " + str).toString());
                        }
                        UIKitViewFactory uIKitViewFactory3 = new UIKitViewFactory(this.$pageViewContext.getContext(), this.$pageViewContext.getScope(), this.$pageViewContext.getTintColorHint(), this.$pageViewContext.getActivityContextHint(), bag2);
                        WebHandler webHandler3 = new WebHandler(this.$pageViewContext.getWebContainerOptions(), this.$pageViewContext.makeWebContainerPageContentsHandlerFactory());
                        webViewController = new WebViewController(this.$pageViewContext.getAmsKit(), mediaAccount3, this.$pageViewContext.getBagService(), this.$pageViewContext.getIdMSBagService(), webHandler3, uIKitViewFactory3, this.$pageViewContext.getScope(), this.$pageViewContext.getContext(), this.$pageViewContext.getActivityContextHint());
                        final ModalBottomSheetState.Modal modal3 = this.$modal;
                        InterfaceC21233l interfaceC21233l3 = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.pageview.pageviewcontents.b
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj2) {
                                return WebContainerPageContentsKt.C160481.invokeSuspend$lambda$1(modal3, (PageViewResult) obj2);
                            }
                        };
                        this.L$0 = webViewController;
                        this.L$1 = null;
                        this.label = 4;
                        objWrapInAdaptorViewController = WebContainerToAMSModalAdaptorKt.wrapInAdaptorViewController(webViewController, webHandler3, interfaceC21233l3, this);
                        if (objWrapInAdaptorViewController == enumC18475a) {
                            webContainerRoot = (PageViewContents.DisplayPage.WebContainerRoot) objWrapInAdaptorViewController;
                            URL url3 = new URL(this.$url);
                            AMSAnyMap pageData3 = this.$pageViewContext.getWebContainerOptions().getPageData();
                            this.L$0 = webContainerRoot;
                            this.label = 5;
                            objLoadURL = webViewController.loadURL(url3, pageData3, this);
                        }
                        return enumC18475a;
                    }
                    if (i10 == 4) {
                        webViewController = (WebViewController) this.L$0;
                        C8541r.m11034b(obj);
                        objWrapInAdaptorViewController = obj;
                        webContainerRoot = (PageViewContents.DisplayPage.WebContainerRoot) objWrapInAdaptorViewController;
                        URL url4 = new URL(this.$url);
                        AMSAnyMap pageData4 = this.$pageViewContext.getWebContainerOptions().getPageData();
                        this.L$0 = webContainerRoot;
                        this.label = 5;
                        objLoadURL = webViewController.loadURL(url4, pageData4, this);
                    } else {
                        if (i10 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        PageViewContents.DisplayPage.WebContainerRoot webContainerRoot2 = (PageViewContents.DisplayPage.WebContainerRoot) this.L$0;
                        C8541r.m11034b(obj);
                        webContainerRoot = webContainerRoot2;
                        objLoadURL = obj;
                    }
                }
                Expected expected = (Expected) objLoadURL;
                if (expected instanceof Expected.Failure) {
                    throw ((Expected.Failure) expected).getException();
                }
                if (!(expected instanceof Expected.Success)) {
                    throw new C8537n();
                }
                this.$displayPage.updateDisplayPage(webContainerRoot);
                return Unit.f64582a;
                account = (MediaAccount) ((Expected) localMediaAccount).getOrThrow();
                if (account == null) {
                    throw new AMSException(AMSException.ErrorCode.accountMissing, AMSException.Category.Accounts, "getLocalMediaAccount returned null", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null);
                }
                mediaAccount = account;
                BagService bagService2 = this.$pageViewContext.getBagService();
                this.L$0 = mediaAccount;
                this.label = 2;
                objCreateBag$default = BagService.createBag$default(bagService2, null, null, false, this, 7, null);
                if (objCreateBag$default == enumC18475a) {
                    mediaAccount2 = mediaAccount;
                    bag = (Bag) ((Expected) objCreateBag$default).getOrThrow();
                    PageView pageView3 = PageView.INSTANCE;
                    String str4 = this.$url;
                    this.L$0 = mediaAccount2;
                    this.L$1 = bag;
                    this.label = 3;
                    objIsSupportedURL = pageView3.isSupportedURL(str4, bag, this);
                    if (objIsSupportedURL != enumC18475a) {
                        bag2 = bag;
                        mediaAccount3 = mediaAccount2;
                        zBooleanValue = ((Boolean) objIsSupportedURL).booleanValue();
                        str = this.$url;
                        if (zBooleanValue) {
                            throw new IllegalArgumentException(("Error: url is not supported " + str).toString());
                        }
                        UIKitViewFactory uIKitViewFactory4 = new UIKitViewFactory(this.$pageViewContext.getContext(), this.$pageViewContext.getScope(), this.$pageViewContext.getTintColorHint(), this.$pageViewContext.getActivityContextHint(), bag2);
                        WebHandler webHandler4 = new WebHandler(this.$pageViewContext.getWebContainerOptions(), this.$pageViewContext.makeWebContainerPageContentsHandlerFactory());
                        webViewController = new WebViewController(this.$pageViewContext.getAmsKit(), mediaAccount3, this.$pageViewContext.getBagService(), this.$pageViewContext.getIdMSBagService(), webHandler4, uIKitViewFactory4, this.$pageViewContext.getScope(), this.$pageViewContext.getContext(), this.$pageViewContext.getActivityContextHint());
                        final ModalBottomSheetState.Modal modal4 = this.$modal;
                        InterfaceC21233l interfaceC21233l4 = new InterfaceC21233l() { // from class: com.apple.mediaservices.amsuikit.pageview.pageviewcontents.b
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj2) {
                                return WebContainerPageContentsKt.C160481.invokeSuspend$lambda$1(modal4, (PageViewResult) obj2);
                            }
                        };
                        this.L$0 = webViewController;
                        this.L$1 = null;
                        this.label = 4;
                        objWrapInAdaptorViewController = WebContainerToAMSModalAdaptorKt.wrapInAdaptorViewController(webViewController, webHandler4, interfaceC21233l4, this);
                        if (objWrapInAdaptorViewController == enumC18475a) {
                            webContainerRoot = (PageViewContents.DisplayPage.WebContainerRoot) objWrapInAdaptorViewController;
                            URL url5 = new URL(this.$url);
                            AMSAnyMap pageData5 = this.$pageViewContext.getWebContainerOptions().getPageData();
                            this.L$0 = webContainerRoot;
                            this.label = 5;
                            objLoadURL = webViewController.loadURL(url5, pageData5, this);
                        }
                    }
                }
                return enumC18475a;
            } catch (Throwable th2) {
                this.$displayPage.updateDisplayPage(new PageViewContents.DisplayPage.Error(C15686R.string.error_general_error, th2, null));
            }
        }
    }

    public static final void handleWebContainerPage(PageViewContents displayPage, ModalBottomSheetState.Modal<PageViewContents, PageViewResult> modal, String url, PageViewContext pageViewContext) {
        C19981l.m26525g(displayPage, "displayPage");
        C19981l.m26525g(modal, "modal");
        C19981l.m26525g(url, "url");
        C19981l.m26525g(pageViewContext, "pageViewContext");
        InterfaceC4052G scope = pageViewContext.getScope();
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(scope, ExecutorC7857b.f26834b, null, new C160481(pageViewContext, url, displayPage, modal, null), 2);
    }
}
