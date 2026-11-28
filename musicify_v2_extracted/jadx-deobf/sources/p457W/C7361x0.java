package p457W;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p047C3.C0514b;
import p151H0.C1852h;
import p803oi.InterfaceC21237p;
import p822q0.C21773W0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: W.x0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7361x0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24963a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1852h f24964b;

    public /* synthetic */ C7361x0(C1852h c1852h, int i10, int i11) {
        this.f24963a = i11;
        this.f24964b = c1852h;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f24963a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                C0514b.m945c(this.f24964b, interfaceC25604n, C13017o.m16738m(7));
                break;
            default:
                C21773W0.m28477d(this.f24964b, interfaceC25604n, C13017o.m16738m(1));
                break;
        }
        return Unit.f64582a;
    }
}
