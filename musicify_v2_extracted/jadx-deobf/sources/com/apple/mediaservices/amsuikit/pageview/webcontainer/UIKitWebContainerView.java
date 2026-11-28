package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import ai.C8541r;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.mediaservices.amskit.webcontainers.IView;
import com.apple.mediaservices.amskit.webcontainers.IViewEvents;
import com.apple.mediaservices.amskit.webcontainers.IWebContainerView;
import com.apple.mediaservices.amsuikit.utils.StringUtilsKt;
import fi.EnumC18475a;
import gi.AbstractC18780h;
import gi.InterfaceC18777e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p128Fj.AbstractC1462k;
import p128Fj.C1463l;
import p128Fj.InterfaceC1460i;
import p151H0.C1853i;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21237p;
import p808p1.C21436c1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\tH\u0017¢\u0006\u0004\b\u0017\u0010\u0018R\u001f\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebContainerView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", RadioStation.Relationship.EVENTS, "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)V", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "view", "", "replace", "(Lcom/apple/mediaservices/amskit/webcontainers/IView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LFj/i;", "children", "()LFj/i;", "", "isSnapshotView", "(Lcom/apple/mediaservices/amskit/webcontainers/IView;)Z", "", "depth", "", "buildTreeString", "(I)Ljava/lang/String;", "Render", "(Lz0/n;I)V", "Lz0/t0;", "containedView", "Lz0/t0;", "getContainedView", "()Lz0/t0;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UIKitWebContainerView extends UIKitView implements IWebContainerView {
    public static final int $stable = 8;
    private final InterfaceC25623t0<UIKitView> containedView;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView$children$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m26487d2 = {"LFj/k;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "", "<anonymous>", "(LFj/k;)V"}, m26488k = 3, m26489mv = {2, 1, 0})
    @InterfaceC18777e(m24903c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView$children$1", m24904f = "UIKitWebContainerView.kt", m24905l = {42, 44}, m24906m = "invokeSuspend")
    public static final class C161491 extends AbstractC18780h implements InterfaceC21237p<AbstractC1462k<? super UIKitView>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C161491(Continuation<? super C161491> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C161491 c161491 = UIKitWebContainerView.this.new C161491(continuation);
            c161491.L$0 = obj;
            return c161491;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(AbstractC1462k<? super UIKitView> abstractC1462k, Continuation<? super Unit> continuation) {
            return ((C161491) create(abstractC1462k, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x005c, code lost:
        
            if (r4 == r0) goto L20;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            AbstractC1462k abstractC1462k;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 == 1) {
                    abstractC1462k = (AbstractC1462k) this.L$0;
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            abstractC1462k = (AbstractC1462k) this.L$0;
            UIKitView value = UIKitWebContainerView.this.getContainedView().getValue();
            if (value != null) {
                this.L$0 = abstractC1462k;
                this.label = 1;
                if (abstractC1462k.mo2501a(value, this) != enumC18475a) {
                }
            }
            return enumC18475a;
            InterfaceC1460i interfaceC1460iChildren = UIKitWebContainerView.super.children();
            this.L$0 = null;
            this.label = 2;
            abstractC1462k.getClass();
            Object objMo2502b = abstractC1462k.mo2502b(interfaceC1460iChildren.iterator(), this);
            if (objMo2502b != enumC18475a) {
                objMo2502b = Unit.f64582a;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UIKitWebContainerView() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Render$lambda$3(UIKitWebContainerView uIKitWebContainerView, int i10, InterfaceC25604n interfaceC25604n, int i11) {
        uIKitWebContainerView.Render(interfaceC25604n, C13017o.m16738m(i10 | 1));
        return Unit.f64582a;
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        final UIKitWebContainerView uIKitWebContainerView;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-843831651);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            uIKitWebContainerView = this;
        } else {
            uIKitWebContainerView = this;
            uIKitWebContainerView.RenderFrame(C21436c1.m28181a(InterfaceC4280i.a.f14547a, "UIKitWebContainerView"), C1853i.m3073c(-1122964280, true, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView.Render.1
                @Override // p803oi.InterfaceC21237p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n2, Integer num) {
                    invoke(interfaceC25604n2, num.intValue());
                    return Unit.f64582a;
                }

                public final void invoke(InterfaceC25604n interfaceC25604n2, int i12) {
                    if ((i12 & 3) == 2 && interfaceC25604n2.mo31820j()) {
                        interfaceC25604n2.mo31803I();
                        return;
                    }
                    UIKitView value = UIKitWebContainerView.this.getContainedView().getValue();
                    interfaceC25604n2.mo31810P(-1131880656);
                    if (value != null) {
                        value.Render(interfaceC25604n2, 0);
                        Unit unit = Unit.f64582a;
                    }
                    interfaceC25604n2.mo31804J();
                    UIKitWebContainerView.this.RenderSubViews(interfaceC25604n2, 0);
                }
            }, c25613qMo31819i), c25613qMo31819i, ((i11 << 6) & 896) | 54, 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.a0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return UIKitWebContainerView.Render$lambda$3(this.f53577a, i10, (InterfaceC25604n) obj, iIntValue);
                }
            };
        }
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public String buildTreeString(int depth) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.buildTreeString(depth));
        UIKitView value = this.containedView.getValue();
        if (value != null) {
            StringBuilder sb3 = new StringBuilder("\n");
            int i10 = depth + 1;
            sb3.append(StringUtilsKt.indent(i10));
            sb3.append("[containerview]\n");
            sb2.append(sb3.toString());
            sb2.append(value.buildTreeString(i10));
        }
        return sb2.toString();
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public InterfaceC1460i<UIKitView> children() {
        return new C1463l(new C161491(null));
    }

    public final InterfaceC25623t0<UIKitView> getContainedView() {
        return this.containedView;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public final boolean isSnapshotView(IView view) {
        C19981l.m26525g(view, "view");
        if (!(view instanceof UIKitView)) {
            return false;
        }
        for (UIKitView uIKitView : ((UIKitView) view).children()) {
            if (uIKitView instanceof UIKitWebSnapshotView) {
                if (uIKitView != null) {
                    return true;
                }
                return false;
            }
        }
        uIKitView = null;
        if (uIKitView != null) {
            return true;
        }
        return false;
    }

    @Override // com.apple.mediaservices.amskit.webcontainers.IWebContainerView
    public Object replace(IView iView, Continuation<? super Unit> continuation) {
        InterfaceC25623t0<UIKitView> parent$AMSUIKit_release;
        if (!(iView instanceof UIKitView)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        try {
            if (!(iView instanceof UIKitWebView) && !isSnapshotView(iView) && !(iView instanceof UIKitErrorView)) {
                ((UIKitView) iView).debugDescription();
                IView.getViewHierarchyString$default(iView, false, 1, null);
            }
            UIKitView value = this.containedView.getValue();
            if (value != null && (parent$AMSUIKit_release = value.getParent$AMSUIKit_release()) != null) {
                parent$AMSUIKit_release.setValue(null);
            }
            this.containedView.setValue(iView);
            ((UIKitView) iView).getParent$AMSUIKit_release().setValue(this);
        } catch (Throwable unused) {
            ((UIKitView) iView).debugDescription();
        }
        return Unit.f64582a;
    }

    public /* synthetic */ UIKitWebContainerView(IViewEvents iViewEvents, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? IViewEvents.INSTANCE : iViewEvents);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitWebContainerView(IViewEvents events) {
        super(null, null, events, 3, null);
        C19981l.m26525g(events, "events");
        this.containedView = C0558f.m1093h(null);
    }
}
