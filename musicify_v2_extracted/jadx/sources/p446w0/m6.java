package p446w0;

import O0.e;
import O1.a;
import O1.n;
import S.C2057e;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.h;
import p042bi.o;
import p042bi.y;
import p252m1.C5435b;
import p252m1.C5461o;
import p252m1.D;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.InterfaceC5472u;
import p252m1.InterfaceC5474v;
import p252m1.Z;
import p252m1.y0;
import p466x0.InterfaceC6723a0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m6 implements InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC6723a0 f79416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2057e.f f79417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e.a f79418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f79419d;

    public m6(InterfaceC6723a0 interfaceC6723a0, C2057e.f fVar, e.a aVar, float f10) {
        this.f79416a = interfaceC6723a0;
        this.f79417b = fVar;
        this.f79418c = aVar;
        this.f79419d = f10;
    }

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
    public final InterfaceC5436b0 h(final InterfaceC5440d0 interfaceC5440d0, List<? extends Z> list, final long j10) {
        int iH;
        int size = list.size();
        final int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            Z z10 = list.get(i11);
            if (l.c(D.a(z10), "navigationIcon")) {
                final y0 y0VarZ = z10.z(a.a(j10, 0, 0, 0, 0, 14));
                List<? extends Z> list2 = list;
                int size2 = list2.size();
                int i12 = 0;
                while (i12 < size2) {
                    Z z11 = list.get(i12);
                    if (l.c(D.a(z11), "actionIcons")) {
                        final y0 y0VarZ2 = z11.z(a.a(j10, 0, 0, 0, 0, 14));
                        if (a.h(j10) == Integer.MAX_VALUE) {
                            iH = a.h(j10);
                        } else {
                            iH = (a.h(j10) - y0VarZ.f65019a) - y0VarZ2.f65019a;
                            if (iH < 0) {
                                iH = 0;
                            }
                        }
                        int i13 = iH;
                        int size3 = list2.size();
                        int i14 = 0;
                        while (i14 < size3) {
                            Z z12 = list.get(i14);
                            if (l.c(D.a(z12), "title")) {
                                final y0 y0VarZ3 = z12.z(a.a(j10, 0, i13, 0, 0, 12));
                                C5461o c5461o = C5435b.f64952b;
                                int iH2 = y0VarZ3.h(c5461o) != Integer.MIN_VALUE ? y0VarZ3.h(c5461o) : 0;
                                float fInvoke = this.f79416a.invoke();
                                int iB = Float.isNaN(fInvoke) ? 0 : p347qi.a.b(fInvoke);
                                final int iMax = Math.max(interfaceC5440d0.x0(this.f79419d), y0VarZ3.f65020b);
                                if (a.g(j10) == Integer.MAX_VALUE) {
                                    i10 = iMax;
                                } else {
                                    int i15 = iB + iMax;
                                    if (i15 >= 0) {
                                        i10 = i15;
                                    }
                                }
                                final int i16 = iH2;
                                return interfaceC5440d0.G0(a.h(j10), i10, y.f36259a, new p308oi.l(i10, y0VarZ3, y0VarZ2, j10, interfaceC5440d0, this, i16, iMax) { // from class: w0.l6

                                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                                    public final /* synthetic */ int f79356b;

                                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                                    public final /* synthetic */ y0 f79357c;

                                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                                    public final /* synthetic */ y0 f79358d;

                                    /* JADX INFO: renamed from: e, reason: collision with root package name */
                                    public final /* synthetic */ long f79359e;

                                    /* JADX INFO: renamed from: f, reason: collision with root package name */
                                    public final /* synthetic */ InterfaceC5440d0 f79360f;

                                    /* JADX INFO: renamed from: g, reason: collision with root package name */
                                    public final /* synthetic */ m6 f79361g;

                                    /* JADX WARN: Code duplicated, block: B:11:0x0059  */
                                    /* JADX WARN: Code duplicated, block: B:12:0x0060  */
                                    /* JADX WARN: Code duplicated, block: B:14:0x0068  */
                                    @Override // p308oi.l
                                    public final Object invoke(Object obj) {
                                        int iH3;
                                        C2057e.c cVar;
                                        C2057e.f fVar;
                                        y0.a aVar = (y0.a) obj;
                                        y0 y0Var = this.f79355a;
                                        int i17 = y0Var.f65020b;
                                        int i18 = this.f79356b;
                                        int i19 = 0;
                                        y0.a.k(aVar, y0Var, 0, (i18 - i17) / 2);
                                        int iMax2 = Math.max(this.f79360f.x0(C6511v.f79862c), y0Var.f65019a);
                                        y0 y0Var2 = this.f79358d;
                                        int i20 = y0Var2.f65019a;
                                        m6 m6Var = this.f79361g;
                                        e.a aVar2 = m6Var.f79418c;
                                        y0 y0Var3 = this.f79357c;
                                        int i21 = y0Var3.f65019a;
                                        long j11 = this.f79359e;
                                        int iA = aVar2.a(i21, a.h(j11), n.Ltr);
                                        if (iA >= iMax2) {
                                            if (y0Var3.f65019a + iA > a.h(j11) - i20) {
                                                iH3 = (a.h(j11) - i20) - (y0Var3.f65019a + iA);
                                            }
                                            cVar = C2057e.f18735e;
                                            fVar = m6Var.f79417b;
                                            if (l.c(fVar, cVar)) {
                                                i19 = (i18 - y0Var3.f65020b) / 2;
                                            } else if (l.c(fVar, C2057e.f18734d)) {
                                                i19 = i18 - y0Var3.f65020b;
                                            }
                                            y0.a.k(aVar, y0Var3, iA, i19);
                                            y0.a.k(aVar, y0Var2, a.h(j11) - y0Var2.f65019a, (i18 - y0Var2.f65020b) / 2);
                                            return Unit.f62964a;
                                        }
                                        iH3 = iMax2 - iA;
                                        iA += iH3;
                                        cVar = C2057e.f18735e;
                                        fVar = m6Var.f79417b;
                                        if (l.c(fVar, cVar)) {
                                            i19 = (i18 - y0Var3.f65020b) / 2;
                                        } else if (l.c(fVar, C2057e.f18734d)) {
                                            i19 = i18 - y0Var3.f65020b;
                                        }
                                        y0.a.k(aVar, y0Var3, iA, i19);
                                        y0.a.k(aVar, y0Var2, a.h(j11) - y0Var2.f65019a, (i18 - y0Var2.f65020b) / 2);
                                        return Unit.f62964a;
                                    }
                                });
                            }
                            i14++;
                            this = this;
                        }
                        Q1.a.c("Collection contains no element matching the predicate.");
                        throw new h();
                    }
                    i12++;
                    this = this;
                }
                Q1.a.c("Collection contains no element matching the predicate.");
                throw new h();
            }
        }
        Q1.a.c("Collection contains no element matching the predicate.");
        throw new h();
    }

    @Override // p252m1.InterfaceC5434a0
    public final int j(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        Integer numValueOf;
        int iX0 = interfaceC5474v.x0(this.f79419d);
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
        return Math.max(iX0, numValueOf != null ? numValueOf.intValue() : 0);
    }

    @Override // p252m1.InterfaceC5434a0
    public final int k(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        Integer numValueOf;
        int iX0 = interfaceC5474v.x0(this.f79419d);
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
        return Math.max(iX0, numValueOf != null ? numValueOf.intValue() : 0);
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
