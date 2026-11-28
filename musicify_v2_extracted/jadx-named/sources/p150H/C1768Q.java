package p150H;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p151H0.C1852h;
import p170I.C2046C0;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: H.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1768Q extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2046C0<Object> f5729a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l<Object, Boolean> f5730b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4280i f5731c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1763N0 f5732d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C1767P0 f5733e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1852h f5734f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f5735g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1768Q(C2046C0 c2046c0, InterfaceC21233l interfaceC21233l, InterfaceC4280i interfaceC4280i, C1763N0 c1763n0, C1767P0 c1767p0, C1852h c1852h, int i10) {
        super(2);
        this.f5729a = c2046c0;
        this.f5730b = interfaceC21233l;
        this.f5731c = interfaceC4280i;
        this.f5732d = c1763n0;
        this.f5733e = c1767p0;
        this.f5734f = c1852h;
        this.f5735g = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        num.intValue();
        int iM16738m = C13017o.m16738m(this.f5735g | 1);
        C1852h c1852h = this.f5734f;
        InterfaceC4280i interfaceC4280i = this.f5731c;
        C1763N0 c1763n0 = this.f5732d;
        C1771S.m3002g(this.f5729a, this.f5730b, interfaceC4280i, c1763n0, this.f5733e, c1852h, interfaceC25604n, iM16738m);
        return Unit.f64582a;
    }
}
