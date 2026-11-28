package O0;

import H.C1151a;
import kotlin.Unit;
import p042bi.y;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.Z;
import p252m1.y0;
import p291o1.B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o extends i.c implements B {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public float f14388L;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<y0.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ y0 f14389a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ o f14390b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(y0 y0Var, o oVar) {
            super(1);
            this.f14389a = y0Var;
            this.f14390b = oVar;
        }

        @Override // p308oi.l
        public final Unit invoke(y0.a aVar) {
            aVar.h(this.f14389a, 0, 0, this.f14390b.f14388L);
            return Unit.f62964a;
        }
    }

    @Override // p291o1.B
    public final InterfaceC5436b0 o(InterfaceC5440d0 interfaceC5440d0, Z z10, long j10) {
        y0 y0VarZ = z10.z(j10);
        return interfaceC5440d0.G0(y0VarZ.f65019a, y0VarZ.f65020b, y.f36259a, new a(y0VarZ, this));
    }

    public final String toString() {
        return C1151a.e(new StringBuilder("ZIndexModifier(zIndex="), this.f14388L, ')');
    }
}
