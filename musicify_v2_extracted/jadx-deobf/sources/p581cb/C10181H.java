package p581cb;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20227d;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: cb.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C10181H implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37284a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f37285b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f37286c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f37287d;

    public /* synthetic */ C10181H(C20227d c20227d, int i10, Relationship relationship) {
        this.f37286c = c20227d;
        this.f37285b = i10;
        this.f37287d = relationship;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f37284a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(this.f37285b | 1);
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) this.f37286c;
                C10189L.m14709d(iM16738m, (InterfaceC4280i) this.f37287d, interfaceC21222a, (InterfaceC25604n) obj);
                break;
            default:
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                List list = (List) obj2;
                C19981l.m26525g(list, "list");
                ((C20227d) this.f37286c).f65534i.invoke(Integer.valueOf(this.f37285b), (Relationship) this.f37287d, list.get(iIntValue), num);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C10181H(InterfaceC21222a interfaceC21222a, InterfaceC4280i interfaceC4280i, int i10) {
        this.f37286c = interfaceC21222a;
        this.f37287d = interfaceC4280i;
        this.f37285b = i10;
    }
}
