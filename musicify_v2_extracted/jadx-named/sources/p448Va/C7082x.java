package p448Va;

import bi.C10076o;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p438V0.AbstractC7014v;
import p438V0.C6979Z;
import p438V0.C7017y;
import p478X0.C7572i;
import p478X0.InterfaceC7568e;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25614q0;

/* JADX INFO: renamed from: Va.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C7082x implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24001a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25614q0 f24002b;

    public /* synthetic */ C7082x(InterfaceC25614q0 interfaceC25614q0, int i10) {
        this.f24001a = i10;
        this.f24002b = interfaceC25614q0;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f24001a) {
            case 0:
                InterfaceC20458A coordinates = (InterfaceC20458A) obj;
                C19981l.m26525g(coordinates, "coordinates");
                this.f24002b.mo31896o(Float.intBitsToFloat((int) (coordinates.mo26995I(0L) & 4294967295L)));
                break;
            default:
                InterfaceC7568e Canvas = (InterfaceC7568e) obj;
                C19981l.m26525g(Canvas, "$this$Canvas");
                C7017y c7017y = new C7017y(C7017y.f23608e);
                long j10 = C7017y.f23611h;
                C6979Z c6979zM9462e = AbstractC7014v.a.m9462e(0.0f, 14, 0L, C10076o.m14390t(c7017y, new C7017y(j10), new C7017y(j10)));
                InterfaceC25614q0 interfaceC25614q0 = this.f24002b;
                float f10 = 2;
                InterfaceC7568e.m10038M1(Canvas, c6979zM9462e, interfaceC25614q0.mo31756a() / 4, (((long) Float.floatToRawIntBits(interfaceC25614q0.mo31756a() / f10)) << 32) | (((long) Float.floatToRawIntBits(interfaceC25614q0.mo31756a() / f10)) & 4294967295L), C7572i.f25725a, 15, 40);
                break;
        }
        return Unit.f64582a;
    }
}
