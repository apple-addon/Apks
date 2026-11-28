package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import Nj.C1699g;
import S.C2047a1;
import S.C2057e;
import S.C2099x;
import S.C2103z;
import S.Y0;
import com.apple.mediaservices.amskit.webcontainers.INavigationView;
import com.apple.mediaservices.amskit.webcontainers.IView;
import com.apple.mediaservices.amskit.webcontainers.IViewEvents;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p446w0.C6503t5;
import p446w0.S5;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class UIKitViewFactoryKt$makeTestNavView$1$Render$1 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
    final /* synthetic */ PageInfo $pageInfo;
    final /* synthetic */ Nj.G $scope;
    final /* synthetic */ Stack<UIKitView> $viewStack;
    final /* synthetic */ UIKitViewFactoryKt.C42981 this$0;

    public UIKitViewFactoryKt$makeTestNavView$1$Render$1(UIKitViewFactoryKt.C42981 c42981, PageInfo pageInfo, Stack<UIKitView> stack, Nj.G g10) {
        this.this$0 = c42981;
        this.$pageInfo = pageInfo;
        this.$viewStack = stack;
        this.$scope = g10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$12$lambda$11$lambda$10(PageInfo pageInfo) {
        IView parent = pageInfo.getParent();
        if (parent != null) {
            parent.dismiss(pageInfo.getAnimated().getValue().booleanValue());
        }
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$12$lambda$2$lambda$1$lambda$0(PageInfo pageInfo, boolean z10) {
        pageInfo.getAnimated().setValue(Boolean.valueOf(z10));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$12$lambda$4$lambda$3(PageInfo pageInfo, Stack stack, Nj.G g10) {
        UIKitView uIKitViewMakeTestNavView = UIKitViewFactoryKt.makeTestNavView(PageInfo.copy$default(pageInfo, pageInfo.getPushCount() + 1, 0, null, null, null, null, 62, null), stack);
        stack.push(uIKitViewMakeTestNavView);
        C1699g.c(g10, null, null, new UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$2$1$1(pageInfo, uIKitViewMakeTestNavView, null), 3);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$12$lambda$6$lambda$5(Stack stack, Nj.G g10, PageInfo pageInfo) {
        stack.pop();
        C1699g.c(g10, null, null, new UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$3$1$1(pageInfo, (UIKitView) p042bi.v.l0(stack), null), 3);
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$12$lambda$9$lambda$8(PageInfo pageInfo, Nj.G g10) {
        INavigationView iNavigationViewMakeNavigationView = pageInfo.getFactory().makeNavigationView(IViewEvents.INSTANCE);
        Stack stack = new Stack();
        UIKitView uIKitViewMakeTestNavView = UIKitViewFactoryKt.makeTestNavView(PageInfo.copy$default(pageInfo, 0, pageInfo.getPageCount() + 1, iNavigationViewMakeNavigationView, null, pageInfo.getNavigationView(), null, 40, null), stack);
        stack.add(uIKitViewMakeTestNavView);
        C1699g.c(g10, null, null, new UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$4$1$newNavView$1$1(iNavigationViewMakeNavigationView, uIKitViewMakeTestNavView, pageInfo, null), 3);
        pageInfo.getNavigationView().present(iNavigationViewMakeNavigationView, pageInfo.getAnimated().getValue().booleanValue());
        return Unit.f62964a;
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        invoke(interfaceC6988n, num.intValue());
        return Unit.f62964a;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0230  */
    /* JADX WARN: Code duplicated, block: B:40:0x0232  */
    /* JADX WARN: Code duplicated, block: B:44:0x0261  */
    /* JADX WARN: Code duplicated, block: B:48:0x0294  */
    public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
        Object obj;
        boolean z10;
        boolean zC;
        Object objA;
        boolean zC2;
        Object objA2;
        if ((i10 & 3) == 2 && interfaceC6988n.j()) {
            interfaceC6988n.I();
            return;
        }
        O0.e.a aVar = O0.c.a.f14351n;
        final PageInfo pageInfo = this.$pageInfo;
        final Stack<UIKitView> stack = this.$viewStack;
        final Nj.G g10 = this.$scope;
        O0.i.a aVar2 = O0.i.a.f14365a;
        C2103z c2103zA = C2099x.a(C2057e.f18733c, aVar, interfaceC6988n, 48);
        int iHashCode = Long.hashCode(interfaceC6988n.m());
        J0 j0Q = interfaceC6988n.q();
        O0.i iVarC = O0.h.c(aVar2, interfaceC6988n);
        InterfaceC5563g.f66765I.getClass();
        o1.E.a aVar3 = InterfaceC5563g.a.f66767b;
        if (interfaceC6988n.k() == null) {
            Nj.K.g();
            throw null;
        }
        interfaceC6988n.G();
        if (interfaceC6988n.g()) {
            interfaceC6988n.H(aVar3);
        } else {
            interfaceC6988n.r();
        }
        InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
        H1.c(c2103zA, cVar, interfaceC6988n);
        InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
        H1.c(j0Q, eVar, interfaceC6988n);
        Integer numValueOf = Integer.valueOf(iHashCode);
        InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
        H1.a(interfaceC6988n, numValueOf, bVar);
        InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
        H1.b(interfaceC6988n, c0784a);
        InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
        H1.c(iVarC, dVar, interfaceC6988n);
        S5.b("page: " + pageInfo.getPageCount() + ", pushCount: " + pageInfo.getPushCount(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 0, 0, 262142);
        C2047a1 c2047a1A = Y0.a(C2057e.f18731a, O0.c.a.f14348j, interfaceC6988n, 0);
        int iHashCode2 = Long.hashCode(interfaceC6988n.m());
        J0 j0Q2 = interfaceC6988n.q();
        O0.i iVarC2 = O0.h.c(aVar2, interfaceC6988n);
        if (interfaceC6988n.k() == null) {
            Nj.K.g();
            throw null;
        }
        interfaceC6988n.G();
        if (interfaceC6988n.g()) {
            interfaceC6988n.H(aVar3);
        } else {
            interfaceC6988n.r();
        }
        H1.c(c2047a1A, cVar, interfaceC6988n);
        H1.c(j0Q2, eVar, interfaceC6988n);
        F9.k.e(iHashCode2, interfaceC6988n, bVar, interfaceC6988n, c0784a);
        H1.c(iVarC2, dVar, interfaceC6988n);
        S5.b("Animated", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 6, 0, 262142);
        boolean zBooleanValue = pageInfo.getAnimated().getValue().booleanValue();
        interfaceC6988n.P(5004770);
        boolean zC3 = interfaceC6988n.C(pageInfo);
        Object objA3 = interfaceC6988n.A();
        Object obj2 = InterfaceC6988n.a.f86081a;
        if (zC3 || objA3 == obj2) {
            objA3 = new U(pageInfo, 0);
            interfaceC6988n.t(objA3);
        }
        interfaceC6988n.J();
        C6503t5.a(zBooleanValue, (p308oi.l) objA3, null, false, null, interfaceC6988n, 0, 124);
        interfaceC6988n.u();
        interfaceC6988n.P(-1746271574);
        boolean zC4 = interfaceC6988n.C(pageInfo) | interfaceC6988n.C(stack) | interfaceC6988n.C(g10);
        Object objA4 = interfaceC6988n.A();
        if (zC4 || objA4 == obj2) {
            objA4 = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.V
                @Override // p308oi.a
                public final Object invoke() {
                    return UIKitViewFactoryKt$makeTestNavView$1$Render$1.invoke$lambda$12$lambda$4$lambda$3(pageInfo, stack, g10);
                }
            };
            interfaceC6988n.t(objA4);
        }
        interfaceC6988n.J();
        ComposableSingletons$UIKitViewFactoryKt composableSingletons$UIKitViewFactoryKt = ComposableSingletons$UIKitViewFactoryKt.INSTANCE;
        p446w0.L.a((p308oi.a) objA4, null, false, null, null, null, null, null, null, composableSingletons$UIKitViewFactoryKt.m392getLambda$1903357842$AMSUIKit_release(), interfaceC6988n, com.google.android.exoplayer2.C.ENCODING_PCM_32BIT, 510);
        interfaceC6988n.P(-1746271574);
        boolean zC5 = interfaceC6988n.C(stack) | interfaceC6988n.C(g10) | interfaceC6988n.C(pageInfo);
        Object objA5 = interfaceC6988n.A();
        if (!zC5) {
            obj = obj2;
            if (objA5 == obj) {
            }
            p308oi.a aVar4 = (p308oi.a) objA5;
            interfaceC6988n.J();
            if (pageInfo.getPushCount() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            Object obj3 = obj;
            p446w0.L.a(aVar4, null, z10, null, null, null, null, null, null, composableSingletons$UIKitViewFactoryKt.getLambda$754858341$AMSUIKit_release(), interfaceC6988n, com.google.android.exoplayer2.C.ENCODING_PCM_32BIT, 506);
            interfaceC6988n.P(-1633490746);
            zC = interfaceC6988n.C(pageInfo) | interfaceC6988n.C(g10);
            objA = interfaceC6988n.A();
            if (zC || objA == obj3) {
                objA = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.X
                    @Override // p308oi.a
                    public final Object invoke() {
                        return UIKitViewFactoryKt$makeTestNavView$1$Render$1.invoke$lambda$12$lambda$9$lambda$8(pageInfo, g10);
                    }
                };
                interfaceC6988n.t(objA);
            }
            interfaceC6988n.J();
            p446w0.L.a((p308oi.a) objA, null, false, null, null, null, null, null, null, composableSingletons$UIKitViewFactoryKt.m393getLambda$701554714$AMSUIKit_release(), interfaceC6988n, com.google.android.exoplayer2.C.ENCODING_PCM_32BIT, 510);
            interfaceC6988n.P(5004770);
            zC2 = interfaceC6988n.C(pageInfo);
            objA2 = interfaceC6988n.A();
            if (zC2 || objA2 == obj3) {
                objA2 = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.Y
                    @Override // p308oi.a
                    public final Object invoke() {
                        return UIKitViewFactoryKt$makeTestNavView$1$Render$1.invoke$lambda$12$lambda$11$lambda$10(pageInfo);
                    }
                };
                interfaceC6988n.t(objA2);
            }
            interfaceC6988n.J();
            p446w0.L.a((p308oi.a) objA2, null, false, null, null, null, null, null, null, composableSingletons$UIKitViewFactoryKt.getLambda$2136999527$AMSUIKit_release(), interfaceC6988n, com.google.android.exoplayer2.C.ENCODING_PCM_32BIT, 510);
            interfaceC6988n.u();
            this.this$0.RenderSubViews(interfaceC6988n, 0);
        }
        obj = obj2;
        objA5 = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.W
            @Override // p308oi.a
            public final Object invoke() {
                return UIKitViewFactoryKt$makeTestNavView$1$Render$1.invoke$lambda$12$lambda$6$lambda$5(stack, g10, pageInfo);
            }
        };
        interfaceC6988n.t(objA5);
        p308oi.a aVar5 = (p308oi.a) objA5;
        interfaceC6988n.J();
        if (pageInfo.getPushCount() != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Object obj4 = obj;
        p446w0.L.a(aVar5, null, z10, null, null, null, null, null, null, composableSingletons$UIKitViewFactoryKt.getLambda$754858341$AMSUIKit_release(), interfaceC6988n, com.google.android.exoplayer2.C.ENCODING_PCM_32BIT, 506);
        interfaceC6988n.P(-1633490746);
        zC = interfaceC6988n.C(pageInfo) | interfaceC6988n.C(g10);
        objA = interfaceC6988n.A();
        if (zC) {
            objA = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.X
                @Override // p308oi.a
                public final Object invoke() {
                    return UIKitViewFactoryKt$makeTestNavView$1$Render$1.invoke$lambda$12$lambda$9$lambda$8(pageInfo, g10);
                }
            };
            interfaceC6988n.t(objA);
        } else {
            objA = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.X
                @Override // p308oi.a
                public final Object invoke() {
                    return UIKitViewFactoryKt$makeTestNavView$1$Render$1.invoke$lambda$12$lambda$9$lambda$8(pageInfo, g10);
                }
            };
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        p446w0.L.a((p308oi.a) objA, null, false, null, null, null, null, null, null, composableSingletons$UIKitViewFactoryKt.m393getLambda$701554714$AMSUIKit_release(), interfaceC6988n, com.google.android.exoplayer2.C.ENCODING_PCM_32BIT, 510);
        interfaceC6988n.P(5004770);
        zC2 = interfaceC6988n.C(pageInfo);
        objA2 = interfaceC6988n.A();
        if (zC2) {
            objA2 = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.Y
                @Override // p308oi.a
                public final Object invoke() {
                    return UIKitViewFactoryKt$makeTestNavView$1$Render$1.invoke$lambda$12$lambda$11$lambda$10(pageInfo);
                }
            };
            interfaceC6988n.t(objA2);
        } else {
            objA2 = new p308oi.a() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.Y
                @Override // p308oi.a
                public final Object invoke() {
                    return UIKitViewFactoryKt$makeTestNavView$1$Render$1.invoke$lambda$12$lambda$11$lambda$10(pageInfo);
                }
            };
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        p446w0.L.a((p308oi.a) objA2, null, false, null, null, null, null, null, null, composableSingletons$UIKitViewFactoryKt.getLambda$2136999527$AMSUIKit_release(), interfaceC6988n, com.google.android.exoplayer2.C.ENCODING_PCM_32BIT, 510);
        interfaceC6988n.u();
        this.this$0.RenderSubViews(interfaceC6988n, 0);
    }
}
