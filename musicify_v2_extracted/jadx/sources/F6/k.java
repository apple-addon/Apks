package F6;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.query.ItemInfoVector;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends n<com.apple.android.medialibrary.results.l> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SVMediaLibrary.SVMediaLibraryPtr f3933f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List<M6.d> f3934g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public N6.g f3935h;

    @Override // F6.n
    public final void t(p522zh.o<? super com.apple.android.medialibrary.results.l> oVar) {
        SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata;
        boolean zA;
        Object objO;
        List<M6.d> list = this.f3934g;
        ItemInfoVector.ItemInfoVectorNative itemInfoVectorNative = new ItemInfoVector.ItemInfoVectorNative();
        for (M6.d dVar : list) {
            if (dVar != null) {
                dVar.toString();
                itemInfoVectorNative.pushBack(dVar.f12307a);
            }
        }
        SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr = this.f3933f;
        N6.g gVar = this.f3935h;
        if (gVar != null) {
            zA = gVar.a();
            SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr sVMediaLibraryQueryParamsPtrI = gVar.i();
            sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata = sVMediaLibraryPtr.get().queryEntitiesMetadata(itemInfoVectorNative, sVMediaLibraryQueryParamsPtrI);
            sVMediaLibraryQueryParamsPtrI.deallocate();
        } else {
            sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata = sVMediaLibraryPtr.get().queryEntitiesMetadata(itemInfoVectorNative);
            zA = false;
        }
        itemInfoVectorNative.deallocate();
        if (sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata == null || sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata.get() == null) {
            list.size();
            Ah.b bVar = this.f3941d;
            if (bVar == null || bVar.e()) {
                return;
            }
            oVar.onError(new A6.b("native query returned null result"));
            return;
        }
        int iResultsType = sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata.get().resultsType();
        String str = Thread.currentThread().getName() + " QueryEntityMetadata";
        if (com.apple.android.medialibrary.results.l.a.ITEMS.a() == iResultsType) {
            objO = com.apple.android.medialibrary.results.i.o(sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata, zA, str);
        } else if (com.apple.android.medialibrary.results.l.a.ALBUMS.a() == iResultsType) {
            objO = com.apple.android.medialibrary.results.a.o(sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata, zA, str);
        } else if (com.apple.android.medialibrary.results.l.a.ARTISTS.a() == iResultsType) {
            objO = com.apple.android.medialibrary.results.b.o(sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata, zA, str);
        } else if (com.apple.android.medialibrary.results.l.a.PLAYLISTS.a() == iResultsType) {
            objO = com.apple.android.medialibrary.results.k.o(sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata, zA, str);
        } else if (com.apple.android.medialibrary.results.l.a.GENRES.a() == iResultsType) {
            objO = com.apple.android.medialibrary.results.g.o(sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata, zA, str);
        } else {
            objO = com.apple.android.medialibrary.results.l.a.COMPOSERS.a() == iResultsType ? com.apple.android.medialibrary.results.e.o(sVMediaLibraryQueryResultsPtrQueryEntitiesMetadata, zA, str) : null;
        }
        Objects.requireNonNull(objO);
        r(oVar, objO, new f(objO, 0));
    }
}
