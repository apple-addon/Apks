package p331q0;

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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T0 implements InterfaceC5434a0 {
    @Override // p252m1.InterfaceC5434a0
    public final InterfaceC5436b0 h(InterfaceC5440d0 interfaceC5440d0, List<? extends Z> list, long j10) {
        int iX0;
        int iMax;
        int size = list.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            Z z10 = list.get(i11);
            if (l.c(D.a(z10), "action")) {
                long j11 = j10;
                final y0 y0VarZ = z10.z(j11);
                int iH = (a.h(j11) - y0VarZ.f65019a) - interfaceC5440d0.x0(W0.f69042e);
                int iJ = a.j(j11);
                int i12 = iH < iJ ? iJ : iH;
                int size2 = list.size();
                int i13 = 0;
                while (i13 < size2) {
                    Z z11 = list.get(i13);
                    if (l.c(D.a(z11), MimeTypes.BASE_TYPE_TEXT)) {
                        final y0 y0VarZ2 = z11.z(a.a(j11, 0, i12, 0, 0, 9));
                        C5461o c5461o = C5435b.f64951a;
                        int iH2 = y0VarZ2.h(c5461o);
                        int iH3 = y0VarZ2.h(C5435b.f64952b);
                        boolean z12 = true;
                        boolean z13 = (iH2 == Integer.MIN_VALUE || iH3 == Integer.MIN_VALUE) ? false : true;
                        if (iH2 != iH3 && z13) {
                            z12 = false;
                        }
                        final int iH4 = a.h(j10) - y0VarZ.f65019a;
                        if (z12) {
                            iMax = Math.max(interfaceC5440d0.x0(W0.f69043f), y0VarZ.f65020b);
                            iX0 = (iMax - y0VarZ2.f65020b) / 2;
                            int iH5 = y0VarZ.h(c5461o);
                            if (iH5 != Integer.MIN_VALUE) {
                                i10 = (iH2 + iX0) - iH5;
                            }
                        } else {
                            iX0 = interfaceC5440d0.x0(W0.f69038a) - iH2;
                            iMax = Math.max(interfaceC5440d0.x0(W0.f69044g), y0VarZ2.f65020b + iX0);
                            i10 = (iMax - y0VarZ.f65020b) / 2;
                        }
                        final int i14 = i10;
                        final int i15 = iX0;
                        return interfaceC5440d0.G0(a.h(j10), iMax, y.f36259a, new p308oi.l() { // from class: q0.S0
                            @Override // p308oi.l
                            public final Object invoke(Object obj) {
                                y0.a aVar = (y0.a) obj;
                                y0.a.k(aVar, y0VarZ2, 0, i15);
                                y0.a.k(aVar, y0VarZ, iH4, i14);
                                return Unit.f62964a;
                            }
                        });
                    }
                    i13++;
                    j11 = j10;
                }
                Q1.a.c("Collection contains no element matching the predicate.");
                throw new h();
            }
        }
        Q1.a.c("Collection contains no element matching the predicate.");
        throw new h();
    }
}
