package p581cb;

import com.apple.android.music.concerts.ConcertHubRoomFragment;
import com.apple.android.music.concerts.InterfaceC12277x;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: cb.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C10255m0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37647a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f37648b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f37649c;

    public /* synthetic */ C10255m0(int i10, int i11, Object obj, Object obj2) {
        this.f37647a = i11;
        this.f37648b = obj;
        this.f37649c = obj2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f37649c;
        Object obj4 = this.f37648b;
        int i10 = this.f37647a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                C10258n0.m14745b((String) obj4, (String) obj3, interfaceC25604n, C13017o.m16738m(1));
                break;
            default:
                int i11 = ConcertHubRoomFragment.f44008e;
                ((ConcertHubRoomFragment) obj4).m16220t1((InterfaceC12277x) obj3, interfaceC25604n, C13017o.m16738m(1));
                break;
        }
        return Unit.f64582a;
    }
}
