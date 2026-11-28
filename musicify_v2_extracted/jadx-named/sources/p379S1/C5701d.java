package p379S1;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p151H0.C1852h;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: S1.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5701d extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21222a<Unit> f19287a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5684H f19288b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1852h f19289c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f19290d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5701d(InterfaceC21222a interfaceC21222a, C5684H c5684h, C1852h c1852h, int i10) {
        super(2);
        this.f19287a = interfaceC21222a;
        this.f19288b = c5684h;
        this.f19289c = c1852h;
        this.f19290d = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        num.intValue();
        int iM16738m = C13017o.m16738m(this.f19290d | 1);
        C1852h c1852h = this.f19289c;
        C5707j.m8286a(this.f19287a, this.f19288b, c1852h, interfaceC25604n, iM16738m);
        return Unit.f64582a;
    }
}
