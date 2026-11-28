package p958xh;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: xh.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25139E extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4280i f85786a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1852h f85787b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1852h f85788c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1852h f85789d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C1852h f85790e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC21222a<Float> f85791f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ long f85792g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ long f85793h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f85794j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25139E(InterfaceC4280i interfaceC4280i, C1852h c1852h, C1852h c1852h2, C1852h c1852h3, C1852h c1852h4, InterfaceC21222a interfaceC21222a, long j10, long j11, int i10) {
        super(2);
        this.f85786a = interfaceC4280i;
        this.f85787b = c1852h;
        this.f85788c = c1852h2;
        this.f85789d = c1852h3;
        this.f85790e = c1852h4;
        this.f85791f = interfaceC21222a;
        this.f85792g = j10;
        this.f85793h = j11;
        this.f85794j = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        num.intValue();
        int iM16738m = C13017o.m16738m(this.f85794j | 1);
        C1852h c1852h = this.f85788c;
        C1852h c1852h2 = this.f85789d;
        C1852h c1852h3 = this.f85790e;
        InterfaceC21222a<Float> interfaceC21222a = this.f85791f;
        C25148N.m31284b(this.f85786a, this.f85787b, c1852h, c1852h2, c1852h3, interfaceC21222a, this.f85792g, this.f85793h, interfaceC25604n, iM16738m);
        return Unit.f64582a;
    }
}
