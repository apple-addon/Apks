package p822q0;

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

/* JADX INFO: renamed from: q0.T0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21767T0 implements InterfaceC20508a0 {
    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: h */
    public final InterfaceC20510b0 mo2983h(InterfaceC20514d0 interfaceC20514d0, List<? extends InterfaceC20506Z> list, long j10) {
        int iMo6324x0;
        int iMax;
        int size = list.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC20506Z interfaceC20506Z = list.get(i11);
            if (C19981l.m26521c(C20464D.m27010a(interfaceC20506Z), "action")) {
                long j11 = j10;
                final AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(j11);
                int iM6453h = (C4287a.m6453h(j11) - abstractC20556y0Mo27057z.f66670a) - interfaceC20514d0.mo6324x0(C21773W0.f70739e);
                int iM6455j = C4287a.m6455j(j11);
                int i12 = iM6453h < iM6455j ? iM6455j : iM6453h;
                int size2 = list.size();
                int i13 = 0;
                while (i13 < size2) {
                    InterfaceC20506Z interfaceC20506Z2 = list.get(i13);
                    if (C19981l.m26521c(C20464D.m27010a(interfaceC20506Z2), MimeTypes.BASE_TYPE_TEXT)) {
                        final AbstractC20556y0 abstractC20556y0Mo27057z2 = interfaceC20506Z2.mo27057z(C4287a.m6446a(j11, 0, i12, 0, 0, 9));
                        C20535o c20535o = C20509b.f66602a;
                        int iMo27065h = abstractC20556y0Mo27057z2.mo27065h(c20535o);
                        int iMo27065h2 = abstractC20556y0Mo27057z2.mo27065h(C20509b.f66603b);
                        boolean z10 = true;
                        boolean z11 = (iMo27065h == Integer.MIN_VALUE || iMo27065h2 == Integer.MIN_VALUE) ? false : true;
                        if (iMo27065h != iMo27065h2 && z11) {
                            z10 = false;
                        }
                        final int iM6453h2 = C4287a.m6453h(j10) - abstractC20556y0Mo27057z.f66670a;
                        if (z10) {
                            iMax = Math.max(interfaceC20514d0.mo6324x0(C21773W0.f70740f), abstractC20556y0Mo27057z.f66671b);
                            iMo6324x0 = (iMax - abstractC20556y0Mo27057z2.f66671b) / 2;
                            int iMo27065h3 = abstractC20556y0Mo27057z.mo27065h(c20535o);
                            if (iMo27065h3 != Integer.MIN_VALUE) {
                                i10 = (iMo27065h + iMo6324x0) - iMo27065h3;
                            }
                        } else {
                            iMo6324x0 = interfaceC20514d0.mo6324x0(C21773W0.f70735a) - iMo27065h;
                            iMax = Math.max(interfaceC20514d0.mo6324x0(C21773W0.f70741g), abstractC20556y0Mo27057z2.f66671b + iMo6324x0);
                            i10 = (iMax - abstractC20556y0Mo27057z.f66671b) / 2;
                        }
                        final int i14 = i10;
                        final int i15 = iMo6324x0;
                        return interfaceC20514d0.mo9770G0(C4287a.m6453h(j10), iMax, C10086y.f36820a, new InterfaceC21233l() { // from class: q0.S0
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj) {
                                AbstractC20556y0.a aVar = (AbstractC20556y0.a) obj;
                                AbstractC20556y0.a.m27088k(aVar, abstractC20556y0Mo27057z2, 0, i15);
                                AbstractC20556y0.a.m27088k(aVar, abstractC20556y0Mo27057z, iM6453h2, i14);
                                return Unit.f64582a;
                            }
                        });
                    }
                    i13++;
                    j11 = j10;
                }
                C4719a.m7009c("Collection contains no element matching the predicate.");
                throw new C8531h();
            }
        }
        C4719a.m7009c("Collection contains no element matching the predicate.");
        throw new C8531h();
    }
}
