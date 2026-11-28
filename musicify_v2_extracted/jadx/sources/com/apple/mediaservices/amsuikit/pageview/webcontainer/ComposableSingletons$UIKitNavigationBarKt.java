package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import H.InterfaceC1175m;
import S.C2047a1;
import S.C2057e;
import S.Y0;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import p291o1.InterfaceC5563g;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$UIKitNavigationBarKt {
    public static final ComposableSingletons$UIKitNavigationBarKt INSTANCE = new ComposableSingletons$UIKitNavigationBarKt();

    /* JADX INFO: renamed from: lambda$-1059190494, reason: not valid java name */
    private static p308oi.r<InterfaceC1175m, List<? extends UIKitBarButtonItem>, InterfaceC6988n, Integer, Unit> f33lambda$1059190494 = new H0.h(-1059190494, new p308oi.r<InterfaceC1175m, List<? extends UIKitBarButtonItem>, InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.ComposableSingletons$UIKitNavigationBarKt$lambda$-1059190494$1
        @Override // p308oi.r
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1175m interfaceC1175m, List<? extends UIKitBarButtonItem> list, InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC1175m, list, interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(InterfaceC1175m AnimatedContent, List<? extends UIKitBarButtonItem> list, InterfaceC6988n interfaceC6988n, int i10) {
            kotlin.jvm.internal.l.g(AnimatedContent, "$this$AnimatedContent");
            if (list == null) {
                return;
            }
            O0.e.b bVar = O0.c.a.f14349k;
            O0.i.a aVar = O0.i.a.f14365a;
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, bVar, interfaceC6988n, 48);
            int iHashCode = Long.hashCode(interfaceC6988n.m());
            J0 j0Q = interfaceC6988n.q();
            O0.i iVarC = O0.h.c(aVar, interfaceC6988n);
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
            H1.c(c2047a1A, InterfaceC5563g.a.f66771f, interfaceC6988n);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n);
            H1.a(interfaceC6988n, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n);
            interfaceC6988n.P(161394623);
            Iterator<? extends UIKitBarButtonItem> it = list.iterator();
            while (it.hasNext()) {
                it.next().Render(interfaceC6988n, 0);
            }
            interfaceC6988n.J();
            interfaceC6988n.u();
        }
    }, false);

    /* JADX INFO: renamed from: getLambda$-1059190494$AMSUIKit_release, reason: not valid java name */
    public final p308oi.r<InterfaceC1175m, List<? extends UIKitBarButtonItem>, InterfaceC6988n, Integer, Unit> m391getLambda$1059190494$AMSUIKit_release() {
        return f33lambda$1059190494;
    }
}
