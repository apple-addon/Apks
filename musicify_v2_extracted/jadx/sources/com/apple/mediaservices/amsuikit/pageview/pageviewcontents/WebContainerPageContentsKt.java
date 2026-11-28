package com.apple.mediaservices.amsuikit.pageview.pageviewcontents;

import Nj.C1699g;
import Nj.G;
import Nj.Y;
import Xj.c;
import com.apple.mediaservices.amsuikit.modalbottomsheet.ModalBottomSheetState;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.PageViewContext;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a4\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000bH\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"TAG", "", "handleWebContainerPage", "", "displayPage", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents;", "modal", "Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalBottomSheetState$Modal;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "url", "pageViewContext", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContext;", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WebContainerPageContentsKt {
    private static final String TAG = "WebContainerPageContents";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerPageContentsKt$handleWebContainerPage$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerPageContentsKt$handleWebContainerPage$1", f = "WebContainerPageContents.kt", l = {52, 62, 63, 94, 100}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ PageViewContents $displayPage;
        final /* synthetic */ ModalBottomSheetState.Modal<PageViewContents, PageViewResult> $modal;
        final /* synthetic */ PageViewContext $pageViewContext;
        final /* synthetic */ String $url;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PageViewContext pageViewContext, String str, PageViewContents pageViewContents, ModalBottomSheetState.Modal<PageViewContents, PageViewResult> modal, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$pageViewContext = pageViewContext;
            this.$url = str;
            this.$displayPage = pageViewContents;
            this.$modal = modal;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(ModalBottomSheetState.Modal modal, PageViewResult pageViewResult) {
            modal.requestClose$AMSUIKit_release(pageViewResult);
            return Unit.f62964a;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$pageViewContext, this.$url, this.$displayPage, this.$modal, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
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
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r29) {
            /*
                Method dump skipped, instruction units count: 455
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerPageContentsKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final void handleWebContainerPage(PageViewContents displayPage, ModalBottomSheetState.Modal<PageViewContents, PageViewResult> modal, String url, PageViewContext pageViewContext) {
        l.g(displayPage, "displayPage");
        l.g(modal, "modal");
        l.g(url, "url");
        l.g(pageViewContext, "pageViewContext");
        G scope = pageViewContext.getScope();
        c cVar = Y.f13596a;
        C1699g.c(scope, Xj.b.f26480b, null, new AnonymousClass1(pageViewContext, url, displayPage, modal, null), 2);
    }
}
