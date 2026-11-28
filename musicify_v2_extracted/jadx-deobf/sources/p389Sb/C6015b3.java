package p389Sb;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p488Xb.C7793q;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.b3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6015b3 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20306a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f20307b;

    public /* synthetic */ C6015b3(String str, int i10, int i11) {
        this.f20306a = i11;
        this.f20307b = str;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        int i10 = this.f20306a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                C6047f3.m8400b(this.f20307b, interfaceC25604n, C13017o.m16738m(1));
                break;
            default:
                C7793q.m10251a(this.f20307b, interfaceC25604n, C13017o.m16738m(1));
                break;
        }
        return Unit.f64582a;
    }
}
