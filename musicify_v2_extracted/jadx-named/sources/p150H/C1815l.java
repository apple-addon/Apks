package p150H;

import bi.C10076o;
import bi.C10086y;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p295O1.C4298l;
import p295O1.EnumC4300n;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p757m1.InterfaceC20547u;
import p757m1.InterfaceC20549v;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: H.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1815l implements InterfaceC20508a0 {

    /* JADX INFO: renamed from: a */
    public final C1827r<?> f5870a;

    /* JADX INFO: renamed from: H.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<AbstractC20556y0.a, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC20556y0[] f5871a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C1815l f5872b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ int f5873c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f5874d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC20556y0[] abstractC20556y0Arr, C1815l c1815l, int i10, int i11) {
            super(1);
            this.f5871a = abstractC20556y0Arr;
            this.f5872b = c1815l;
            this.f5873c = i10;
            this.f5874d = i11;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(AbstractC20556y0.a aVar) {
            AbstractC20556y0.a aVar2 = aVar;
            for (AbstractC20556y0 abstractC20556y0 : this.f5871a) {
                if (abstractC20556y0 != null) {
                    long jMo6428a = this.f5872b.f5870a.f5901b.mo6428a((((long) abstractC20556y0.f66670a) << 32) | (((long) abstractC20556y0.f66671b) & 4294967295L), (((long) this.f5873c) << 32) | (((long) this.f5874d) & 4294967295L), EnumC4300n.Ltr);
                    aVar2.m27094h(abstractC20556y0, (int) (jMo6428a >> 32), (int) (jMo6428a & 4294967295L), 0.0f);
                }
            }
            return Unit.f64582a;
        }
    }

    public C1815l(C1827r<?> c1827r) {
        this.f5870a = c1827r;
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: g */
    public final int mo2982g(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(list.get(0).mo27068v(i10));
            int iM14389s = C10076o.m14389s(list);
            int i11 = 1;
            if (1 <= iM14389s) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i11).mo27068v(i10));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i11 == iM14389s) {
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
    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: h */
    public final InterfaceC20510b0 mo2983h(InterfaceC20514d0 interfaceC20514d0, List<? extends InterfaceC20506Z> list, long j10) {
        AbstractC20556y0 abstractC20556y0;
        AbstractC20556y0 abstractC20556y1;
        int i10;
        AbstractC20556y0 abstractC20556y2;
        int i11;
        int size = list.size();
        AbstractC20556y0[] abstractC20556y0Arr = new AbstractC20556y0[size];
        List<? extends InterfaceC20506Z> list2 = list;
        int size2 = list2.size();
        long j11 = 0;
        int i12 = 0;
        while (true) {
            abstractC20556y0 = null;
            if (i12 >= size2) {
                break;
            }
            InterfaceC20506Z interfaceC20506Z = list.get(i12);
            Object objMo27064d = interfaceC20506Z.mo27064d();
            C1827r.a aVar = objMo27064d instanceof C1827r.a ? (C1827r.a) objMo27064d : null;
            if (aVar != null && ((Boolean) aVar.f5906a.getValue()).booleanValue()) {
                AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(j10);
                long j12 = (((long) abstractC20556y0Mo27057z.f66671b) & 4294967295L) | (((long) abstractC20556y0Mo27057z.f66670a) << 32);
                Unit unit = Unit.f64582a;
                abstractC20556y0Arr[i12] = abstractC20556y0Mo27057z;
                j11 = j12;
            }
            i12++;
        }
        int size3 = list2.size();
        for (int i13 = 0; i13 < size3; i13++) {
            InterfaceC20506Z interfaceC20506Z2 = list.get(i13);
            if (abstractC20556y0Arr[i13] == null) {
                abstractC20556y0Arr[i13] = interfaceC20506Z2.mo27057z(j10);
            }
        }
        if (interfaceC20514d0.mo9773k0()) {
            i10 = (int) (j11 >> 32);
        } else {
            if (size != 0) {
                abstractC20556y1 = abstractC20556y0Arr[0];
                int i14 = size - 1;
                if (i14 != 0) {
                    int i15 = abstractC20556y1 != null ? abstractC20556y1.f66670a : 0;
                    if (1 <= i14) {
                        int i16 = 1;
                        while (true) {
                            AbstractC20556y0 abstractC20556y3 = abstractC20556y0Arr[i16];
                            int i17 = abstractC20556y3 != null ? abstractC20556y3.f66670a : 0;
                            if (i15 < i17) {
                                abstractC20556y1 = abstractC20556y3;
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
                abstractC20556y1 = null;
            }
            i10 = abstractC20556y1 != null ? abstractC20556y1.f66670a : 0;
        }
        if (interfaceC20514d0.mo9773k0()) {
            i11 = (int) (j11 & 4294967295L);
        } else {
            if (size == 0) {
                abstractC20556y2 = abstractC20556y0;
            } else {
                abstractC20556y2 = abstractC20556y0Arr[0];
                int i18 = size - 1;
                if (i18 != 0) {
                    int i19 = abstractC20556y2 != null ? abstractC20556y2.f66671b : 0;
                    if (1 <= i18) {
                        int i20 = 1;
                        while (true) {
                            AbstractC20556y0 abstractC20556y4 = abstractC20556y0Arr[i20];
                            int i21 = abstractC20556y4 != null ? abstractC20556y4.f66671b : 0;
                            if (i19 < i21) {
                                abstractC20556y2 = abstractC20556y4;
                                i19 = i21;
                            }
                            if (i20 == i18) {
                                break;
                            }
                            i20++;
                        }
                    }
                    abstractC20556y0 = abstractC20556y2;
                    abstractC20556y2 = abstractC20556y0;
                }
            }
            i11 = abstractC20556y2 != null ? abstractC20556y2.f66671b : 0;
        }
        if (!interfaceC20514d0.mo9773k0()) {
            this.f5870a.f5903d.setValue(new C4298l((((long) i10) << 32) | (((long) i11) & 4294967295L)));
        }
        return interfaceC20514d0.mo9770G0(i10, i11, C10086y.f36820a, new a(abstractC20556y0Arr, this, i10, i11));
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: j */
    public final int mo2984j(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(list.get(0).mo27067o(i10));
            int iM14389s = C10076o.m14389s(list);
            int i11 = 1;
            if (1 <= iM14389s) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i11).mo27067o(i10));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i11 == iM14389s) {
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

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: k */
    public final int mo2985k(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(list.get(0).mo27066f(i10));
            int iM14389s = C10076o.m14389s(list);
            int i11 = 1;
            if (1 <= iM14389s) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i11).mo27066f(i10));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i11 == iM14389s) {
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

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: l */
    public final int mo2986l(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(list.get(0).mo27069x(i10));
            int iM14389s = C10076o.m14389s(list);
            int i11 = 1;
            if (1 <= iM14389s) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i11).mo27069x(i10));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i11 == iM14389s) {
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
