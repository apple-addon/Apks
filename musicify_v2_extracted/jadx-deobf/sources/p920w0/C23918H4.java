package p920w0;

import ai.C8531h;
import bi.C10075n;
import bi.C10086y;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19962D;
import kotlin.jvm.internal.C19981l;
import p293O.EnumC4150D0;
import p295O1.C4287a;
import p295O1.C4288b;
import p337Q1.C4719a;
import p757m1.AbstractC20556y0;
import p757m1.C20464D;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p803oi.InterfaceC21233l;
import p837qi.C22829a;

/* JADX INFO: renamed from: w0.H4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23918H4 implements InterfaceC20508a0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23953M4 f80028a;

    public C23918H4(C23953M4 c23953m4) {
        this.f80028a = c23953m4;
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: h */
    public final InterfaceC20510b0 mo2983h(InterfaceC20514d0 interfaceC20514d0, List<? extends InterfaceC20506Z> list, long j10) {
        int iMax;
        int iMax2;
        final int i10;
        int i11;
        int iM29134b;
        int size = list.size();
        for (int i12 = 0; i12 < size; i12++) {
            InterfaceC20506Z interfaceC20506Z = list.get(i12);
            if (C20464D.m27010a(interfaceC20506Z) == EnumC24191s4.THUMB) {
                final AbstractC20556y0 abstractC20556y0Mo27057z = interfaceC20506Z.mo27057z(j10);
                int size2 = list.size();
                for (int i13 = 0; i13 < size2; i13++) {
                    InterfaceC20506Z interfaceC20506Z2 = list.get(i13);
                    if (C20464D.m27010a(interfaceC20506Z2) == EnumC24191s4.TRACK) {
                        C23953M4 c23953m4 = this.f80028a;
                        EnumC4150D0 enumC4150D0 = c23953m4.f80173m;
                        EnumC4150D0 enumC4150D1 = EnumC4150D0.Vertical;
                        boolean z10 = true;
                        final AbstractC20556y0 abstractC20556y0Mo27057z2 = enumC4150D0 == enumC4150D1 ? interfaceC20506Z2.mo27057z(C4287a.m6446a(C4288b.m6468j(0, -abstractC20556y0Mo27057z.f66671b, j10, 1), 0, 0, 0, 0, 14)) : interfaceC20506Z2.mo27057z(C4287a.m6446a(C4288b.m6468j(-abstractC20556y0Mo27057z.f66670a, 0, j10, 2), 0, 0, 0, 0, 11));
                        final C19962D c19962d = new C19962D();
                        float fM30297c = c23953m4.m30297c();
                        float[] fArr = c23953m4.f80167g;
                        if (!C19981l.m26519a(fM30297c, C10075n.m14358R(fArr)) && !C19981l.m26519a(fM30297c, C10075n.m14370d0(fArr))) {
                            z10 = false;
                        }
                        int iMo27065h = abstractC20556y0Mo27057z2.mo27065h(C23890D4.f79829f);
                        int i14 = iMo27065h != Integer.MIN_VALUE ? iMo27065h : 0;
                        EnumC4150D0 enumC4150D2 = c23953m4.f80173m;
                        int i15 = c23953m4.f80161a;
                        if (enumC4150D2 == enumC4150D1) {
                            iMax = Math.max(abstractC20556y0Mo27057z2.f66670a, abstractC20556y0Mo27057z.f66670a);
                            int i16 = abstractC20556y0Mo27057z.f66671b;
                            int i17 = abstractC20556y0Mo27057z2.f66671b;
                            iMax2 = i16 + i17;
                            i10 = (iMax - abstractC20556y0Mo27057z2.f66670a) / 2;
                            i11 = i16 / 2;
                            iM29134b = (iMax - abstractC20556y0Mo27057z.f66670a) / 2;
                            c19962d.f64585a = (i15 <= 0 || z10) ? C22829a.m29134b(i17 * fM30297c) : C22829a.m29134b((i17 - (i14 * 2)) * fM30297c) + i14;
                        } else {
                            iMax = abstractC20556y0Mo27057z.f66670a + abstractC20556y0Mo27057z2.f66670a;
                            iMax2 = Math.max(abstractC20556y0Mo27057z2.f66671b, abstractC20556y0Mo27057z.f66671b);
                            i10 = abstractC20556y0Mo27057z.f66670a / 2;
                            i11 = (iMax2 - abstractC20556y0Mo27057z2.f66671b) / 2;
                            iM29134b = (i15 <= 0 || z10) ? C22829a.m29134b(abstractC20556y0Mo27057z2.f66670a * fM30297c) : C22829a.m29134b((abstractC20556y0Mo27057z2.f66670a - (i14 * 2)) * fM30297c) + i14;
                            c19962d.f64585a = (iMax2 - abstractC20556y0Mo27057z.f66671b) / 2;
                        }
                        int i18 = iMax2;
                        final int i19 = iM29134b;
                        final int i20 = i11;
                        c23953m4.f80168h.mo31949f(iMax);
                        c23953m4.f80169i.mo31949f(i18);
                        return interfaceC20514d0.mo9770G0(iMax, i18, C10086y.f36820a, new InterfaceC21233l() { // from class: w0.G4
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj) {
                                AbstractC20556y0.a aVar = (AbstractC20556y0.a) obj;
                                AbstractC20556y0.a.m27088k(aVar, abstractC20556y0Mo27057z2, i10, i20);
                                AbstractC20556y0.a.m27088k(aVar, abstractC20556y0Mo27057z, i19, c19962d.f64585a);
                                return Unit.f64582a;
                            }
                        });
                    }
                }
                C4719a.m7009c("Collection contains no element matching the predicate.");
                throw new C8531h();
            }
        }
        C4719a.m7009c("Collection contains no element matching the predicate.");
        throw new C8531h();
    }
}
