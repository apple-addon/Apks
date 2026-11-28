package H;

import java.util.List;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p252m1.InterfaceC5472u;
import p252m1.InterfaceC5474v;

/* JADX INFO: renamed from: H.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1173l implements InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r<?> f5824a;

    /* JADX INFO: renamed from: H.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p252m1.y0[] f5825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C1173l f5826b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f5827c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f5828d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p252m1.y0[] y0VarArr, C1173l c1173l, int i10, int i11) {
            super(1);
            this.f5825a = y0VarArr;
            this.f5826b = c1173l;
            this.f5827c = i10;
            this.f5828d = i11;
        }

        @Override // p308oi.l
        public final Unit invoke(m1.y0.a aVar) {
            m1.y0.a aVar2 = aVar;
            for (p252m1.y0 y0Var : this.f5825a) {
                if (y0Var != null) {
                    long jA = this.f5826b.f5824a.f5855b.a((((long) y0Var.f65019a) << 32) | (((long) y0Var.f65020b) & 4294967295L), (((long) this.f5827c) << 32) | (((long) this.f5828d) & 4294967295L), O1.n.Ltr);
                    aVar2.h(y0Var, (int) (jA >> 32), (int) (jA & 4294967295L), 0.0f);
                }
            }
            return Unit.f62964a;
        }
    }

    public C1173l(r<?> rVar) {
        this.f5824a = rVar;
    }

    @Override // p252m1.InterfaceC5434a0
    public final int g(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(list.get(0).v(i10));
            int iS = p042bi.o.s(list);
            int i11 = 1;
            if (1 <= iS) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i11).v(i10));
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p252m1.InterfaceC5434a0
    public final InterfaceC5436b0 h(InterfaceC5440d0 interfaceC5440d0, List<? extends p252m1.Z> list, long j10) {
        p252m1.y0 y0Var;
        p252m1.y0 y0Var2;
        int i10;
        p252m1.y0 y0Var3;
        int i11;
        int size = list.size();
        p252m1.y0[] y0VarArr = new p252m1.y0[size];
        List<? extends p252m1.Z> list2 = list;
        int size2 = list2.size();
        long j11 = 0;
        int i12 = 0;
        while (true) {
            y0Var = null;
            if (i12 >= size2) {
                break;
            }
            p252m1.Z z10 = list.get(i12);
            Object objD = z10.d();
            r.a aVar = objD instanceof r.a ? (r.a) objD : null;
            if (aVar != null && ((Boolean) aVar.f5860a.getValue()).booleanValue()) {
                p252m1.y0 y0VarZ = z10.z(j10);
                long j12 = (((long) y0VarZ.f65020b) & 4294967295L) | (((long) y0VarZ.f65019a) << 32);
                Unit unit = Unit.f62964a;
                y0VarArr[i12] = y0VarZ;
                j11 = j12;
            }
            i12++;
        }
        int size3 = list2.size();
        for (int i13 = 0; i13 < size3; i13++) {
            p252m1.Z z11 = list.get(i13);
            if (y0VarArr[i13] == null) {
                y0VarArr[i13] = z11.z(j10);
            }
        }
        if (interfaceC5440d0.k0()) {
            i10 = (int) (j11 >> 32);
        } else {
            if (size != 0) {
                y0Var2 = y0VarArr[0];
                int i14 = size - 1;
                if (i14 != 0) {
                    int i15 = y0Var2 != null ? y0Var2.f65019a : 0;
                    if (1 <= i14) {
                        int i16 = 1;
                        while (true) {
                            p252m1.y0 y0Var4 = y0VarArr[i16];
                            int i17 = y0Var4 != null ? y0Var4.f65019a : 0;
                            if (i15 < i17) {
                                y0Var2 = y0Var4;
                                i15 = i17;
                            }
                            if (i16 == i14) {
                                break;
                            }
                            i16++;
                        }
                    }
                }
            } else {
                y0Var2 = null;
            }
            i10 = y0Var2 != null ? y0Var2.f65019a : 0;
        }
        if (interfaceC5440d0.k0()) {
            i11 = (int) (j11 & 4294967295L);
        } else {
            if (size == 0) {
                y0Var3 = y0Var;
            } else {
                y0Var3 = y0VarArr[0];
                int i18 = size - 1;
                if (i18 != 0) {
                    int i19 = y0Var3 != null ? y0Var3.f65020b : 0;
                    if (1 <= i18) {
                        int i20 = 1;
                        while (true) {
                            p252m1.y0 y0Var5 = y0VarArr[i20];
                            int i21 = y0Var5 != null ? y0Var5.f65020b : 0;
                            if (i19 < i21) {
                                y0Var3 = y0Var5;
                                i19 = i21;
                            }
                            if (i20 == i18) {
                                break;
                            }
                            i20++;
                        }
                    }
                    y0Var = y0Var3;
                    y0Var3 = y0Var;
                }
            }
            i11 = y0Var3 != null ? y0Var3.f65020b : 0;
        }
        if (!interfaceC5440d0.k0()) {
            this.f5824a.f5857d.setValue(new O1.l((((long) i10) << 32) | (((long) i11) & 4294967295L)));
        }
        return interfaceC5440d0.G0(i10, i11, p042bi.y.f36259a, new a(y0VarArr, this, i10, i11));
    }

    @Override // p252m1.InterfaceC5434a0
    public final int j(InterfaceC5474v interfaceC5474v, List<? extends InterfaceC5472u> list, int i10) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(list.get(0).o(i10));
            int iS = p042bi.o.s(list);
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
            int iS = p042bi.o.s(list);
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
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(list.get(0).x(i10));
            int iS = p042bi.o.s(list);
            int i11 = 1;
            if (1 <= iS) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i11).x(i10));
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
}
