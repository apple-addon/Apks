package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.j0;
import android.content.Context;
import com.apple.android.music.library3.Q0;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.webcontainers.WebClientContext;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebView;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p506z0.InterfaceC6995q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;", "<anonymous>", "(LNj/G;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/UIKitAndroidWebView;"}, k = 3, mv = {2, 1, 0})
@p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Companion$invoke$webViewCompletable$1", f = "UIKitWebView.kt", l = {93}, m = "invokeSuspend")
public final class UIKitWebView$Companion$invoke$webViewCompletable$1 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super UIKitAndroidWebView>, Object> {
    final /* synthetic */ j0<WeakReference<Context>> $activityContext;
    final /* synthetic */ Context $applicationContext;
    final /* synthetic */ Bag $bag;
    final /* synthetic */ Nj.G $scope;
    final /* synthetic */ List<String> $scripts;
    final /* synthetic */ InterfaceC6995q0 $scrollY;
    final /* synthetic */ WebClientContext $webClientContext;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitWebView$Companion$invoke$webViewCompletable$1(j0<WeakReference<Context>> j0Var, Context context, WebClientContext webClientContext, Nj.G g10, List<String> list, InterfaceC6995q0 interfaceC6995q0, Bag bag, Continuation<? super UIKitWebView$Companion$invoke$webViewCompletable$1> continuation) {
        super(2, continuation);
        this.$activityContext = j0Var;
        this.$applicationContext = context;
        this.$webClientContext = webClientContext;
        this.$scope = g10;
        this.$scripts = list;
        this.$scrollY = interfaceC6995q0;
        this.$bag = bag;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UIKitWebView$Companion$invoke$webViewCompletable$1 uIKitWebView$Companion$invoke$webViewCompletable$1 = new UIKitWebView$Companion$invoke$webViewCompletable$1(this.$activityContext, this.$applicationContext, this.$webClientContext, this.$scope, this.$scripts, this.$scrollY, this.$bag, continuation);
        uIKitWebView$Companion$invoke$webViewCompletable$1.L$0 = obj;
        return uIKitWebView$Companion$invoke$webViewCompletable$1;
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super UIKitAndroidWebView> continuation) {
        return ((UIKitWebView$Companion$invoke$webViewCompletable$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Nj.G g10;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            p020ai.r.b(obj);
            Nj.G g11 = (Nj.G) this.L$0;
            final j0<WeakReference<Context>> j0Var = this.$activityContext;
            InterfaceC1832g<Context> interfaceC1832g = new InterfaceC1832g<Context>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Companion$invoke$webViewCompletable$1$invokeSuspend$$inlined$mapNotNull$1

                /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Companion$invoke$webViewCompletable$1$invokeSuspend$$inlined$mapNotNull$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: MusicApp */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                public static final class AnonymousClass2<T> implements InterfaceC1833h {
                    final /* synthetic */ InterfaceC1833h $this_unsafeFlow;

                    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Companion$invoke$webViewCompletable$1$invokeSuspend$$inlined$mapNotNull$1$2$1, reason: invalid class name */
                    /* JADX INFO: compiled from: MusicApp */
                    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebView$Companion$invoke$webViewCompletable$1$invokeSuspend$$inlined$mapNotNull$1$2", f = "UIKitWebView.kt", l = {52}, m = "emit")
                    public static final class AnonymousClass1 extends p150gi.c {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // p150gi.a
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(InterfaceC1833h interfaceC1833h) {
                        this.$this_unsafeFlow = interfaceC1833h;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // Qj.InterfaceC1833h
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
                        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                        int i11 = anonymousClass1.label;
                        if (i11 == 0) {
                            p020ai.r.b(obj2);
                            InterfaceC1833h interfaceC1833h = this.$this_unsafeFlow;
                            Object obj3 = ((WeakReference) obj).get();
                            if (obj3 != null) {
                                anonymousClass1.label = 1;
                                if (interfaceC1833h.emit(obj3, anonymousClass1) == aVar) {
                                    return aVar;
                                }
                            }
                        } else {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            p020ai.r.b(obj2);
                        }
                        return Unit.f62964a;
                    }
                }

                @Override // Qj.InterfaceC1832g
                public Object collect(InterfaceC1833h<? super Context> interfaceC1833h, Continuation continuation) {
                    Object objCollect = j0Var.collect(new AnonymousClass2(interfaceC1833h), continuation);
                    return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
                }
            };
            this.L$0 = g11;
            this.label = 1;
            Object objV = Q0.v(interfaceC1832g, this);
            if (objV == aVar) {
                return aVar;
            }
            g10 = g11;
            obj = objV;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g10 = (Nj.G) this.L$0;
            p020ai.r.b(obj);
        }
        UIKitAndroidWebView uIKitAndroidWebView = new UIKitAndroidWebView(this.$applicationContext, (Context) obj, this.$webClientContext.getWebJSDataProvider(), this.$scope, this.$scripts, this.$scrollY, this.$bag, this.$webClientContext.getAmsKit());
        Objects.toString(g10);
        return uIKitAndroidWebView;
    }
}
