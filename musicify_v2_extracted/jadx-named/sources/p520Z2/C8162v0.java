package p520Z2;

import bi.C10076o;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p651g3.C18641a;
import p651g3.C18655o;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p985z1.C25664W;

/* JADX INFO: renamed from: Z2.v0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8162v0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28304a;

    public /* synthetic */ C8162v0(int i10) {
        this.f28304a = 0;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f28304a) {
            case 0:
                ((Integer) obj2).getClass();
                C8164w0.m10683a((InterfaceC25604n) obj, C13017o.m16738m(1));
                return Unit.f64582a;
            case 1:
                ((C18655o) obj).f60131f = ((C18641a.a) obj2).f60109a;
                return Unit.f64582a;
            case 2:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    interfaceC25604n.mo31803I();
                }
                return Unit.f64582a;
            default:
                C25664W c25664w = (C25664W) obj2;
                return C10076o.m14386p(Integer.valueOf((int) (c25664w.f88247a >> 32)), Integer.valueOf((int) (c25664w.f88247a & 4294967295L)));
        }
    }

    public /* synthetic */ C8162v0(int i10, byte b10) {
        this.f28304a = i10;
    }
}
