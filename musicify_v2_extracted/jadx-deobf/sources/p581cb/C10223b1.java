package p581cb;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20227d;
import p151H0.C1852h;
import p294O0.InterfaceC4280i;
import p648g0.C18615u;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: cb.b1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C10223b1 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37514a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f37515b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f37516c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f37517d;

    public /* synthetic */ C10223b1(InterfaceC4280i interfaceC4280i, C1852h c1852h, int i10) {
        this.f37515b = interfaceC4280i;
        this.f37517d = c1852h;
        this.f37516c = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f37514a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(this.f37516c | 1);
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) this.f37517d;
                C10229d1.m14734b(iM16738m, (InterfaceC4280i) this.f37515b, interfaceC21222a, (InterfaceC25604n) obj);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM16738m2 = C13017o.m16738m(this.f37516c | 1);
                C1852h c1852h = (C1852h) this.f37517d;
                C18615u.m24740a((InterfaceC4280i) this.f37515b, c1852h, (InterfaceC25604n) obj, iM16738m2);
                break;
            default:
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                List list = (List) obj2;
                C19981l.m26525g(list, "list");
                ((C20227d) this.f37517d).f65534i.invoke(Integer.valueOf(this.f37516c), (Relationship) this.f37515b, list.get(iIntValue), num);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C10223b1(C20227d c20227d, int i10, Relationship relationship) {
        this.f37517d = c20227d;
        this.f37516c = i10;
        this.f37515b = relationship;
    }

    public /* synthetic */ C10223b1(InterfaceC21222a interfaceC21222a, InterfaceC4280i interfaceC4280i, int i10) {
        this.f37517d = interfaceC21222a;
        this.f37515b = interfaceC4280i;
        this.f37516c = i10;
    }
}
