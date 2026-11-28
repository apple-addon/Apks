package p389Sb;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p581cb.C10190L0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.Y0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5990Y0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20215a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f20216b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f20217c;

    public /* synthetic */ C5990Y0(int i10, int i11, InterfaceC21222a interfaceC21222a) {
        this.f20216b = i10;
        this.f20217c = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f20215a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                C5997Z0.m8383a((InterfaceC4280i) this.f20217c, interfaceC25604n, C13017o.m16738m(this.f20216b | 1));
                break;
            default:
                int iM16738m = C13017o.m16738m(1);
                C10190L0.m14712b((InterfaceC21222a) this.f20217c, this.f20216b, interfaceC25604n, iM16738m);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C5990Y0(InterfaceC4280i interfaceC4280i, int i10) {
        this.f20217c = interfaceC4280i;
        this.f20216b = i10;
    }
}
