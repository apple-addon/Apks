package p525Z7;

import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;
import java.util.ArrayList;
import java.util.List;
import p524Z6.InterfaceC8239f;

/* JADX INFO: renamed from: Z7.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C8248g extends AbstractC8245d<List<CollectionItemView>> {

    /* JADX INFO: renamed from: g */
    public InterfaceC8239f f28648g;

    @Override // p525Z7.AbstractC8245d
    /* JADX INFO: renamed from: j */
    public final void mo10782j(ArrayList arrayList, int i10, int i11) {
        InterfaceC8239f interfaceC8239f = this.f28648g;
        if (interfaceC8239f instanceof PageModule) {
            PageModule pageModule = (PageModule) interfaceC8239f;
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

    @Override // p525Z7.AbstractC8245d
    /* JADX INFO: renamed from: l */
    public final List<CollectionItemView> mo10783l(int i10) {
        return this.f28648g.getGroupedCollectionItemAtIndex(i10);
    }

    @Override // p525Z7.AbstractC8245d
    /* JADX INFO: renamed from: m */
    public final int mo10784m() {
        InterfaceC8239f interfaceC8239f = this.f28648g;
        return interfaceC8239f instanceof PageModule ? ((PageModule) interfaceC8239f).getItemCountForPagination() : interfaceC8239f.getItemCount();
    }

    @Override // p525Z7.AbstractC8245d
    /* JADX INFO: renamed from: r */
    public final List<List<CollectionItemView>> mo10789r(int i10, int i11, List<CollectionItemView> list) {
        ArrayList arrayList = new ArrayList();
        InterfaceC8239f interfaceC8239f = this.f28648g;
        if (!(interfaceC8239f instanceof PageModule)) {
            arrayList.add(list);
            return arrayList;
        }
        int countPerGroup = ((PageModule) interfaceC8239f).getCountPerGroup();
        int i12 = 0;
        while (i12 < list.size() && i12 < list.size()) {
            int i13 = i12 + countPerGroup;
            arrayList.add(list.subList(i12, Math.min(list.size(), i13 + 1)));
            i12 = i13;
        }
        return arrayList;
    }
}
