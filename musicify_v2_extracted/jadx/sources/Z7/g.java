package Z7;

import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends d<List<CollectionItemView>> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Z6.f f28246g;

    @Override // Z7.d
    public final void j(ArrayList arrayList, int i10, int i11) {
        Z6.f fVar = this.f28246g;
        if (fVar instanceof PageModule) {
            PageModule pageModule = (PageModule) fVar;
            ArrayList arrayList2 = new ArrayList();
            int iMin = Math.min(i11, pageModule.getGroupedItemCountForIds());
            if (pageModule.isGroupedCollectionItemDataSource()) {
                while (i10 < iMin) {
                    arrayList2.addAll(pageModule.getGroupedCollectionIdsAtIndex(i10));
                    i10++;
                }
            } else if (i10 < iMin) {
                while (i10 < iMin) {
                    if (pageModule.getContentItems().get(i10) == null) {
                        arrayList2.add(pageModule.getContentIds().get(i10));
                    }
                    i10++;
                }
            }
            arrayList.addAll(arrayList2);
        }
    }

    @Override // Z7.d
    public final List<CollectionItemView> l(int i10) {
        return this.f28246g.getGroupedCollectionItemAtIndex(i10);
    }

    @Override // Z7.d
    public final int m() {
        Z6.f fVar = this.f28246g;
        return fVar instanceof PageModule ? ((PageModule) fVar).getItemCountForPagination() : fVar.getItemCount();
    }

    @Override // Z7.d
    public final List<List<CollectionItemView>> r(int i10, int i11, List<CollectionItemView> list) {
        ArrayList arrayList = new ArrayList();
        Z6.f fVar = this.f28246g;
        if (!(fVar instanceof PageModule)) {
            arrayList.add(list);
            return arrayList;
        }
        int countPerGroup = ((PageModule) fVar).getCountPerGroup();
        int i12 = 0;
        while (i12 < list.size() && i12 < list.size()) {
            int i13 = i12 + countPerGroup;
            arrayList.add(list.subList(i12, Math.min(list.size(), i13 + 1)));
            i12 = i13;
        }
        return arrayList;
    }
}
