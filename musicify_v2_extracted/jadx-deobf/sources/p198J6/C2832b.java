package p198J6;

import com.apple.android.music.model.CollectionItemView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: J6.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2832b {

    /* JADX INFO: renamed from: a */
    public final List<String> f9283a;

    /* JADX INFO: renamed from: b */
    public final List<Long> f9284b;

    /* JADX INFO: renamed from: c */
    public final List<Long> f9285c;

    /* JADX INFO: renamed from: d */
    public final List<CollectionItemView> f9286d;

    /* JADX INFO: renamed from: e */
    public final C2848r f9287e;

    /* JADX INFO: renamed from: f */
    public long f9288f;

    public C2832b(List<String> storeIDsList, List<Long> persistentIDs, List<Long> playlistItemsPersistentIds, List<CollectionItemView> collectionItemViews, C2848r smartItemsDataResult) {
        C19981l.m26525g(storeIDsList, "storeIDsList");
        C19981l.m26525g(persistentIDs, "persistentIDs");
        C19981l.m26525g(playlistItemsPersistentIds, "playlistItemsPersistentIds");
        C19981l.m26525g(collectionItemViews, "collectionItemViews");
        C19981l.m26525g(smartItemsDataResult, "smartItemsDataResult");
        this.f9283a = storeIDsList;
        this.f9284b = persistentIDs;
        this.f9285c = playlistItemsPersistentIds;
        this.f9286d = collectionItemViews;
        this.f9287e = smartItemsDataResult;
        Iterator<T> it = playlistItemsPersistentIds.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Number) it.next()).longValue();
            if (jLongValue > this.f9288f) {
                this.f9288f = jLongValue;
            }
        }
        this.f9288f++;
    }
}
