package p786o1;

import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: o1.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21013m0 implements InterfaceC21023r0 {

    /* JADX INFO: renamed from: b */
    public static final a f68457b = a.f68459a;

    /* JADX INFO: renamed from: a */
    public final InterfaceC21009k0 f68458a;

    /* JADX INFO: renamed from: o1.m0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<C21013m0, Unit> {

        /* JADX INFO: renamed from: a */
        public static final a f68459a = new a(1);

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(C21013m0 c21013m0) {
            C21013m0 c21013m1 = c21013m0;
            if (c21013m1.mo7156Z0()) {
                c21013m1.f68458a.mo4796u0();
            }
            return Unit.f64582a;
        }
    }

    public C21013m0(InterfaceC21009k0 interfaceC21009k0) {
        this.f68458a = interfaceC21009k0;
    }

    @Override // p786o1.InterfaceC21023r0
    /* JADX INFO: renamed from: Z0 */
    public final boolean mo7156Z0() {
        return this.f68458a.mo6438g().f14548H;
    }
}
