package p389Sb;

import com.apple.android.music.library3.C13039v0;
import com.apple.android.music.library3.librarypin.C13017o;
import java.util.List;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.O2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5923O2 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19921a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19922b;

    public /* synthetic */ C5923O2(int i10, int i11, Object obj) {
        this.f19921a = i11;
        this.f19922b = obj;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f19921a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                C5930P2.m8354a((List) this.f19922b, interfaceC25604n, C13017o.m16738m(1));
                break;
            default:
                C13039v0.m16779h((InterfaceC4280i.a) this.f19922b, interfaceC25604n, C13017o.m16738m(1));
                break;
        }
        return Unit.f64582a;
    }
}
