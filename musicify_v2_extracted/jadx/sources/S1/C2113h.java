package S1;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.Z;
import p252m1.y0;

/* JADX INFO: renamed from: S1.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2113h implements InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2113h f19049a = new C2113h();

    /* JADX INFO: renamed from: S1.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<y0.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f19050a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ArrayList arrayList) {
            super(1);
            this.f19050a = arrayList;
        }

        @Override // p308oi.l
        public final Unit invoke(y0.a aVar) {
            y0.a aVar2 = aVar;
            ArrayList arrayList = this.f19050a;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                y0.a.k(aVar2, (y0) arrayList.get(i10), 0, 0);
            }
            return Unit.f62964a;
        }
    }

    @Override // p252m1.InterfaceC5434a0
    public final InterfaceC5436b0 h(InterfaceC5440d0 interfaceC5440d0, List<? extends Z> list, long j10) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int iJ = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            y0 y0VarZ = list.get(i11).z(j10);
            iJ = Math.max(iJ, y0VarZ.f65019a);
            i10 = Math.max(i10, y0VarZ.f65020b);
            arrayList.add(y0VarZ);
        }
        if (list.isEmpty()) {
            iJ = O1.a.j(j10);
            i10 = O1.a.i(j10);
        }
        return interfaceC5440d0.G0(iJ, i10, p042bi.y.f36259a, new a(arrayList));
    }
}
