package p731k8;

import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p282N8.InterfaceC3945q;
import p389Sb.C5833B3;
import p418U.InterfaceC6518d;
import p580c9.C10161b;
import p710j8.C19329C;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.T0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19749T0 implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5833B3<C19329C> f63785a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l<C19329C, Unit> f63786b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ConcertHubLocationPickerFragment.C12212d f63787c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC3945q f63788d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ float f63789e;

    public C19749T0(C5833B3 c5833b3, InterfaceC21233l interfaceC21233l, ConcertHubLocationPickerFragment.C12212d c12212d, InterfaceC3945q interfaceC3945q, float f10) {
        this.f63785a = c5833b3;
        this.f63786b = interfaceC21233l;
        this.f63787c = c12212d;
        this.f63788d = interfaceC3945q;
        this.f63789e = f10;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC6518d item = interfaceC6518d;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            interfaceC25604n2.mo31810P(375050492);
            ConcertHubLocationPickerFragment.C12212d c12212d = this.f63787c;
            boolean zMo31809O = interfaceC25604n2.mo31809O(c12212d);
            InterfaceC3945q interfaceC3945q = this.f63788d;
            boolean zMo31797C = zMo31809O | interfaceC25604n2.mo31797C(interfaceC3945q);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C10161b(c12212d, 2, interfaceC3945q);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            C19823n1.m26318a(this.f63785a, this.f63786b, (InterfaceC21222a) objMo31795A, this.f63789e, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
