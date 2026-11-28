package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import ai.C8541r;
import bi.C10075n;
import bi.C10083v;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.webcontainers.IView;
import com.apple.mediaservices.amskit.webcontainers.IWebSnapshotView;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p128Fj.C1457f;
import p128Fj.C1471t;
import p151H0.C1853i;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0011\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0001\u0019B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00158\u0006¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebSnapshotView;", "LNj/G;", "scope", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;", "view", "<init>", "(LNj/G;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;)V", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "removeSnapshot", "()Lcom/apple/mediaservices/amskit/webcontainers/IView;", "imageView", "", "updateSnapshot", "(Lcom/apple/mediaservices/amskit/webcontainers/IView;)V", "Render", "(Lz0/n;I)V", "LNj/G;", "getScope", "()LNj/G;", "Lz0/t0;", "Lz0/t0;", "getImageView", "()Lz0/t0;", "Companion", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class UIKitWebSnapshotView extends UIKitView implements IWebSnapshotView {
    private final InterfaceC25623t0<UIKitImageView> imageView;
    private final InterfaceC4052G scope;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView$Companion;", "", "<init>", "()V", "findUIKitImageView", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;", "uiKitView", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object findUIKitImageView(UIKitView uIKitView, Continuation<? super UIKitImageView> continuation) {
            UIKitWebSnapshotView$Companion$findUIKitImageView$1 uIKitWebSnapshotView$Companion$findUIKitImageView$1;
            if (continuation instanceof UIKitWebSnapshotView$Companion$findUIKitImageView$1) {
                uIKitWebSnapshotView$Companion$findUIKitImageView$1 = (UIKitWebSnapshotView$Companion$findUIKitImageView$1) continuation;
                int i10 = uIKitWebSnapshotView$Companion$findUIKitImageView$1.label;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    uIKitWebSnapshotView$Companion$findUIKitImageView$1.label = i10 - Integer.MIN_VALUE;
                } else {
                    uIKitWebSnapshotView$Companion$findUIKitImageView$1 = new UIKitWebSnapshotView$Companion$findUIKitImageView$1(this, continuation);
                }
            } else {
                uIKitWebSnapshotView$Companion$findUIKitImageView$1 = new UIKitWebSnapshotView$Companion$findUIKitImageView$1(this, continuation);
            }
            Object objTakeSnapshot = uIKitWebSnapshotView$Companion$findUIKitImageView$1.result;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i11 = uIKitWebSnapshotView$Companion$findUIKitImageView$1.label;
            if (i11 == 0) {
                C8541r.m11034b(objTakeSnapshot);
                C1457f.a aVar = new C1457f.a(C1471t.m2518J(C10075n.m14352L(new UIKitView[]{uIKitView}), C10083v.m14430Q(uIKitView.getSubviews())));
                while (aVar.hasNext()) {
                    UIKitView uIKitView2 = (UIKitView) aVar.next();
                    if (uIKitView2 instanceof UIKitWebView) {
                        uIKitWebSnapshotView$Companion$findUIKitImageView$1.label = 1;
                        objTakeSnapshot = ((UIKitWebView) uIKitView2).takeSnapshot(uIKitWebSnapshotView$Companion$findUIKitImageView$1);
                        if (objTakeSnapshot == enumC18475a) {
                            return enumC18475a;
                        }
                    } else if (uIKitView2 instanceof UIKitImageView) {
                        return uIKitView2;
                    }
                }
                return null;
            }
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objTakeSnapshot);
            Object orThrow = ((Expected) objTakeSnapshot).getOrThrow();
            C19981l.m26523e(orThrow, "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitImageView");
            return (UIKitImageView) orThrow;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView$updateSnapshot$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m26487d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView$updateSnapshot$2", m24904f = "UIKitWebSnapshotView.kt", m24905l = {24}, m24906m = "invokeSuspend")
    public static final class C161512 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        final /* synthetic */ IView $imageView;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C161512(IView iView, Continuation<? super C161512> continuation) {
            super(2, continuation);
            this.$imageView = iView;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UIKitWebSnapshotView.this.new C161512(this.$imageView, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C161512) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC25623t0 interfaceC25623t0;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC25623t0<UIKitImageView> imageView = UIKitWebSnapshotView.this.getImageView();
                Companion companion = UIKitWebSnapshotView.INSTANCE;
                UIKitView uIKitView = (UIKitView) this.$imageView;
                this.L$0 = imageView;
                this.label = 1;
                Object objFindUIKitImageView = companion.findUIKitImageView(uIKitView, this);
                if (objFindUIKitImageView == enumC18475a) {
                    return enumC18475a;
                }
                obj = objFindUIKitImageView;
                interfaceC25623t0 = imageView;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC25623t0 = (InterfaceC25623t0) this.L$0;
                C8541r.m11034b(obj);
            }
            interfaceC25623t0.setValue(obj);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitWebSnapshotView(InterfaceC4052G scope, UIKitImageView uIKitImageView) {
        super(null, null, null, 7, null);
        C19981l.m26525g(scope, "scope");
        this.scope = scope;
        this.imageView = C0558f.m1093h(uIKitImageView);
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-1273416033);
        RenderFrame(null, C1853i.m3073c(-1850242166, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView.Render.1
            @Override // p803oi.InterfaceC21237p
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                invoke(interfaceC25604n2, num.intValue());
                return Unit.f64582a;
            }

            public final void invoke(InterfaceC25604n interfaceC25604n2, int i11) {
                if ((i11 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                    interfaceC25604n2.mo31803I();
                    return;
                }
                UIKitImageView value = UIKitWebSnapshotView.this.getImageView().getValue();
                interfaceC25604n2.mo31810P(33740018);
                if (value != null) {
                    value.Render(interfaceC25604n2, 0);
                    Unit unit = Unit.f64582a;
                }
                interfaceC25604n2.mo31804J();
                UIKitWebSnapshotView.this.RenderSubViews(interfaceC25604n2, 0);
            }
        }, interfaceC25604n), interfaceC25604n, ((i10 << 6) & 896) | 48, 1);
        interfaceC25604n.mo31804J();
    }

    public final InterfaceC25623t0<UIKitImageView> getImageView() {
        return this.imageView;
    }

    public final InterfaceC4052G getScope() {
        return this.scope;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebSnapshotView
    public IView removeSnapshot() {
        this.imageView.setValue(null);
        return this;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebSnapshotView
    public void updateSnapshot(IView imageView) {
        C19981l.m26525g(imageView, "imageView");
        if (!(imageView instanceof UIKitImageView)) {
            throw new IllegalArgumentException("only UIKitImageView can be used with a snapshot view");
        }
        C4101g.m6221c(this.scope, null, null, new C161512(imageView, null), 3);
    }
}
