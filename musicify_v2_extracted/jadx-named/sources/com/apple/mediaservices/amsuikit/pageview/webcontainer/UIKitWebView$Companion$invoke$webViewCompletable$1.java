package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import ai.C8541r;
import android.content.Context;
import com.apple.android.music.library3.C12947Q0;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.webcontainers.WebClientContext;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4871j0;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25614q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;", "<anonymous>", "(LNj/G;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;"}, m26488k = 3, m26489mv = {2, 1, 0})
@InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Companion$invoke$webViewCompletable$1", m24904f = "UIKitWebView.kt", m24905l = {93}, m24906m = "invokeSuspend")
public final class UIKitWebView$Companion$invoke$webViewCompletable$1 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super UIKitAndroidWebView>, Object> {
    final /* synthetic */ InterfaceC4871j0<WeakReference<Context>> $activityContext;
    final /* synthetic */ Context $applicationContext;
    final /* synthetic */ Bag $bag;
    final /* synthetic */ InterfaceC4052G $scope;
    final /* synthetic */ List<String> $scripts;
    final /* synthetic */ InterfaceC25614q0 $scrollY;
    final /* synthetic */ WebClientContext $webClientContext;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitWebView$Companion$invoke$webViewCompletable$1(InterfaceC4871j0<WeakReference<Context>> interfaceC4871j0, Context context, WebClientContext webClientContext, InterfaceC4052G interfaceC4052G, List<String> list, InterfaceC25614q0 interfaceC25614q0, Bag bag, Continuation<? super UIKitWebView$Companion$invoke$webViewCompletable$1> continuation) {
        super(2, continuation);
        this.$activityContext = interfaceC4871j0;
        this.$applicationContext = context;
        this.$webClientContext = webClientContext;
        this.$scope = interfaceC4052G;
        this.$scripts = list;
        this.$scrollY = interfaceC25614q0;
        this.$bag = bag;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UIKitWebView$Companion$invoke$webViewCompletable$1 uIKitWebView$Companion$invoke$webViewCompletable$1 = new UIKitWebView$Companion$invoke$webViewCompletable$1(this.$activityContext, this.$applicationContext, this.$webClientContext, this.$scope, this.$scripts, this.$scrollY, this.$bag, continuation);
        uIKitWebView$Companion$invoke$webViewCompletable$1.L$0 = obj;
        return uIKitWebView$Companion$invoke$webViewCompletable$1;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super UIKitAndroidWebView> continuation) {
        return ((UIKitWebView$Companion$invoke$webViewCompletable$1) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        InterfaceC4052G interfaceC4052G;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.L$0;
            final InterfaceC4871j0<WeakReference<Context>> interfaceC4871j0 = this.$activityContext;
            InterfaceC4864g<Context> interfaceC4864g = new InterfaceC4864g<Context>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Companion$invoke$webViewCompletable$1$invokeSuspend$$inlined$mapNotNull$1

                /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Companion$invoke$webViewCompletable$1$invokeSuspend$$inlined$mapNotNull$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: MusicApp */
                @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
                public static final class AnonymousClass2<T> implements InterfaceC4866h {
                    final /* synthetic */ InterfaceC4866h $this_unsafeFlow;

                    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Companion$invoke$webViewCompletable$1$invokeSuspend$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                    /* JADX INFO: compiled from: MusicApp */
                    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
                    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Companion$invoke$webViewCompletable$1$invokeSuspend$$inlined$mapNotNull$1$2", m24904f = "UIKitWebView.kt", m24905l = {52}, m24906m = "emit")
                    public static final class AnonymousClass1 extends AbstractC18775c {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // gi.AbstractC18773a
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(InterfaceC4866h interfaceC4866h) {
                        this.$this_unsafeFlow = interfaceC4866h;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p355Qj.InterfaceC4866h
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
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
                        Object obj2 = anonymousClass1.result;
                        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                        int i11 = anonymousClass1.label;
                        if (i11 == 0) {
                            C8541r.m11034b(obj2);
                            InterfaceC4866h interfaceC4866h = this.$this_unsafeFlow;
                            Object obj3 = ((WeakReference) obj).get();
                            if (obj3 != null) {
                                anonymousClass1.label = 1;
                                if (interfaceC4866h.emit(obj3, anonymousClass1) == enumC18475a) {
                                    return enumC18475a;
                                }
                            }
                        } else {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            C8541r.m11034b(obj2);
                        }
                        return Unit.f64582a;
                    }
                }

                @Override // p355Qj.InterfaceC4864g
                public Object collect(InterfaceC4866h<? super Context> interfaceC4866h, Continuation continuation) {
                    Object objCollect = interfaceC4871j0.collect(new AnonymousClass2(interfaceC4866h), continuation);
                    return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
                }
            };
            this.L$0 = interfaceC4052G2;
            this.label = 1;
            Object objM16692v = C12947Q0.m16692v(interfaceC4864g, this);
            if (objM16692v == enumC18475a) {
                return enumC18475a;
            }
            interfaceC4052G = interfaceC4052G2;
            obj = objM16692v;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC4052G = (InterfaceC4052G) this.L$0;
            C8541r.m11034b(obj);
        }
        UIKitAndroidWebView uIKitAndroidWebView = new UIKitAndroidWebView(this.$applicationContext, (Context) obj, this.$webClientContext.getWebJSDataProvider(), this.$scope, this.$scripts, this.$scrollY, this.$bag, this.$webClientContext.getAmsKit());
        Objects.toString(interfaceC4052G);
        return uIKitAndroidWebView;
    }
}
