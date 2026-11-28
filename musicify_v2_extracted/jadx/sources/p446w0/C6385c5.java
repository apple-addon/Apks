package p446w0;

import O1.a;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.h;
import p042bi.y;
import p252m1.C5435b;
import p252m1.C5461o;
import p252m1.D;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.Z;
import p252m1.y0;
import p486y0.O;

/* JADX INFO: renamed from: w0.c5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6385c5 implements InterfaceC5434a0 {
    /* JADX WARN: Code duplicated, block: B:63:0x0107 A[PHI: r4 r5
      0x0107: PHI (r4v8 int) = (r4v7 int), (r4v12 int), (r4v12 int) binds: [B:66:0x0121, B:59:0x00fc, B:61:0x0102] A[DONT_GENERATE, DONT_INLINE]
      0x0107: PHI (r5v13 int) = (r5v12 int), (r5v18 int), (r5v18 int) binds: [B:66:0x0121, B:59:0x00fc, B:61:0x0102] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p252m1.InterfaceC5434a0
    public final InterfaceC5436b0 h(InterfaceC5440d0 interfaceC5440d0, List<? extends Z> list, long j10) {
        Z z10;
        Z z11;
        int iX0;
        int iMax;
        int i10;
        int iH;
        List<? extends Z> list2 = list;
        int iMin = Math.min(a.h(j10), interfaceC5440d0.x0(C6427i5.f79258a));
        List<? extends Z> list3 = list2;
        int size = list3.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                z10 = null;
                break;
            }
            z10 = list2.get(i11);
            if (l.c(D.a(z10), "action")) {
                break;
            }
            i11++;
        }
        Z z12 = z10;
        y0 y0VarZ = z12 != null ? z12.z(j10) : null;
        int size2 = list3.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size2) {
                z11 = null;
                break;
            }
            z11 = list2.get(i12);
            if (l.c(D.a(z11), "dismissAction")) {
                break;
            }
            i12++;
        }
        Z z13 = z11;
        final y0 y0VarZ2 = z13 != null ? z13.z(j10) : null;
        int i13 = y0VarZ != null ? y0VarZ.f65019a : 0;
        int i14 = y0VarZ != null ? y0VarZ.f65020b : 0;
        int i15 = y0VarZ2 != null ? y0VarZ2.f65019a : 0;
        int i16 = y0VarZ2 != null ? y0VarZ2.f65020b : 0;
        int iX1 = ((iMin - i13) - i15) - (i15 == 0 ? interfaceC5440d0.x0(C6427i5.f79263f) : 0);
        int iJ = a.j(j10);
        if (iX1 < iJ) {
            iX1 = iJ;
        }
        int size3 = list3.size();
        int i17 = 0;
        while (i17 < size3) {
            Z z14 = list2.get(i17);
            if (l.c(D.a(z14), MimeTypes.BASE_TYPE_TEXT)) {
                final y0 y0VarZ3 = z14.z(a.a(j10, 0, iX1, 0, 0, 9));
                C5461o c5461o = C5435b.f64951a;
                int iH2 = y0VarZ3.h(c5461o);
                int iH3 = y0VarZ3.h(C5435b.f64952b);
                boolean z15 = true;
                boolean z16 = (iH2 == Integer.MIN_VALUE || iH3 == Integer.MIN_VALUE) ? false : true;
                if (iH2 != iH3 && z16) {
                    z15 = false;
                }
                final int i18 = iMin - i15;
                final int i19 = i18 - i13;
                if (z15) {
                    iMax = Math.max(interfaceC5440d0.x0(O.f84318i), Math.max(i14, i16));
                    iX0 = (iMax - y0VarZ3.f65020b) / 2;
                    if (y0VarZ == null || (iH = y0VarZ.h(c5461o)) == Integer.MIN_VALUE) {
                        i10 = 0;
                    } else {
                        i10 = (iH2 + iX0) - iH;
                    }
                } else {
                    iX0 = interfaceC5440d0.x0(C6427i5.f79259b) - iH2;
                    iMax = Math.max(interfaceC5440d0.x0(O.f84319j), y0VarZ3.f65020b + iX0);
                    if (y0VarZ != null) {
                        i10 = (iMax - y0VarZ.f65020b) / 2;
                    } else {
                        i10 = 0;
                    }
                }
                final int i20 = i10;
                final int i21 = iX0;
                final int i22 = y0VarZ2 != null ? (iMax - y0VarZ2.f65020b) / 2 : 0;
                final y0 y0Var = y0VarZ;
                return interfaceC5440d0.G0(iMin, iMax, y.f36259a, new p308oi.l() { // from class: w0.b5
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        y0.a aVar = (y0.a) obj;
                        y0.a.k(aVar, y0VarZ3, 0, i21);
                        y0 y0Var2 = y0VarZ2;
                        if (y0Var2 != null) {
                            y0.a.k(aVar, y0Var2, i18, i22);
                        }
                        y0 y0Var3 = y0Var;
                        if (y0Var3 != null) {
                            y0.a.k(aVar, y0Var3, i19, i20);
                        }
                        return Unit.f62964a;
                    }
                });
            }
            i17++;
            list2 = list;
        }
        Q1.a.c("Collection contains no element matching the predicate.");
        throw new h();
    }
}
