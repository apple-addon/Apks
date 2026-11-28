package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p150H.InterfaceC1817m;
import p151H0.C1852h;
import p292Nj.C4060K;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21239r;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ComposableSingletons$UIKitNavigationBarKt {
    public static final ComposableSingletons$UIKitNavigationBarKt INSTANCE = new ComposableSingletons$UIKitNavigationBarKt();

    /* JADX INFO: renamed from: lambda$-1059190494, reason: not valid java name */
    private static InterfaceC21239r<InterfaceC1817m, List<? extends UIKitBarButtonItem>, InterfaceC25604n, Integer, Unit> f89572lambda$1059190494 = new C1852h(-1059190494, new InterfaceC21239r<InterfaceC1817m, List<? extends UIKitBarButtonItem>, InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.ComposableSingletons$UIKitNavigationBarKt$lambda$-1059190494$1
        @Override // p803oi.InterfaceC21239r
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1817m interfaceC1817m, List<? extends UIKitBarButtonItem> list, InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC1817m, list, interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        public final void invoke(InterfaceC1817m AnimatedContent, List<? extends UIKitBarButtonItem> list, InterfaceC25604n interfaceC25604n, int i10) {
            C19981l.m26525g(AnimatedContent, "$this$AnimatedContent");
            if (list == null) {
                return;
            }
            C4276e.b bVar = InterfaceC4274c.a.f14530k;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, bVar, interfaceC25604n, 48);
            int iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, interfaceC25604n);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            if (interfaceC25604n.mo31821k() == null) {
                C4060K.m6155g();
                throw null;
            }
            interfaceC25604n.mo31801G();
            if (interfaceC25604n.mo31817g()) {
                interfaceC25604n.mo31802H(aVar2);
            } else {
                interfaceC25604n.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, interfaceC25604n);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n);
            C25528H1.m31690a(interfaceC25604n, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n);
            interfaceC25604n.mo31810P(161394623);
            Iterator<? extends UIKitBarButtonItem> it = list.iterator();
            while (it.hasNext()) {
                it.next().Render(interfaceC25604n, 0);
            }
            interfaceC25604n.mo31804J();
            interfaceC25604n.mo31831u();
        }
    }, false);

    /* JADX INFO: renamed from: getLambda$-1059190494$AMSUIKit_release, reason: not valid java name */
    public final InterfaceC21239r<InterfaceC1817m, List<? extends UIKitBarButtonItem>, InterfaceC25604n, Integer, Unit> m32696getLambda$1059190494$AMSUIKit_release() {
        return f89572lambda$1059190494;
    }
}
