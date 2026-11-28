package S1;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.Z;
import p252m1.y0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z implements InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f19094a = new z();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<y0.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f19095a = new a(1);

        @Override // p308oi.l
        public final /* bridge */ /* synthetic */ Unit invoke(y0.a aVar) {
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.l<y0.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ y0 f19096a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(y0 y0Var) {
            super(1);
            this.f19096a = y0Var;
        }

        @Override // p308oi.l
        public final Unit invoke(y0.a aVar) {
            y0.a.k(aVar, this.f19096a, 0, 0);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.l<y0.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f19097a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ArrayList arrayList) {
            super(1);
            this.f19097a = arrayList;
        }

        @Override // p308oi.l
        public final Unit invoke(y0.a aVar) {
            y0.a aVar2 = aVar;
            ArrayList arrayList = this.f19097a;
            int iS = p042bi.o.s(arrayList);
            if (iS >= 0) {
                int i10 = 0;
                while (true) {
                    y0.a.k(aVar2, (y0) arrayList.get(i10), 0, 0);
                    if (i10 == iS) {
                        break;
                    }
                    i10++;
                }
            }
            return Unit.f62964a;
        }
    }

    @Override // p252m1.InterfaceC5434a0
    public final InterfaceC5436b0 h(InterfaceC5440d0 interfaceC5440d0, List<? extends Z> list, long j10) {
        int size = list.size();
        p042bi.y yVar = p042bi.y.f36259a;
        if (size == 0) {
            return interfaceC5440d0.G0(0, 0, yVar, a.f19095a);
        }
        if (size == 1) {
            y0 y0VarZ = list.get(0).z(j10);
            return interfaceC5440d0.G0(y0VarZ.f65019a, y0VarZ.f65020b, yVar, new b(y0VarZ));
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i10 = 0; i10 < size2; i10++) {
            y0 y0VarZ2 = list.get(i10).z(j10);
            iMax = Math.max(iMax, y0VarZ2.f65019a);
            iMax2 = Math.max(iMax2, y0VarZ2.f65020b);
            arrayList.add(y0VarZ2);
        }
        return interfaceC5440d0.G0(iMax, iMax2, yVar, new c(arrayList));
    }
}
