package p920w0;

import ai.C8531h;
import bi.C10076o;
import bi.C10086y;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p294O0.C4276e;
import p295O1.C4287a;
import p295O1.EnumC4300n;
import p337Q1.C4719a;
import p377S.C5584e;
import p757m1.AbstractC20556y0;
import p757m1.C20464D;
import p757m1.C20509b;
import p757m1.C20535o;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p757m1.InterfaceC20547u;
import p757m1.InterfaceC20549v;
import p803oi.InterfaceC21233l;
import p837qi.C22829a;
import p941x0.InterfaceC24800a0;

/* JADX INFO: renamed from: w0.m6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24148m6 implements InterfaceC20508a0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC24800a0 f81220a;

    /* JADX INFO: renamed from: b */
    public final C5584e.f f81221b;

    /* JADX INFO: renamed from: c */
    public final C4276e.a f81222c;

    /* JADX INFO: renamed from: d */
    public final float f81223d;

    public C24148m6(InterfaceC24800a0 interfaceC24800a0, C5584e.f fVar, C4276e.a aVar, float f10) {
        this.f81220a = interfaceC24800a0;
        this.f81221b = fVar;
        this.f81222c = aVar;
        this.f81223d = f10;
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: g */
    public final int mo2982g(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        int size = list.size();
        int iMo27068v = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iMo27068v += list.get(i11).mo27068v(i10);
        }
        return iMo27068v;
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: h */
    public final InterfaceC20510b0 mo2983h(final InterfaceC20514d0 interfaceC20514d0, List<? extends InterfaceC20506Z> list, final long j10) {
        int iM6453h;
        int size = list.size();
        final int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC20506Z interfaceC20506Z = list.get(i11);
            if (C19981l.m26521c(C20464D.m27010a(interfaceC20506Z), "navigationIcon")) {
                final AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(C4287a.m6446a(j10, 0, 0, 0, 0, 14));
                List<? extends InterfaceC20506Z> list2 = list;
                int size2 = list2.size();
                int i12 = 0;
                while (i12 < size2) {
                    InterfaceC20506Z interfaceC20506Z2 = list.get(i12);
                    if (C19981l.m26521c(C20464D.m27010a(interfaceC20506Z2), "actionIcons")) {
                        final AbstractC20556y0 abstractC20556y0Mo27057z2 = interfaceC20506Z2.mo27057z(C4287a.m6446a(j10, 0, 0, 0, 0, 14));
                        if (C4287a.m6453h(j10) == Integer.MAX_VALUE) {
                            iM6453h = C4287a.m6453h(j10);
                        } else {
                            iM6453h = (C4287a.m6453h(j10) - abstractC20556y0Mo27057z.f66670a) - abstractC20556y0Mo27057z2.f66670a;
                            if (iM6453h < 0) {
                                iM6453h = 0;
                            }
                        }
                        int i13 = iM6453h;
                        int size3 = list2.size();
                        int i14 = 0;
                        while (i14 < size3) {
                            InterfaceC20506Z interfaceC20506Z3 = list.get(i14);
                            if (C19981l.m26521c(C20464D.m27010a(interfaceC20506Z3), "title")) {
                                final AbstractC20556y0 abstractC20556y0Mo27057z3 = interfaceC20506Z3.mo27057z(C4287a.m6446a(j10, 0, i13, 0, 0, 12));
                                C20535o c20535o = C20509b.f66603b;
                                int iMo27065h = abstractC20556y0Mo27057z3.mo27065h(c20535o) != Integer.MIN_VALUE ? abstractC20556y0Mo27057z3.mo27065h(c20535o) : 0;
                                float fInvoke = this.f81220a.invoke();
                                int iM29134b = Float.isNaN(fInvoke) ? 0 : C22829a.m29134b(fInvoke);
                                final int iMax = Math.max(interfaceC20514d0.mo6324x0(this.f81223d), abstractC20556y0Mo27057z3.f66671b);
                                if (C4287a.m6452g(j10) == Integer.MAX_VALUE) {
                                    i10 = iMax;
                                } else {
                                    int i15 = iM29134b + iMax;
                                    if (i15 >= 0) {
                                        i10 = i15;
                                    }
                                }
                                final int i16 = iMo27065h;
                                return interfaceC20514d0.mo9770G0(C4287a.m6453h(j10), i10, C10086y.f36820a, new InterfaceC21233l(i10, abstractC20556y0Mo27057z3, abstractC20556y0Mo27057z2, j10, interfaceC20514d0, this, i16, iMax) { // from class: w0.l6

                                    /* JADX INFO: renamed from: b */
                                    public final /* synthetic */ int f81159b;

                                    /* JADX INFO: renamed from: c */
                                    public final /* synthetic */ AbstractC20556y0 f81160c;

                                    /* JADX INFO: renamed from: d */
                                    public final /* synthetic */ AbstractC20556y0 f81161d;

                                    /* JADX INFO: renamed from: e */
                                    public final /* synthetic */ long f81162e;

                                    /* JADX INFO: renamed from: f */
                                    public final /* synthetic */ InterfaceC20514d0 f81163f;

                                    /* JADX INFO: renamed from: g */
                                    public final /* synthetic */ C24148m6 f81164g;

                                    /* JADX WARN: Code duplicated, block: B:11:0x0059  */
                                    /* JADX WARN: Code duplicated, block: B:12:0x0060  */
                                    /* JADX WARN: Code duplicated, block: B:14:0x0068  */
                                    @Override // p803oi.InterfaceC21233l
                                    public final Object invoke(Object obj) {
                                        int iM6453h2;
                                        C5584e.c cVar;
                                        C5584e.f fVar;
                                        AbstractC20556y0.a aVar = (AbstractC20556y0.a) obj;
                                        AbstractC20556y0 abstractC20556y0 = this.f81158a;
                                        int i17 = abstractC20556y0.f66671b;
                                        int i18 = this.f81159b;
                                        int i19 = 0;
                                        AbstractC20556y0.a.m27088k(aVar, abstractC20556y0, 0, (i18 - i17) / 2);
                                        int iMax2 = Math.max(this.f81163f.mo6324x0(C24207v.f81680c), abstractC20556y0.f66670a);
                                        AbstractC20556y0 abstractC20556y1 = this.f81161d;
                                        int i20 = abstractC20556y1.f66670a;
                                        C24148m6 c24148m6 = this.f81164g;
                                        C4276e.a aVar2 = c24148m6.f81222c;
                                        AbstractC20556y0 abstractC20556y2 = this.f81160c;
                                        int i21 = abstractC20556y2.f66670a;
                                        long j11 = this.f81162e;
                                        int iMo6429a = aVar2.mo6429a(i21, C4287a.m6453h(j11), EnumC4300n.Ltr);
                                        if (iMo6429a >= iMax2) {
                                            if (abstractC20556y2.f66670a + iMo6429a > C4287a.m6453h(j11) - i20) {
                                                iM6453h2 = (C4287a.m6453h(j11) - i20) - (abstractC20556y2.f66670a + iMo6429a);
                                            }
                                            cVar = C5584e.f18976e;
                                            fVar = c24148m6.f81221b;
                                            if (C19981l.m26521c(fVar, cVar)) {
                                                i19 = (i18 - abstractC20556y2.f66671b) / 2;
                                            } else if (C19981l.m26521c(fVar, C5584e.f18975d)) {
                                                i19 = i18 - abstractC20556y2.f66671b;
                                            }
                                            AbstractC20556y0.a.m27088k(aVar, abstractC20556y2, iMo6429a, i19);
                                            AbstractC20556y0.a.m27088k(aVar, abstractC20556y1, C4287a.m6453h(j11) - abstractC20556y1.f66670a, (i18 - abstractC20556y1.f66671b) / 2);
                                            return Unit.f64582a;
                                        }
                                        iM6453h2 = iMax2 - iMo6429a;
                                        iMo6429a += iM6453h2;
                                        cVar = C5584e.f18976e;
                                        fVar = c24148m6.f81221b;
                                        if (C19981l.m26521c(fVar, cVar)) {
                                            i19 = (i18 - abstractC20556y2.f66671b) / 2;
                                        } else if (C19981l.m26521c(fVar, C5584e.f18975d)) {
                                            i19 = i18 - abstractC20556y2.f66671b;
                                        }
                                        AbstractC20556y0.a.m27088k(aVar, abstractC20556y2, iMo6429a, i19);
                                        AbstractC20556y0.a.m27088k(aVar, abstractC20556y1, C4287a.m6453h(j11) - abstractC20556y1.f66670a, (i18 - abstractC20556y1.f66671b) / 2);
                                        return Unit.f64582a;
                                    }
                                });
                            }
                            i14++;
                            this = this;
                        }
                        C4719a.m7009c("Collection contains no element matching the predicate.");
                        throw new C8531h();
                    }
                    i12++;
                    this = this;
                }
                C4719a.m7009c("Collection contains no element matching the predicate.");
                throw new C8531h();
            }
        }
        C4719a.m7009c("Collection contains no element matching the predicate.");
        throw new C8531h();
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: j */
    public final int mo2984j(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        Integer numValueOf;
        int iMo6324x0 = interfaceC20549v.mo6324x0(this.f81223d);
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
        return Math.max(iMo6324x0, numValueOf != null ? numValueOf.intValue() : 0);
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: k */
    public final int mo2985k(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        Integer numValueOf;
        int iMo6324x0 = interfaceC20549v.mo6324x0(this.f81223d);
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
        return Math.max(iMo6324x0, numValueOf != null ? numValueOf.intValue() : 0);
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: l */
    public final int mo2986l(InterfaceC20549v interfaceC20549v, List<? extends InterfaceC20547u> list, int i10) {
        int size = list.size();
        int iMo27069x = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iMo27069x += list.get(i11).mo27069x(i10);
        }
        return iMo27069x;
    }
}
