package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import K.C1565w;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2099x;
import S.C2103z;
import S.O0;
import S.Y0;
import V0.C2558y;
import kotlin.Metadata;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p291o1.InterfaceC5563g;
import p446w0.C1;
import p446w0.S5;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$UIKitActivityIndicatorViewPreviewKt {
    public static final ComposableSingletons$UIKitActivityIndicatorViewPreviewKt INSTANCE = new ComposableSingletons$UIKitActivityIndicatorViewPreviewKt();

    /* JADX INFO: renamed from: lambda$-447410936, reason: not valid java name */
    private static p308oi.p<InterfaceC6988n, Integer, Unit> f28lambda$447410936 = new H0.h(-447410936, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.ComposableSingletons$UIKitActivityIndicatorViewPreviewKt$lambda$-447410936$1
        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
            o1.E.a aVar;
            if ((i10 & 3) == 2 && interfaceC6988n.j()) {
                interfaceC6988n.I();
                return;
            }
            O0.i.a aVar2 = O0.i.a.f14365a;
            O0.i iVarF = O0.f(C2062f1.d(aVar2, 1.0f), 24);
            C2103z c2103zA = C2099x.a(C2057e.g(32), O0.c.a.f14351n, interfaceC6988n, 54);
            int iHashCode = Long.hashCode(interfaceC6988n.m());
            J0 j0Q = interfaceC6988n.q();
            O0.i iVarC = O0.h.c(iVarF, interfaceC6988n);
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
            S5.b("IActivityIndicatorView", null, 0L, O1.q.k(18), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 24582, 0, 262126);
            C1.a(null, 0.0f, 0L, interfaceC6988n, 0, 7);
            long jK = O1.q.k(14);
            long j10 = C2558y.f23305c;
            S5.b("Animating", null, j10, jK, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 24966, 0, 262122);
            O0.e eVar2 = O0.c.a.f14343e;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar2, false);
            int iHashCode2 = Long.hashCode(interfaceC6988n.m());
            J0 j0Q2 = interfaceC6988n.q();
            O0.i iVarC2 = O0.h.c(aVar2, interfaceC6988n);
            if (interfaceC6988n.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n.G();
            if (interfaceC6988n.g()) {
                aVar = aVar3;
                interfaceC6988n.H(aVar);
            } else {
                aVar = aVar3;
                interfaceC6988n.r();
            }
            H1.c(interfaceC5434a0D, cVar, interfaceC6988n);
            H1.c(j0Q2, eVar, interfaceC6988n);
            F9.k.e(iHashCode2, interfaceC6988n, bVar, interfaceC6988n, c0784a);
            H1.c(iVarC2, dVar, interfaceC6988n);
            interfaceC6988n.P(1849434622);
            Object objA = interfaceC6988n.A();
            Object obj = InterfaceC6988n.a.f86081a;
            Object obj2 = objA;
            if (objA == obj) {
                UIKitActivityIndicatorView uIKitActivityIndicatorView = new UIKitActivityIndicatorView();
                uIKitActivityIndicatorView.startAnimating();
                interfaceC6988n.t(uIKitActivityIndicatorView);
                obj2 = uIKitActivityIndicatorView;
            }
            interfaceC6988n.J();
            ((UIKitActivityIndicatorView) obj2).Render(interfaceC6988n, 0);
            interfaceC6988n.u();
            C1.a(null, 0.0f, 0L, interfaceC6988n, 0, 7);
            o1.E.a aVar4 = aVar;
            S5.b("Stopped (hidden)", null, j10, O1.q.k(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 24966, 0, 262122);
            O0.i iVarF2 = O0.f(C1565w.b(aVar2, UIKitActivityIndicatorViewPreviewKt.PreviewBackgroundLight, V0.a0.f23213a), 16);
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar2, false);
            int iHashCode3 = Long.hashCode(interfaceC6988n.m());
            J0 j0Q3 = interfaceC6988n.q();
            O0.i iVarC3 = O0.h.c(iVarF2, interfaceC6988n);
            if (interfaceC6988n.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n.G();
            if (interfaceC6988n.g()) {
                interfaceC6988n.H(aVar4);
            } else {
                interfaceC6988n.r();
            }
            H1.c(interfaceC5434a0D2, cVar, interfaceC6988n);
            H1.c(j0Q3, eVar, interfaceC6988n);
            F9.k.e(iHashCode3, interfaceC6988n, bVar, interfaceC6988n, c0784a);
            H1.c(iVarC3, dVar, interfaceC6988n);
            interfaceC6988n.P(1849434622);
            Object objA2 = interfaceC6988n.A();
            if (objA2 == obj) {
                objA2 = new UIKitActivityIndicatorView();
                interfaceC6988n.t(objA2);
            }
            interfaceC6988n.J();
            ((UIKitActivityIndicatorView) objA2).Render(interfaceC6988n, 0);
            S5.b("(empty — indicator hidden when not animating)", null, C2558y.f23306d, O1.q.k(10), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 24966, 0, 262122);
            interfaceC6988n.u();
            interfaceC6988n.u();
        }
    }, false);

    /* JADX INFO: renamed from: lambda$-751192099, reason: not valid java name */
    private static p308oi.p<InterfaceC6988n, Integer, Unit> f29lambda$751192099 = new H0.h(-751192099, new p308oi.p<InterfaceC6988n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.ComposableSingletons$UIKitActivityIndicatorViewPreviewKt$lambda$-751192099$1
        @Override // p308oi.p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            invoke(interfaceC6988n, num.intValue());
            return Unit.f62964a;
        }

        public final void invoke(InterfaceC6988n interfaceC6988n, int i10) {
            o1.E.a aVar;
            Object obj;
            if ((i10 & 3) == 2 && interfaceC6988n.j()) {
                interfaceC6988n.I();
                return;
            }
            O0.i.a aVar2 = O0.i.a.f14365a;
            float f10 = 24;
            O0.i iVarF = O0.f(C2062f1.d(aVar2, 1.0f), f10);
            C2103z c2103zA = C2099x.a(C2057e.g(f10), O0.c.a.f14351n, interfaceC6988n, 54);
            int iHashCode = Long.hashCode(interfaceC6988n.m());
            J0 j0Q = interfaceC6988n.q();
            O0.i iVarC = O0.h.c(iVarF, interfaceC6988n);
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
            S5.b("Bar Button Item with Activity Indicator", null, 0L, O1.q.k(16), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 24582, 0, 262126);
            C1.a(null, 0.0f, 0L, interfaceC6988n, 0, 7);
            long jK = O1.q.k(12);
            long j10 = C2558y.f23305c;
            S5.b("Normal BarButtonItem", null, j10, jK, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 24966, 0, 262122);
            O0.i iVarE = C2062f1.e(aVar2, 1.0f);
            long j11 = UIKitActivityIndicatorViewPreviewKt.PreviewBackgroundMuted;
            V0.a0.a aVar4 = V0.a0.f23213a;
            float f11 = 12;
            O0.i iVarF2 = O0.f(C1565w.b(iVarE, j11, aVar4), f11);
            C2057e.c cVar2 = C2057e.f18735e;
            O0.e.b bVar2 = O0.c.a.f14348j;
            C2047a1 c2047a1A = Y0.a(cVar2, bVar2, interfaceC6988n, 6);
            int iHashCode2 = Long.hashCode(interfaceC6988n.m());
            J0 j0Q2 = interfaceC6988n.q();
            O0.i iVarC2 = O0.h.c(iVarF2, interfaceC6988n);
            if (interfaceC6988n.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n.G();
            if (interfaceC6988n.g()) {
                aVar = aVar3;
                interfaceC6988n.H(aVar);
            } else {
                aVar = aVar3;
                interfaceC6988n.r();
            }
            H1.c(c2047a1A, cVar, interfaceC6988n);
            H1.c(j0Q2, eVar, interfaceC6988n);
            F9.k.e(iHashCode2, interfaceC6988n, bVar, interfaceC6988n, c0784a);
            H1.c(iVarC2, dVar, interfaceC6988n);
            interfaceC6988n.P(1849434622);
            Object objA = interfaceC6988n.A();
            Object obj2 = InterfaceC6988n.a.f86081a;
            if (objA == obj2) {
                UIKitBarButtonItem uIKitBarButtonItem = new UIKitBarButtonItem(null, 1, null);
                uIKitBarButtonItem.setTitle("Done");
                interfaceC6988n.t(uIKitBarButtonItem);
                obj = uIKitBarButtonItem;
            } else {
                obj = objA;
            }
            interfaceC6988n.J();
            ((UIKitBarButtonItem) obj).Render(interfaceC6988n, 0);
            interfaceC6988n.u();
            o1.E.a aVar5 = aVar;
            S5.b("BarButtonItem with ActivityIndicator subview", null, j10, O1.q.k(12), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 24966, 0, 262122);
            O0.i iVarF3 = O0.f(C1565w.b(C2062f1.e(aVar2, 1.0f), UIKitActivityIndicatorViewPreviewKt.PreviewBackgroundMuted, aVar4), f11);
            C2047a1 c2047a1A2 = Y0.a(cVar2, bVar2, interfaceC6988n, 6);
            int iHashCode3 = Long.hashCode(interfaceC6988n.m());
            J0 j0Q3 = interfaceC6988n.q();
            O0.i iVarC3 = O0.h.c(iVarF3, interfaceC6988n);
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
            H1.c(c2047a1A2, cVar, interfaceC6988n);
            H1.c(j0Q3, eVar, interfaceC6988n);
            F9.k.e(iHashCode3, interfaceC6988n, bVar, interfaceC6988n, c0784a);
            H1.c(iVarC3, dVar, interfaceC6988n);
            interfaceC6988n.P(1849434622);
            Object objA2 = interfaceC6988n.A();
            Object obj3 = objA2;
            if (objA2 == obj2) {
                UIKitBarButtonItem uIKitBarButtonItem2 = new UIKitBarButtonItem(null, 1, null);
                uIKitBarButtonItem2.setTitle("Loading...");
                UIKitActivityIndicatorView uIKitActivityIndicatorView = new UIKitActivityIndicatorView();
                uIKitActivityIndicatorView.startAnimating();
                uIKitBarButtonItem2.addSubview(uIKitActivityIndicatorView);
                interfaceC6988n.t(uIKitBarButtonItem2);
                obj3 = uIKitBarButtonItem2;
            }
            interfaceC6988n.J();
            ((UIKitBarButtonItem) obj3).Render(interfaceC6988n, 0);
            interfaceC6988n.u();
            E1.M.c(C2062f1.f(aVar2, 8), interfaceC6988n);
            S5.b("When a BarButtonItem has an ActivityIndicator subview,\nthe spinner replaces the title/icon.", null, j10, O1.q.k(11), null, null, null, 0L, null, null, O1.q.k(16), 0, false, 0, 0, null, null, interfaceC6988n, 24966, 48, 260074);
            interfaceC6988n.u();
        }
    }, false);

    /* JADX INFO: renamed from: getLambda$-447410936$AMSUIKit_release, reason: not valid java name */
    public final p308oi.p<InterfaceC6988n, Integer, Unit> m386getLambda$447410936$AMSUIKit_release() {
        return f28lambda$447410936;
    }

    /* JADX INFO: renamed from: getLambda$-751192099$AMSUIKit_release, reason: not valid java name */
    public final p308oi.p<InterfaceC6988n, Integer, Unit> m387getLambda$751192099$AMSUIKit_release() {
        return f29lambda$751192099;
    }
}
