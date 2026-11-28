package com.apple.mediaservices.amsuikit.pageview.pagecontents;

import A.b;
import Nj.C1699g;
import Nj.G;
import com.apple.applemediaservices.amsuikit.R;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.ExpectedKt;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.urlhandling.URLPatternMatcher;
import com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.PageViewContext;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import com.apple.mediaservices.amsuikit.pageview.PageViewStyle;
import com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerPageContentsKt;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.net.URL;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p020ai.n;
import p020ai.r;
import p024b0.A;
import p150gi.c;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a4\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tH\u0001\u001a4\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0002\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H\u0001\u001a4\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0002\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u0005H\u0001\u001a:\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0005H\u0083@¢\u0006\u0002\u0010\u0014¨\u0006\u0015"}, d2 = {"handleURLPageStyle", "", TtmlNode.TAG_STYLE, "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$URL;", "pageViewContext", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "pageViewContents", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "modal", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "handleBagURLPageStyle", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$BagURL;", "pageViewState", "handleIdMSBagURLPageStyle", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewStyle$IdMSBagURL;", "handleURLPage", "displayPage", "url", "", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;Ljava/lang/String;Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class URLPageContentsKt {

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleBagURLPageStyle$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleBagURLPageStyle$1", f = "URLPageContents.kt", l = {51, 56}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ ModalBottomSheetState.Modal<PageViewContents, PageViewResult> $modal;
        final /* synthetic */ PageViewContents $pageViewContents;
        final /* synthetic */ PageViewContext $pageViewState;
        final /* synthetic */ PageViewStyle.BagURL $style;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PageViewContext pageViewContext, PageViewStyle.BagURL bagURL, PageViewContents pageViewContents, ModalBottomSheetState.Modal<PageViewContents, PageViewResult> modal, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$pageViewState = pageViewContext;
            this.$style = bagURL;
            this.$pageViewContents = pageViewContents;
            this.$modal = modal;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$pageViewState, this.$style, this.$pageViewContents, this.$modal, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
        
            if (com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt.handleURLPage(r12, r1, r11, r3, r8) == r0) goto L22;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r11.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                p020ai.r.b(r12)     // Catch: java.lang.Throwable -> L11
                goto L7b
            L11:
                r0 = move-exception
                r12 = r0
                r8 = r11
                goto L6e
            L15:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1d:
                p020ai.r.b(r12)     // Catch: java.lang.Throwable -> L11
                r8 = r11
                goto L3a
            L22:
                p020ai.r.b(r12)
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r12 = r11.$pageViewState     // Catch: java.lang.Throwable -> L6b
                com.apple.mediaservices.amskit.bag.BagService r4 = r12.getBagService()     // Catch: java.lang.Throwable -> L6b
                r11.label = r3     // Catch: java.lang.Throwable -> L6b
                r5 = 0
                r6 = 0
                r7 = 0
                r9 = 7
                r10 = 0
                r8 = r11
                java.lang.Object r12 = com.apple.mediaservices.amskit.bag.BagService.createBag$default(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L68
                if (r12 != r0) goto L3a
                goto L67
            L3a:
                com.apple.mediaservices.amskit.bindings.Expected r12 = (com.apple.mediaservices.amskit.bindings.Expected) r12     // Catch: java.lang.Throwable -> L68
                java.lang.Object r11 = r12.getOrThrow()     // Catch: java.lang.Throwable -> L68
                com.apple.mediaservices.amskit.bag.Bag r11 = (com.apple.mediaservices.amskit.bag.Bag) r11     // Catch: java.lang.Throwable -> L68
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$BagURL r12 = r8.$style     // Catch: java.lang.Throwable -> L68
                java.lang.String r12 = r12.getKey()     // Catch: java.lang.Throwable -> L68
                com.apple.mediaservices.amskit.bindings.Expected r11 = r11.urlForKey(r12)     // Catch: java.lang.Throwable -> L68
                java.lang.Object r11 = r11.getOrThrow()     // Catch: java.lang.Throwable -> L68
                java.net.URL r11 = (java.net.URL) r11     // Catch: java.lang.Throwable -> L68
                java.lang.String r11 = r11.toExternalForm()     // Catch: java.lang.Throwable -> L68
                com.apple.mediaservices.amsuikit.pageview.PageViewContents r12 = r8.$pageViewContents     // Catch: java.lang.Throwable -> L68
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r1 = r8.$modal     // Catch: java.lang.Throwable -> L68
                kotlin.jvm.internal.l.d(r11)     // Catch: java.lang.Throwable -> L68
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r3 = r8.$pageViewState     // Catch: java.lang.Throwable -> L68
                r8.label = r2     // Catch: java.lang.Throwable -> L68
                java.lang.Object r11 = com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt.access$handleURLPage(r12, r1, r11, r3, r8)     // Catch: java.lang.Throwable -> L68
                if (r11 != r0) goto L7b
            L67:
                return r0
            L68:
                r0 = move-exception
            L69:
                r12 = r0
                goto L6e
            L6b:
                r0 = move-exception
                r8 = r11
                goto L69
            L6e:
                com.apple.mediaservices.amsuikit.pageview.PageViewContents r11 = r8.$pageViewContents
                com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error
                int r1 = com.apple.applemediaservices.amsuikit.R.string.error_general_error
                r2 = 0
                r0.<init>(r1, r12, r2)
                r11.updateDisplayPage(r0)
            L7b:
                kotlin.Unit r11 = kotlin.Unit.f62964a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleIdMSBagURLPageStyle$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleIdMSBagURLPageStyle$1", f = "URLPageContents.kt", l = {77, 82}, m = "invokeSuspend")
    public static final class C42781 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ ModalBottomSheetState.Modal<PageViewContents, PageViewResult> $modal;
        final /* synthetic */ PageViewContents $pageViewContents;
        final /* synthetic */ PageViewContext $pageViewState;
        final /* synthetic */ PageViewStyle.IdMSBagURL $style;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C42781(PageViewContext pageViewContext, PageViewStyle.IdMSBagURL idMSBagURL, PageViewContents pageViewContents, ModalBottomSheetState.Modal<PageViewContents, PageViewResult> modal, Continuation<? super C42781> continuation) {
            super(2, continuation);
            this.$pageViewState = pageViewContext;
            this.$style = idMSBagURL;
            this.$pageViewContents = pageViewContents;
            this.$modal = modal;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C42781(this.$pageViewState, this.$style, this.$pageViewContents, this.$modal, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C42781) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
        
            if (com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt.handleURLPage(r1, r3, r6, r4, r5) == r0) goto L20;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                p020ai.r.b(r6)     // Catch: java.lang.Throwable -> L10
                goto L6b
            L10:
                r6 = move-exception
                goto L5e
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                p020ai.r.b(r6)     // Catch: java.lang.Throwable -> L10
                goto L30
            L1e:
                p020ai.r.b(r6)
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r6 = r5.$pageViewState     // Catch: java.lang.Throwable -> L10
                com.apple.mediaservices.amskit.idms.IdMSBagService r6 = r6.getIdMSBagService()     // Catch: java.lang.Throwable -> L10
                r5.label = r3     // Catch: java.lang.Throwable -> L10
                java.lang.Object r6 = r6.getStaticBag(r5)     // Catch: java.lang.Throwable -> L10
                if (r6 != r0) goto L30
                goto L5d
            L30:
                com.apple.mediaservices.amskit.bindings.Expected r6 = (com.apple.mediaservices.amskit.bindings.Expected) r6     // Catch: java.lang.Throwable -> L10
                java.lang.Object r6 = r6.getOrThrow()     // Catch: java.lang.Throwable -> L10
                com.apple.mediaservices.amskit.idms.IdMSStaticBag r6 = (com.apple.mediaservices.amskit.idms.IdMSStaticBag) r6     // Catch: java.lang.Throwable -> L10
                com.apple.mediaservices.amsuikit.pageview.PageViewStyle$IdMSBagURL r1 = r5.$style     // Catch: java.lang.Throwable -> L10
                java.lang.String r1 = r1.getKey()     // Catch: java.lang.Throwable -> L10
                com.apple.mediaservices.amskit.bindings.Expected r6 = r6.getURL(r1)     // Catch: java.lang.Throwable -> L10
                java.lang.Object r6 = r6.getOrThrow()     // Catch: java.lang.Throwable -> L10
                java.net.URL r6 = (java.net.URL) r6     // Catch: java.lang.Throwable -> L10
                java.lang.String r6 = r6.toExternalForm()     // Catch: java.lang.Throwable -> L10
                com.apple.mediaservices.amsuikit.pageview.PageViewContents r1 = r5.$pageViewContents     // Catch: java.lang.Throwable -> L10
                com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState$Modal<com.apple.mediaservices.amsuikit.pageview.PageViewContents, com.apple.mediaservices.amsuikit.pageview.PageViewResult> r3 = r5.$modal     // Catch: java.lang.Throwable -> L10
                kotlin.jvm.internal.l.d(r6)     // Catch: java.lang.Throwable -> L10
                com.apple.mediaservices.amsuikit.pageview.PageViewContext r4 = r5.$pageViewState     // Catch: java.lang.Throwable -> L10
                r5.label = r2     // Catch: java.lang.Throwable -> L10
                java.lang.Object r5 = com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt.access$handleURLPage(r1, r3, r6, r4, r5)     // Catch: java.lang.Throwable -> L10
                if (r5 != r0) goto L6b
            L5d:
                return r0
            L5e:
                com.apple.mediaservices.amsuikit.pageview.PageViewContents r5 = r5.$pageViewContents
                com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error r0 = new com.apple.mediaservices.amsuikit.pageview.PageViewContents$DisplayPage$Error
                int r1 = com.apple.applemediaservices.amsuikit.R.string.error_general_error
                r2 = 0
                r0.<init>(r1, r6, r2)
                r5.updateDisplayPage(r0)
            L6b:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt.C42781.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleURLPage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt", f = "URLPageContents.kt", l = {98}, m = "handleURLPage")
    public static final class C42791 extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C42791(Continuation<? super C42791> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return URLPageContentsKt.handleURLPage(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleURLPageStyle$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amsuikit.pageview.pagecontents.URLPageContentsKt$handleURLPageStyle$1", f = "URLPageContents.kt", l = {30}, m = "invokeSuspend")
    public static final class C42801 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ ModalBottomSheetState.Modal<PageViewContents, PageViewResult> $modal;
        final /* synthetic */ PageViewContents $pageViewContents;
        final /* synthetic */ PageViewContext $pageViewContext;
        final /* synthetic */ PageViewStyle.URL $style;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C42801(PageViewContents pageViewContents, ModalBottomSheetState.Modal<PageViewContents, PageViewResult> modal, PageViewStyle.URL url, PageViewContext pageViewContext, Continuation<? super C42801> continuation) {
            super(2, continuation);
            this.$pageViewContents = pageViewContents;
            this.$modal = modal;
            this.$style = url;
            this.$pageViewContext = pageViewContext;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C42801(this.$pageViewContents, this.$modal, this.$style, this.$pageViewContext, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C42801) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v8 */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    PageViewContents pageViewContents = this.$pageViewContents;
                    ModalBottomSheetState.Modal<PageViewContents, PageViewResult> modal = this.$modal;
                    String url = this.$style.getUrl();
                    PageViewContext pageViewContext = this.$pageViewContext;
                    this.label = 1;
                    Object objHandleURLPage = URLPageContentsKt.handleURLPage(pageViewContents, modal, url, pageViewContext, this);
                    this = objHandleURLPage;
                    if (objHandleURLPage == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                    this = this;
                }
            } catch (Throwable th2) {
                this.$pageViewContents.updateDisplayPage(new PageViewContents.DisplayPage.Error(R.string.error_general_error, th2, null));
            }
            return Unit.f62964a;
        }
    }

    public static final void handleBagURLPageStyle(PageViewContents pageViewContents, ModalBottomSheetState.Modal<PageViewContents, PageViewResult> modal, PageViewStyle.BagURL style, PageViewContext pageViewState) {
        l.g(pageViewContents, "pageViewContents");
        l.g(modal, "modal");
        l.g(style, "style");
        l.g(pageViewState, "pageViewState");
        C1699g.c(pageViewState.getScope(), null, null, new AnonymousClass1(pageViewState, style, pageViewContents, modal, null), 3);
    }

    public static final void handleIdMSBagURLPageStyle(PageViewContents pageViewContents, ModalBottomSheetState.Modal<PageViewContents, PageViewResult> modal, PageViewStyle.IdMSBagURL style, PageViewContext pageViewState) {
        l.g(pageViewContents, "pageViewContents");
        l.g(modal, "modal");
        l.g(style, "style");
        l.g(pageViewState, "pageViewState");
        C1699g.c(pageViewState.getScope(), null, null, new C42781(pageViewState, style, pageViewContents, modal, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object handleURLPage(PageViewContents pageViewContents, ModalBottomSheetState.Modal<PageViewContents, PageViewResult> modal, String str, PageViewContext pageViewContext, Continuation<? super Unit> continuation) {
        C42791 c42791;
        Object value;
        if (continuation instanceof C42791) {
            c42791 = (C42791) continuation;
            int i10 = c42791.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c42791.label = i10 - Integer.MIN_VALUE;
            } else {
                c42791 = new C42791(continuation);
            }
        } else {
            c42791 = new C42791(continuation);
        }
        C42791 c42792 = c42791;
        Object objCreateBag$default = c42792.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = c42792.label;
        if (i11 == 0) {
            r.b(objCreateBag$default);
            BagService bagService = pageViewContext.getBagService();
            c42792.L$0 = pageViewContents;
            c42792.L$1 = modal;
            c42792.L$2 = str;
            c42792.L$3 = pageViewContext;
            c42792.label = 1;
            objCreateBag$default = BagService.createBag$default(bagService, null, null, false, c42792, 7, null);
            if (objCreateBag$default == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pageViewContext = (PageViewContext) c42792.L$3;
            str = (String) c42792.L$2;
            modal = (ModalBottomSheetState.Modal) c42792.L$1;
            pageViewContents = (PageViewContents) c42792.L$0;
            r.b(objCreateBag$default);
        }
        Expected map = ExpectedKt.map(URLPatternMatcher.INSTANCE.match(new URL(str), (Bag) ((Expected) objCreateBag$default).getOrThrow()), new A(4));
        if (map instanceof Expected.Success) {
            value = ((Expected.Success) map).getValue();
        } else {
            if (!(map instanceof Expected.Failure)) {
                throw new n();
            }
            ((Expected.Failure) map).getException();
            value = null;
        }
        URLPatternMatcher.Type type = (URLPatternMatcher.Type) value;
        if (type == URLPatternMatcher.Type.Dynamic) {
            DynamicPageContentsKt.handleDynamicPage(pageViewContents, str, pageViewContext);
        } else {
            if (type != URLPatternMatcher.Type.Web || !pageViewContext.getEnableExperimentalWebContainers()) {
                throw new AMSException(AMSException.ErrorCode.notSupported, AMSException.Category.Generic, b.e("PageView doesn't support url = ", str), (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C5263g) null);
            }
            WebContainerPageContentsKt.handleWebContainerPage(pageViewContents, modal, str, pageViewContext);
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final URLPatternMatcher.Type handleURLPage$lambda$0(URLPatternMatcher.Type it) {
        l.g(it, "it");
        return it;
    }

    public static final void handleURLPageStyle(PageViewStyle.URL style, PageViewContext pageViewContext, PageViewContents pageViewContents, ModalBottomSheetState.Modal<PageViewContents, PageViewResult> modal) {
        l.g(style, "style");
        l.g(pageViewContext, "pageViewContext");
        l.g(pageViewContents, "pageViewContents");
        l.g(modal, "modal");
        C1699g.c(pageViewContext.getScope(), null, null, new C42801(pageViewContents, modal, style, pageViewContext, null), 3);
    }
}
