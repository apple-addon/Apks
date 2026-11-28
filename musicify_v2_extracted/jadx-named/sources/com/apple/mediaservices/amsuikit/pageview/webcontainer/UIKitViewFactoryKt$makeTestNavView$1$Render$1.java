package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import bi.C10083v;
import com.apple.mediaservices.amskit.webcontainers.INavigationView;
import com.apple.mediaservices.amskit.webcontainers.IView;
import com.apple.mediaservices.amskit.webcontainers.IViewEvents;
import com.google.android.exoplayer2.C16311C;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.Unit;
import p118F9.C1365k;
import p292Nj.C4060K;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5641x;
import p377S.C5647z;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p920w0.C23941L;
import p920w0.C23995S5;
import p920w0.C24199t5;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UIKitViewFactoryKt$makeTestNavView$1$Render$1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
    final /* synthetic */ PageInfo $pageInfo;
    final /* synthetic */ InterfaceC4052G $scope;
    final /* synthetic */ Stack<UIKitView> $viewStack;
    final /* synthetic */ UIKitViewFactoryKt.C161461 this$0;

    public UIKitViewFactoryKt$makeTestNavView$1$Render$1(UIKitViewFactoryKt.C161461 c161461, PageInfo pageInfo, Stack<UIKitView> stack, InterfaceC4052G interfaceC4052G) {
        this.this$0 = c161461;
        this.$pageInfo = pageInfo;
        this.$viewStack = stack;
        this.$scope = interfaceC4052G;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$12$lambda$11$lambda$10(PageInfo pageInfo) {
        IView parent = pageInfo.getParent();
        if (parent != null) {
            parent.dismiss(pageInfo.getAnimated().getValue().booleanValue());
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$12$lambda$2$lambda$1$lambda$0(PageInfo pageInfo, boolean z10) {
        pageInfo.getAnimated().setValue(Boolean.valueOf(z10));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$12$lambda$4$lambda$3(PageInfo pageInfo, Stack stack, InterfaceC4052G interfaceC4052G) {
        UIKitView uIKitViewMakeTestNavView = UIKitViewFactoryKt.makeTestNavView(PageInfo.copy$default(pageInfo, pageInfo.getPushCount() + 1, 0, null, null, null, null, 62, null), stack);
        stack.push(uIKitViewMakeTestNavView);
        C4101g.m6221c(interfaceC4052G, null, null, new UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$2$1$1(pageInfo, uIKitViewMakeTestNavView, null), 3);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$12$lambda$6$lambda$5(Stack stack, InterfaceC4052G interfaceC4052G, PageInfo pageInfo) {
        stack.pop();
        C4101g.m6221c(interfaceC4052G, null, null, new UIKitViewFactoryKt$makeTestNavView$1$Render$1$1$3$1$1(pageInfo, (UIKitView) C10083v.m14456l0(stack), null), 3);
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$12$lambda$9$lambda$8(PageInfo pageInfo, InterfaceC4052G interfaceC4052G) {
        INavigationView iNavigationViewMakeNavigationView = pageInfo.getFactory().makeNavigationView(IViewEvents.INSTANCE);
        Stack stack = new Stack();
        UIKitView uIKitViewMakeTestNavView = UIKitViewFactoryKt.makeTestNavView(PageInfo.copy$default(pageInfo, 0, pageInfo.getPageCount() + 1, iNavigationViewMakeNavigationView, null, pageInfo.getNavigationView(), null, 40, null), stack);
        stack.add(uIKitViewMakeTestNavView);
        C4101g.m6221c(interfaceC4052G, null, null, new C16147x40a50f2(iNavigationViewMakeNavigationView, uIKitViewMakeTestNavView, pageInfo, null), 3);
        pageInfo.getNavigationView().present(iNavigationViewMakeNavigationView, pageInfo.getAnimated().getValue().booleanValue());
        return Unit.f64582a;
    }

    @Override // p803oi.InterfaceC21237p
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        invoke(interfaceC25604n, num.intValue());
        return Unit.f64582a;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0230  */
    /* JADX WARN: Code duplicated, block: B:40:0x0232  */
    /* JADX WARN: Code duplicated, block: B:44:0x0261  */
    /* JADX WARN: Code duplicated, block: B:48:0x0294  */
    public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
        Object obj;
        boolean z10;
        boolean zMo31797C;
        Object objMo31795A;
        boolean zMo31797C2;
        Object objMo31795A2;
        if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
            interfaceC25604n.mo31803I();
            return;
        }
        C4276e.a aVar = InterfaceC4274c.a.f14533n;
        final PageInfo pageInfo = this.$pageInfo;
        final Stack<UIKitView> stack = this.$viewStack;
        final InterfaceC4052G interfaceC4052G = this.$scope;
        InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
        C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, aVar, interfaceC25604n, 48);
        int iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar2, interfaceC25604n);
        InterfaceC21000g.f68439I.getClass();
        C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
        if (interfaceC25604n.mo31821k() == null) {
            C4060K.m6155g();
            throw null;
        }
        interfaceC25604n.mo31801G();
        if (interfaceC25604n.mo31817g()) {
            interfaceC25604n.mo31802H(aVar3);
        } else {
            interfaceC25604n.mo31828r();
        }
        InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
        C25528H1.m31692c(c5647zM8244a, cVar, interfaceC25604n);
        InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
        C25528H1.m31692c(interfaceC25533J0Mo31827q, eVar, interfaceC25604n);
        Integer numValueOf = Integer.valueOf(iHashCode);
        InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
        C25528H1.m31690a(interfaceC25604n, numValueOf, bVar);
        InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
        C25528H1.m31691b(interfaceC25604n, c26255a);
        InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
        C25528H1.m31692c(interfaceC4280iM6435c, dVar, interfaceC25604n);
        C23995S5.m30325b("page: " + pageInfo.getPageCount() + ", pushCount: " + pageInfo.getPushCount(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n, 0, 0, 262142);
        C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14529j, interfaceC25604n, 0);
        int iHashCode2 = Long.hashCode(interfaceC25604n.mo31823m());
        InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n.mo31827q();
        InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(aVar2, interfaceC25604n);
        if (interfaceC25604n.mo31821k() == null) {
            C4060K.m6155g();
            throw null;
        }
        interfaceC25604n.mo31801G();
        if (interfaceC25604n.mo31817g()) {
            interfaceC25604n.mo31802H(aVar3);
        } else {
            interfaceC25604n.mo31828r();
        }
        C25528H1.m31692c(c5574a1M8172a, cVar, interfaceC25604n);
        C25528H1.m31692c(interfaceC25533J0Mo31827q2, eVar, interfaceC25604n);
        C1365k.m2301e(iHashCode2, interfaceC25604n, bVar, interfaceC25604n, c26255a);
        C25528H1.m31692c(interfaceC4280iM6435c2, dVar, interfaceC25604n);
        C23995S5.m30325b("Animated", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n, 6, 0, 262142);
        boolean zBooleanValue = pageInfo.getAnimated().getValue().booleanValue();
        interfaceC25604n.mo31810P(5004770);
        boolean zMo31797C3 = interfaceC25604n.mo31797C(pageInfo);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        Object obj2 = InterfaceC25604n.a.f87992a;
        if (zMo31797C3 || objMo31795A3 == obj2) {
            objMo31795A3 = new C16123U(pageInfo, 0);
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        interfaceC25604n.mo31804J();
        C24199t5.m30433a(zBooleanValue, (InterfaceC21233l) objMo31795A3, null, false, null, interfaceC25604n, 0, 124);
        interfaceC25604n.mo31831u();
        interfaceC25604n.mo31810P(-1746271574);
        boolean zMo31797C4 = interfaceC25604n.mo31797C(pageInfo) | interfaceC25604n.mo31797C(stack) | interfaceC25604n.mo31797C(interfaceC4052G);
        Object objMo31795A4 = interfaceC25604n.mo31795A();
        if (zMo31797C4 || objMo31795A4 == obj2) {
            objMo31795A4 = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.V
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    return UIKitViewFactoryKt$makeTestNavView$1$Render$1.invoke$lambda$12$lambda$4$lambda$3(pageInfo, stack, interfaceC4052G);
                }
            };
            interfaceC25604n.mo31830t(objMo31795A4);
        }
        interfaceC25604n.mo31804J();
        ComposableSingletons$UIKitViewFactoryKt composableSingletons$UIKitViewFactoryKt = ComposableSingletons$UIKitViewFactoryKt.INSTANCE;
        C23941L.m30292a((InterfaceC21222a) objMo31795A4, null, false, null, null, null, null, null, null, composableSingletons$UIKitViewFactoryKt.m32697getLambda$1903357842$AMSUIKit_release(), interfaceC25604n, C16311C.ENCODING_PCM_32BIT, 510);
        interfaceC25604n.mo31810P(-1746271574);
        boolean zMo31797C5 = interfaceC25604n.mo31797C(stack) | interfaceC25604n.mo31797C(interfaceC4052G) | interfaceC25604n.mo31797C(pageInfo);
        Object objMo31795A5 = interfaceC25604n.mo31795A();
        if (!zMo31797C5) {
            obj = obj2;
            if (objMo31795A5 == obj) {
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A5;
            interfaceC25604n.mo31804J();
            if (pageInfo.getPushCount() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            Object obj3 = obj;
            C23941L.m30292a(interfaceC21222a, null, z10, null, null, null, null, null, null, composableSingletons$UIKitViewFactoryKt.getLambda$754858341$AMSUIKit_release(), interfaceC25604n, C16311C.ENCODING_PCM_32BIT, 506);
            interfaceC25604n.mo31810P(-1633490746);
            zMo31797C = interfaceC25604n.mo31797C(pageInfo) | interfaceC25604n.mo31797C(interfaceC4052G);
            objMo31795A = interfaceC25604n.mo31795A();
            if (zMo31797C || objMo31795A == obj3) {
                objMo31795A = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.X
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return UIKitViewFactoryKt$makeTestNavView$1$Render$1.invoke$lambda$12$lambda$9$lambda$8(pageInfo, interfaceC4052G);
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A);
            }
            interfaceC25604n.mo31804J();
            C23941L.m30292a((InterfaceC21222a) objMo31795A, null, false, null, null, null, null, null, null, composableSingletons$UIKitViewFactoryKt.m32698getLambda$701554714$AMSUIKit_release(), interfaceC25604n, C16311C.ENCODING_PCM_32BIT, 510);
            interfaceC25604n.mo31810P(5004770);
            zMo31797C2 = interfaceC25604n.mo31797C(pageInfo);
            objMo31795A2 = interfaceC25604n.mo31795A();
            if (zMo31797C2 || objMo31795A2 == obj3) {
                objMo31795A2 = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.Y
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return UIKitViewFactoryKt$makeTestNavView$1$Render$1.invoke$lambda$12$lambda$11$lambda$10(pageInfo);
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A2);
            }
            interfaceC25604n.mo31804J();
            C23941L.m30292a((InterfaceC21222a) objMo31795A2, null, false, null, null, null, null, null, null, composableSingletons$UIKitViewFactoryKt.getLambda$2136999527$AMSUIKit_release(), interfaceC25604n, C16311C.ENCODING_PCM_32BIT, 510);
            interfaceC25604n.mo31831u();
            this.this$0.RenderSubViews(interfaceC25604n, 0);
        }
        obj = obj2;
        objMo31795A5 = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.W
            @Override // p803oi.InterfaceC21222a
            public final Object invoke() {
                return UIKitViewFactoryKt$makeTestNavView$1$Render$1.invoke$lambda$12$lambda$6$lambda$5(stack, interfaceC4052G, pageInfo);
            }
        };
        interfaceC25604n.mo31830t(objMo31795A5);
        InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A5;
        interfaceC25604n.mo31804J();
        if (pageInfo.getPushCount() != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Object obj4 = obj;
        C23941L.m30292a(interfaceC21222a2, null, z10, null, null, null, null, null, null, composableSingletons$UIKitViewFactoryKt.getLambda$754858341$AMSUIKit_release(), interfaceC25604n, C16311C.ENCODING_PCM_32BIT, 506);
        interfaceC25604n.mo31810P(-1633490746);
        zMo31797C = interfaceC25604n.mo31797C(pageInfo) | interfaceC25604n.mo31797C(interfaceC4052G);
        objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31797C) {
            objMo31795A = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.X
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    return UIKitViewFactoryKt$makeTestNavView$1$Render$1.invoke$lambda$12$lambda$9$lambda$8(pageInfo, interfaceC4052G);
                }
            };
            interfaceC25604n.mo31830t(objMo31795A);
        } else {
            objMo31795A = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.X
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    return UIKitViewFactoryKt$makeTestNavView$1$Render$1.invoke$lambda$12$lambda$9$lambda$8(pageInfo, interfaceC4052G);
                }
            };
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        C23941L.m30292a((InterfaceC21222a) objMo31795A, null, false, null, null, null, null, null, null, composableSingletons$UIKitViewFactoryKt.m32698getLambda$701554714$AMSUIKit_release(), interfaceC25604n, C16311C.ENCODING_PCM_32BIT, 510);
        interfaceC25604n.mo31810P(5004770);
        zMo31797C2 = interfaceC25604n.mo31797C(pageInfo);
        objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31797C2) {
            objMo31795A2 = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.Y
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    return UIKitViewFactoryKt$makeTestNavView$1$Render$1.invoke$lambda$12$lambda$11$lambda$10(pageInfo);
                }
            };
            interfaceC25604n.mo31830t(objMo31795A2);
        } else {
            objMo31795A2 = new InterfaceC21222a() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.Y
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    return UIKitViewFactoryKt$makeTestNavView$1$Render$1.invoke$lambda$12$lambda$11$lambda$10(pageInfo);
                }
            };
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31804J();
        C23941L.m30292a((InterfaceC21222a) objMo31795A2, null, false, null, null, null, null, null, null, composableSingletons$UIKitViewFactoryKt.getLambda$2136999527$AMSUIKit_release(), interfaceC25604n, C16311C.ENCODING_PCM_32BIT, 510);
        interfaceC25604n.mo31831u();
        this.this$0.RenderSubViews(interfaceC25604n, 0);
    }
}
