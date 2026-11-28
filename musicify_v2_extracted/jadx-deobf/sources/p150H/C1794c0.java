package p150H;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p151H0.C1852h;
import p170I.InterfaceC2049E;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: H.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1794c0 extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f5818a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4280i f5819b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC2049E<Float> f5820c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f5821d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C1852h f5822e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f5823f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f5824g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1794c0(Object obj, InterfaceC4280i interfaceC4280i, InterfaceC2049E interfaceC2049E, String str, C1852h c1852h, int i10, int i11) {
        super(2);
        this.f5818a = obj;
        this.f5819b = interfaceC4280i;
        this.f5820c = interfaceC2049E;
        this.f5821d = str;
        this.f5822e = c1852h;
        this.f5823f = i10;
        this.f5824g = i11;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        num.intValue();
        int iM16738m = C13017o.m16738m(this.f5823f | 1);
        C1852h c1852h = this.f5822e;
        InterfaceC2049E<Float> interfaceC2049E = this.f5820c;
        C1816l0.m3037b(this.f5818a, this.f5819b, interfaceC2049E, this.f5821d, c1852h, interfaceC25604n, iM16738m, this.f5824g);
        return Unit.f64582a;
    }
}
