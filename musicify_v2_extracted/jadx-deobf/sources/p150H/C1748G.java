package p150H;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: H.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1748G extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f5655a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4280i f5656b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1763N0 f5657c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1767P0 f5658d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f5659e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1852h f5660f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f5661g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ int f5662h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1748G(boolean z10, InterfaceC4280i interfaceC4280i, C1763N0 c1763n0, C1767P0 c1767p0, String str, C1852h c1852h, int i10, int i11) {
        super(2);
        this.f5655a = z10;
        this.f5656b = interfaceC4280i;
        this.f5657c = c1763n0;
        this.f5658d = c1767p0;
        this.f5659e = str;
        this.f5660f = c1852h;
        this.f5661g = i10;
        this.f5662h = i11;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        num.intValue();
        int iM16738m = C13017o.m16738m(this.f5661g | 1);
        C1852h c1852h = this.f5660f;
        C1767P0 c1767p0 = this.f5658d;
        C1771S.m2999d(this.f5655a, this.f5656b, this.f5657c, c1767p0, this.f5659e, c1852h, interfaceC25604n, iM16738m, this.f5662h);
        return Unit.f64582a;
    }
}
