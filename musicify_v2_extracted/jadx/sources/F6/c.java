package F6;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVEntitiesQueryParams;
import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVMediaLibraryQueryParams;
import com.apple.android.medialibrary.javanative.medialibrary.svqueryresults.SVQueryResultsNative;
import com.apple.android.medialibrary.library.MediaLibrary;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends n<com.apple.android.medialibrary.results.l> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SVMediaLibrary.SVMediaLibraryPtr f3916f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<MediaLibrary.e, N6.g> f3917g;

    public static Mh.g u(SVMediaLibrary.SVMediaLibraryPtr sVMediaLibraryPtr, Map map, E6.a aVar, com.apple.android.medialibrary.library.a aVar2, E5.b bVar) {
        c cVar = new c(((AtomicInteger) bVar.f3194a).getAndIncrement(), "c", aVar2);
        cVar.f3916f = sVMediaLibraryPtr;
        cVar.f3917g = map;
        Oh.o oVar = Wh.a.f25060a;
        return new Mh.g(new Mh.d(new Mh.f(cVar.l(new Oh.d(n.f3939e)), new G6.i(cVar, aVar)), new G6.h(cVar, aVar)), new G6.j(cVar, aVar));
    }

    @Override // F6.n
    public final void t(p522zh.o<? super com.apple.android.medialibrary.results.l> oVar) {
        SVEntitiesQueryParams sVEntitiesQueryParams = new SVEntitiesQueryParams();
        LinkedList linkedList = new LinkedList();
        Map<MediaLibrary.e, N6.g> map = this.f3917g;
        boolean z10 = false;
        for (MediaLibrary.e eVar : map.keySet()) {
            N6.g gVar = map.get(eVar);
            if (gVar.a() && !z10) {
                z10 = true;
            }
            linkedList.add(gVar.i());
            sVEntitiesQueryParams.add(eVar.e(), (SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr) linkedList.getLast());
        }
        SVQueryResultsNative.SVMediaLibraryQueryResultsPtr sVMediaLibraryQueryResultsPtrQueryEntitiesFromLibrary = this.f3916f.get().queryEntitiesFromLibrary(sVEntitiesQueryParams);
        sVMediaLibraryQueryResultsPtrQueryEntitiesFromLibrary.get().numOfItems();
        sVEntitiesQueryParams.deallocate();
        while (!linkedList.isEmpty()) {
            ((SVMediaLibraryQueryParams.SVMediaLibraryQueryParamsPtr) linkedList.removeLast()).deallocate();
        }
        r(oVar, com.apple.android.medialibrary.results.f.o(sVMediaLibraryQueryResultsPtrQueryEntitiesFromLibrary, z10, Thread.currentThread().getName()), null);
    }
}
