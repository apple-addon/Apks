package p710j8;

import com.apple.android.music.concerts.ConcertHubRoomFragment;
import com.apple.android.music.concerts.InterfaceC12277x;
import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import p151H0.C1852h;
import p151H0.C1853i;
import p377S.InterfaceC5555R0;
import p457W.C7359w0;
import p803oi.InterfaceC21237p;
import p822q0.C21800g1;
import p822q0.C21803h1;
import p822q0.C21806i1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: j8.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C19347j implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f61885a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f61886b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f61887c;

    public /* synthetic */ C19347j(InterfaceC5555R0 interfaceC5555R0, C1852h c1852h) {
        this.f61886b = interfaceC5555R0;
        this.f61887c = c1852h;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f61886b;
        Object obj4 = this.f61887c;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        Integer num = (Integer) obj2;
        switch (this.f61885a) {
            case 0:
                num.getClass();
                int i10 = ConcertHubRoomFragment.f44008e;
                ((ConcertHubRoomFragment) obj3).m16220t1((InterfaceC12277x) obj4, interfaceC25604n, C13017o.m16738m(1));
                break;
            default:
                int iIntValue = num.intValue();
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    C21800g1.m28486a(((C21803h1) interfaceC25604n.mo31835y(C21806i1.f70900b)).f70890k, C1853i.m3073c(165539859, true, new C7359w0((InterfaceC5555R0) obj3, (C1852h) obj4), interfaceC25604n), interfaceC25604n, 48);
                } else {
                    interfaceC25604n.mo31803I();
                }
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C19347j(ConcertHubRoomFragment concertHubRoomFragment, InterfaceC12277x interfaceC12277x, int i10) {
        this.f61886b = concertHubRoomFragment;
        this.f61887c = interfaceC12277x;
    }
}
