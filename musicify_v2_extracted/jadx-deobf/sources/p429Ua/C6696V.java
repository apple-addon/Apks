package p429Ua;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.Concert;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import kotlin.Unit;
import la.C20143B1;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p930wa.C24637v;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Ua.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6696V implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f22668a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f22669b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f22670c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f22671d;

    public /* synthetic */ C6696V(Object obj, Object obj2, Object obj3, int i10, int i11) {
        this.f22668a = i11;
        this.f22669b = obj;
        this.f22670c = obj2;
        this.f22671d = obj3;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f22668a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                int iM16738m = C13017o.m16738m(385);
                C6698X.m9047b((InterfaceC21222a) this.f22669b, (InterfaceC21222a) this.f22670c, (C1852h) this.f22671d, interfaceC25604n, iM16738m);
                break;
            case 1:
                C20143B1.m26670b((Concert) this.f22669b, (InterfaceC4280i) this.f22670c, (String) this.f22671d, interfaceC25604n, C13017o.m16738m(1));
                break;
            default:
                int iM16738m2 = C13017o.m16738m(1);
                C24637v.m30673b((InterfaceC4280i) this.f22669b, (MusicSummaries) this.f22670c, (InterfaceC21233l) this.f22671d, interfaceC25604n, iM16738m2);
                break;
        }
        return Unit.f64582a;
    }
}
