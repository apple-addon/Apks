package com.apple.mediaservices.amsuikit.pageview.pageviewcontents;

import ai.C8541r;
import com.apple.android.music.data.emoji.p584db.dao.C12325b;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.webcontainers.AdaptorViewController;
import com.apple.mediaservices.amskit.webcontainers.WebViewController;
import com.apple.mediaservices.amsuikit.pageview.PageViewContents;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a4\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0081@¢\u0006\u0004\b\t\u0010\n\"\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;", "controller", "Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebHandlerWithResult;", "webHandler", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "", "onClose", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$WebContainerRoot;", "wrapInAdaptorViewController", "(Lcom/apple/mediaservices/amskit/webcontainers/WebViewController;Lcom/apple/mediaservices/amsuikit/pageview/pageviewcontents/IWebHandlerWithResult;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "TAG", "Ljava/lang/String;", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class WebContainerToAMSModalAdaptorKt {
    private static final String TAG = "WebContainerToAMSModalAdaptor";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerToAMSModalAdaptorKt$wrapInAdaptorViewController$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.pageviewcontents.WebContainerToAMSModalAdaptorKt", m24904f = "WebContainerToAMSModalAdaptor.kt", m24905l = {42}, m24906m = "wrapInAdaptorViewController")
    public static final class C160491 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C160491(Continuation<? super C160491> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebContainerToAMSModalAdaptorKt.wrapInAdaptorViewController(null, null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object wrapInAdaptorViewController(WebViewController webViewController, IWebHandlerWithResult iWebHandlerWithResult, InterfaceC21233l<? super PageViewResult, Unit> interfaceC21233l, Continuation<? super PageViewContents.DisplayPage.WebContainerRoot> continuation) {
        C160491 c160491;
        AdaptorViewController adaptorViewController;
        AdapterView adapterView;
        if (continuation instanceof C160491) {
            c160491 = (C160491) continuation;
            int i10 = c160491.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c160491.label = i10 - Integer.MIN_VALUE;
            } else {
                c160491 = new C160491(continuation);
            }
        } else {
            c160491 = new C160491(continuation);
        }
        Object obj = c160491.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c160491.label;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            AdapterView adapterView2 = new AdapterView(new C12325b(iWebHandlerWithResult, 1, interfaceC21233l));
            AdaptorViewController adaptorViewController2 = new AdaptorViewController(webViewController, adapterView2);
            c160491.L$0 = adapterView2;
            c160491.L$1 = adaptorViewController2;
            c160491.label = 1;
            if (adaptorViewController2.present(webViewController, c160491) == enumC18475a) {
                return enumC18475a;
            }
            adaptorViewController = adaptorViewController2;
            adapterView = adapterView2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            adaptorViewController = (AdaptorViewController) c160491.L$1;
            adapterView = (AdapterView) c160491.L$0;
            C8541r.m11034b(obj);
        }
        return new PageViewContents.DisplayPage.WebContainerRoot(adaptorViewController, adapterView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit wrapInAdaptorViewController$lambda$0(IWebHandlerWithResult iWebHandlerWithResult, InterfaceC21233l interfaceC21233l, boolean z10) {
        Expected<AMSAnyMap> result = iWebHandlerWithResult.getResult();
        if (result == null) {
            interfaceC21233l.invoke(PageViewResult.UserCancelled.INSTANCE);
        } else {
            interfaceC21233l.invoke(new PageViewResult.WebContainerResult(result));
        }
        return Unit.f64582a;
    }
}
