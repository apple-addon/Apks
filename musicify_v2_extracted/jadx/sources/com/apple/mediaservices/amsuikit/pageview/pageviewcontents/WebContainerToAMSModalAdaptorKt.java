package com.apple.mediaservices.amsuikit.pageview.pageviewcontents;

import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.webcontainers.AdaptorViewController;
import com.apple.mediaservices.amskit.webcontainers.WebViewController;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.c;
import p150gi.e;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a4\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0081@¢\u0006\u0004\b\t\u0010\n\"\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;", "controller", "Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebHandlerWithResult;", "webHandler", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "", "onClose", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$WebContainerRoot;", "wrapInAdaptorViewController", "(Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebHandlerWithResult;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "TAG", "Ljava/lang/String;", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WebContainerToAMSModalAdaptorKt {
    private static final String TAG = "WebContainerToAMSModalAdaptor";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerToAMSModalAdaptorKt$wrapInAdaptorViewController$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerToAMSModalAdaptorKt", f = "WebContainerToAMSModalAdaptor.kt", l = {42}, m = "wrapInAdaptorViewController")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebContainerToAMSModalAdaptorKt.wrapInAdaptorViewController(null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object wrapInAdaptorViewController(WebViewController webViewController, IWebHandlerWithResult iWebHandlerWithResult, l<? super PageViewResult, Unit> lVar, Continuation<? super PageViewContents.DisplayPage.WebContainerRoot> continuation) {
        AnonymousClass1 anonymousClass1;
        AdaptorViewController adaptorViewController;
        AdapterView adapterView;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            r.b(obj);
            AdapterView adapterView2 = new AdapterView(new com.apple.android.music.data.emoji.db.dao.b(iWebHandlerWithResult, 1, lVar));
            AdaptorViewController adaptorViewController2 = new AdaptorViewController(webViewController, adapterView2);
            anonymousClass1.L$0 = adapterView2;
            anonymousClass1.L$1 = adaptorViewController2;
            anonymousClass1.label = 1;
            if (adaptorViewController2.present(webViewController, anonymousClass1) == aVar) {
                return aVar;
            }
            adaptorViewController = adaptorViewController2;
            adapterView = adapterView2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            adaptorViewController = (AdaptorViewController) anonymousClass1.L$1;
            adapterView = (AdapterView) anonymousClass1.L$0;
            r.b(obj);
        }
        return new PageViewContents.DisplayPage.WebContainerRoot(adaptorViewController, adapterView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit wrapInAdaptorViewController$lambda$0(IWebHandlerWithResult iWebHandlerWithResult, l lVar, boolean z10) {
        Expected<AMSAnyMap> result = iWebHandlerWithResult.getResult();
        if (result == null) {
            lVar.invoke(PageViewResult.UserCancelled.INSTANCE);
        } else {
            lVar.invoke(new PageViewResult.WebContainerResult(result));
        }
        return Unit.f62964a;
    }
}
