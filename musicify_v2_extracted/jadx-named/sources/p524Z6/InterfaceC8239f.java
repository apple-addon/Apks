package p524Z6;

import com.apple.android.music.model.CollectionItemView;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: renamed from: Z6.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC8239f extends Serializable, Cloneable {

    /* JADX INFO: renamed from: Z6.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    void addObserver(a aVar);

    CollectionItemView clone();

    List<CollectionItemView> getGroupedCollectionItemAtIndex(int i10);

    CollectionItemView getItemAtIndex(int i10);

    int getItemCount();

    int getItemPosition(CollectionItemView collectionItemView);

    boolean isGroupedCollectionItemDataSource();

    void removeItemAt(int i10);

    void removeObserver(a aVar);
}
