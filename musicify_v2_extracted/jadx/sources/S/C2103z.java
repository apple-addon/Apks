package S;

import Nj.C1727u0;
import com.google.android.exoplayer2.util.Log;
import java.util.List;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.InterfaceC5472u;
import p252m1.InterfaceC5474v;

/* JADX INFO: renamed from: S.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2103z implements InterfaceC5434a0, W0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2057e.m f18900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O0.e.a f18901b;

    public C2103z(C2057e.m mVar, O0.e.a aVar) {
        this.f18900a = mVar;
        this.f18901b = aVar;
    }

    @Override // S.W0
    public final int a(p252m1.y0 y0Var) {
        return y0Var.f65019a;
    }

    @Override // S.W0
    public final void b(int i10, int[] iArr, int[] iArr2, InterfaceC5440d0 interfaceC5440d0) {
        this.f18900a.b(interfaceC5440d0, i10, iArr, iArr2);
    }

    @Override // S.W0
    public final long c(int i10, int i11, int i12, boolean z10) {
        C2103z c2103z = C2099x.f18888a;
        return !z10 ? O1.b.a(0, i12, i10, i11) : O1.a.C0145a.a(0, i12, i10, i11);
    }

    @Override // S.W0
    public final int d(p252m1.y0 y0Var) {
        return y0Var.f65020b;
    }

    @Override // S.W0
    public final InterfaceC5436b0 e(final p252m1.y0[] y0VarArr, final InterfaceC5440d0 interfaceC5440d0, final int i10, final int[] iArr, int i11, final int i12, int[] iArr2, int i13, int i14, int i15) {
        return interfaceC5440d0.G0(i12, i11, p042bi.y.f36259a, new p308oi.l() { // from class: S.y
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                m1.y0.a aVar = (m1.y0.a) obj;
                p252m1.y0[] y0VarArr2 = y0VarArr;
                int length = y0VarArr2.length;
                int i16 = 0;
                int i17 = 0;
                while (i16 < length) {
                    p252m1.y0 y0Var = y0VarArr2[i16];
                    int i18 = i17 + 1;
                    kotlin.jvm.internal.l.d(y0Var);
                    Object objD = y0Var.d();
                    X0 x10 = objD instanceof X0 ? (X0) objD : null;
                    O1.n layoutDirection = interfaceC5440d0.getLayoutDirection();
                    C2103z c2103z = this;
                    c2103z.getClass();
                    F f10 = x10 != null ? x10.f18703c : null;
                    int i19 = i12;
                    aVar.h(y0Var, f10 != null ? f10.a(i19, layoutDirection, y0Var, i10) : c2103z.f18901b.a(y0Var.f65019a, i19, layoutDirection), iArr[i17], 0.0f);
                    i16++;
                    i17 = i18;
                }
                return Unit.f62964a;
            }
        });
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2103z)) {
            return false;
        }
        C2103z c2103z = (C2103z) obj;
        return kotlin.jvm.internal.l.c(this.f18900a, c2103z.f18900a) && kotlin.jvm.internal.l.c(this.f18901b, c2103z.f18901b);
    }

    @Override // p252m1.InterfaceC5434a0
    public final int g(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        int iX0 = interfaceC5474v.x0(this.f18900a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iX0, i10);
        List<? extends InterfaceC5472u> list2 = list;
        int size = list2.size();
        int iMax = 0;
        float f10 = 0.0f;
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC5472u interfaceC5472u = list.get(i11);
            float fE = com.apple.android.music.library3.X0.e(com.apple.android.music.library3.X0.d(interfaceC5472u));
            if (fE == 0.0f) {
                int iMin2 = Math.min(interfaceC5472u.f(Log.LOG_LEVEL_OFF), i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i10 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, interfaceC5472u.v(iMin2));
            } else if (fE > 0.0f) {
                f10 += fE;
            }
        }
        int iRound = f10 == 0.0f ? 0 : i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i10 - iMin, 0) / f10);
        int size2 = list2.size();
        for (int i12 = 0; i12 < size2; i12++) {
            InterfaceC5472u interfaceC5472u2 = list.get(i12);
            float fE2 = com.apple.android.music.library3.X0.e(com.apple.android.music.library3.X0.d(interfaceC5472u2));
            if (fE2 > 0.0f) {
                iMax = Math.max(iMax, interfaceC5472u2.v(iRound != Integer.MAX_VALUE ? Math.round(iRound * fE2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    @Override // p252m1.InterfaceC5434a0
    public final InterfaceC5436b0 h(InterfaceC5440d0 interfaceC5440d0, List<? extends p252m1.Z> list, long j10) {
        return C1727u0.n(this, O1.a.i(j10), O1.a.j(j10), O1.a.g(j10), O1.a.h(j10), interfaceC5440d0.x0(this.f18900a.a()), interfaceC5440d0, list, new p252m1.y0[list.size()], 0, list.size(), null, 0);
    }

    public final int hashCode() {
        return Float.hashCode(this.f18901b.f14357a) + (this.f18900a.hashCode() * 31);
    }

    @Override // p252m1.InterfaceC5434a0
    public final int j(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        int iX0 = interfaceC5474v.x0(this.f18900a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i11 = 0;
        float f10 = 0.0f;
        for (int i12 = 0; i12 < size; i12++) {
            InterfaceC5472u interfaceC5472u = list.get(i12);
            float fE = com.apple.android.music.library3.X0.e(com.apple.android.music.library3.X0.d(interfaceC5472u));
            int iO = interfaceC5472u.o(i10);
            if (fE == 0.0f) {
                i11 += iO;
            } else if (fE > 0.0f) {
                f10 += fE;
                iMax = Math.max(iMax, Math.round(iO / fE));
            }
        }
        return ((list.size() - 1) * iX0) + Math.round(iMax * f10) + i11;
    }

    @Override // p252m1.InterfaceC5434a0
    public final int k(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        int iX0 = interfaceC5474v.x0(this.f18900a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i11 = 0;
        float f10 = 0.0f;
        for (int i12 = 0; i12 < size; i12++) {
            InterfaceC5472u interfaceC5472u = list.get(i12);
            float fE = com.apple.android.music.library3.X0.e(com.apple.android.music.library3.X0.d(interfaceC5472u));
            int iF = interfaceC5472u.f(i10);
            if (fE == 0.0f) {
                i11 += iF;
            } else if (fE > 0.0f) {
                f10 += fE;
                iMax = Math.max(iMax, Math.round(iF / fE));
            }
        }
        return ((list.size() - 1) * iX0) + Math.round(iMax * f10) + i11;
    }

    @Override // p252m1.InterfaceC5434a0
    public final int l(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        int iX0 = interfaceC5474v.x0(this.f18900a.a());
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * iX0, i10);
        List<? extends InterfaceC5472u> list2 = list;
        int size = list2.size();
        int iMax = 0;
        float f10 = 0.0f;
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC5472u interfaceC5472u = list.get(i11);
            float fE = com.apple.android.music.library3.X0.e(com.apple.android.music.library3.X0.d(interfaceC5472u));
            if (fE == 0.0f) {
                int iMin2 = Math.min(interfaceC5472u.f(Log.LOG_LEVEL_OFF), i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i10 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, interfaceC5472u.x(iMin2));
            } else if (fE > 0.0f) {
                f10 += fE;
            }
        }
        int iRound = f10 == 0.0f ? 0 : i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i10 - iMin, 0) / f10);
        int size2 = list2.size();
        for (int i12 = 0; i12 < size2; i12++) {
            InterfaceC5472u interfaceC5472u2 = list.get(i12);
            float fE2 = com.apple.android.music.library3.X0.e(com.apple.android.music.library3.X0.d(interfaceC5472u2));
            if (fE2 > 0.0f) {
                iMax = Math.max(iMax, interfaceC5472u2.x(iRound != Integer.MAX_VALUE ? Math.round(iRound * fE2) : Integer.MAX_VALUE));
            }
        }
        return iMax;
    }

    public final String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.f18900a + ", horizontalAlignment=" + this.f18901b + ')';
    }
}
