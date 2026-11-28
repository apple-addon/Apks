package p466x0;

import O1.a;
import O1.b;
import kotlin.Unit;
import p042bi.y;
import p252m1.InterfaceC5440d0;
import p252m1.Z;
import p252m1.y0;
import p308oi.l;
import p308oi.q;

/* JADX INFO: renamed from: x0.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C6722a implements q {
    @Override // p308oi.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC5440d0 interfaceC5440d0 = (InterfaceC5440d0) obj;
        final int iX0 = interfaceC5440d0.x0(C6730e.f82597a);
        long j10 = ((a) obj3).f14391a;
        int i10 = iX0 * 2;
        final y0 y0VarZ = ((Z) obj2).z(b.i(i10, 0, j10));
        int i11 = y0VarZ.f65020b;
        return interfaceC5440d0.G0(y0VarZ.f65019a - i10, i11, y.f36259a, new l() { // from class: x0.d
            @Override // p308oi.l
            public final Object invoke(Object obj4) {
                ((y0.a) obj4).h(y0VarZ, -iX0, 0, 0.0f);
                return Unit.f62964a;
            }
        });
    }
}
