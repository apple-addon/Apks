package G8;

import C3.C1004w;
import J3.InterfaceC1328b;
import J4.C1373a3;
import J4.C1391e1;
import J4.C1452q2;
import R3.C1867q;
import R3.C1869t;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.fragment.app.M;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.common.N;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.model.CollectionItemView;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v implements Dh.e, C1004w.a, C1391e1.c, C1373a3.g, M, Dh.g, p522zh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f5125a;

    public /* synthetic */ v(InterfaceC1328b.a aVar, C1867q c1867q, C1869t c1869t, IOException iOException, boolean z10) {
        this.f5125a = c1869t;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        com.apple.android.medialibrary.results.l it = (com.apple.android.medialibrary.results.l) obj;
        kotlin.jvm.internal.l.g(it, "it");
        x xVar = (x) this.f5125a;
        if (!xVar.getWritableDatabase().isOpen()) {
            xVar.k("removeDownloadableAlbum ERROR writeDatabase is not open");
            return;
        }
        it.getItemCount();
        if (!(it instanceof com.apple.android.medialibrary.results.d)) {
            xVar.k("removeDownloadableAlbum ERROR invalid collection results type");
            return;
        }
        com.apple.android.medialibrary.results.d dVar = (com.apple.android.medialibrary.results.d) it;
        CollectionItemView collectionItemView = dVar.f37818f;
        if (!(collectionItemView instanceof AlbumCollectionItem)) {
            xVar.k("removeDownloadableAlbum ERROR invalid collection EntityType " + collectionItemView);
            return;
        }
        com.apple.android.medialibrary.results.l lVar = dVar.f37819g;
        int itemCount = lVar.getItemCount();
        for (int i10 = 0; i10 < itemCount; i10++) {
            CollectionItemView itemAtIndex = lVar.getItemAtIndex(i10);
            if (itemAtIndex != null) {
                xVar.w((BasePlaybackItem) itemAtIndex);
            }
        }
        AlbumCollectionItem albumCollectionItem = (AlbumCollectionItem) collectionItemView;
        albumCollectionItem.getPersistentId();
        albumCollectionItem.getTitle();
        albumCollectionItem.getItemCount();
        dVar.release();
    }

    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) {
        ((N) this.f5125a).getClass();
        int i10 = p522zh.c.f87519a;
        return Ih.f.f7702b;
    }

    @Override // androidx.fragment.app.M
    public void b(String str, Bundle bundle) {
        Long persistentId;
        PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
        kotlin.jvm.internal.l.g(str, "<unused var>");
        bundle.getBoolean("endCollab");
        boolean zContainsKey = bundle.containsKey("endCollab");
        PlaylistFragment playlistFragment = (PlaylistFragment) this.f5125a;
        if (zContainsKey && bundle.getBoolean("endCollab")) {
            long j10 = bundle.getLong("collab_new_PID");
            if (j10 != 0) {
                playlistFragment.K1(j10, false);
                return;
            }
            return;
        }
        if (!bundle.containsKey("leaveCollab") || !bundle.getBoolean("leaveCollab")) {
            if (bundle.containsKey("refresh_pl_metadata") && bundle.getBoolean("refresh_pl_metadata")) {
                playlistFragment.L1();
                return;
            }
            return;
        }
        Playlist data = playlistFragment.B1().getData();
        if (data != null) {
            data.getPersistentId();
        }
        Playlist data2 = playlistFragment.B1().getData();
        if (data2 == null || (persistentId = data2.getPersistentId()) == null) {
            return;
        }
        playlistFragment.K1(persistentId.longValue(), true);
    }

    @Override // p522zh.e
    public void d(Ih.e.b bVar) {
        p379s8.a aVar = (p379s8.a) this.f5125a;
        String str = aVar.f75458d;
        aVar.f75457c = bVar;
    }

    @Override // J4.C1391e1.c
    public void e(J4.r rVar, int i10) throws RemoteException {
        rVar.F1(((C1391e1) this.f5125a).f8499c, i10);
    }

    @Override // J4.C1373a3.g
    public void f(C1452q2.e eVar) {
        ((C1373a3) this.f5125a).f8389f.f8095t.w();
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).d((C1869t) this.f5125a);
    }

    public /* synthetic */ v(Object obj) {
        this.f5125a = obj;
    }
}
