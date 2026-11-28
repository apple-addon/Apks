package p446w0;

import O.D0;
import O1.a;
import O1.b;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.h;
import p042bi.n;
import p042bi.y;
import p252m1.D;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.Z;
import p252m1.y0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class H4 implements InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M4 f78252a;

    public H4(M4 m10) {
        this.f78252a = m10;
    }

    @Override // p252m1.InterfaceC5434a0
    public final InterfaceC5436b0 h(InterfaceC5440d0 interfaceC5440d0, List<? extends Z> list, long j10) {
        int iMax;
        int iMax2;
        final int i10;
        int i11;
        int iB;
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            Z z10 = list.get(i12);
            if (D.a(z10) == EnumC6495s4.THUMB) {
                final y0 y0VarZ = z10.z(j10);
                int size2 = list.size();
                for (int i13 = 0; i13 < size2; i13++) {
                    Z z11 = list.get(i13);
                    if (D.a(z11) == EnumC6495s4.TRACK) {
                        M4 m10 = this.f78252a;
                        D0 d10 = m10.f78395m;
                        D0 d11 = D0.Vertical;
                        boolean z12 = true;
                        final y0 y0VarZ2 = d10 == d11 ? z11.z(a.a(b.j(0, -y0VarZ.f65020b, j10, 1), 0, 0, 0, 0, 14)) : z11.z(a.a(b.j(-y0VarZ.f65019a, 0, j10, 2), 0, 0, 0, 0, 11));
                        final kotlin.jvm.internal.D d12 = new kotlin.jvm.internal.D();
                        float fC = m10.c();
                        float[] fArr = m10.f78390g;
                        if (!l.a(fC, n.R(fArr)) && !l.a(fC, n.d0(fArr))) {
                            z12 = false;
                        }
                        int iH = y0VarZ2.h(D4.f78061f);
                        int i14 = iH != Integer.MIN_VALUE ? iH : 0;
                        D0 d13 = m10.f78395m;
                        int i15 = m10.f78384a;
                        if (d13 == d11) {
                            iMax = Math.max(y0VarZ2.f65019a, y0VarZ.f65019a);
                            int i16 = y0VarZ.f65020b;
                            int i17 = y0VarZ2.f65020b;
                            iMax2 = i16 + i17;
                            i10 = (iMax - y0VarZ2.f65019a) / 2;
                            i11 = i16 / 2;
                            iB = (iMax - y0VarZ.f65019a) / 2;
                            d12.f62967a = (i15 <= 0 || z12) ? p347qi.a.b(i17 * fC) : p347qi.a.b((i17 - (i14 * 2)) * fC) + i14;
                        } else {
                            iMax = y0VarZ.f65019a + y0VarZ2.f65019a;
                            iMax2 = Math.max(y0VarZ2.f65020b, y0VarZ.f65020b);
                            i10 = y0VarZ.f65019a / 2;
                            i11 = (iMax2 - y0VarZ2.f65020b) / 2;
                            iB = (i15 <= 0 || z12) ? p347qi.a.b(y0VarZ2.f65019a * fC) : p347qi.a.b((y0VarZ2.f65019a - (i14 * 2)) * fC) + i14;
                            d12.f62967a = (iMax2 - y0VarZ.f65020b) / 2;
                        }
                        int i18 = iMax2;
                        final int i19 = iB;
                        final int i20 = i11;
                        m10.f78391h.f(iMax);
                        m10.f78392i.f(i18);
                        return interfaceC5440d0.G0(iMax, i18, y.f36259a, new p308oi.l() { // from class: w0.G4
                            @Override // p308oi.l
                            public final Object invoke(Object obj) {
                                y0.a aVar = (y0.a) obj;
                                y0.a.k(aVar, y0VarZ2, i10, i20);
                                y0.a.k(aVar, y0VarZ, i19, d12.f62967a);
                                return Unit.f62964a;
                            }
                        });
                    }
                }
                Q1.a.c("Collection contains no element matching the predicate.");
                throw new h();
            }
        }
        Q1.a.c("Collection contains no element matching the predicate.");
        throw new h();
    }
}
