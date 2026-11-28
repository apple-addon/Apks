package p558b0;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p568bc.C9920e;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p807p0.C21353p0;
import p984z0.InterfaceC25604n;
import p985z1.C25672c;

/* JADX INFO: renamed from: b0.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9702n0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f35144a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f35145b;

    public /* synthetic */ C9702n0(int i10, int i11, Object obj) {
        this.f35144a = i11;
        this.f35145b = obj;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f35144a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(1);
                C9585B0.m13963d((C21353p0) this.f35145b, (InterfaceC25604n) obj, iM16738m);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM16738m2 = C13017o.m16738m(1);
                C9920e.m14194a((C1852h) this.f35145b, (InterfaceC25604n) obj, iM16738m2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iM16738m3 = C13017o.m16738m(1);
                AccountSettingsSubscriptionFragmentKt.m18992e((C25672c) this.f35145b, (InterfaceC25604n) obj, iM16738m3);
                break;
            default:
                Integer num = (Integer) obj;
                num.intValue();
                List entitiesInShelf = (List) obj2;
                C19981l.m26525g(entitiesInShelf, "entitiesInShelf");
                ((InterfaceC21238q) this.f35145b).invoke(num, entitiesInShelf, null);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C9702n0(InterfaceC21238q interfaceC21238q) {
        this.f35144a = 3;
        this.f35145b = interfaceC21238q;
    }
}
