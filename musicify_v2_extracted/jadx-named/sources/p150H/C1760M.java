package p150H;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p151H0.C1852h;
import p170I.C2096b0;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: H.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1760M extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2096b0<Boolean> f5713a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4280i.a f5714b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1763N0 f5715c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1767P0 f5716d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f5717e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1852h f5718f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f5719g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1760M(C2096b0 c2096b0, InterfaceC4280i.a aVar, C1763N0 c1763n0, C1767P0 c1767p0, String str, C1852h c1852h, int i10) {
        super(2);
        this.f5713a = c2096b0;
        this.f5714b = aVar;
        this.f5715c = c1763n0;
        this.f5716d = c1767p0;
        this.f5717e = str;
        this.f5718f = c1852h;
        this.f5719g = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        num.intValue();
        int iM16738m = C13017o.m16738m(this.f5719g | 1);
        C1852h c1852h = this.f5718f;
        C2096b0<Boolean> c2096b0 = this.f5713a;
        C1763N0 c1763n0 = this.f5715c;
        C1767P0 c1767p0 = this.f5716d;
        C1771S.m2997b(c2096b0, this.f5714b, c1763n0, c1767p0, this.f5717e, c1852h, interfaceC25604n, iM16738m);
        return Unit.f64582a;
    }
}
