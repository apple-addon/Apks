package p150H;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p151H0.C1852h;
import p170I.C2046C0;
import p170I.InterfaceC2049E;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: H.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1814k0 extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2046C0<Object> f5864a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4280i f5865b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC2049E<Float> f5866c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21233l<Object, Object> f5867d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C1852h f5868e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f5869f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1814k0(C2046C0 c2046c0, InterfaceC4280i interfaceC4280i, InterfaceC2049E interfaceC2049E, InterfaceC21233l interfaceC21233l, C1852h c1852h, int i10) {
        super(2);
        this.f5864a = c2046c0;
        this.f5865b = interfaceC4280i;
        this.f5866c = interfaceC2049E;
        this.f5867d = interfaceC21233l;
        this.f5868e = c1852h;
        this.f5869f = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        num.intValue();
        int iM16738m = C13017o.m16738m(this.f5869f | 1);
        C1852h c1852h = this.f5868e;
        C1816l0.m3036a(this.f5864a, this.f5865b, this.f5866c, this.f5867d, c1852h, interfaceC25604n, iM16738m);
        return Unit.f64582a;
    }
}
