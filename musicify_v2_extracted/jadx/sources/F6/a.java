package F6;

import android.content.Context;
import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector;
import com.apple.android.medialibrary.javanative.medialibrary.svmodel.SVArtworkInfo;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.ArtworkTokenQueryResultsNative;
import com.apple.android.medialibrary.javanative.medialibrary.utils.SVArtworkInfoVector;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.mediaservices.javanative.common.Int64Vector;
import com.apple.android.music.model.ArtworkVariantType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Vector;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends n<p434v6.a> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ThreadPoolExecutor f3908k = new ThreadPoolExecutor(7, 7, 0, TimeUnit.MILLISECONDS, new G6.b());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Context f3909f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public SVMediaLibrary.SVMediaLibraryPtr f3910g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList f3911h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MediaLibrary.c f3912i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3913j;

    @Override // F6.n
    public final void t(p522zh.o<? super p434v6.a> oVar) {
        int i10 = 0;
        if (!((p262mb.b) p262mb.a.f()).g(this.f3909f)) {
            this.f3913j = false;
        }
        p434v6.a aVar = new p434v6.a();
        ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative = new ItemInfoVector.ItemInfoVectorNative();
        ArrayList<M6.d> arrayList = this.f3911h;
        for (M6.d dVar : arrayList) {
            dVar.toString();
            itemInfoVectorNative.pushBack(dVar.f12307a);
        }
        ArtworkTokenQueryResultsNative.ArtworkTokenQueryResultsPtr artworkTokenQueryResultsPtrQueryArtworkTokens = this.f3910g.get().queryArtworkTokens(itemInfoVectorNative, this.f3912i.a(), this.f3913j);
        artworkTokenQueryResultsPtrQueryArtworkTokens.get().numOfTokens();
        for (M6.d dVar2 : arrayList) {
            SVArtworkInfoVector.SVArtworkInfoVectorPtr artworkInfoForPersistentID = artworkTokenQueryResultsPtrQueryArtworkTokens.get().getArtworkInfoForPersistentID(dVar2.f12307a.get().itemID());
            Int64Vector.Int64VectorPtr albumPids = artworkTokenQueryResultsPtrQueryArtworkTokens.get().getAlbumPids();
            Vector<p434v6.a.C0853a> vector = new Vector<>();
            LinkedList linkedList = new LinkedList();
            if (albumPids != null && albumPids.get() != null) {
                long size = albumPids.get().size();
                int i11 = i10;
                while (true) {
                    long j10 = i11;
                    if (j10 >= size) {
                        break;
                    }
                    linkedList.add(Long.valueOf(albumPids.get().get(j10)));
                    i11++;
                }
                albumPids.deallocate();
            }
            linkedList.size();
            if (artworkInfoForPersistentID != null && artworkInfoForPersistentID.get() != null) {
                long size2 = artworkInfoForPersistentID.get().size();
                boolean z10 = size2 > 0 && ((long) linkedList.size()) == size2;
                int i12 = 0;
                while (true) {
                    long j11 = i12;
                    if (j11 >= size2) {
                        break;
                    }
                    SVArtworkInfo.SVArtworkInfoPtr sVArtworkInfoPtr = artworkInfoForPersistentID.get().get(j11);
                    p434v6.a.C0853a c0853a = new p434v6.a.C0853a(sVArtworkInfoPtr.get()._artworkCloudToken(), sVArtworkInfoPtr.get()._artworkURL(), ArtworkVariantType.fromValue(sVArtworkInfoPtr.get()._variantType()), sVArtworkInfoPtr.get()._artworkPid());
                    if (z10) {
                        c0853a.f77399e = ((Long) linkedList.get(i12)).longValue();
                    }
                    vector.add(c0853a);
                    i12++;
                }
                artworkInfoForPersistentID.deallocate();
            }
            dVar2.toString();
            vector.size();
            HashMap<M6.d, Vector<p434v6.a.C0853a>> map = aVar.f77394a;
            if (!map.containsKey(dVar2)) {
                map.put(dVar2, vector);
            }
            i10 = 0;
        }
        itemInfoVectorNative.deallocate();
        artworkTokenQueryResultsPtrQueryArtworkTokens.deallocate();
        r(oVar, aVar, null);
    }
}
