package p731k8;

import com.apple.android.music.R;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1853i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5549O;
import p449Vb.C7110O;
import p559b1.C9743d;
import p568bc.C9921f;
import p710j8.C19329C;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p862s0.C23007c;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.A1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19694A1 {

    /* JADX INFO: renamed from: k8.A1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C19329C f63507a;

        public a(C19329C c19329c) {
            this.f63507a = c19329c;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C9743d c9743dM29346a = C23007c.m29346a();
                interfaceC25604n2.mo31810P(-1732986873);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C7110O(7);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C19832q1.m26324a(this.f63507a, c9743dM29346a, (InterfaceC21222a) objMo31795A, false, true, false, interfaceC25604n2, 24960, 40);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m26275a(C19329C selectedLocationState, InterfaceC25604n interfaceC25604n, int i10) {
        C19981l.m26525g(selectedLocationState, "selectedLocationState");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1035726722);
        if ((((c25613qMo31819i.mo31809O(selectedLocationState) ? 4 : 2) | i10) & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C19856y1.m26331a(C4303q.m6520s(c25613qMo31819i, R.string.selected_location), null, null, C1853i.m3073c(1356269035, true, new a(selectedLocationState), c25613qMo31819i), ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36235k, c25613qMo31819i, 3072, 6);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C5549O(selectedLocationState, i10);
        }
    }
}
