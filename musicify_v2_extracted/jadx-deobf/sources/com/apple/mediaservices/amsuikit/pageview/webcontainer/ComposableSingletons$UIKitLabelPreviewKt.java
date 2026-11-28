package com.apple.mediaservices.amsuikit.pageview.webcontainer;

import com.apple.mediaservices.amskit.webcontainers.ILabel;
import kotlin.Metadata;
import kotlin.Unit;
import p151H0.C1852h;
import p212K.C3058w;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p438V0.C6981a0;
import p438V0.C7017y;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p920w0.C23880C1;
import p920w0.C23995S5;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ComposableSingletons$UIKitLabelPreviewKt {
    public static final ComposableSingletons$UIKitLabelPreviewKt INSTANCE = new ComposableSingletons$UIKitLabelPreviewKt();

    /* JADX INFO: renamed from: lambda$-396038106, reason: not valid java name */
    private static InterfaceC21237p<InterfaceC25604n, Integer, Unit> f89571lambda$396038106 = new C1852h(-396038106, new InterfaceC21237p<InterfaceC25604n, Integer, Unit>() { // from class: com.apple.mediaservices.amsuikit.pageview.webcontainer.ComposableSingletons$UIKitLabelPreviewKt$lambda$-396038106$1
        @Override // p803oi.InterfaceC21237p
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            invoke(interfaceC25604n, num.intValue());
            return Unit.f64582a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r31v0, types: [z0.n] */
        /* JADX WARN: Type inference failed for: r3v17, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r3v18, types: [com.apple.mediaservices.amsuikit.pageview.webcontainer.UIKitLabel, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r3v19 */
        public final void invoke(InterfaceC25604n interfaceC25604n, int i10) {
            if ((i10 & 3) == 2 && interfaceC25604n.mo31820j()) {
                interfaceC25604n.mo31803I();
                return;
            }
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            float f10 = 24;
            InterfaceC4280i interfaceC4280iM8148f = C5550O0.m8148f(C5589f1.m8193d(aVar, 1.0f), f10);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.m8186g(f10), InterfaceC4274c.a.f14533n, interfaceC25604n, 54);
            int iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8148f, interfaceC25604n);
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
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n);
            C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n);
            C25528H1.m31690a(interfaceC25604n, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(interfaceC25604n, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n);
            InterfaceC4280i.a aVar3 = aVar;
            C23995S5.m30325b("ILabel — TextAlignment", null, 0L, C4303q.m6512k(18), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n, 24582, 0, 262126);
            C23880C1.m30274a(null, 0.0f, 0L, interfaceC25604n, 0, 7);
            interfaceC25604n.mo31810P(-1825697679);
            for (ILabel.TextAlignment textAlignment : ILabel.TextAlignment.getEntries()) {
                C23995S5.m30325b(textAlignment.name(), null, C7017y.f23606c, C4303q.m6512k(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n, 24960, 0, 262122);
                InterfaceC4280i.a aVar4 = aVar3;
                InterfaceC4280i interfaceC4280iM8148f2 = C5550O0.m8148f(C3058w.m4886b(C5589f1.m8194e(aVar4, 1.0f), UIKitLabelPreviewKt.PreviewBackgroundLight, C6981a0.f23513a), 12);
                C5647z c5647zM8244a2 = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n, 0);
                int iHashCode2 = Long.hashCode(interfaceC25604n.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8148f2, interfaceC25604n);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar5 = InterfaceC21000g.a.f68441b;
                if (interfaceC25604n.mo31821k() == null) {
                    C4060K.m6155g();
                    throw null;
                }
                interfaceC25604n.mo31801G();
                if (interfaceC25604n.mo31817g()) {
                    interfaceC25604n.mo31802H(aVar5);
                } else {
                    interfaceC25604n.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a2, InterfaceC21000g.a.f68445f, interfaceC25604n);
                C25528H1.m31692c(interfaceC25533J0Mo31827q2, InterfaceC21000g.a.f68444e, interfaceC25604n);
                C25528H1.m31690a(interfaceC25604n, Integer.valueOf(iHashCode2), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(interfaceC25604n, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c2, InterfaceC21000g.a.f68443d, interfaceC25604n);
                interfaceC25604n.mo31810P(5004770);
                boolean zMo31815e = interfaceC25604n.mo31815e(textAlignment.ordinal());
                ?? Mo31795A = interfaceC25604n.mo31795A();
                if (zMo31815e || Mo31795A == InterfaceC25604n.a.f87992a) {
                    Mo31795A = new UIKitLabel();
                    Mo31795A.setText("The quick brown fox jumps over the lazy dog.");
                    Mo31795A.setTextAlignment(textAlignment);
                    interfaceC25604n.mo31830t(Mo31795A);
                }
                interfaceC25604n.mo31804J();
                aVar3 = aVar4;
                UIKitLabelKt.m32716UIKitLabelControlNvy7gAk((UIKitLabel) Mo31795A, C5589f1.m8194e(aVar4, 1.0f), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, interfaceC25604n, 48, 0, 262140);
                interfaceC25604n.mo31831u();
            }
            interfaceC25604n.mo31804J();
            interfaceC25604n.mo31831u();
        }
    }, false);

    /* JADX INFO: renamed from: getLambda$-396038106$AMSUIKit_release, reason: not valid java name */
    public final InterfaceC21237p<InterfaceC25604n, Integer, Unit> m32695getLambda$396038106$AMSUIKit_release() {
        return f89571lambda$396038106;
    }
}
