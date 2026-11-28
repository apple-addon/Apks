package p731k8;

import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p418U.InterfaceC6518d;
import p710j8.C19329C;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.S0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19746S0 implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21233l<C19329C, Unit> f63780a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19329C f63781b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ConcertHubLocationPickerFragment.C12211c f63782c;

    public C19746S0(ConcertHubLocationPickerFragment.C12211c c12211c, C19329C c19329c, InterfaceC21233l interfaceC21233l) {
        this.f63780a = interfaceC21233l;
        this.f63781b = c19329c;
        this.f63782c = c12211c;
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
            C19803i1.m26311c(this.f63780a, this.f63781b, this.f63782c, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
