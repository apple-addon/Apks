package p115F6;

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
import p1000zh.InterfaceC25929o;
import p136G6.C1563b;
import p259M6.C3651d;
import p766mb.C20602b;
import p766mb.InterfaceC20601a;
import p911v6.C23670a;

/* JADX INFO: renamed from: F6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1291a extends AbstractC1304n<C23670a> {

    /* JADX INFO: renamed from: k */
    public static final ThreadPoolExecutor f3921k = new ThreadPoolExecutor(7, 7, 0, TimeUnit.MILLISECONDS, new C1563b());

    /* JADX INFO: renamed from: f */
    public Context f3922f;

    /* JADX INFO: renamed from: g */
    public SVMediaLibrary.SVMediaLibraryPtr f3923g;

    /* JADX INFO: renamed from: h */
    public ArrayList f3924h;

    /* JADX INFO: renamed from: i */
    public MediaLibrary.EnumC10498c f3925i;

    /* JADX INFO: renamed from: j */
    public boolean f3926j;

    @Override // p115F6.AbstractC1304n
    /* JADX INFO: renamed from: t */
    public final void mo2247t(InterfaceC25929o<? super C23670a> interfaceC25929o) {
        int i10 = 0;
        if (!((C20602b) InterfaceC20601a.m27159f()).mo27164g(this.f3922f)) {
            this.f3926j = false;
        }
        C23670a c23670a = new C23670a();
        ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative = new ItemInfoVector.ItemInfoVectorNative();
        ArrayList<C3651d> arrayList = this.f3924h;
        for (C3651d c3651d : arrayList) {
            c3651d.toString();
            itemInfoVectorNative.pushBack(c3651d.f12459a);
        }
        ArtworkTokenQueryResultsNative.ArtworkTokenQueryResultsPtr artworkTokenQueryResultsPtrQueryArtworkTokens = this.f3923g.get().queryArtworkTokens(itemInfoVectorNative, this.f3925i.m15105a(), this.f3926j);
        artworkTokenQueryResultsPtrQueryArtworkTokens.get().numOfTokens();
        for (C3651d c3651d2 : arrayList) {
            SVArtworkInfoVector.SVArtworkInfoVectorPtr artworkInfoForPersistentID = artworkTokenQueryResultsPtrQueryArtworkTokens.get().getArtworkInfoForPersistentID(c3651d2.f12459a.get().itemID());
            Int64Vector.Int64VectorPtr albumPids = artworkTokenQueryResultsPtrQueryArtworkTokens.get().getAlbumPids();
            Vector<C23670a.a> vector = new Vector<>();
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
                    C23670a.a aVar = new C23670a.a(sVArtworkInfoPtr.get()._artworkCloudToken(), sVArtworkInfoPtr.get()._artworkURL(), ArtworkVariantType.fromValue(sVArtworkInfoPtr.get()._variantType()), sVArtworkInfoPtr.get()._artworkPid());
                    if (z10) {
                        aVar.f79156e = ((Long) linkedList.get(i12)).longValue();
                    }
                    vector.add(aVar);
                    i12++;
                }
                artworkInfoForPersistentID.deallocate();
            }
            c3651d2.toString();
            vector.size();
            HashMap<C3651d, Vector<C23670a.a>> map = c23670a.f79151a;
            if (!map.containsKey(c3651d2)) {
                map.put(c3651d2, vector);
            }
            i10 = 0;
        }
        itemInfoVectorNative.deallocate();
        artworkTokenQueryResultsPtrQueryArtworkTokens.deallocate();
        m1455r(interfaceC25929o, c23670a, null);
    }
}
