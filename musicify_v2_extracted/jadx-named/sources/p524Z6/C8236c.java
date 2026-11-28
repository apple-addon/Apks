package p524Z6;

import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.model.CollectionItemView;
import java.util.List;

/* JADX INFO: renamed from: Z6.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C8236c extends BaseResponse implements InterfaceC8239f {
    @Override // p524Z6.InterfaceC8239f
    public List<CollectionItemView> getGroupedCollectionItemAtIndex(int i10) {
        return null;
    }

    public CollectionItemView getItemAtIndex(int i10) {
        return null;
    }

    public int getItemCount() {
        return 0;
    }

    @Override // p524Z6.InterfaceC8239f
    public int getItemPosition(CollectionItemView collectionItemView) {
        return -1;
    }

    @Override // p524Z6.InterfaceC8239f
    public boolean isGroupedCollectionItemDataSource() {
        return false;
    }

    @Override // p524Z6.InterfaceC8239f
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public CollectionItemView m32316clone() {
        try {
            return (CollectionItemView) super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public void release() {
    }

    @Override // p524Z6.InterfaceC8239f
    public void addObserver(InterfaceC8239f.a aVar) {
    }

    @Override // p524Z6.InterfaceC8239f
    public void removeItemAt(int i10) {
    }

    @Override // p524Z6.InterfaceC8239f
    public void removeObserver(InterfaceC8239f.a aVar) {
    }
}
