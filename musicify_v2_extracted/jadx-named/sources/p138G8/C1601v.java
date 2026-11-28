package p138G8;

import android.os.Bundle;
import android.os.RemoteException;
import androidx.fragment.app.InterfaceC8995M;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.C10517d;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.BasePlaybackItem;
import com.apple.android.music.model.CollectionItemView;
import java.io.IOException;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p1000zh.AbstractC25917c;
import p1000zh.InterfaceC25919e;
import p188Ih.C2407e;
import p188Ih.C2408f;
import p195J3.InterfaceC2489b;
import p196J4.C2672a3;
import p196J4.C2694e1;
import p196J4.C2767q2;
import p196J4.InterfaceC2770r;
import p360R3.C4994q;
import p360R3.C4997t;
import p870s8.C23119a;

/* JADX INFO: renamed from: G8.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1601v implements InterfaceC0873e, C0549w.a, C2694e1.c, C2672a3.g, InterfaceC8995M, InterfaceC0875g, InterfaceC25919e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f5163a;

    public /* synthetic */ C1601v(InterfaceC2489b.a aVar, C4994q c4994q, C4997t c4997t, IOException iOException, boolean z10) {
        this.f5163a = c4997t;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        AbstractC10525l it = (AbstractC10525l) obj;
        C19981l.m26525g(it, "it");
        C1603x c1603x = (C1603x) this.f5163a;
        if (!c1603x.getWritableDatabase().isOpen()) {
            c1603x.m2688k("removeDownloadableAlbum ERROR writeDatabase is not open");
            return;
        }
        it.getItemCount();
        if (!(it instanceof C10517d)) {
            c1603x.m2688k("removeDownloadableAlbum ERROR invalid collection results type");
            return;
        }
        C10517d c10517d = (C10517d) it;
        CollectionItemView collectionItemView = c10517d.f38413f;
        if (!(collectionItemView instanceof AlbumCollectionItem)) {
            c1603x.m2688k("removeDownloadableAlbum ERROR invalid collection EntityType " + collectionItemView);
            return;
        }
        AbstractC10525l abstractC10525l = c10517d.f38414g;
        int itemCount = abstractC10525l.getItemCount();
        for (int i10 = 0; i10 < itemCount; i10++) {
            CollectionItemView itemAtIndex = abstractC10525l.getItemAtIndex(i10);
            if (itemAtIndex != null) {
                c1603x.m2697w((BasePlaybackItem) itemAtIndex);
            }
        }
        AlbumCollectionItem albumCollectionItem = (AlbumCollectionItem) collectionItemView;
        albumCollectionItem.getPersistentId();
        albumCollectionItem.getTitle();
        albumCollectionItem.getItemCount();
        c10517d.release();
    }

    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) {
        ((EnumC11551N) this.f5163a).getClass();
        int i10 = AbstractC25917c.f89470a;
        return C2408f.f7787b;
    }

    @Override // androidx.fragment.app.InterfaceC8995M
    /* JADX INFO: renamed from: b */
    public void mo831b(String str, Bundle bundle) {
        Long persistentId;
        PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
        C19981l.m26525g(str, "<unused var>");
        bundle.getBoolean("endCollab");
        boolean zContainsKey = bundle.containsKey("endCollab");
        PlaylistFragment playlistFragment = (PlaylistFragment) this.f5163a;
        if (zContainsKey && bundle.getBoolean("endCollab")) {
            long j10 = bundle.getLong("collab_new_PID");
            if (j10 != 0) {
                playlistFragment.m15540K1(j10, false);
                return;
            }
            return;
        }
        if (!bundle.containsKey("leaveCollab") || !bundle.getBoolean("leaveCollab")) {
            if (bundle.containsKey("refresh_pl_metadata") && bundle.getBoolean("refresh_pl_metadata")) {
                playlistFragment.m15541L1();
                return;
            }
            return;
        }
        Playlist data = playlistFragment.m15531B1().getData();
        if (data != null) {
            data.getPersistentId();
        }
        Playlist data2 = playlistFragment.m15531B1().getData();
        if (data2 == null || (persistentId = data2.getPersistentId()) == null) {
            return;
        }
        playlistFragment.m15540K1(persistentId.longValue(), true);
    }

    @Override // p1000zh.InterfaceC25919e
    /* JADX INFO: renamed from: d */
    public void mo217d(C2407e.b bVar) {
        C23119a c23119a = (C23119a) this.f5163a;
        String str = c23119a.f77189d;
        c23119a.f77188c = bVar;
    }

    @Override // p196J4.C2694e1.c
    /* JADX INFO: renamed from: e */
    public void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
        interfaceC2770r.mo4393F1(((C2694e1) this.f5163a).f8594c, i10);
    }

    @Override // p196J4.C2672a3.g
    /* JADX INFO: renamed from: f */
    public void mo219f(C2767q2.e eVar) {
        ((C2672a3) this.f5163a).f8482f.f8187t.mo4135w();
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).mo3938d((C4997t) this.f5163a);
    }

    public /* synthetic */ C1601v(Object obj) {
        this.f5163a = obj;
    }
}
