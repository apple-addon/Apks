package I9;

import Nj.C1699g;
import Nj.G;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p042bi.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.impl.MediaApiPlaylistSessionImpl$selectEntitiesSync$2", f = "MediaApiPlaylistSessionImpl.kt", l = {}, m = "invokeSuspend")
public final class s extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f7526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HashMap<String, MediaEntity> f7527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f7528c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(d dVar, HashMap map, ArrayList arrayList, Continuation continuation) {
        super(2, continuation);
        this.f7526a = dVar;
        this.f7527b = map;
        this.f7528c = arrayList;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new s(this.f7526a, this.f7527b, this.f7528c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((s) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        d dVar = this.f7526a;
        String str = dVar.f7402g;
        HashMap<String, MediaEntity> map = this.f7527b;
        map.size();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (dVar.f7394A == 0) {
            dVar.f7394A = jCurrentTimeMillis;
        }
        if (!map.isEmpty()) {
            Set<String> setKeySet = map.keySet();
            kotlin.jvm.internal.l.f(setKeySet, "<get-keys>(...)");
            List listM0 = p042bi.v.M0(setKeySet);
            ArrayList arrayList = new ArrayList();
            listM0.size();
            N6.f.a aVar2 = new N6.f.a();
            aVar2.f13181f = false;
            aVar2.b(N6.g.c.MediaTypeSong);
            aVar2.b(N6.g.c.MediaTypeMusicVideo);
            Iterator it = listM0.iterator();
            while (it.hasNext()) {
                arrayList.add(new M6.d(MediaLibrary.e.EntityTypeTrack, M6.d.b.ID_TYPE_STORE_ID, Long.parseLong((String) it.next())));
            }
            com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) C1699g.d(p108ei.f.f57341a, new p(arrayList, aVar2, dVar, listM0, null));
            int itemCount = lVar.getItemCount();
            HashMap map2 = new HashMap();
            for (int i10 = 0; i10 < itemCount; i10++) {
                CollectionItemView itemAtIndex = lVar.getItemAtIndex(i10);
                BaseContentItem baseContentItem = itemAtIndex instanceof BaseContentItem ? (BaseContentItem) itemAtIndex : null;
                Long l = baseContentItem != null ? new Long(baseContentItem.getPersistentId()) : null;
                String id2 = baseContentItem != null ? baseContentItem.getId() : null;
                if (l != null && id2 != null) {
                    map2.put(id2, l);
                }
            }
            if (!map2.isEmpty()) {
                y yVar = dVar.f7403h;
                yVar.f7547a.f10725d.putAll(map2);
                map2.size();
                yVar.f7547a.f10725d.size();
            }
            ArrayList arrayList2 = this.f7528c;
            arrayList2.size();
            lVar.getItemCount();
            Set<String> setKeySet2 = map.keySet();
            kotlin.jvm.internal.l.f(setKeySet2, "<get-keys>(...)");
            p042bi.v.M0(setKeySet2).toString();
            map2.toString();
            if (lVar.getItemCount() != map.keySet().size()) {
                long[] jArrJ = lVar.j();
                LinkedHashMap linkedHashMapB = H.B(map);
                linkedHashMapB.remove(jArrJ);
                H.u(linkedHashMapB).size();
                d.M(dVar, p042bi.v.M0(arrayList2));
                dVar.f7418y++;
            } else {
                dVar.f7419z++;
            }
            lVar.release();
        }
        System.currentTimeMillis();
        return Unit.f62964a;
    }
}
