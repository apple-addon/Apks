package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.mediaservices.amskit.webcontainers.IView;
import com.apple.mediaservices.amskit.webcontainers.IViewEvents;
import com.apple.mediaservices.amskit.webcontainers.IWebContainerView;
import com.apple.mediaservices.amsuikit.utils.StringUtilsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p312p1.C5651c1;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0096@¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\tH\u0017¢\u0006\u0004\b\u0017\u0010\u0018R\u001f\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitWebContainerView;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "Lcom/apple/mediaservices/amskit/webcontainers/IWebContainerView;", "Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;", RadioStation.Relationship.EVENTS, "<init>", "(Lcom/apple/mediaservices/amskit/webcontainers/IViewEvents;)V", "Lcom/apple/mediaservices/amskit/webcontainers/IView;", "view", "", "replace", "(Lcom/apple/mediaservices/amskit/webcontainers/IView;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "LFj/i;", "children", "()LFj/i;", "", "isSnapshotView", "(Lcom/apple/mediaservices/amskit/webcontainers/IView;)Z", "", "depth", "", "buildTreeString", "(I)Ljava/lang/String;", "Render", "(Lz0/n;I)V", "Lz0/t0;", "containedView", "Lz0/t0;", "getContainedView", "()Lz0/t0;", "AMSUIKit_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UIKitWebContainerView extends UIKitView implements IWebContainerView {
    public static final int $stable = 8;
    private final InterfaceC7000t0<UIKitView> containedView;

    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView$children$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LFj/k;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView;", "", "<anonymous>", "(LFj/k;)V"}, k = 3, mv = {2, 1, 0})
    @p150gi.e(c = "com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView$children$1", f = "UIKitWebContainerView.kt", l = {42, 44}, m = "invokeSuspend")
    public static final class C42991 extends p150gi.h implements p308oi.p<Fj.k<? super UIKitView>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C42991(Continuation<? super C42991> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C42991 c42991 = UIKitWebContainerView.this.new C42991(continuation);
            c42991.L$0 = obj;
            return c42991;
        }

        @Override // p308oi.p
        public final Object invoke(Fj.k<? super UIKitView> kVar, Continuation<? super Unit> continuation) {
            return ((C42991) create(kVar, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x005c, code lost:
        
            if (r4 == r0) goto L20;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p020ai.r.b(r5)
                goto L5f
            L10:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L18:
                java.lang.Object r1 = r4.L$0
                Fj.k r1 = (Fj.k) r1
                p020ai.r.b(r5)
                goto L41
            L20:
                p020ai.r.b(r5)
                java.lang.Object r5 = r4.L$0
                r1 = r5
                Fj.k r1 = (Fj.k) r1
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView r5 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView.this
                z0.t0 r5 = r5.getContainedView()
                java.lang.Object r5 = r5.getValue()
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView r5 = (com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView) r5
                if (r5 == 0) goto L41
                r4.L$0 = r1
                r4.label = r3
                fi.a r5 = r1.a(r5, r4)
                if (r5 != r0) goto L41
                goto L5e
            L41:
                com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView r5 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView.this
                Fj.i r5 = com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView.access$children$s320483687(r5)
                r3 = 0
                r4.L$0 = r3
                r4.label = r2
                r1.getClass()
                java.util.Iterator r5 = r5.iterator()
                java.lang.Object r4 = r1.b(r5, r4)
                if (r4 != r0) goto L5a
                goto L5c
            L5a:
                kotlin.Unit r4 = kotlin.Unit.f62964a
            L5c:
                if (r4 != r0) goto L5f
            L5e:
                return r0
            L5f:
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView.C42991.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UIKitWebContainerView() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Render$lambda$3(UIKitWebContainerView uIKitWebContainerView, int i10, InterfaceC6988n interfaceC6988n, int i11) {
        uIKitWebContainerView.Render(interfaceC6988n, com.apple.android.music.library3.librarypin.o.m(i10 | 1));
        return Unit.f62964a;
    }

    @Override // com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitView
    public void Render(InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        final UIKitWebContainerView uIKitWebContainerView;
        C6994q c6994qI = interfaceC6988n.i(-843831651);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.C(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c6994qI.j()) {
            c6994qI.I();
            uIKitWebContainerView = this;
        } else {
            uIKitWebContainerView = this;
            uIKitWebContainerView.RenderFrame(C5651c1.a(O0.i.a.f14365a, "UIKitWebContainerView"), H0.i.c(-1122964280, true, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitWebContainerView.Render.1
                @Override // p308oi.p
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n2, Integer num) {
                    invoke(interfaceC6988n2, num.intValue());
                    return Unit.f62964a;
                }

                public final void invoke(InterfaceC6988n interfaceC6988n2, int i12) {
                    if ((i12 & 3) == 2 && interfaceC6988n2.j()) {
                        interfaceC6988n2.I();
                        return;
                    }
                    UIKitView value = UIKitWebContainerView.this.getContainedView().getValue();
                    interfaceC6988n2.P(-1131880656);
                    if (value != null) {
                        value.Render(interfaceC6988n2, 0);
                        Unit unit = Unit.f62964a;
                    }
                    interfaceC6988n2.J();
                    UIKitWebContainerView.this.RenderSubViews(interfaceC6988n2, 0);
                }
            }, c6994qI), c6994qI, ((i11 << 6) & 896) | 54, 0);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.a0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    int iIntValue = ((Integer) obj2).intValue();
                    return UIKitWebContainerView.Render$lambda$3(this.f52164a, i10, (InterfaceC6988n) obj, iIntValue);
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
    public Fj.i<UIKitView> children() {
        return new Fj.l(new C42991(null));
    }

    public final InterfaceC7000t0<UIKitView> getContainedView() {
        return this.containedView;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public final boolean isSnapshotView(IView view) {
        kotlin.jvm.internal.l.g(view, "view");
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
        InterfaceC7000t0<UIKitView> parent$AMSUIKit_release;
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
        return Unit.f62964a;
    }

    public /* synthetic */ UIKitWebContainerView(IViewEvents iViewEvents, int i10, C5263g c5263g) {
        this((i10 & 1) != 0 ? IViewEvents.INSTANCE : iViewEvents);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitWebContainerView(IViewEvents events) {
        super(null, null, events, 3, null);
        kotlin.jvm.internal.l.g(events, "events");
        this.containedView = C4.f.h(null);
    }
}
