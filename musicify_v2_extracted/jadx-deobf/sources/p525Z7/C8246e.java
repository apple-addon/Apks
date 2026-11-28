package p525Z7;

import com.apple.android.music.common.C12174w0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p524Z6.InterfaceC8239f;

/* JADX INFO: renamed from: Z7.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C8246e extends AbstractC8245d<CollectionItemView> {

    /* JADX INFO: renamed from: g */
    public InterfaceC8239f f28645g;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX INFO: renamed from: s */
    public static void m10790s(PageModule pageModule, int i10, int i11, ArrayList arrayList) {
        ?? arrayList2 = new ArrayList();
        if (pageModule.getContentIds().size() != 0) {
            arrayList2 = pageModule.getContentIds();
        } else {
            Iterator<PageModule> it = pageModule.getChildren().iterator();
            while (it.hasNext()) {
                arrayList2.add(it.next().getId());
            }
        }
        int iMin = Math.min(i11, arrayList2.size());
        if (arrayList2.size() == 0 || iMin <= i10) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        int i12 = 0;
        for (int i13 = i10; i13 < arrayList2.size() && i12 < iMin - i10; i13++) {
            String str = (String) arrayList2.get(i13);
            if (!pageModule.getContentIdsToSkipForPagination().contains(str)) {
                arrayList3.add(str);
            }
            i12++;
        }
        arrayList.addAll(arrayList3);
        Iterator<PageModule> it2 = pageModule.getChildren().iterator();
        while (it2.hasNext()) {
            m10790s(it2.next(), 0, Log.LOG_LEVEL_OFF, arrayList);
        }
    }

    @Override // p525Z7.AbstractC8245d
    /* JADX INFO: renamed from: j */
    public final void mo10782j(ArrayList arrayList, int i10, int i11) {
        InterfaceC8239f interfaceC8239f = this.f28645g;
        if (interfaceC8239f instanceof PageModule) {
            m10790s((PageModule) interfaceC8239f, i10, i11, arrayList);
            return;
        }
        if (interfaceC8239f instanceof C12174w0) {
            List<String> contentIds = ((C12174w0) interfaceC8239f).getContentIds();
            int iMin = Math.min(i11, contentIds.size());
            if (contentIds.size() == 0 || iMin <= i10) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            int i12 = 0;
            for (int i13 = i10; i13 < contentIds.size() && i12 < iMin - i10; i13++) {
                String str = contentIds.get(i13);
                if (!Collections.EMPTY_LIST.contains(str)) {
                    arrayList2.add(str);
                }
                i12++;
            }
            arrayList.addAll(arrayList2);
        }
    }

    @Override // p525Z7.AbstractC8245d
    /* JADX INFO: renamed from: l */
    public final CollectionItemView mo10783l(int i10) {
        return this.f28645g.getItemAtIndex(i10);
    }

    @Override // p525Z7.AbstractC8245d
    /* JADX INFO: renamed from: m */
    public final int mo10784m() {
        InterfaceC8239f interfaceC8239f = this.f28645g;
        return interfaceC8239f instanceof PageModule ? ((PageModule) interfaceC8239f).getItemCountForPagination() : interfaceC8239f.getItemCount();
    }

    @Override // p525Z7.AbstractC8245d
    /* JADX INFO: renamed from: r */
    public final List<CollectionItemView> mo10789r(int i10, int i11, List<CollectionItemView> list) {
        InterfaceC8239f interfaceC8239f = this.f28645g;
        if (!(interfaceC8239f instanceof PageModule) && !(interfaceC8239f instanceof C12174w0)) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        while (i10 < Math.min(i11, interfaceC8239f.getItemCount())) {
            arrayList.add(interfaceC8239f.getItemAtIndex(i10));
            i10++;
        }
        return arrayList;
    }
}
