package S;

import java.util.List;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;

/* JADX INFO: renamed from: S.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2082o implements InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O0.c f18826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f18827b;

    public C2082o(O0.c cVar, boolean z10) {
        this.f18826a = cVar;
        this.f18827b = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2082o)) {
            return false;
        }
        C2082o c2082o = (C2082o) obj;
        return kotlin.jvm.internal.l.c(this.f18826a, c2082o.f18826a) && this.f18827b == c2082o.f18827b;
    }

    @Override // p252m1.InterfaceC5434a0
    public final InterfaceC5436b0 h(final InterfaceC5440d0 interfaceC5440d0, final List<? extends p252m1.Z> list, long j10) {
        int iJ;
        int i10;
        p252m1.y0 y0VarZ;
        int i11 = 1;
        boolean zIsEmpty = list.isEmpty();
        p042bi.y yVar = p042bi.y.f36259a;
        if (zIsEmpty) {
            return interfaceC5440d0.G0(O1.a.j(j10), O1.a.i(j10), yVar, new Q9.k(i11));
        }
        long j11 = this.f18827b ? j10 : j10 & (-8589934589L);
        if (list.size() == 1) {
            final p252m1.Z z10 = list.get(0);
            F.K<O0.c, InterfaceC5434a0> k10 = C2076l.f18798a;
            Object objD = z10.d();
            C2069i c2069i = objD instanceof C2069i ? (C2069i) objD : null;
            if (c2069i != null ? c2069i.f18781M : false) {
                iJ = O1.a.j(j10);
                i10 = O1.a.i(j10);
                int iJ2 = O1.a.j(j10);
                int i12 = O1.a.i(j10);
                if (((i12 < 0 ? 0 : 1) & (iJ2 >= 0 ? 1 : 0)) == 0) {
                    O1.i.a("width and height must be >= 0");
                }
                y0VarZ = z10.z(O1.b.h(iJ2, iJ2, i12, i12));
            } else {
                y0VarZ = z10.z(j11);
                iJ = Math.max(O1.a.j(j10), y0VarZ.f65019a);
                i10 = Math.max(O1.a.i(j10), y0VarZ.f65020b);
            }
            final int i13 = i10;
            final int i14 = iJ;
            final p252m1.y0 y0Var = y0VarZ;
            return interfaceC5440d0.G0(i14, i13, yVar, new p308oi.l() { // from class: S.m
                @Override // p308oi.l
                public final Object invoke(Object obj) {
                    C2076l.b((m1.y0.a) obj, y0Var, z10, interfaceC5440d0.getLayoutDirection(), i14, i13, this.f18826a);
                    return Unit.f62964a;
                }
            });
        }
        final p252m1.y0[] y0VarArr = new p252m1.y0[list.size()];
        final kotlin.jvm.internal.D d10 = new kotlin.jvm.internal.D();
        d10.f62967a = O1.a.j(j10);
        final kotlin.jvm.internal.D d11 = new kotlin.jvm.internal.D();
        d11.f62967a = O1.a.i(j10);
        List<? extends p252m1.Z> list2 = list;
        int size = list2.size();
        int i15 = 0;
        int i16 = 0;
        while (i15 < size) {
            p252m1.Z z11 = list.get(i15);
            F.K<O0.c, InterfaceC5434a0> k11 = C2076l.f18798a;
            int i17 = i11;
            Object objD2 = z11.d();
            C2069i c2069i2 = objD2 instanceof C2069i ? (C2069i) objD2 : null;
            if (c2069i2 != null ? c2069i2.f18781M : false) {
                i16 = i17;
            } else {
                p252m1.y0 y0VarZ2 = z11.z(j11);
                y0VarArr[i15] = y0VarZ2;
                d10.f62967a = Math.max(d10.f62967a, y0VarZ2.f65019a);
                d11.f62967a = Math.max(d11.f62967a, y0VarZ2.f65020b);
            }
            i15++;
            i11 = i17;
        }
        if (i16 != 0) {
            int i18 = d10.f62967a;
            int i19 = i18 != Integer.MAX_VALUE ? i18 : 0;
            int i20 = d11.f62967a;
            long jA = O1.b.a(i19, i18, i20 != Integer.MAX_VALUE ? i20 : 0, i20);
            int size2 = list2.size();
            for (int i21 = 0; i21 < size2; i21++) {
                p252m1.Z z12 = list.get(i21);
                F.K<O0.c, InterfaceC5434a0> k12 = C2076l.f18798a;
                Object objD3 = z12.d();
                C2069i c2069i3 = objD3 instanceof C2069i ? (C2069i) objD3 : null;
                if (c2069i3 != null ? c2069i3.f18781M : false) {
                    y0VarArr[i21] = z12.z(jA);
                }
            }
        }
        return interfaceC5440d0.G0(d10.f62967a, d11.f62967a, yVar, new p308oi.l() { // from class: S.n
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                m1.y0.a aVar = (m1.y0.a) obj;
                p252m1.y0[] y0VarArr2 = y0VarArr;
                int length = y0VarArr2.length;
                int i22 = 0;
                int i23 = 0;
                while (i23 < length) {
                    int i24 = i22;
                    p252m1.y0 y0Var2 = y0VarArr2[i23];
                    kotlin.jvm.internal.l.e(y0Var2, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
                    C2076l.b(aVar, y0Var2, (p252m1.Z) list.get(i24), interfaceC5440d0.getLayoutDirection(), d10.f62967a, d11.f62967a, this.f18826a);
                    i23++;
                    i22 = i24 + 1;
                }
                return Unit.f62964a;
            }
        });
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f18827b) + (this.f18826a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BoxMeasurePolicy(alignment=");
        sb2.append(this.f18826a);
        sb2.append(", propagateMinConstraints=");
        return I8.a.a(sb2, this.f18827b, ')');
    }
}
