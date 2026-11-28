package com.apple.mediaservices.amsuikit.pageview.pagecontents;

import ai.C8537n;
import ai.C8541r;
import com.apple.applemediaservices.amsuikit.C15686R;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.idms.IdMSBagService;
import com.apple.mediaservices.amskit.idms.IdMSStaticBag;
import com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher;
import com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.PageViewContext;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import com.apple.mediaservices.amsuikit.pageview.PageViewStyle;
import com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerPageContentsKt;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.net.URL;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p558b0.C9581A;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a4\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tH\u0001\u001a4\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H\u0001\u001a4\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0002\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u0005H\u0001\u001a:\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0005H\u0083@¢\u0006\u0002\u0010\u0014¨\u0006\u0015"}, m26487d2 = {"handleURLPageStyle", "", TtmlNode.TAG_STYLE, "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$URL;", "pageViewContext", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "pageViewContents", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "modal", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "handleBagURLPageStyle", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$BagURL;", "pageViewState", "handleIdMSBagURLPageStyle", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$IdMSBagURL;", "handleURLPage", "displayPage", "url", "", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class URLPageContentsKt {

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleBagURLPageStyle$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleBagURLPageStyle$1", m24904f = "URLPageContents.kt", m24905l = {51, 56}, m24906m = "invokeSuspend")
    public static final class C160431 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ ModalBottomSheetState.Modal<PageViewContents, PageViewResult> $modal;
        final /* synthetic */ PageViewContents $pageViewContents;
        final /* synthetic */ PageViewContext $pageViewState;
        final /* synthetic */ PageViewStyle.BagURL $style;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C160431(PageViewContext pageViewContext, PageViewStyle.BagURL bagURL, PageViewContents pageViewContents, ModalBottomSheetState.Modal<PageViewContents, PageViewResult> modal, Continuation<? super C160431> continuation) {
            super(2, continuation);
            this.$pageViewState = pageViewContext;
            this.$style = bagURL;
            this.$pageViewContents = pageViewContents;
            this.$modal = modal;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C160431(this.$pageViewState, this.$style, this.$pageViewContents, this.$modal, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C160431) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
        
            if (com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt.handleURLPage(r12, r1, r11, r3, r8) == r0) goto L22;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Throwable th2;
            C160431 c160431;
            Throwable th3;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                try {
                    if (i10 == 1) {
                        C8541r.m11034b(obj);
                        c160431 = this;
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    c160431 = this;
                    c160431.$pageViewContents.updateDisplayPage(new PageViewContents.DisplayPage.Error(C15686R.string.error_general_error, th2, null));
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            try {
                BagService bagService = this.$pageViewState.getBagService();
                this.label = 1;
                c160431 = this;
                try {
                    obj = BagService.createBag$default(bagService, null, null, false, c160431, 7, null);
                    if (obj == enumC18475a) {
                    }
                    return enumC18475a;
                } catch (Throwable th5) {
                    th3 = th5;
                    th2 = th3;
                    c160431.$pageViewContents.updateDisplayPage(new PageViewContents.DisplayPage.Error(C15686R.string.error_general_error, th2, null));
                }
            } catch (Throwable th6) {
                th3 = th6;
                c160431 = this;
                th2 = th3;
                c160431.$pageViewContents.updateDisplayPage(new PageViewContents.DisplayPage.Error(C15686R.string.error_general_error, th2, null));
            }
            String externalForm = ((Bag) ((Expected) obj).getOrThrow()).urlForKey(c160431.$style.getKey()).getOrThrow().toExternalForm();
            PageViewContents pageViewContents = c160431.$pageViewContents;
            ModalBottomSheetState.Modal<PageViewContents, PageViewResult> modal = c160431.$modal;
            C19981l.m26522d(externalForm);
            PageViewContext pageViewContext = c160431.$pageViewState;
            c160431.label = 2;
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleIdMSBagURLPageStyle$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleIdMSBagURLPageStyle$1", m24904f = "URLPageContents.kt", m24905l = {77, 82}, m24906m = "invokeSuspend")
    public static final class C160441 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ ModalBottomSheetState.Modal<PageViewContents, PageViewResult> $modal;
        final /* synthetic */ PageViewContents $pageViewContents;
        final /* synthetic */ PageViewContext $pageViewState;
        final /* synthetic */ PageViewStyle.IdMSBagURL $style;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C160441(PageViewContext pageViewContext, PageViewStyle.IdMSBagURL idMSBagURL, PageViewContents pageViewContents, ModalBottomSheetState.Modal<PageViewContents, PageViewResult> modal, Continuation<? super C160441> continuation) {
            super(2, continuation);
            this.$pageViewState = pageViewContext;
            this.$style = idMSBagURL;
            this.$pageViewContents = pageViewContents;
            this.$modal = modal;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C160441(this.$pageViewState, this.$style, this.$pageViewContents, this.$modal, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C160441) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
        
            if (com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt.handleURLPage(r1, r3, r6, r4, r5) == r0) goto L20;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        C8541r.m11034b(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                    }
                    return Unit.f64582a;
                }
                C8541r.m11034b(obj);
                IdMSBagService idMSBagService = this.$pageViewState.getIdMSBagService();
                this.label = 1;
                obj = idMSBagService.getStaticBag(this);
                if (obj == enumC18475a) {
                }
                return enumC18475a;
                String externalForm = ((IdMSStaticBag) ((Expected) obj).getOrThrow()).getURL(this.$style.getKey()).getOrThrow().toExternalForm();
                PageViewContents pageViewContents = this.$pageViewContents;
                ModalBottomSheetState.Modal<PageViewContents, PageViewResult> modal = this.$modal;
                C19981l.m26522d(externalForm);
                PageViewContext pageViewContext = this.$pageViewState;
                this.label = 2;
            } catch (Throwable th2) {
                this.$pageViewContents.updateDisplayPage(new PageViewContents.DisplayPage.Error(C15686R.string.error_general_error, th2, null));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleURLPage$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt", m24904f = "URLPageContents.kt", m24905l = {98}, m24906m = "handleURLPage")
    public static final class C160451 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C160451(Continuation<? super C160451> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return URLPageContentsKt.handleURLPage(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleURLPageStyle$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleURLPageStyle$1", m24904f = "URLPageContents.kt", m24905l = {30}, m24906m = "invokeSuspend")
    public static final class C160461 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ ModalBottomSheetState.Modal<PageViewContents, PageViewResult> $modal;
        final /* synthetic */ PageViewContents $pageViewContents;
        final /* synthetic */ PageViewContext $pageViewContext;
        final /* synthetic */ PageViewStyle.URL $style;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C160461(PageViewContents pageViewContents, ModalBottomSheetState.Modal<PageViewContents, PageViewResult> modal, PageViewStyle.URL url, PageViewContext pageViewContext, Continuation<? super C160461> continuation) {
            super(2, continuation);
            this.$pageViewContents = pageViewContents;
            this.$modal = modal;
            this.$style = url;
            this.$pageViewContext = pageViewContext;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C160461(this.$pageViewContents, this.$modal, this.$style, this.$pageViewContext, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C160461) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v8 */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    PageViewContents pageViewContents = this.$pageViewContents;
                    ModalBottomSheetState.Modal<PageViewContents, PageViewResult> modal = this.$modal;
                    String url = this.$style.getUrl();
                    PageViewContext pageViewContext = this.$pageViewContext;
                    this.label = 1;
                    Object objHandleURLPage = URLPageContentsKt.handleURLPage(pageViewContents, modal, url, pageViewContext, this);
                    this = objHandleURLPage;
                    if (objHandleURLPage == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                    this = this;
                }
            } catch (Throwable th2) {
                this.$pageViewContents.updateDisplayPage(new PageViewContents.DisplayPage.Error(C15686R.string.error_general_error, th2, null));
            }
            return Unit.f64582a;
        }
    }

    public static final void handleBagURLPageStyle(PageViewContents pageViewContents, ModalBottomSheetState.Modal<PageViewContents, PageViewResult> modal, PageViewStyle.BagURL style, PageViewContext pageViewState) {
        C19981l.m26525g(pageViewContents, "pageViewContents");
        C19981l.m26525g(modal, "modal");
        C19981l.m26525g(style, "style");
        C19981l.m26525g(pageViewState, "pageViewState");
        C4101g.m6221c(pageViewState.getScope(), null, null, new C160431(pageViewState, style, pageViewContents, modal, null), 3);
    }

    public static final void handleIdMSBagURLPageStyle(PageViewContents pageViewContents, ModalBottomSheetState.Modal<PageViewContents, PageViewResult> modal, PageViewStyle.IdMSBagURL style, PageViewContext pageViewState) {
        C19981l.m26525g(pageViewContents, "pageViewContents");
        C19981l.m26525g(modal, "modal");
        C19981l.m26525g(style, "style");
        C19981l.m26525g(pageViewState, "pageViewState");
        C4101g.m6221c(pageViewState.getScope(), null, null, new C160441(pageViewState, style, pageViewContents, modal, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object handleURLPage(PageViewContents pageViewContents, ModalBottomSheetState.Modal<PageViewContents, PageViewResult> modal, String str, PageViewContext pageViewContext, Continuation<? super Unit> continuation) {
        C160451 c160451;
        Object value;
        if (continuation instanceof C160451) {
            c160451 = (C160451) continuation;
            int i10 = c160451.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c160451.label = i10 - Integer.MIN_VALUE;
            } else {
                c160451 = new C160451(continuation);
            }
        } else {
            c160451 = new C160451(continuation);
        }
        C160451 c160452 = c160451;
        Object objCreateBag$default = c160452.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c160452.label;
        if (i11 == 0) {
            C8541r.m11034b(objCreateBag$default);
            BagService bagService = pageViewContext.getBagService();
            c160452.L$0 = pageViewContents;
            c160452.L$1 = modal;
            c160452.L$2 = str;
            c160452.L$3 = pageViewContext;
            c160452.label = 1;
            objCreateBag$default = BagService.createBag$default(bagService, null, null, false, c160452, 7, null);
            if (objCreateBag$default == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pageViewContext = (PageViewContext) c160452.L$3;
            str = (String) c160452.L$2;
            modal = (ModalBottomSheetState.Modal) c160452.L$1;
            pageViewContents = (PageViewContents) c160452.L$0;
            C8541r.m11034b(objCreateBag$default);
        }
        Expected map = ExpectedKt.map(URLPatternMatcher.INSTANCE.match(new URL(str), (Bag) ((Expected) objCreateBag$default).getOrThrow()), new C9581A(4));
        if (map instanceof Expected.Success) {
            value = ((Expected.Success) map).getValue();
        } else {
            if (!(map instanceof Expected.Failure)) {
                throw new C8537n();
            }
            ((Expected.Failure) map).getException();
            value = null;
        }
        URLPatternMatcher.Type type = (URLPatternMatcher.Type) value;
        if (type == URLPatternMatcher.Type.Dynamic) {
            DynamicPageContentsKt.handleDynamicPage(pageViewContents, str, pageViewContext);
        } else {
            if (type != URLPatternMatcher.Type.Web || !pageViewContext.getEnableExperimentalWebContainers()) {
                throw new AMSException(AMSException.ErrorCode.notSupported, AMSException.Category.Generic, C0001b.m5e("PageView doesn't support url = ", str), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null);
            }
            WebContainerPageContentsKt.handleWebContainerPage(pageViewContents, modal, str, pageViewContext);
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final URLPatternMatcher.Type handleURLPage$lambda$0(URLPatternMatcher.Type it) {
        C19981l.m26525g(it, "it");
        return it;
    }

    public static final void handleURLPageStyle(PageViewStyle.URL style, PageViewContext pageViewContext, PageViewContents pageViewContents, ModalBottomSheetState.Modal<PageViewContents, PageViewResult> modal) {
        C19981l.m26525g(style, "style");
        C19981l.m26525g(pageViewContext, "pageViewContext");
        C19981l.m26525g(pageViewContents, "pageViewContents");
        C19981l.m26525g(modal, "modal");
        C4101g.m6221c(pageViewContext.getScope(), null, null, new C160461(pageViewContents, modal, style, pageViewContext, null), 3);
    }
}
