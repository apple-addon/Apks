package p010Aa;

import com.apple.android.music.common.fragment.TopNavigationEpoxyFragment;
import com.apple.android.music.concerts.ConcertHubRoomFragment;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.room2.PathRoomFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4054H;
import p292Nj.InterfaceC4052G;
import p558b0.C9608J;
import p756m0.C20448q;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p822q0.C21800g1;
import p822q0.InterfaceC21738E0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Aa.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0109o implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f372a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f373b;

    public /* synthetic */ C0109o(Object obj, int i10) {
        this.f372a = i10;
        this.f373b = obj;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f373b;
        switch (this.f372a) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                List entities = (List) obj2;
                C19981l.m26525g(entities, "entities");
                ((PathRoomFragment) obj3).onLockupLongClicked(iIntValue, entities, null);
                break;
            case 1:
                ((Integer) obj2).getClass();
                C9608J.m13976f((C20448q) obj3, (InterfaceC25604n) obj, C13017o.m16738m(1));
                break;
            case 2:
                Throwable cause = (Throwable) obj;
                InterfaceC4052G lifecycleScope = (InterfaceC4052G) obj2;
                int i10 = TopNavigationEpoxyFragment.f42705e;
                C19981l.m26525g(cause, "cause");
                C19981l.m26525g(lifecycleScope, "lifecycleScope");
                if (C4054H.m6148g(lifecycleScope)) {
                    TopNavigationEpoxyFragment topNavigationEpoxyFragment = (TopNavigationEpoxyFragment) obj3;
                    if (topNavigationEpoxyFragment.canLoadContent()) {
                        topNavigationEpoxyFragment.showResponseErrorPage(true);
                    } else {
                        topNavigationEpoxyFragment.showNetworkErrorPage();
                    }
                }
                break;
            case 3:
                int iIntValue2 = ((Integer) obj).intValue();
                List<? extends MediaEntity> entities2 = (List) obj2;
                int i11 = ConcertHubRoomFragment.f44008e;
                C19981l.m26525g(entities2, "entities");
                ((ConcertHubRoomFragment) obj3).onLockupLongClicked(iIntValue2, entities2, null);
                break;
            case 4:
                Integer num = (Integer) obj;
                num.intValue();
                List entitiesInShelf = (List) obj2;
                C19981l.m26525g(entitiesInShelf, "entitiesInShelf");
                ((InterfaceC21238q) obj3).invoke(num, entitiesInShelf, null);
                break;
            default:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (interfaceC25604n.mo31829s(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    C21800g1.m28487b(((InterfaceC21738E0) obj3).getMessage(), null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, null, interfaceC25604n, 0, 0, 131070);
                } else {
                    interfaceC25604n.mo31803I();
                }
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C0109o(C20448q c20448q, int i10) {
        this.f372a = 1;
        this.f373b = c20448q;
    }
}
