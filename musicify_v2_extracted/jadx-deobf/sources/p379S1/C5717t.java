package p379S1;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p151H0.C1852h;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: S1.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5717t extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC5694S f19326a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a<Unit> f19327b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5695T f19328c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C1852h f19329d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f19330e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ int f19331f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5717t(InterfaceC5694S interfaceC5694S, InterfaceC21222a interfaceC21222a, C5695T c5695t, C1852h c1852h, int i10, int i11) {
        super(2);
        this.f19326a = interfaceC5694S;
        this.f19327b = interfaceC21222a;
        this.f19328c = c5695t;
        this.f19329d = c1852h;
        this.f19330e = i10;
        this.f19331f = i11;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        num.intValue();
        int iM16738m = C13017o.m16738m(this.f19330e | 1);
        C1852h c1852h = this.f19329d;
        InterfaceC21222a<Unit> interfaceC21222a = this.f19327b;
        C5708k.m8288a(this.f19326a, interfaceC21222a, this.f19328c, c1852h, interfaceC25604n, iM16738m, this.f19331f);
        return Unit.f64582a;
    }
}
