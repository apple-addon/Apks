package J6;

import com.apple.android.music.model.CollectionItemView;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<String> f9172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<Long> f9173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<Long> f9174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<CollectionItemView> f9175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f9176e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f9177f;

    public b(List<String> storeIDsList, List<Long> persistentIDs, List<Long> playlistItemsPersistentIds, List<CollectionItemView> collectionItemViews, r smartItemsDataResult) {
        kotlin.jvm.internal.l.g(storeIDsList, "storeIDsList");
        kotlin.jvm.internal.l.g(persistentIDs, "persistentIDs");
        kotlin.jvm.internal.l.g(playlistItemsPersistentIds, "playlistItemsPersistentIds");
        kotlin.jvm.internal.l.g(collectionItemViews, "collectionItemViews");
        kotlin.jvm.internal.l.g(smartItemsDataResult, "smartItemsDataResult");
        this.f9172a = storeIDsList;
        this.f9173b = persistentIDs;
        this.f9174c = playlistItemsPersistentIds;
        this.f9175d = collectionItemViews;
        this.f9176e = smartItemsDataResult;
        Iterator<T> it = playlistItemsPersistentIds.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            if (jLongValue > this.f9177f) {
                this.f9177f = jLongValue;
            }
        }
        this.f9177f++;
    }
}
