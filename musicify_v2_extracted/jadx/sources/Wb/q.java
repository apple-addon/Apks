package Wb;

import java.util.ArrayList;
import java.util.List;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.Z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class q implements InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ A f24945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C f24946b;

    public q(A a10, C c10) {
        this.f24945a = a10;
        this.f24946b = c10;
    }

    @Override // p252m1.InterfaceC5434a0
    public final InterfaceC5436b0 h(InterfaceC5440d0 Layout, List<? extends Z> measurables, long j10) {
        kotlin.jvm.internal.l.g(Layout, "$this$Layout");
        kotlin.jvm.internal.l.g(measurables, "measurables");
        int iH = O1.a.h(j10);
        int iG = O1.a.c(j10) ? O1.a.g(j10) : O1.a.i(j10);
        A a10 = this.f24945a;
        C c10 = this.f24946b;
        int iA = a10.a(c10);
        int[] iArr = new int[iA];
        if (iA != 0) {
            float fE = a10.e();
            int i10 = c10 == C.Start ? 0 : iA - 1;
            float fC = 1.0f - a10.c(c10);
            int i11 = 0;
            for (int i12 = 0; i12 < iA; i12++) {
                if (i12 != i10) {
                    int iB = p347qi.a.b(p425ui.j.g(iH - (a10.f(c10, i12) * fE), 0.0f, fE) * fC);
                    iArr[i12] = iB;
                    i11 += iB;
                }
            }
            int i13 = iH - i11;
            if (i13 < 0) {
                i13 = 0;
            }
            iArr[i10] = i13;
        }
        List<? extends Z> list = measurables;
        ArrayList arrayList = new ArrayList(p042bi.p.A(list, 10));
        int i14 = 0;
        for (Object obj : list) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                p042bi.o.z();
                throw null;
            }
            Z z10 = (Z) obj;
            int i16 = iArr[i14];
            if (!((iG >= 0) & (i16 >= 0))) {
                O1.i.a("width and height must be >= 0");
            }
            arrayList.add(z10.z(O1.b.h(i16, i16, iG, iG)));
            i14 = i15;
        }
        return Layout.G0(iH, iG, p042bi.y.f36259a, new Ac.a(arrayList, 2));
    }
}
