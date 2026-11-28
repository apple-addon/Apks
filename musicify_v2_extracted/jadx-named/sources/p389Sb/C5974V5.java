package p389Sb;

import bi.C10055G;
import bi.C10086y;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p295O1.C4302p;
import p757m1.AbstractC20556y0;
import p757m1.C20509b;
import p757m1.C20535o;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p803oi.InterfaceC21233l;
import p837qi.C22829a;

/* JADX INFO: renamed from: Sb.V5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5974V5 implements InterfaceC20508a0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ long f20157a;

    public C5974V5(long j10) {
        this.f20157a = j10;
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: h */
    public final InterfaceC20510b0 mo2983h(InterfaceC20514d0 Layout, List<? extends InterfaceC20506Z> measurables, long j10) {
        C19981l.m26525g(Layout, "$this$Layout");
        C19981l.m26525g(measurables, "measurables");
        final int i10 = 0;
        final AbstractC20556y0 abstractC20556y0Mo27057z = measurables.get(0).mo27057z(j10);
        final AbstractC20556y0 abstractC20556y0Mo27057z2 = measurables.get(1).mo27057z(j10);
        int iMo27065h = abstractC20556y0Mo27057z.mo27065h(C20509b.f66603b);
        int iMo27065h2 = abstractC20556y0Mo27057z2.mo27065h(C20509b.f66602a);
        boolean z10 = (iMo27065h == Integer.MIN_VALUE || iMo27065h2 == Integer.MIN_VALUE) ? false : true;
        long j11 = this.f20157a;
        boolean z11 = C4302p.m6501d(j11) && C4302p.m6500c(j11) > 0.0f;
        if (z10 && z11) {
            int iM29134b = (C22829a.m29134b(Layout.mo6315H0(j11)) + iMo27065h) - iMo27065h2;
            if (iM29134b >= 0) {
                i10 = iM29134b;
            }
        } else {
            i10 = abstractC20556y0Mo27057z.f66671b;
        }
        int iMax = Math.max(abstractC20556y0Mo27057z.f66670a, abstractC20556y0Mo27057z2.f66670a);
        int iMax2 = Math.max(abstractC20556y0Mo27057z.f66671b, abstractC20556y0Mo27057z2.f66671b + i10);
        C20535o c20535o = ExtensionsKt.f52459a;
        int iMo27065h3 = abstractC20556y0Mo27057z.mo27065h(c20535o);
        return Layout.mo9770G0(iMax, iMax2, iMo27065h3 == Integer.MIN_VALUE ? C10086y.f36820a : C10055G.m14318o(new Pair(c20535o, Integer.valueOf(iMo27065h3))), new InterfaceC21233l() { // from class: Sb.U5
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                AbstractC20556y0.a layout = (AbstractC20556y0.a) obj;
                C19981l.m26525g(layout, "$this$layout");
                layout.m27094h(abstractC20556y0Mo27057z, 0, 0, 0.0f);
                layout.m27094h(abstractC20556y0Mo27057z2, 0, i10, 0.0f);
                return Unit.f64582a;
            }
        });
    }
}
