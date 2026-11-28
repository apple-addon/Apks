package p757m1;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: m1.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20474I extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4280i f66483a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1852h f66484b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC20508a0 f66485c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20474I(InterfaceC4280i interfaceC4280i, C1852h c1852h, InterfaceC20508a0 interfaceC20508a0, int i10) {
        super(2);
        this.f66483a = interfaceC4280i;
        this.f66484b = c1852h;
        this.f66485c = interfaceC20508a0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        num.intValue();
        int iM16738m = C13017o.m16738m(49);
        C1852h c1852h = this.f66484b;
        InterfaceC20508a0 interfaceC20508a0 = this.f66485c;
        C20480L.m27024a(this.f66483a, c1852h, interfaceC20508a0, interfaceC25604n, iM16738m);
        return Unit.f64582a;
    }
}
