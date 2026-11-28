package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import Nj.C1699g;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.webcontainers.IView;
import com.apple.mediaservices.amskit.webcontainers.IWebSnapshotView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0011\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0001\u0019B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00158\u0006¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebSnapshotView;", "LNj/G;", "scope", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;", "view", "<init>", "(LNj/G;Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;)V", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "removeSnapshot", "()Lcom/apple/mediaservices/amskit/webcontainers/IView;", "imageView", "", "updateSnapshot", "(Lcom/apple/mediaservices/amskit/webcontainers/IView;)V", "Render", "(Lz0/n;I)V", "LNj/G;", "getScope", "()LNj/G;", "Lz0/t0;", "Lz0/t0;", "getImageView", "()Lz0/t0;", "Companion", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class UIKitWebSnapshotView extends UIKitView implements IWebSnapshotView {
    private final InterfaceC7000t0<UIKitImageView> imageView;
    private final Nj.G scope;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebSnapshotView$Companion;", "", "<init>", "()V", "findUIKitImageView", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitImageView;", "uiKitView", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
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
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i11 = uIKitWebSnapshotView$Companion$findUIKitImageView$1.label;
            if (i11 == 0) {
                p020ai.r.b(objTakeSnapshot);
                Fj.f.a aVar2 = new Fj.f.a(Fj.t.J(p042bi.n.L(new UIKitView[]{uIKitView}), p042bi.v.Q(uIKitView.getSubviews())));
                while (aVar2.hasNext()) {
                    UIKitView uIKitView2 = (UIKitView) aVar2.next();
                    if (uIKitView2 instanceof UIKitWebView) {
                        uIKitWebSnapshotView$Companion$findUIKitImageView$1.label = 1;
                        objTakeSnapshot = ((UIKitWebView) uIKitView2).takeSnapshot(uIKitWebSnapshotView$Companion$findUIKitImageView$1);
                        if (objTakeSnapshot == aVar) {
                            return aVar;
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
            p020ai.r.b(objTakeSnapshot);
            Object orThrow = ((Expected) objTakeSnapshot).getOrThrow();
            kotlin.jvm.internal.l.e(orThrow, "null cannot be cast to non-null type com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitImageView");
            return (UIKitImageView) orThrow;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView$updateSnapshot$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LNj/G;", "", "<anonymous>", "(LNj/G;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView$updateSnapshot$2", f = "UIKitWebSnapshotView.kt", l = {24}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {
        final /* synthetic */ IView $imageView;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(IView iView, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$imageView = iView;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return UIKitWebSnapshotView.this.new AnonymousClass2(this.$imageView, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            InterfaceC7000t0 interfaceC7000t0;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 == 0) {
                p020ai.r.b(obj);
                InterfaceC7000t0<UIKitImageView> imageView = UIKitWebSnapshotView.this.getImageView();
                Companion companion = UIKitWebSnapshotView.INSTANCE;
                UIKitView uIKitView = (UIKitView) this.$imageView;
                this.L$0 = imageView;
                this.label = 1;
                Object objFindUIKitImageView = companion.findUIKitImageView(uIKitView, this);
                if (objFindUIKitImageView == aVar) {
                    return aVar;
                }
                obj = objFindUIKitImageView;
                interfaceC7000t0 = imageView;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC7000t0 = (InterfaceC7000t0) this.L$0;
                p020ai.r.b(obj);
            }
            interfaceC7000t0.setValue(obj);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitWebSnapshotView(Nj.G scope, UIKitImageView uIKitImageView) {
        super(null, null, null, 7, null);
        kotlin.jvm.internal.l.g(scope, "scope");
        this.scope = scope;
        this.imageView = C4.f.h(uIKitImageView);
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-1273416033);
        RenderFrame(null, H0.i.c(-1850242166, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebSnapshotView.Render.1
            @Override // p308oi.p
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                invoke(interfaceC6988n2, num.intValue());
                return Unit.f62964a;
            }

            public final void invoke(InterfaceC6988n interfaceC6988n2, int i11) {
                if ((i11 & 3) == 2 && interfaceC6988n2.j()) {
                    interfaceC6988n2.I();
                    return;
                }
                UIKitImageView value = UIKitWebSnapshotView.this.getImageView().getValue();
                interfaceC6988n2.P(33740018);
                if (value != null) {
                    value.Render(interfaceC6988n2, 0);
                    Unit unit = Unit.f62964a;
                }
                interfaceC6988n2.J();
                UIKitWebSnapshotView.this.RenderSubViews(interfaceC6988n2, 0);
            }
        }, interfaceC6988n), interfaceC6988n, ((i10 << 6) & 896) | 48, 1);
        interfaceC6988n.J();
    }

    public final InterfaceC7000t0<UIKitImageView> getImageView() {
        return this.imageView;
    }

    public final Nj.G getScope() {
        return this.scope;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebSnapshotView
    public IView removeSnapshot() {
        this.imageView.setValue(null);
        return this;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebSnapshotView
    public void updateSnapshot(IView imageView) {
        kotlin.jvm.internal.l.g(imageView, "imageView");
        if (!(imageView instanceof UIKitImageView)) {
            throw new IllegalArgumentException("only UIKitImageView can be used with a snapshot view");
        }
        C1699g.c(this.scope, null, null, new AnonymousClass2(imageView, null), 3);
    }
}
