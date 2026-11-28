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

/* JADX INFO: renamed from: H.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1738B extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2046C0<Object> f5626a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l<Object, Boolean> f5627b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC4280i f5628c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractC1761M0 f5629d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ AbstractC1765O0 f5630e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC21237p<EnumC1818m0, EnumC1818m0, Boolean> f5631f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C1852h f5632g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ int f5633h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1738B(C2046C0 c2046c0, InterfaceC21233l interfaceC21233l, InterfaceC4280i interfaceC4280i, AbstractC1761M0 abstractC1761M0, AbstractC1765O0 abstractC1765O0, InterfaceC21237p interfaceC21237p, C1852h c1852h, int i10) {
        super(2);
        this.f5626a = c2046c0;
        this.f5627b = interfaceC21233l;
        this.f5628c = interfaceC4280i;
        this.f5629d = abstractC1761M0;
        this.f5630e = abstractC1765O0;
        this.f5631f = interfaceC21237p;
        this.f5632g = c1852h;
        this.f5633h = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        num.intValue();
        int iM16738m = C13017o.m16738m(this.f5633h | 1);
        C1852h c1852h = this.f5632g;
        AbstractC1765O0 abstractC1765O0 = this.f5630e;
        InterfaceC21237p<EnumC1818m0, EnumC1818m0, Boolean> interfaceC21237p = this.f5631f;
        C1771S.m2996a(this.f5626a, this.f5627b, this.f5628c, this.f5629d, abstractC1765O0, interfaceC21237p, c1852h, interfaceC25604n, iM16738m);
        return Unit.f64582a;
    }
}
