package p558b0;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p039Bh.C0404b;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p648g0.C18609o;
import p803oi.InterfaceC21237p;
import p807p0.C21353p0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: b0.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9678f0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f35028a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1852h f35029b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f35030c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f35031d;

    public /* synthetic */ C9678f0(Object obj, C1852h c1852h, int i10, int i11) {
        this.f35028a = i11;
        this.f35031d = obj;
        this.f35029b = c1852h;
        this.f35030c = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f35028a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                C0404b.m722c((C21353p0) this.f35031d, this.f35029b, interfaceC25604n, C13017o.m16738m(this.f35030c | 1));
                break;
            default:
                int iM16738m = C13017o.m16738m(this.f35030c | 1);
                C18609o.m24739d((InterfaceC4280i) this.f35031d, this.f35029b, interfaceC25604n, iM16738m);
                break;
        }
        return Unit.f64582a;
    }
}
