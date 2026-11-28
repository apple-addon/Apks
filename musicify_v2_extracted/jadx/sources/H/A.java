package H;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.InterfaceC5472u;
import p252m1.InterfaceC5474v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A implements InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final V f5576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5577b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f5578a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ArrayList arrayList) {
            super(1);
            this.f5578a = arrayList;
        }

        @Override // p308oi.l
        public final Unit invoke(m1.y0.a aVar) {
            m1.y0.a aVar2 = aVar;
            ArrayList arrayList = this.f5578a;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                aVar2.h((p252m1.y0) arrayList.get(i10), 0, 0, 0.0f);
            }
            return Unit.f62964a;
        }
    }

    public A(V v9) {
        this.f5576a = v9;
    }

    @Override // p252m1.InterfaceC5434a0
    public final int g(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        if (list.isEmpty()) {
            return 0;
        }
        int iV = list.get(0).v(i10);
        int iS = p042bi.o.s(list);
        int i11 = 1;
        if (1 <= iS) {
            while (true) {
                int iV2 = list.get(i11).v(i10);
                if (iV2 > iV) {
                    iV = iV2;
                }
                if (i11 == iS) {
                    break;
                }
                i11++;
            }
        }
        return iV;
    }

    @Override // p252m1.InterfaceC5434a0
    public final InterfaceC5436b0 h(InterfaceC5440d0 interfaceC5440d0, List<? extends p252m1.Z> list, long j10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            p252m1.y0 y0VarZ = list.get(i10).z(j10);
            iMax = Math.max(iMax, y0VarZ.f65019a);
            iMax2 = Math.max(iMax2, y0VarZ.f65020b);
            arrayList.add(y0VarZ);
        }
        boolean zK0 = interfaceC5440d0.k0();
        V v9 = this.f5576a;
        if (zK0) {
            this.f5577b = true;
            v9.f5702b.setValue(new O1.l((((long) iMax2) & 4294967295L) | (((long) iMax) << 32)));
        } else if (!this.f5577b) {
            v9.f5702b.setValue(new O1.l((((long) iMax2) & 4294967295L) | (((long) iMax) << 32)));
        }
        return interfaceC5440d0.G0(iMax, iMax2, p042bi.y.f36259a, new a(arrayList));
    }

    @Override // p252m1.InterfaceC5434a0
    public final int j(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        if (list.isEmpty()) {
            return 0;
        }
        int iO = list.get(0).o(i10);
        int iS = p042bi.o.s(list);
        int i11 = 1;
        if (1 <= iS) {
            while (true) {
                int iO2 = list.get(i11).o(i10);
                if (iO2 > iO) {
                    iO = iO2;
                }
                if (i11 == iS) {
                    break;
                }
                i11++;
            }
        }
        return iO;
    }

    @Override // p252m1.InterfaceC5434a0
    public final int k(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        if (list.isEmpty()) {
            return 0;
        }
        int iF = list.get(0).f(i10);
        int iS = p042bi.o.s(list);
        int i11 = 1;
        if (1 <= iS) {
            while (true) {
                int iF2 = list.get(i11).f(i10);
                if (iF2 > iF) {
                    iF = iF2;
                }
                if (i11 == iS) {
                    break;
                }
                i11++;
            }
        }
        return iF;
    }

    @Override // p252m1.InterfaceC5434a0
    public final int l(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        if (list.isEmpty()) {
            return 0;
        }
        int iX = list.get(0).x(i10);
        int iS = p042bi.o.s(list);
        int i11 = 1;
        if (1 <= iS) {
            while (true) {
                int iX2 = list.get(i11).x(i10);
                if (iX2 > iX) {
                    iX = iX2;
                }
                if (i11 == iS) {
                    break;
                }
                i11++;
            }
        }
        return iX;
    }
}
