package p294O0;

import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19968J;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21390G0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: O0.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4279h {

    /* JADX INFO: renamed from: O0.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<InterfaceC4280i.b, Boolean> {

        /* JADX INFO: renamed from: a */
        public static final a f14545a = new a(1);

        @Override // p803oi.InterfaceC21233l
        public final Boolean invoke(InterfaceC4280i.b bVar) {
            return Boolean.valueOf(!(bVar instanceof C4278g));
        }
    }

    /* JADX INFO: renamed from: O0.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC19983n implements InterfaceC21237p<InterfaceC4280i, InterfaceC4280i.b, InterfaceC4280i> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC25604n f14546a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC25604n interfaceC25604n) {
            super(2);
            this.f14546a = interfaceC25604n;
        }

        @Override // p803oi.InterfaceC21237p
        public final InterfaceC4280i invoke(InterfaceC4280i interfaceC4280i, InterfaceC4280i.b bVar) {
            InterfaceC4280i interfaceC4280i2 = interfaceC4280i;
            InterfaceC4280i.b bVarM6434b = bVar;
            if (bVarM6434b instanceof C4278g) {
                InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, InterfaceC4280i> interfaceC21238q = ((C4278g) bVarM6434b).f14544b;
                C19968J.m26506d(3, interfaceC21238q);
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                InterfaceC25604n interfaceC25604n = this.f14546a;
                bVarM6434b = C4279h.m6434b(interfaceC21238q.invoke(aVar, interfaceC25604n, 0), interfaceC25604n);
            }
            return interfaceC4280i2.mo6436d1(bVarM6434b);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC4280i m6433a(InterfaceC4280i interfaceC4280i, C21390G0.a aVar, InterfaceC21238q interfaceC21238q) {
        return interfaceC4280i.mo6436d1(new C4278g(aVar, interfaceC21238q));
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC4280i m6434b(InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n) {
        if (interfaceC4280i.mo6432l(a.f14545a)) {
            return interfaceC4280i;
        }
        interfaceC25604n.mo31836z(1219399079);
        InterfaceC4280i interfaceC4280i2 = (InterfaceC4280i) interfaceC4280i.mo6431b(InterfaceC4280i.a.f14547a, new b(interfaceC25604n));
        interfaceC25604n.mo31808N();
        return interfaceC4280i2;
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC4280i m6435c(InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31810P(439770924);
        InterfaceC4280i interfaceC4280iM6434b = m6434b(interfaceC4280i, interfaceC25604n);
        interfaceC25604n.mo31804J();
        return interfaceC4280iM6434b;
    }
}
