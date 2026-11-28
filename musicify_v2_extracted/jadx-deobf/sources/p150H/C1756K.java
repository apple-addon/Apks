package p150H;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: H.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1756K extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f5675a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4280i f5676b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1763N0 f5677c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1767P0 f5678d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f5679e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1852h f5680f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f5681g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ int f5682h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1756K(boolean z10, InterfaceC4280i interfaceC4280i, C1763N0 c1763n0, C1767P0 c1767p0, String str, C1852h c1852h, int i10, int i11) {
        super(2);
        this.f5675a = z10;
        this.f5676b = interfaceC4280i;
        this.f5677c = c1763n0;
        this.f5678d = c1767p0;
        this.f5679e = str;
        this.f5680f = c1852h;
        this.f5681g = i10;
        this.f5682h = i11;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        num.intValue();
        int iM16738m = C13017o.m16738m(this.f5681g | 1);
        C1852h c1852h = this.f5680f;
        C1767P0 c1767p0 = this.f5678d;
        C1771S.m3001f(this.f5675a, this.f5676b, this.f5677c, c1767p0, this.f5679e, c1852h, interfaceC25604n, iM16738m, this.f5682h);
        return Unit.f64582a;
    }
}
