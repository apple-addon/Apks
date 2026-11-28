package p150H;

import kotlin.jvm.internal.AbstractC19983n;
import p112F3.C1255m;
import p170I.C2143r;
import p438V0.C7017y;
import p458W0.AbstractC7368c;
import p458W0.C7370e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: H.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1785Z extends AbstractC19983n implements InterfaceC21233l<C2143r, C7017y> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC7368c f5773a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1785Z(AbstractC7368c abstractC7368c) {
        super(1);
        this.f5773a = abstractC7368c;
    }

    @Override // p803oi.InterfaceC21233l
    public final C7017y invoke(C2143r c2143r) {
        C2143r c2143r2 = c2143r;
        float f10 = c2143r2.f6906b;
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        if (f10 > 1.0f) {
            f10 = 1.0f;
        }
        float f11 = c2143r2.f6907c;
        if (f11 < -0.5f) {
            f11 = -0.5f;
        }
        if (f11 > 0.5f) {
            f11 = 0.5f;
        }
        float f12 = c2143r2.f6908d;
        float f13 = f12 >= -0.5f ? f12 : -0.5f;
        float f14 = f13 <= 0.5f ? f13 : 0.5f;
        float f15 = c2143r2.f6905a;
        float f16 = f15 >= 0.0f ? f15 : 0.0f;
        return new C7017y(C7017y.m9468a(C1255m.m2188b(f10, f11, f14, f16 <= 1.0f ? f16 : 1.0f, C7370e.f25007x), this.f5773a));
    }
}
