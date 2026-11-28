package p119f8;

import androidx.recyclerview.widget.m;
import com.apple.android.music.model.CollectionItemView;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends m.e<List<CollectionItemView>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f58007a = new d();

    @Override // androidx.recyclerview.widget.m.e
    public final boolean a(List<CollectionItemView> list, List<CollectionItemView> list2) {
        List<CollectionItemView> list3 = list;
        List<CollectionItemView> list4 = list2;
        if (list3 != null || list4 != null) {
            if ((list3 == null) ^ (list4 == null)) {
                return true;
            }
            for (int i10 = 0; i10 < list3.size(); i10++) {
                c cVar = c.f58006a;
                CollectionItemView collectionItemView = list3.get(i10);
                CollectionItemView collectionItemView2 = list4.get(i10);
                cVar.getClass();
                if (!c.d(collectionItemView, collectionItemView2)) {
                    break;
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.m.e
    public final boolean b(List<CollectionItemView> list, List<CollectionItemView> list2) {
        List<CollectionItemView> list3 = list;
        List<CollectionItemView> list4 = list2;
        if ((list3 != null || list4 != null) && list3 != null && list4 != null && list3.size() == list4.size()) {
            for (int i10 = 0; i10 < list3.size(); i10++) {
                c cVar = c.f58006a;
                CollectionItemView collectionItemView = list3.get(i10);
                CollectionItemView collectionItemView2 = list4.get(i10);
                cVar.getClass();
                if (!c.e(collectionItemView, collectionItemView2)) {
                    break;
                }
            }
        }
        return false;
    }
}
