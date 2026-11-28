package p150H;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: H.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1752I extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f5666a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4280i.a f5667b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1763N0 f5668c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1767P0 f5669d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f5670e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C1852h f5671f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1752I(boolean z10, InterfaceC4280i.a aVar, C1763N0 c1763n0, C1767P0 c1767p0, String str, C1852h c1852h, int i10) {
        super(2);
        this.f5666a = z10;
        this.f5667b = aVar;
        this.f5668c = c1763n0;
        this.f5669d = c1767p0;
        this.f5670e = str;
        this.f5671f = c1852h;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        num.intValue();
        int iM16738m = C13017o.m16738m(1600519);
        C1852h c1852h = this.f5671f;
        C1763N0 c1763n0 = this.f5668c;
        C1767P0 c1767p0 = this.f5669d;
        C1771S.m2998c(this.f5666a, this.f5667b, c1763n0, c1767p0, this.f5670e, c1852h, interfaceC25604n, iM16738m);
        return Unit.f64582a;
    }
}
