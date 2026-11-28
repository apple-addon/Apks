package p252m1;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p042bi.y;
import p291o1.E;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E0 extends E.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final E0 f64827b = new E0("Undefined intrinsics block and it is required");

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements l<y0.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f64828a = new a(1);

        @Override // p308oi.l
        public final /* bridge */ /* synthetic */ Unit invoke(y0.a aVar) {
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends n implements l<y0.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ y0 f64829a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(y0 y0Var) {
            super(1);
            this.f64829a = y0Var;
        }

        @Override // p308oi.l
        public final Unit invoke(y0.a aVar) {
            y0.a.l(aVar, this.f64829a, 0, 0);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends n implements l<y0.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ArrayList f64830a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ArrayList arrayList) {
            super(1);
            this.f64830a = arrayList;
        }

        @Override // p308oi.l
        public final Unit invoke(y0.a aVar) {
            y0.a aVar2 = aVar;
            ArrayList arrayList = this.f64830a;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                y0.a.l(aVar2, (y0) arrayList.get(i10), 0, 0);
            }
            return Unit.f62964a;
        }
    }

    @Override // p252m1.InterfaceC5434a0
    public final InterfaceC5436b0 h(InterfaceC5440d0 interfaceC5440d0, List<? extends Z> list, long j10) {
        int size = list.size();
        y yVar = y.f36259a;
        if (size == 0) {
            return interfaceC5440d0.G0(O1.a.j(j10), O1.a.i(j10), yVar, a.f64828a);
        }
        if (size == 1) {
            y0 y0VarZ = list.get(0).z(j10);
            return interfaceC5440d0.G0(O1.b.g(y0VarZ.f65019a, j10), O1.b.f(y0VarZ.f65020b, j10), yVar, new b(y0VarZ));
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i10 = 0; i10 < size2; i10++) {
            y0 y0VarZ2 = list.get(i10).z(j10);
            iMax = Math.max(y0VarZ2.f65019a, iMax);
            iMax2 = Math.max(y0VarZ2.f65020b, iMax2);
            arrayList.add(y0VarZ2);
        }
        return interfaceC5440d0.G0(O1.b.g(iMax, j10), O1.b.f(iMax2, j10), yVar, new c(arrayList));
    }
}
