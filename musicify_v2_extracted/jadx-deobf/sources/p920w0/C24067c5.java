package p920w0;

import ai.C8531h;
import bi.C10086y;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p295O1.C4287a;
import p337Q1.C4719a;
import p757m1.AbstractC20556y0;
import p757m1.C20464D;
import p757m1.C20509b;
import p757m1.C20535o;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p803oi.InterfaceC21233l;
import p963y0.C25236O;

/* JADX INFO: renamed from: w0.c5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24067c5 implements InterfaceC20508a0 {
    /* JADX WARN: Code duplicated, block: B:63:0x0107 A[PHI: r4 r5
      0x0107: PHI (r4v8 int) = (r4v7 int), (r4v12 int), (r4v12 int) binds: [B:66:0x0121, B:59:0x00fc, B:61:0x0102] A[DONT_GENERATE, DONT_INLINE]
      0x0107: PHI (r5v13 int) = (r5v12 int), (r5v18 int), (r5v18 int) binds: [B:66:0x0121, B:59:0x00fc, B:61:0x0102] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: h */
    public final InterfaceC20510b0 mo2983h(InterfaceC20514d0 interfaceC20514d0, List<? extends InterfaceC20506Z> list, long j10) {
        InterfaceC20506Z interfaceC20506Z;
        InterfaceC20506Z interfaceC20506Z2;
        int iMo6324x0;
        int iMax;
        int i10;
        int iMo27065h;
        List<? extends InterfaceC20506Z> list2 = list;
        int iMin = Math.min(C4287a.m6453h(j10), interfaceC20514d0.mo6324x0(C24115i5.f81059a));
        List<? extends InterfaceC20506Z> list3 = list2;
        int size = list3.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                interfaceC20506Z = null;
                break;
            }
            interfaceC20506Z = list2.get(i11);
            if (C19981l.m26521c(C20464D.m27010a(interfaceC20506Z), "action")) {
                break;
            }
            i11++;
        }
        InterfaceC20506Z interfaceC20506Z3 = interfaceC20506Z;
        AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z3 != null ? interfaceC20506Z3.mo27057z(j10) : null;
        int size2 = list3.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size2) {
                interfaceC20506Z2 = null;
                break;
            }
            interfaceC20506Z2 = list2.get(i12);
            if (C19981l.m26521c(C20464D.m27010a(interfaceC20506Z2), "dismissAction")) {
                break;
            }
            i12++;
        }
        InterfaceC20506Z interfaceC20506Z4 = interfaceC20506Z2;
        final AbstractC20556y0 abstractC20556y0Mo27057z2 = interfaceC20506Z4 != null ? interfaceC20506Z4.mo27057z(j10) : null;
        int i13 = abstractC20556y0Mo27057z != null ? abstractC20556y0Mo27057z.f66670a : 0;
        int i14 = abstractC20556y0Mo27057z != null ? abstractC20556y0Mo27057z.f66671b : 0;
        int i15 = abstractC20556y0Mo27057z2 != null ? abstractC20556y0Mo27057z2.f66670a : 0;
        int i16 = abstractC20556y0Mo27057z2 != null ? abstractC20556y0Mo27057z2.f66671b : 0;
        int iMo6324x1 = ((iMin - i13) - i15) - (i15 == 0 ? interfaceC20514d0.mo6324x0(C24115i5.f81064f) : 0);
        int iM6455j = C4287a.m6455j(j10);
        if (iMo6324x1 < iM6455j) {
            iMo6324x1 = iM6455j;
        }
        int size3 = list3.size();
        int i17 = 0;
        while (i17 < size3) {
            InterfaceC20506Z interfaceC20506Z5 = list2.get(i17);
            if (C19981l.m26521c(C20464D.m27010a(interfaceC20506Z5), MimeTypes.BASE_TYPE_TEXT)) {
                final AbstractC20556y0 abstractC20556y0Mo27057z3 = interfaceC20506Z5.mo27057z(C4287a.m6446a(j10, 0, iMo6324x1, 0, 0, 9));
                C20535o c20535o = C20509b.f66602a;
                int iMo27065h2 = abstractC20556y0Mo27057z3.mo27065h(c20535o);
                int iMo27065h3 = abstractC20556y0Mo27057z3.mo27065h(C20509b.f66603b);
                boolean z10 = true;
                boolean z11 = (iMo27065h2 == Integer.MIN_VALUE || iMo27065h3 == Integer.MIN_VALUE) ? false : true;
                if (iMo27065h2 != iMo27065h3 && z11) {
                    z10 = false;
                }
                final int i18 = iMin - i15;
                final int i19 = i18 - i13;
                if (z10) {
                    iMax = Math.max(interfaceC20514d0.mo6324x0(C25236O.f86186i), Math.max(i14, i16));
                    iMo6324x0 = (iMax - abstractC20556y0Mo27057z3.f66671b) / 2;
                    if (abstractC20556y0Mo27057z == null || (iMo27065h = abstractC20556y0Mo27057z.mo27065h(c20535o)) == Integer.MIN_VALUE) {
                        i10 = 0;
                    } else {
                        i10 = (iMo27065h2 + iMo6324x0) - iMo27065h;
                    }
                } else {
                    iMo6324x0 = interfaceC20514d0.mo6324x0(C24115i5.f81060b) - iMo27065h2;
                    iMax = Math.max(interfaceC20514d0.mo6324x0(C25236O.f86187j), abstractC20556y0Mo27057z3.f66671b + iMo6324x0);
                    if (abstractC20556y0Mo27057z != null) {
                        i10 = (iMax - abstractC20556y0Mo27057z.f66671b) / 2;
                    } else {
                        i10 = 0;
                    }
                }
                final int i20 = i10;
                final int i21 = iMo6324x0;
                final int i22 = abstractC20556y0Mo27057z2 != null ? (iMax - abstractC20556y0Mo27057z2.f66671b) / 2 : 0;
                final AbstractC20556y0 abstractC20556y0 = abstractC20556y0Mo27057z;
                return interfaceC20514d0.mo9770G0(iMin, iMax, C10086y.f36820a, new InterfaceC21233l() { // from class: w0.b5
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        AbstractC20556y0.a aVar = (AbstractC20556y0.a) obj;
                        AbstractC20556y0.a.m27088k(aVar, abstractC20556y0Mo27057z3, 0, i21);
                        AbstractC20556y0 abstractC20556y1 = abstractC20556y0Mo27057z2;
                        if (abstractC20556y1 != null) {
                            AbstractC20556y0.a.m27088k(aVar, abstractC20556y1, i18, i22);
                        }
                        AbstractC20556y0 abstractC20556y2 = abstractC20556y0;
                        if (abstractC20556y2 != null) {
                            AbstractC20556y0.a.m27088k(aVar, abstractC20556y2, i19, i20);
                        }
                        return Unit.f64582a;
                    }
                });
            }
            i17++;
            list2 = list;
        }
        C4719a.m7009c("Collection contains no element matching the predicate.");
        throw new C8531h();
    }
}
