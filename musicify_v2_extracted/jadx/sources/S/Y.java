package S;

import kotlin.Unit;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface Y extends W0 {
    @Override // S.W0
    default int a(p252m1.y0 y0Var) {
        return i() ? y0Var.Q() : y0Var.T();
    }

    @Override // S.W0
    default void b(int i10, int[] iArr, int[] iArr2, InterfaceC5440d0 interfaceC5440d0) {
        if (i()) {
            m().c(interfaceC5440d0, i10, iArr, interfaceC5440d0.getLayoutDirection(), iArr2);
        } else {
            n().b(interfaceC5440d0, i10, iArr, iArr2);
        }
    }

    @Override // S.W0
    default long c(int i10, int i11, int i12, boolean z10) {
        if (i()) {
            C2047a1 c2047a1 = Y0.f18704a;
            return !z10 ? O1.b.a(i10, i11, 0, i12) : O1.a.C0145a.b(i10, i11, 0, i12);
        }
        C2103z c2103z = C2099x.f18888a;
        return !z10 ? O1.b.a(0, i12, i10, i11) : O1.a.C0145a.a(0, i12, i10, i11);
    }

    @Override // S.W0
    default int d(p252m1.y0 y0Var) {
        return i() ? y0Var.T() : y0Var.Q();
    }

    @Override // S.W0
    default InterfaceC5436b0 e(final p252m1.y0[] y0VarArr, InterfaceC5440d0 interfaceC5440d0, final int i10, final int[] iArr, int i11, final int i12, final int[] iArr2, final int i13, final int i14, final int i15) {
        int i16;
        int i17;
        if (i()) {
            i17 = i11;
            i16 = i12;
        } else {
            i16 = i11;
            i17 = i12;
        }
        final O1.n layoutDirection = i() ? O1.n.Ltr : interfaceC5440d0.getLayoutDirection();
        return interfaceC5440d0.G0(i17, i16, p042bi.y.f36259a, new p308oi.l() { // from class: S.X
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                F f10;
                m1.y0.a aVar = (m1.y0.a) obj;
                int[] iArr3 = iArr2;
                int i18 = iArr3 != null ? iArr3[i13] : 0;
                int i19 = i14;
                for (int i20 = i19; i20 < i15; i20++) {
                    p252m1.y0 y0Var = y0VarArr[i20];
                    kotlin.jvm.internal.l.d(y0Var);
                    O1.n nVar = layoutDirection;
                    int i21 = i10;
                    Y y10 = this;
                    int i22 = i12;
                    y10.getClass();
                    Object objD = y0Var.d();
                    X0 x10 = objD instanceof X0 ? (X0) objD : null;
                    if (x10 == null || (f10 = x10.f18703c) == null) {
                        f10 = y10.f();
                    }
                    int iA = f10.a(i22, nVar, y0Var, i21) + i18;
                    boolean zI = y10.i();
                    int[] iArr4 = iArr;
                    if (zI) {
                        aVar.h(y0Var, iArr4[i20 - i19], iA, 0.0f);
                    } else {
                        aVar.h(y0Var, iA, iArr4[i20 - i19], 0.0f);
                    }
                }
                return Unit.f62964a;
            }
        });
    }

    F f();

    boolean i();

    C2057e.InterfaceC0196e m();

    C2057e.m n();
}
