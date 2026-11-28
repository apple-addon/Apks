package p558b0;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p039Bh.C0404b;
import p151H0.C1852h;
import p214K1.EnumC3075g;
import p756m0.C20448q;
import p803oi.InterfaceC21237p;
import p807p0.C21353p0;
import p807p0.C21359s0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: b0.e0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9675e0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f35022a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f35023b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f35024c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f35025d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f35026e;

    public /* synthetic */ C9675e0(C20448q c20448q, boolean z10, C1852h c1852h, int i10) {
        this.f35025d = c20448q;
        this.f35023b = z10;
        this.f35026e = c1852h;
        this.f35024c = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f35022a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                int iM16738m = C13017o.m16738m(this.f35024c | 1);
                C0404b.m721b((C20448q) this.f35025d, this.f35023b, (C1852h) this.f35026e, interfaceC25604n, iM16738m);
                break;
            default:
                int iM16738m2 = C13017o.m16738m(this.f35024c | 1);
                C21359s0.m28133a(this.f35023b, (EnumC3075g) this.f35025d, (C21353p0) this.f35026e, interfaceC25604n, iM16738m2);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C9675e0(boolean z10, EnumC3075g enumC3075g, C21353p0 c21353p0, int i10) {
        this.f35023b = z10;
        this.f35025d = enumC3075g;
        this.f35026e = c21353p0;
        this.f35024c = i10;
    }
}
