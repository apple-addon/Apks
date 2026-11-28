package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import K.C1565w;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import S.O0;
import V0.C2558y;
import com.apple.mediaservices.amskit.webcontainers.ILabel;
import kotlin.Metadata;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p446w0.C1;
import p446w0.S5;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$UIKitLabelPreviewKt {
    public static final ComposableSingletons$UIKitLabelPreviewKt INSTANCE = new ComposableSingletons$UIKitLabelPreviewKt();

    /* JADX INFO: renamed from: lambda$-396038106, reason: not valid java name */
    private static p308oi.p<InterfaceC6988n, Integer, Unit> f32lambda$396038106 = new H0.h(-396038106, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.ComposableSingletons$UIKitLabelPreviewKt$lambda$-396038106$1
        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r31v0, types: [z0.n] */
        /* JADX WARN: Type inference failed for: r3v17, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r3v18, types: [com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r3v19 */
        public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
            if ((i10 & 3) == 2 && interfaceC6988n.j()) {
                interfaceC6988n.I();
                return;
            }
            O0.i.a aVar = O0.i.a.f14365a;
            float f10 = 24;
            O0.i iVarF = O0.f(C2062f1.d(aVar, 1.0f), f10);
            C2103z c2103zA = C2099x.a(C2057e.g(f10), O0.c.a.f14351n, interfaceC6988n, 54);
            int iHashCode = Long.hashCode(interfaceC6988n.m());
            J0 j0Q = interfaceC6988n.q();
            O0.i iVarC = O0.h.c(iVarF, interfaceC6988n);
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
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n);
            H1.a(interfaceC6988n, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n);
            O0.i.a aVar3 = aVar;
            S5.b("ILabel — TextAlignment", null, 0L, O1.q.k(18), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 24582, 0, 262126);
            C1.a(null, 0.0f, 0L, interfaceC6988n, 0, 7);
            interfaceC6988n.P(-1825697679);
            for (ILabel.TextAlignment textAlignment : ILabel.TextAlignment.getEntries()) {
                S5.b(textAlignment.name(), null, C2558y.f23305c, O1.q.k(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 24960, 0, 262122);
                O0.i.a aVar4 = aVar3;
                O0.i iVarF2 = O0.f(C1565w.b(C2062f1.e(aVar4, 1.0f), UIKitLabelPreviewKt.PreviewBackgroundLight, V0.a0.f23213a), 12);
                C2103z c2103zA2 = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n, 0);
                int iHashCode2 = Long.hashCode(interfaceC6988n.m());
                J0 j0Q2 = interfaceC6988n.q();
                O0.i iVarC2 = O0.h.c(iVarF2, interfaceC6988n);
                InterfaceC5563g.f66765I.getClass();
                o1.E.a aVar5 = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n.k() == null) {
                    Nj.K.g();
                    throw null;
                }
                interfaceC6988n.G();
                if (interfaceC6988n.g()) {
                    interfaceC6988n.H(aVar5);
                } else {
                    interfaceC6988n.r();
                }
                H1.c(c2103zA2, InterfaceC5563g.a.f66771f, interfaceC6988n);
                H1.c(j0Q2, InterfaceC5563g.a.f66770e, interfaceC6988n);
                H1.a(interfaceC6988n, Integer.valueOf(iHashCode2), InterfaceC5563g.a.f66772g);
                H1.b(interfaceC6988n, InterfaceC5563g.a.f66773h);
                H1.c(iVarC2, InterfaceC5563g.a.f66769d, interfaceC6988n);
                interfaceC6988n.P(5004770);
                boolean zE = interfaceC6988n.e(textAlignment.ordinal());
                ?? A2 = interfaceC6988n.A();
                if (zE || A2 == InterfaceC6988n.a.f86081a) {
                    A2 = new UIKitLabel();
                    A2.setText("The quick brown fox jumps over the lazy dog.");
                    A2.setTextAlignment(textAlignment);
                    interfaceC6988n.t(A2);
                }
                interfaceC6988n.J();
                aVar3 = aVar4;
                UIKitLabelKt.m411UIKitLabelControlNvy7gAk((UIKitLabel) A2, C2062f1.e(aVar4, 1.0f), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 48, 0, 262140);
                interfaceC6988n.u();
            }
            interfaceC6988n.J();
            interfaceC6988n.u();
        }
    }, false);

    /* JADX INFO: renamed from: getLambda$-396038106$AMSUIKit_release, reason: not valid java name */
    public final p308oi.p<InterfaceC6988n, Integer, Unit> m390getLambda$396038106$AMSUIKit_release() {
        return f32lambda$396038106;
    }
}
