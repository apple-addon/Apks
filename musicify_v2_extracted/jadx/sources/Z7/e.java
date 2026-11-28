package Z7;

import com.apple.android.music.common.w0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends d<CollectionItemView> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Z6.f f28243g;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    public static void s(PageModule pageModule, int i10, int i11, ArrayList arrayList) {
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
            s(it2.next(), 0, Log.LOG_LEVEL_OFF, arrayList);
        }
    }

    @Override // Z7.d
    public final void j(ArrayList arrayList, int i10, int i11) {
        Z6.f fVar = this.f28243g;
        if (fVar instanceof PageModule) {
            s((PageModule) fVar, i10, i11, arrayList);
            return;
        }
        if (fVar instanceof w0) {
            List<String> contentIds = ((w0) fVar).getContentIds();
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

    @Override // Z7.d
    public final CollectionItemView l(int i10) {
        return this.f28243g.getItemAtIndex(i10);
    }

    @Override // Z7.d
    public final int m() {
        Z6.f fVar = this.f28243g;
        return fVar instanceof PageModule ? ((PageModule) fVar).getItemCountForPagination() : fVar.getItemCount();
    }

    @Override // Z7.d
    public final List<CollectionItemView> r(int i10, int i11, List<CollectionItemView> list) {
        Z6.f fVar = this.f28243g;
        if (!(fVar instanceof PageModule) && !(fVar instanceof w0)) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        while (i10 < Math.min(i11, fVar.getItemCount())) {
            arrayList.add(fVar.getItemAtIndex(i10));
            i10++;
        }
        return arrayList;
    }
}
