package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import I.C1239g;
import I.C1251m;
import K.C1565w;
import S.C2076l;
import S.D0;
import kotlin.Metadata;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p506z0.D1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class UIKitView$Companion$RenderFrame$1 implements p308oi.p<InterfaceC6988n, Integer, Unit> {
    final /* synthetic */ p308oi.p<InterfaceC6988n, Integer, Unit> $block;
    final /* synthetic */ O0.i $modifier;
    final /* synthetic */ UIKitView $view;

    /* JADX WARN: Multi-variable type inference failed */
    public UIKitView$Companion$RenderFrame$1(UIKitView uIKitView, O0.i iVar, p308oi.p<? super InterfaceC6988n, ? super Integer, Unit> pVar) {
        this.$view = uIKitView;
        this.$modifier = iVar;
        this.$block = pVar;
    }

    private static final float invoke$lambda$1(D1<Float> d10) {
        return d10.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final O1.j invoke$lambda$3$lambda$2(Frame frame, O1.c offset) {
        kotlin.jvm.internal.l.g(offset, "$this$offset");
        int iX0 = offset.x0(frame.m402getXD9Ej5fM());
        return new O1.j((((long) offset.x0(frame.m403getYD9Ej5fM())) & 4294967295L) | (((long) iX0) << 32));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(long j10, p447w1.L semantics) {
        kotlin.jvm.internal.l.g(semantics, "$this$semantics");
        UIKitViewKt.m418setAmsViewBackgroundColor4WTKRHQ(semantics, j10);
        return Unit.f62964a;
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        invoke(interfaceC6988n, num.intValue());
        return Unit.f62964a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
        if ((i10 & 3) == 2 && interfaceC6988n.j()) {
            interfaceC6988n.I();
            return;
        }
        interfaceC6988n.P(271171870);
        UIKitView.AlphaAnimation alphaAnimation = (UIKitView.AlphaAnimation) this.$view._alphaAnimation.getValue();
        D1 d1B = C1239g.b((float) alphaAnimation.getAlpha(), C1251m.f((int) Hj.a.n(alphaAnimation.m417getTimeUwyO8pc()), 0, null, 6), null, interfaceC6988n, 0, 28);
        interfaceC6988n.J();
        final Frame frame = (Frame) this.$view._frame.getValue();
        final long jMo404toAndroidColorWaAFU9c = ((UIKitColor) this.$view._backgroundColor.getValue()).mo404toAndroidColorWaAFU9c(interfaceC6988n, 0);
        O0.i.a aVar = O0.i.a.f14365a;
        interfaceC6988n.P(5004770);
        boolean zO = interfaceC6988n.O(frame);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (zO || objA == obj) {
            objA = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.N
                @Override // p308oi.l
                public final Object invoke(Object obj2) {
                    return UIKitView$Companion$RenderFrame$1.invoke$lambda$3$lambda$2(frame, (O1.c) obj2);
                }
            };
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        O0.i iVarB = C1565w.b(R6.b.d(D0.a(aVar, (p308oi.l) objA), invoke$lambda$1(d1B)), jMo404toAndroidColorWaAFU9c, V0.a0.f23213a);
        interfaceC6988n.P(5004770);
        boolean zF = interfaceC6988n.f(jMo404toAndroidColorWaAFU9c);
        Object objA2 = interfaceC6988n.A();
        if (zF || objA2 == obj) {
            objA2 = new p308oi.l() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.O
                @Override // p308oi.l
                public final Object invoke(Object obj2) {
                    return UIKitView$Companion$RenderFrame$1.invoke$lambda$5$lambda$4(jMo404toAndroidColorWaAFU9c, (p447w1.L) obj2);
                }
            };
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        O0.i iVarD1 = p447w1.v.b(iVarB, false, (p308oi.l) objA2).d1(this.$modifier);
        p308oi.p<InterfaceC6988n, Integer, Unit> pVar = this.$block;
        InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, true);
        int iHashCode = Long.hashCode(interfaceC6988n.m());
        J0 j0Q = interfaceC6988n.q();
        O0.i iVarC = O0.h.c(iVarD1, interfaceC6988n);
        InterfaceC5563g.f66765I.getClass();
        o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
        if (interfaceC6988n.k() == null) {
            Nj.K.g();
            throw null;
        }
        interfaceC6988n.G();
        if (interfaceC6988n.g()) {
            interfaceC6988n.H(aVar2);
        } else {
            interfaceC6988n.r();
        }
        H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n);
        H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n);
        H1.a(interfaceC6988n, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
        H1.b(interfaceC6988n, InterfaceC5563g.a.f66773h);
        H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n);
        pVar.invoke(interfaceC6988n, 0);
        interfaceC6988n.u();
    }
}
