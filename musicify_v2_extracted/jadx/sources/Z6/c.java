package Z6;

import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.model.CollectionItemView;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class c extends BaseResponse implements f {
    @Override // Z6.f
    public List<CollectionItemView> getGroupedCollectionItemAtIndex(int i10) {
        return null;
    }

    public CollectionItemView getItemAtIndex(int i10) {
        return null;
    }

    public int getItemCount() {
        return 0;
    }

    @Override // Z6.f
    public int getItemPosition(CollectionItemView collectionItemView) {
        return -1;
    }

    @Override // Z6.f
    public boolean isGroupedCollectionItemDataSource() {
        return false;
    }

    @Override // Z6.f
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public CollectionItemView m11clone() {
        try {
            return (CollectionItemView) super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public void release() {
    }

    @Override // Z6.f
    public void addObserver(f.a aVar) {
    }

    @Override // Z6.f
    public void removeItemAt(int i10) {
    }

    @Override // Z6.f
    public void removeObserver(f.a aVar) {
    }
}
