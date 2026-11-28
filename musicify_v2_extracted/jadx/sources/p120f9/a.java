package p120f9;

import Z6.f;
import android.util.Pair;
import com.apple.android.music.common.w0;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends w0 implements i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f58009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f58010d;

    public a(List<CommonHeaderCollectionItem> list) {
        this.f58009c = new ArrayList(list);
    }

    @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
    public final int f(int i10) {
        return getItemAtIndex(i10).getContentType();
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final List<CollectionItemView> getGroupedCollectionItemAtIndex(int i10) {
        return null;
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final CollectionItemView getItemAtIndex(int i10) {
        return (CollectionItemView) this.f58009c.get(i10);
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final int getItemCount() {
        return this.f58009c.size();
    }

    @Override // com.apple.android.music.common.w0
    public final boolean isEnabled() {
        return this.f42691b && this.f58009c.size() > 0;
    }

    @Override // com.apple.android.music.common.w0
    public final void k(int i10, CollectionItemView collectionItemView) {
        if (collectionItemView instanceof CommonHeaderCollectionItem) {
            this.f58009c.add(i10, (CommonHeaderCollectionItem) collectionItemView);
        } else {
            Objects.toString(collectionItemView);
        }
    }

    @Override // p120f9.i
    public final boolean moveItemToIdx(int i10, int i11) {
        ArrayList arrayList = this.f58009c;
        arrayList.add(i11, (CommonHeaderCollectionItem) arrayList.remove(i10));
        return true;
    }

    public final ArrayList n() {
        ArrayList arrayList = this.f58009c;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        this.f58010d = new ArrayList();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            arrayList2.add(new Pair(Integer.valueOf(((CommonHeaderCollectionItem) arrayList.get(i10)).getPosition()), Boolean.valueOf(((CommonHeaderCollectionItem) arrayList.get(i10)).isInLibrary())));
            if (((CommonHeaderCollectionItem) arrayList.get(i10)).isInLibrary()) {
                this.f58010d.add(Integer.valueOf(((CommonHeaderCollectionItem) arrayList.get(i10)).getPosition()));
            }
        }
        return arrayList2;
    }

    public final List<Integer> o() {
        if (this.f58010d == null) {
            this.f58010d = new ArrayList();
            int i10 = 0;
            while (true) {
                ArrayList arrayList = this.f58009c;
                if (i10 >= arrayList.size()) {
                    break;
                }
                if (((CommonHeaderCollectionItem) arrayList.get(i10)).isInLibrary()) {
                    this.f58010d.add(Integer.valueOf(((CommonHeaderCollectionItem) arrayList.get(i10)).getPosition()));
                }
                i10++;
            }
        }
        return this.f58010d;
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final void removeItemAt(int i10) {
        this.f58009c.remove(i10);
    }

    @Override // com.apple.android.music.common.w0
    public final void release() {
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final void addObserver(f.a aVar) {
    }

    @Override // com.apple.android.music.common.w0, p120f9.i
    public final void removeItem(int i10) {
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final void removeObserver(f.a aVar) {
    }
}
