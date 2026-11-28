package p757m1;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: m1.L0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20481L0 extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C20483M0 f66499a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4280i f66500b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21237p<InterfaceC20485N0, C4287a, InterfaceC20510b0> f66501c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f66502d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20481L0(C20483M0 c20483m0, InterfaceC4280i interfaceC4280i, InterfaceC21237p interfaceC21237p, int i10) {
        super(2);
        this.f66499a = c20483m0;
        this.f66500b = interfaceC4280i;
        this.f66501c = interfaceC21237p;
        this.f66502d = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        num.intValue();
        int iM16738m = C13017o.m16738m(this.f66502d | 1);
        InterfaceC21237p<InterfaceC20485N0, C4287a, InterfaceC20510b0> interfaceC21237p = this.f66501c;
        C20479K0.m27023b(this.f66499a, this.f66500b, interfaceC21237p, interfaceC25604n, iM16738m);
        return Unit.f64582a;
    }
}
