package p150H;

import kotlin.jvm.internal.AbstractC19983n;
import p170I.C2046C0;
import p170I.InterfaceC2049E;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: H.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1826q0 extends AbstractC19983n implements InterfaceC21233l<C2046C0.b<EnumC1818m0>, InterfaceC2049E<Float>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC1761M0 f5898a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC1765O0 f5899b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1826q0(AbstractC1761M0 abstractC1761M0, AbstractC1765O0 abstractC1765O0) {
        super(1);
        this.f5898a = abstractC1761M0;
        this.f5899b = abstractC1765O0;
    }

    @Override // p803oi.InterfaceC21233l
    public final InterfaceC2049E<Float> invoke(C2046C0.b<EnumC1818m0> bVar) {
        InterfaceC2049E<Float> interfaceC2049E;
        InterfaceC2049E<Float> interfaceC2049E2;
        C2046C0.b<EnumC1818m0> bVar2 = bVar;
        EnumC1818m0 enumC1818m0 = EnumC1818m0.PreEnter;
        EnumC1818m0 enumC1818m1 = EnumC1818m0.Visible;
        if (bVar2.m3406d(enumC1818m0, enumC1818m1)) {
            C1769Q0 c1769q0 = this.f5898a.mo2990a().f5838a;
            return (c1769q0 == null || (interfaceC2049E2 = c1769q0.f5736a) == null) ? C1824p0.f5893b : interfaceC2049E2;
        }
        if (!bVar2.m3406d(enumC1818m1, EnumC1818m0.PostExit)) {
            return C1824p0.f5893b;
        }
        C1769Q0 c1769q1 = this.f5899b.mo2992a().f5838a;
        return (c1769q1 == null || (interfaceC2049E = c1769q1.f5736a) == null) ? C1824p0.f5893b : interfaceC2049E;
    }
}
