package W7;

import G4.C1135c;
import G4.C1138f;
import G6.h;
import G6.i;
import G6.j;
import I6.V;
import I6.y;
import J3.C;
import J3.C1352n;
import Jh.f;
import Oh.o;
import android.content.Context;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaylistCollectionItem;
import com.apple.android.music.model.Song;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import p522zh.g;
import p522zh.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c {
    /* JADX WARN: Multi-variable type inference failed */
    public static g<String> a(Context context, CollectionItemView collectionItemView, boolean z10) {
        m mVarE;
        if (z10) {
            p144gc.d.d().getClass();
            if (!p144gc.d.f(context)) {
                p144gc.d.d().getClass();
                p144gc.d.i(context);
                return new Jh.d(new Throwable("ShareUrlHelper Not connected to Internet"));
            }
        }
        if (!(collectionItemView instanceof PlaylistCollectionItem) || !((PlaylistCollectionItem) collectionItemView).isOwner()) {
            String id2 = collectionItemView.getId();
            if (collectionItemView instanceof Song) {
                Song song = (Song) collectionItemView;
                if (song.getPlaybackEndpointType() == 2) {
                    id2 = song.getSubscriptionStoreId();
                }
            }
            if (id2 == null || id2.isEmpty()) {
                return Jh.c.f9387a;
            }
            Mh.a aVar = new Mh.a(new C1352n(id2, 6));
            g gVarA = aVar instanceof Gh.b ? ((Gh.b) aVar).a() : new f(aVar);
            C c10 = new C();
            gVarA.getClass();
            return new Jh.g(gVarA, c10);
        }
        M6.d dVar = new M6.d(MediaLibrary.e.EntityTypeContainer, M6.d.b.ID_TYPE_PID, collectionItemView.getPersistentId());
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return new Jh.d(new Throwable("ShareUrlHelper MediaLibrary instance is null"));
        }
        com.apple.android.medialibrary.library.a aVar2 = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
        if (aVar2.isReady()) {
            SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = aVar2.f37778g;
            y yVar = new y(((AtomicInteger) aVar2.f37776e.f3194a).getAndIncrement(), "y", aVar2);
            yVar.f7365f = sVMediaLibraryPtr;
            yVar.f7366g = dVar;
            ExecutorService executorService = V.f7270e;
            o oVar = Wh.a.f25060a;
            Mh.o oVarL = yVar.l(new Oh.d(executorService));
            E6.a aVar3 = aVar2.f37775d;
            mVarE = new Mh.g(new Mh.d(new Mh.f(oVarL, new i(yVar, aVar3)), new h(yVar, aVar3)), new j(yVar, aVar3));
        } else {
            mVarE = m.e(new A6.b("publishPlaylist error, state = " + aVar2.f37779h));
        }
        return new Jh.g(new Jh.e(mVarE, new C1135c()), new C1138f(3));
    }
}
