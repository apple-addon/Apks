package com.apple.mediaservices.amsuikit.pageview.endpoints;

import ai.C8537n;
import ai.C8541r;
import com.apple.mediaservices.amskit.AMSErrorCode;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bag.BagService;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.channellinking.ChannelLinkResult;
import com.apple.mediaservices.amskit.channellinking.ChannelLinkTask;
import com.apple.mediaservices.amsuikit.pageview.PageViewFinanceHandler;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a@\u0010\n\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0081@¢\u0006\u0004\b\n\u0010\u000b\u001a,\u0010\r\u001a\u00020\f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0083@¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u000f\u001a\u00020\u00038\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;", "handlerFactory", "", "linkParams", "productCode", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amsuikit/pageview/PageViewResult;", "", "onComplete", "channelLink", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Ljava/lang/String;Ljava/lang/String;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "channelLinkInternal", "(Lcom/apple/mediaservices/amsuikit/pageview/PageViewState;Lcom/apple/mediaservices/amsuikit/pageview/PageViewFinanceHandler$Factory;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "TAG", "Ljava/lang/String;", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ChannelLinkKt {
    private static final String TAG = "ChannelLink";

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt$channelLink$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt$channelLink$2", m24904f = "ChannelLink.kt", m24905l = {25}, m24906m = "invokeSuspend")
    public static final class C160252 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ PageViewFinanceHandler.Factory $handlerFactory;
        final /* synthetic */ String $linkParams;
        final /* synthetic */ InterfaceC21233l<PageViewResult, Unit> $onComplete;
        final /* synthetic */ String $productCode;
        final /* synthetic */ PageViewState $this_channelLink;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C160252(PageViewState pageViewState, PageViewFinanceHandler.Factory factory, String str, String str2, InterfaceC21233l<? super PageViewResult, Unit> interfaceC21233l, Continuation<? super C160252> continuation) {
            super(2, continuation);
            this.$this_channelLink = pageViewState;
            this.$handlerFactory = factory;
            this.$linkParams = str;
            this.$productCode = str2;
            this.$onComplete = interfaceC21233l;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C160252(this.$this_channelLink, this.$handlerFactory, this.$linkParams, this.$productCode, this.$onComplete, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C160252) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    PageViewState pageViewState = this.$this_channelLink;
                    PageViewFinanceHandler.Factory factory = this.$handlerFactory;
                    String str = this.$linkParams;
                    String str2 = this.$productCode;
                    this.label = 1;
                    obj = ChannelLinkKt.channelLinkInternal(pageViewState, factory, str, str2, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                if (!((Boolean) obj).booleanValue()) {
                    return Unit.f64582a;
                }
                this.$onComplete.invoke(new PageViewResult.UpsellComplete(true));
                return Unit.f64582a;
            } catch (ChannelLinkError unused) {
                return Unit.f64582a;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt$channelLinkInternal$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.endpoints.ChannelLinkKt", m24904f = "ChannelLink.kt", m24905l = {48, 59}, m24906m = "channelLinkInternal")
    public static final class C160261 extends AbstractC18775c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C160261(Continuation<? super C160261> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelLinkKt.channelLinkInternal(null, null, null, null, this);
        }
    }

    public static final Object channelLink(PageViewState pageViewState, PageViewFinanceHandler.Factory factory, String str, String str2, InterfaceC21233l<? super PageViewResult, Unit> interfaceC21233l, Continuation<? super Unit> continuation) {
        Object objM6224f = C4101g.m6224f(pageViewState.getScope$AMSUIKit_release().getCoroutineContext(), new C160252(pageViewState, factory, str, str2, interfaceC21233l, null), continuation);
        return objM6224f == EnumC18475a.COROUTINE_SUSPENDED ? objM6224f : Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a9, code lost:
    
        if (r14 == r0) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object channelLinkInternal(PageViewState pageViewState, PageViewFinanceHandler.Factory factory, String str, String str2, Continuation<? super Boolean> continuation) throws ChannelLinkError {
        C160261 c160261;
        if (continuation instanceof C160261) {
            c160261 = (C160261) continuation;
            int i10 = c160261.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c160261.label = i10 - Integer.MIN_VALUE;
            } else {
                c160261 = new C160261(continuation);
            }
        } else {
            c160261 = new C160261(continuation);
        }
        C160261 c160262 = c160261;
        Object objCreateBag$default = c160262.result;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c160262.label;
        if (i11 == 0) {
            C8541r.m11034b(objCreateBag$default);
            BagService bagService$AMSUIKit_release = pageViewState.getBagService$AMSUIKit_release();
            c160262.L$0 = pageViewState;
            c160262.L$1 = factory;
            c160262.L$2 = str;
            c160262.L$3 = str2;
            c160262.label = 1;
            objCreateBag$default = BagService.createBag$default(bagService$AMSUIKit_release, null, null, false, c160262, 7, null);
            if (objCreateBag$default != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            str2 = (String) c160262.L$3;
            str = (String) c160262.L$2;
            factory = (PageViewFinanceHandler.Factory) c160262.L$1;
            pageViewState = (PageViewState) c160262.L$0;
            C8541r.m11034b(objCreateBag$default);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objCreateBag$default);
        }
        Expected expected = (Expected) objCreateBag$default;
        if (expected instanceof Expected.Success) {
            Objects.toString((ChannelLinkResult) ((Expected.Success) expected).getValue());
            return Boolean.TRUE;
        }
        if (!(expected instanceof Expected.Failure)) {
            throw new C8537n();
        }
        AMSException exception = ((Expected.Failure) expected).getException();
        if (exception.amsErrorCode == AMSErrorCode.Generic.UserCancelled) {
            return Boolean.FALSE;
        }
        throw new ChannelLinkError(ChannelLinkError.ErrorCode.GeneralError, null, exception, "ChannelLinkTask failed");
        Bag bag = (Bag) ((Expected) objCreateBag$default).getOrThrow();
        ChannelLinkTask.Options.Companion companion = ChannelLinkTask.Options.INSTANCE;
        ChannelLinkTask.OptionsBuilder optionsBuilder = new ChannelLinkTask.OptionsBuilder(pageViewState.getAmsKit$AMSUIKit_release(), bag);
        optionsBuilder.setAccount(pageViewState.getAccount$AMSUIKit_release());
        optionsBuilder.setHandler(factory.make());
        optionsBuilder.setProductCode(str2);
        optionsBuilder.setLinkParams(str);
        ChannelLinkTask.Options optionsBuild = optionsBuilder.build();
        ChannelLinkTask channelLinkTask = ChannelLinkTask.INSTANCE;
        AMSKit amsKit$AMSUIKit_release = pageViewState.getAmsKit$AMSUIKit_release();
        c160262.L$0 = null;
        c160262.L$1 = null;
        c160262.L$2 = null;
        c160262.L$3 = null;
        c160262.label = 2;
        objCreateBag$default = channelLinkTask.perform(amsKit$AMSUIKit_release, optionsBuild, c160262);
    }
}
