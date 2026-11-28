package p311p0;

import D0.g;
import java.util.ArrayList;
import java.util.List;
import p042bi.y;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.Z;
import p252m1.y0;

/* JADX INFO: renamed from: p0.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5619b0 implements InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C5619b0 f67579a = new C5619b0();

    @Override // p252m1.InterfaceC5434a0
    public final InterfaceC5436b0 h(InterfaceC5440d0 interfaceC5440d0, List<? extends Z> list, long j10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            y0 y0VarZ = list.get(i10).z(j10);
            iMax = Math.max(iMax, y0VarZ.f65019a);
            iMax2 = Math.max(iMax2, y0VarZ.f65020b);
            arrayList.add(y0VarZ);
        }
        return interfaceC5440d0.G0(iMax, iMax2, y.f36259a, new g(arrayList, 9));
    }
}
