package com.apple.mediaservices.amsuikit.pageview.endpoints;

import Nj.C1699g;
import Nj.G;
import com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.c;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a@\u0010\n\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0081@¢\u0006\u0004\b\n\u0010\u000b\u001a,\u0010\r\u001a\u00020\f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0083@¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u000f\u001a\u00020\u00038\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;", "handlerFactory", "", "linkParams", "productCode", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "", "onComplete", "channelLink", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Ljava/lang/String;Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "channelLinkInternal", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "TAG", "Ljava/lang/String;", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ChannelLinkKt {
    private static final String TAG = "ChannelLink";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt$channelLink$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @e(c = "com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt$channelLink$2", f = "ChannelLink.kt", l = {25}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends i implements p<G, Continuation<? super Unit>, Object> {
        final /* synthetic */ PageViewFinanceHandler.Factory $handlerFactory;
        final /* synthetic */ String $linkParams;
        final /* synthetic */ l<PageViewResult, Unit> $onComplete;
        final /* synthetic */ String $productCode;
        final /* synthetic */ PageViewState $this_channelLink;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(PageViewState pageViewState, PageViewFinanceHandler.Factory factory, String str, String str2, l<? super PageViewResult, Unit> lVar, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$this_channelLink = pageViewState;
            this.$handlerFactory = factory;
            this.$linkParams = str;
            this.$productCode = str2;
            this.$onComplete = lVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$this_channelLink, this.$handlerFactory, this.$linkParams, this.$productCode, this.$onComplete, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    PageViewState pageViewState = this.$this_channelLink;
                    PageViewFinanceHandler.Factory factory = this.$handlerFactory;
                    String str = this.$linkParams;
                    String str2 = this.$productCode;
                    this.label = 1;
                    obj = ChannelLinkKt.channelLinkInternal(pageViewState, factory, str, str2, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                if (!((Boolean) obj).booleanValue()) {
                    return Unit.f62964a;
                }
                this.$onComplete.invoke(new PageViewResult.UpsellComplete(true));
                return Unit.f62964a;
            } catch (ChannelLinkError unused) {
                return Unit.f62964a;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt$channelLinkInternal$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @e(c = "com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt", f = "ChannelLink.kt", l = {48, 59}, m = "channelLinkInternal")
    public static final class AnonymousClass1 extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelLinkKt.channelLinkInternal(null, null, null, null, this);
        }
    }

    public static final Object channelLink(PageViewState pageViewState, PageViewFinanceHandler.Factory factory, String str, String str2, l<? super PageViewResult, Unit> lVar, Continuation<? super Unit> continuation) {
        Object objF = C1699g.f(pageViewState.getScope$AMSUIKit_release().getCoroutineContext(), new AnonymousClass2(pageViewState, factory, str, str2, lVar, null), continuation);
        return objF == a.COROUTINE_SUSPENDED ? objF : Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a9, code lost:
    
        if (r14 == r0) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object channelLinkInternal(com.apple.mediaservices.amsuikit.pageview.PageViewState r10, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler.Factory r11, java.lang.String r12, java.lang.String r13, kotlin.coroutines.Continuation<? super java.lang.Boolean> r14) throws com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkError {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt.channelLinkInternal(com.apple.mediaservices.amsuikit.pageview.PageViewState, com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler$Factory, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
