package Va;

import V0.AbstractC2555v;
import V0.C2558y;
import V0.Z;
import kotlin.Unit;
import p506z0.InterfaceC6995q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6995q0 f23696b;

    public /* synthetic */ x(InterfaceC6995q0 interfaceC6995q0, int i10) {
        this.f23695a = i10;
        this.f23696b = interfaceC6995q0;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f23695a) {
            case 0:
                p252m1.A coordinates = (p252m1.A) obj;
                kotlin.jvm.internal.l.g(coordinates, "coordinates");
                this.f23696b.o(Float.intBitsToFloat((int) (coordinates.I(0L) & 4294967295L)));
                break;
            default:
                X0.e Canvas = (X0.e) obj;
                kotlin.jvm.internal.l.g(Canvas, "$this$Canvas");
                C2558y c2558y = new C2558y(C2558y.f23307e);
                long j10 = C2558y.f23310h;
                Z zE = AbstractC2555v.a.e(0.0f, 14, 0L, p042bi.o.t(c2558y, new C2558y(j10), new C2558y(j10)));
                InterfaceC6995q0 interfaceC6995q0 = this.f23696b;
                float f10 = 2;
                X0.e.M1(Canvas, zE, interfaceC6995q0.a() / 4, (((long) Float.floatToRawIntBits(interfaceC6995q0.a() / f10)) << 32) | (((long) Float.floatToRawIntBits(interfaceC6995q0.a() / f10)) & 4294967295L), X0.i.f25382a, 15, 40);
                break;
        }
        return Unit.f62964a;
    }
}
