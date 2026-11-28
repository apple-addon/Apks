package p558b0;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p807p0.C21353p0;
import p927w7.C24329I;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: b0.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9705o0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f35152a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f35153b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f35154c;

    public /* synthetic */ C9705o0(C21353p0 c21353p0, boolean z10, int i10) {
        this.f35154c = c21353p0;
        this.f35153b = z10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f35152a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                C9585B0.m13962c((C21353p0) this.f35154c, this.f35153b, interfaceC25604n, C13017o.m16738m(1));
                break;
            default:
                C24329I.m30539d(this.f35153b, (InterfaceC21222a) this.f35154c, interfaceC25604n, C13017o.m16738m(1));
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C9705o0(boolean z10, InterfaceC21222a interfaceC21222a, int i10) {
        this.f35153b = z10;
        this.f35154c = interfaceC21222a;
    }
}
