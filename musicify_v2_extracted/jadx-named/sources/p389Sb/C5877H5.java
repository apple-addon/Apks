package p389Sb;

import ai.C8537n;
import bi.C10086y;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p295O1.C4287a;
import p295O1.C4288b;
import p295O1.C4295i;
import p757m1.AbstractC20556y0;
import p757m1.C20464D;
import p757m1.C20535o;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p803oi.InterfaceC21233l;
import p902ui.C23539j;

/* JADX INFO: renamed from: Sb.H5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5877H5 implements InterfaceC20508a0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ float f19800a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC5828A5 f19801b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ float f19802c;

    public C5877H5(float f10, InterfaceC5828A5 interfaceC5828A5, float f11) {
        this.f19800a = f10;
        this.f19801b = interfaceC5828A5;
        this.f19802c = f11;
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC20506Z m8334a(List<? extends InterfaceC20506Z> list, EnumC5905L5 enumC5905L5) {
        for (InterfaceC20506Z interfaceC20506Z : list) {
            if (C20464D.m27010a(interfaceC20506Z) == enumC5905L5) {
                return interfaceC20506Z;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:32:0x00be  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:44:0x00da  */
    /* JADX WARN: Code duplicated, block: B:45:0x00df  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:49:0x0102  */
    /* JADX WARN: Code duplicated, block: B:52:0x010d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0110  */
    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: h */
    public final InterfaceC20510b0 mo2983h(InterfaceC20514d0 Layout, List<? extends InterfaceC20506Z> measurables, final long j10) {
        final int i10;
        int iM6453h;
        int iMo6324x0;
        boolean z10;
        AbstractC20556y0 abstractC20556y0Mo27057z;
        final int i11;
        int iMax;
        int iM6452g;
        final int i12;
        int i13;
        final int i14;
        C19981l.m26525g(Layout, "$this$Layout");
        C19981l.m26525g(measurables, "measurables");
        long jM6446a = C4287a.m6446a(j10, 0, 0, 0, 0, 10);
        final AbstractC20556y0 abstractC20556y0Mo27057z2 = m8334a(measurables, EnumC5905L5.Leading).mo27057z(jM6446a);
        int iM6453h2 = C4287a.m6453h(j10) - abstractC20556y0Mo27057z2.f66670a;
        final AbstractC20556y0 abstractC20556y0Mo27057z3 = m8334a(measurables, EnumC5905L5.Trailing).mo27057z(C4287a.m6446a(jM6446a, 0, iM6453h2 < 0 ? 0 : iM6453h2, 0, 0, 13));
        int iM6453h3 = (C4287a.m6453h(j10) - abstractC20556y0Mo27057z2.f66670a) - abstractC20556y0Mo27057z3.f66670a;
        int i15 = iM6453h3 < 0 ? 0 : iM6453h3;
        final AbstractC20556y0 abstractC20556y0Mo27057z4 = m8334a(measurables, EnumC5905L5.Main).mo27057z(C4287a.m6446a(jM6446a, i15, i15, 0, 0, 12));
        int iMo6324x1 = Layout.mo6324x0(this.f19800a);
        InterfaceC5828A5.b bVar = InterfaceC5828A5.b.f19591a;
        InterfaceC5828A5 interfaceC5828A5 = this.f19801b;
        if (C19981l.m26521c(interfaceC5828A5, bVar)) {
            int i16 = abstractC20556y0Mo27057z2.f66670a;
            if (i16 != 0) {
                i10 = i16;
            }
            if (C19981l.m26521c(interfaceC5828A5, InterfaceC5828A5.c.f19592a)) {
                abstractC20556y0Mo27057z = null;
            } else {
                iM6453h = (C4287a.m6453h(j10) - i10) - iMo6324x1;
                if (iM6453h < 0) {
                    iM6453h = 0;
                }
                InterfaceC20506Z interfaceC20506ZM8334a = m8334a(measurables, EnumC5905L5.Divider);
                iMo6324x0 = Layout.mo6324x0(this.f19802c);
                if (iMo6324x0 < 1) {
                    iMo6324x0 = 1;
                }
                if (iM6453h >= 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!((iMo6324x0 >= 0) & z10)) {
                    C4295i.m6479a("width and height must be >= 0");
                }
                abstractC20556y0Mo27057z = interfaceC20506ZM8334a.mo27057z(C4288b.m6466h(iM6453h, iM6453h, iMo6324x0, iMo6324x0));
            }
            if (abstractC20556y0Mo27057z != null) {
                i11 = abstractC20556y0Mo27057z.f66671b;
            } else {
                i11 = 0;
            }
            iMax = Math.max(Math.max(abstractC20556y0Mo27057z2.f66671b, Math.max(abstractC20556y0Mo27057z4.f66671b, abstractC20556y0Mo27057z3.f66671b)) + i11, C4287a.m6454i(j10));
            iM6452g = C4287a.m6452g(j10);
            if (iMax > iM6452g) {
                i12 = iM6452g;
            } else {
                i12 = iMax;
            }
            i13 = ((i12 - i11) - abstractC20556y0Mo27057z4.f66671b) / 2;
            if (i13 < 0) {
                i14 = 0;
            } else {
                i14 = i13;
            }
            final AbstractC20556y0 abstractC20556y0 = abstractC20556y0Mo27057z;
            return Layout.mo9770G0(C4287a.m6453h(j10), i12, C10086y.f36820a, new InterfaceC21233l() { // from class: Sb.G5
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj) {
                    int iIntValue;
                    AbstractC20556y0.a layout = (AbstractC20556y0.a) obj;
                    C19981l.m26525g(layout, "$this$layout");
                    C20535o c20535o = ExtensionsKt.f52459a;
                    AbstractC20556y0 abstractC20556y1 = abstractC20556y0Mo27057z4;
                    int iMo27065h = abstractC20556y1.mo27065h(c20535o);
                    AbstractC20556y0 abstractC20556y2 = abstractC20556y0Mo27057z2;
                    int iMo27065h2 = abstractC20556y2.mo27065h(c20535o);
                    int i17 = i14;
                    int i18 = i12;
                    Integer numValueOf = (iMo27065h == Integer.MIN_VALUE || iMo27065h2 == Integer.MIN_VALUE) ? null : Integer.valueOf(C23539j.m29860h((iMo27065h + i17) - iMo27065h2, 0, Math.max(0, i18 - abstractC20556y2.f66671b)));
                    int i19 = i11;
                    if (numValueOf != null) {
                        iIntValue = numValueOf.intValue();
                    } else {
                        iIntValue = ((i18 - i19) - abstractC20556y2.f66671b) / 2;
                        if (iIntValue < 0) {
                            iIntValue = 0;
                        }
                    }
                    AbstractC20556y0.a.m27088k(layout, abstractC20556y2, 0, iIntValue);
                    AbstractC20556y0.a.m27088k(layout, abstractC20556y1, abstractC20556y2.f66670a, i17);
                    int iM6453h4 = C4287a.m6453h(j10);
                    AbstractC20556y0 abstractC20556y3 = abstractC20556y0Mo27057z3;
                    int i20 = iM6453h4 - abstractC20556y3.f66670a;
                    int i21 = i18 - i19;
                    int i22 = (i21 - abstractC20556y3.f66671b) / 2;
                    AbstractC20556y0.a.m27088k(layout, abstractC20556y3, i20, i22 >= 0 ? i22 : 0);
                    AbstractC20556y0 abstractC20556y4 = abstractC20556y0;
                    if (abstractC20556y4 != null) {
                        AbstractC20556y0.a.m27088k(layout, abstractC20556y4, i10, i21);
                    }
                    return Unit.f64582a;
                }
            });
        }
        if (!C19981l.m26521c(interfaceC5828A5, InterfaceC5828A5.a.f19590a) && !C19981l.m26521c(interfaceC5828A5, InterfaceC5828A5.c.f19592a)) {
            throw new C8537n();
        }
        i10 = iMo6324x1;
        if (C19981l.m26521c(interfaceC5828A5, InterfaceC5828A5.c.f19592a)) {
            abstractC20556y0Mo27057z = null;
        } else {
            iM6453h = (C4287a.m6453h(j10) - i10) - iMo6324x1;
            if (iM6453h < 0) {
                iM6453h = 0;
            }
            InterfaceC20506Z interfaceC20506ZM8334a2 = m8334a(measurables, EnumC5905L5.Divider);
            iMo6324x0 = Layout.mo6324x0(this.f19802c);
            if (iMo6324x0 < 1) {
                iMo6324x0 = 1;
            }
            if (iM6453h >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!((iMo6324x0 >= 0) & z10)) {
                C4295i.m6479a("width and height must be >= 0");
            }
            abstractC20556y0Mo27057z = interfaceC20506ZM8334a2.mo27057z(C4288b.m6466h(iM6453h, iM6453h, iMo6324x0, iMo6324x0));
        }
        if (abstractC20556y0Mo27057z != null) {
            i11 = abstractC20556y0Mo27057z.f66671b;
        } else {
            i11 = 0;
        }
        iMax = Math.max(Math.max(abstractC20556y0Mo27057z2.f66671b, Math.max(abstractC20556y0Mo27057z4.f66671b, abstractC20556y0Mo27057z3.f66671b)) + i11, C4287a.m6454i(j10));
        iM6452g = C4287a.m6452g(j10);
        if (iMax > iM6452g) {
            i12 = iM6452g;
        } else {
            i12 = iMax;
        }
        i13 = ((i12 - i11) - abstractC20556y0Mo27057z4.f66671b) / 2;
        if (i13 < 0) {
            i14 = 0;
        } else {
            i14 = i13;
        }
        final AbstractC20556y0 abstractC20556y1 = abstractC20556y0Mo27057z;
        return Layout.mo9770G0(C4287a.m6453h(j10), i12, C10086y.f36820a, new InterfaceC21233l() { // from class: Sb.G5
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                int iIntValue;
                AbstractC20556y0.a layout = (AbstractC20556y0.a) obj;
                C19981l.m26525g(layout, "$this$layout");
                C20535o c20535o = ExtensionsKt.f52459a;
                AbstractC20556y0 abstractC20556y2 = abstractC20556y0Mo27057z4;
                int iMo27065h = abstractC20556y2.mo27065h(c20535o);
                AbstractC20556y0 abstractC20556y3 = abstractC20556y0Mo27057z2;
                int iMo27065h2 = abstractC20556y3.mo27065h(c20535o);
                int i17 = i14;
                int i18 = i12;
                Integer numValueOf = (iMo27065h == Integer.MIN_VALUE || iMo27065h2 == Integer.MIN_VALUE) ? null : Integer.valueOf(C23539j.m29860h((iMo27065h + i17) - iMo27065h2, 0, Math.max(0, i18 - abstractC20556y3.f66671b)));
                int i19 = i11;
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = ((i18 - i19) - abstractC20556y3.f66671b) / 2;
                    if (iIntValue < 0) {
                        iIntValue = 0;
                    }
                }
                AbstractC20556y0.a.m27088k(layout, abstractC20556y3, 0, iIntValue);
                AbstractC20556y0.a.m27088k(layout, abstractC20556y2, abstractC20556y3.f66670a, i17);
                int iM6453h4 = C4287a.m6453h(j10);
                AbstractC20556y0 abstractC20556y4 = abstractC20556y0Mo27057z3;
                int i20 = iM6453h4 - abstractC20556y4.f66670a;
                int i21 = i18 - i19;
                int i22 = (i21 - abstractC20556y4.f66671b) / 2;
                AbstractC20556y0.a.m27088k(layout, abstractC20556y4, i20, i22 >= 0 ? i22 : 0);
                AbstractC20556y0 abstractC20556y5 = abstractC20556y1;
                if (abstractC20556y5 != null) {
                    AbstractC20556y0.a.m27088k(layout, abstractC20556y5, i10, i21);
                }
                return Unit.f64582a;
            }
        });
    }
}
