package p331q0;

import O1.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p042bi.y;
import p252m1.C5435b;
import p252m1.C5461o;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.Z;
import p252m1.y0;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V0 implements InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V0 f69034a = new V0();

    @Override // p252m1.InterfaceC5434a0
    public final InterfaceC5436b0 h(InterfaceC5440d0 interfaceC5440d0, List<? extends Z> list, long j10) {
        final ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        boolean z10 = false;
        int iH = Integer.MIN_VALUE;
        int iH2 = Integer.MIN_VALUE;
        int iMax = 0;
        for (int i10 = 0; i10 < size; i10++) {
            y0 y0VarZ = list.get(i10).z(j10);
            arrayList.add(y0VarZ);
            C5461o c5461o = C5435b.f64951a;
            if (y0VarZ.h(c5461o) != Integer.MIN_VALUE && (iH == Integer.MIN_VALUE || y0VarZ.h(c5461o) < iH)) {
                iH = y0VarZ.h(c5461o);
            }
            C5461o c5461o2 = C5435b.f64952b;
            if (y0VarZ.h(c5461o2) != Integer.MIN_VALUE && (iH2 == Integer.MIN_VALUE || y0VarZ.h(c5461o2) > iH2)) {
                iH2 = y0VarZ.h(c5461o2);
            }
            iMax = Math.max(iMax, y0VarZ.f65020b);
        }
        if (iH != Integer.MIN_VALUE && iH2 != Integer.MIN_VALUE) {
            z10 = true;
        }
        final int iMax2 = Math.max(interfaceC5440d0.x0((iH == iH2 || !z10) ? W0.f69043f : W0.f69044g), iMax);
        return interfaceC5440d0.G0(a.h(j10), iMax2, y.f36259a, new l() { // from class: q0.U0
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                y0.a aVar = (y0.a) obj;
                ArrayList arrayList2 = arrayList;
                int size2 = arrayList2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    y0 y0Var = (y0) arrayList2.get(i11);
                    y0.a.k(aVar, y0Var, 0, (iMax2 - y0Var.f65020b) / 2);
                }
                return Unit.f62964a;
            }
        });
    }
}
