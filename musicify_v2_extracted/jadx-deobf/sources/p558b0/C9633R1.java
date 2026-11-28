package p558b0;

import com.apple.android.music.library.fragments.C12751h;
import com.apple.android.music.library3.librarypin.C13017o;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p822q0.C21831v;
import p822q0.InterfaceC21738E0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: b0.R1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9633R1 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34880a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f34881b;

    public /* synthetic */ C9633R1(int i10, int i11, Object obj) {
        this.f34880a = i11;
        this.f34881b = obj;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f34880a) {
            case 0:
                ((Integer) obj2).getClass();
                ((C9639T1) this.f34881b).m13999a((InterfaceC25604n) obj, C13017o.m16738m(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                ((C12751h) this.f34881b).m16527a((InterfaceC25604n) obj, C13017o.m16738m(7));
                break;
            case 2:
                Integer num = (Integer) obj;
                num.intValue();
                List entitiesInShelf = (List) obj2;
                C19981l.m26525g(entitiesInShelf, "entitiesInShelf");
                ((InterfaceC21238q) this.f34881b).invoke(num, entitiesInShelf, null);
                break;
            case 3:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    InterfaceC21738E0 interfaceC21738E0 = (InterfaceC21738E0) this.f34881b;
                    C19981l.m26522d(interfaceC21738E0);
                    C21831v.f71005a.invoke(interfaceC21738E0, interfaceC25604n, 0);
                } else {
                    interfaceC25604n.mo31803I();
                }
                break;
            default:
                C19981l.m26525g((String) obj2, "<unused var>");
                ((InterfaceC25623t0) this.f34881b).setValue((String) obj);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C9633R1(Object obj, int i10) {
        this.f34880a = i10;
        this.f34881b = obj;
    }
}
