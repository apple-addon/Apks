package p438V0;

import bi.C10086y;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p253M0.AbstractC3574g;
import p294O0.InterfaceC4280i;
import p295O1.C4299m;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p786o1.AbstractC20995d0;
import p786o1.C21008k;
import p786o1.InterfaceC20950B;
import p786o1.InterfaceC20961G0;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: V0.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7012t extends InterfaceC4280i.c implements InterfaceC20950B, InterfaceC20961G0 {

    /* JADX INFO: renamed from: L */
    public InterfaceC21233l<? super InterfaceC6967M, Unit> f23598L;

    /* JADX INFO: renamed from: V0.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<AbstractC20556y0.a, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC20556y0 f23599a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C7012t f23600b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC20556y0 abstractC20556y0, C7012t c7012t) {
            super(1);
            this.f23599a = abstractC20556y0;
            this.f23600b = c7012t;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(AbstractC20556y0.a aVar) {
            AbstractC20556y0.a.m27092p(aVar, this.f23599a, 0, 0, this.f23600b.f23598L, 4);
            return Unit.f64582a;
        }
    }

    public C7012t(InterfaceC21233l<? super InterfaceC6967M, Unit> interfaceC21233l) {
        this.f23598L = interfaceC21233l;
    }

    @Override // p786o1.InterfaceC20961G0
    /* JADX INFO: renamed from: I0 */
    public final void mo4787I0(InterfaceC24253L interfaceC24253L) {
        InterfaceC6991f0 interfaceC6991f0;
        boolean z10;
        AbstractC20995d0 abstractC20995d0M27768e = C21008k.m27768e(this, 2);
        if (abstractC20995d0M27768e.f68401k0) {
            interfaceC6991f0 = abstractC20995d0M27768e.f68399i0;
            z10 = abstractC20995d0M27768e.f68400j0;
        } else {
            C6985c0 c6985c0 = C6966L.f23496a;
            if (c6985c0 == null) {
                C6966L.f23496a = new C6985c0();
            } else {
                c6985c0.m9428b();
            }
            C6985c0 c6985c1 = C6966L.f23496a;
            C19981l.m26522d(c6985c1);
            c6985c1.f23524U = abstractC20995d0M27768e.f68382M.f68150b0;
            c6985c1.f23523T = C4299m.m6495c(abstractC20995d0M27768e.f66672c);
            AbstractC3574g abstractC3574gM5511a = AbstractC3574g.a.m5511a();
            InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574gM5511a != null ? abstractC3574gM5511a.mo5485e() : null;
            AbstractC3574g abstractC3574gM5512b = AbstractC3574g.a.m5512b(abstractC3574gM5511a);
            try {
                this.f23598L.invoke(c6985c1);
                Unit unit = Unit.f64582a;
                AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
                interfaceC6991f0 = c6985c1.f23520L;
                z10 = c6985c1.f23521M;
            } catch (Throwable th2) {
                AbstractC3574g.a.m5514d(abstractC3574gM5511a, abstractC3574gM5512b, interfaceC21233lMo5485e);
                throw th2;
            }
        }
        if (z10) {
            C24249H.m30475o(interfaceC24253L, interfaceC6991f0);
        }
    }

    @Override // p294O0.InterfaceC4280i.c
    /* JADX INFO: renamed from: g2 */
    public final boolean mo4788g2() {
        return false;
    }

    @Override // p786o1.InterfaceC20950B
    /* JADX INFO: renamed from: o */
    public final InterfaceC20510b0 mo2988o(InterfaceC20514d0 interfaceC20514d0, InterfaceC20506Z interfaceC20506Z, long j10) {
        AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(j10);
        return interfaceC20514d0.mo9770G0(abstractC20556y0Mo27057z.f66670a, abstractC20556y0Mo27057z.f66671b, C10086y.f36820a, new a(abstractC20556y0Mo27057z, this));
    }

    public final String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.f23598L + ')';
    }

    @Override // p786o1.InterfaceC20961G0
    /* JADX INFO: renamed from: w */
    public final boolean mo4789w() {
        return false;
    }
}
