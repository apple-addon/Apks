package Aa;

import Nj.G;
import Nj.H;
import com.apple.android.music.common.fragment.TopNavigationEpoxyFragment;
import com.apple.android.music.concerts.ConcertHubRoomFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.room2.PathRoomFragment;
import java.util.List;
import kotlin.Unit;
import p024b0.J;
import p331q0.E0;
import p331q0.g1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f409b;

    public /* synthetic */ o(Object obj, int i10) {
        this.f408a = i10;
        this.f409b = obj;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f409b;
        switch (this.f408a) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                List entities = (List) obj2;
                kotlin.jvm.internal.l.g(entities, "entities");
                ((PathRoomFragment) obj3).onLockupLongClicked(iIntValue, entities, null);
                break;
            case 1:
                ((Integer) obj2).getClass();
                J.f((p251m0.q) obj3, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                break;
            case 2:
                Throwable cause = (Throwable) obj;
                G lifecycleScope = (G) obj2;
                int i10 = TopNavigationEpoxyFragment.f41512e;
                kotlin.jvm.internal.l.g(cause, "cause");
                kotlin.jvm.internal.l.g(lifecycleScope, "lifecycleScope");
                if (H.g(lifecycleScope)) {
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
                int i11 = ConcertHubRoomFragment.f42801e;
                kotlin.jvm.internal.l.g(entities2, "entities");
                ((ConcertHubRoomFragment) obj3).onLockupLongClicked(iIntValue2, entities2, null);
                break;
            case 4:
                Integer num = (Integer) obj;
                num.intValue();
                List entitiesInShelf = (List) obj2;
                kotlin.jvm.internal.l.g(entitiesInShelf, "entitiesInShelf");
                ((p308oi.q) obj3).invoke(num, entitiesInShelf, null);
                break;
            default:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (interfaceC6988n.s(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    g1.b(((E0) obj3).getMessage(), null, 0L, 0L, 0L, 0L, 0, false, 0, 0, null, null, interfaceC6988n, 0, 0, 131070);
                } else {
                    interfaceC6988n.I();
                }
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ o(p251m0.q qVar, int i10) {
        this.f408a = 1;
        this.f409b = qVar;
    }
}
