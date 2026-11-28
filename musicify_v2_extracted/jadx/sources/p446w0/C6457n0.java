package p446w0;

import O1.a;
import O1.b;
import com.google.firebase.messaging.Constants;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.h;
import p042bi.o;
import p042bi.y;
import p252m1.D;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.InterfaceC5472u;
import p252m1.InterfaceC5474v;
import p252m1.Z;
import p252m1.y0;

/* JADX INFO: renamed from: w0.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6457n0 implements InterfaceC5434a0 {
    @Override // p252m1.InterfaceC5434a0
    public final int g(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        int size = list.size();
        int iV = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iV += list.get(i11).v(i10);
        }
        return iV;
    }

    @Override // p252m1.InterfaceC5434a0
    public final InterfaceC5436b0 h(InterfaceC5440d0 interfaceC5440d0, List<? extends Z> list, long j10) {
        Z z10;
        Z z11;
        List<? extends Z> list2 = list;
        int size = list2.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                z10 = null;
                break;
            }
            z10 = list.get(i10);
            if (l.c(D.a(z10), "leadingIcon")) {
                break;
            }
            i10++;
        }
        Z z12 = z10;
        final y0 y0VarZ = z12 != null ? z12.z(a.a(j10, 0, 0, 0, 0, 10)) : null;
        int i11 = y0VarZ != null ? y0VarZ.f65019a : 0;
        final int i12 = y0VarZ != null ? y0VarZ.f65020b : 0;
        int size2 = list2.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size2) {
                z11 = null;
                break;
            }
            z11 = list.get(i13);
            if (l.c(D.a(z11), "trailingIcon")) {
                break;
            }
            i13++;
        }
        Z z13 = z11;
        final y0 y0VarZ2 = z13 != null ? z13.z(a.a(j10, 0, 0, 0, 0, 10)) : null;
        int i14 = y0VarZ2 != null ? y0VarZ2.f65019a : 0;
        final int i15 = y0VarZ2 != null ? y0VarZ2.f65020b : 0;
        int size3 = list2.size();
        int i16 = 0;
        while (i16 < size3) {
            Z z14 = list.get(i16);
            if (l.c(D.a(z14), Constants.ScionAnalytics.PARAM_LABEL)) {
                final y0 y0VarZ3 = z14.z(b.j(-(i11 + i14), 0, j10, 2));
                int i17 = y0VarZ3.f65019a + i11 + i14;
                final int iMax = Math.max(i12, Math.max(y0VarZ3.f65020b, i15));
                final int i18 = i11;
                return interfaceC5440d0.G0(i17, iMax, y.f36259a, new p308oi.l() { // from class: w0.m0
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        y0.a aVar = (y0.a) obj;
                        y0 y0Var = y0VarZ;
                        int i19 = iMax;
                        if (y0Var != null) {
                            y0.a.k(aVar, y0Var, 0, Math.round((1 + 0.0f) * ((i19 - i12) / 2.0f)));
                        }
                        y0 y0Var2 = y0VarZ3;
                        int i20 = i18;
                        y0.a.k(aVar, y0Var2, i20, 0);
                        y0 y0Var3 = y0VarZ2;
                        if (y0Var3 != null) {
                            y0.a.k(aVar, y0Var3, i20 + y0Var2.f65019a, Math.round((1 + 0.0f) * ((i19 - i15) / 2.0f)));
                        }
                        return Unit.f62964a;
                    }
                });
            }
            i16++;
            i11 = i11;
        }
        Q1.a.c("Collection contains no element matching the predicate.");
        throw new h();
    }

    @Override // p252m1.InterfaceC5434a0
    public final int j(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(list.get(0).o(i10));
            int iS = o.s(list);
            int i11 = 1;
            if (1 <= iS) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i11).o(i10));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i11 == iS) {
                        break;
                    }
                    i11++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // p252m1.InterfaceC5434a0
    public final int k(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(list.get(0).f(i10));
            int iS = o.s(list);
            int i11 = 1;
            if (1 <= iS) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i11).f(i10));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i11 == iS) {
                        break;
                    }
                    i11++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // p252m1.InterfaceC5434a0
    public final int l(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        int size = list.size();
        int iX = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iX += list.get(i11).x(i10);
        }
        return iX;
    }
}
