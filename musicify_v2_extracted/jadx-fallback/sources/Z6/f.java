package Z6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface f extends java.io.Serializable, java.lang.Cloneable {

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    void addObserver(Z6.f.a r1);

    com.apple.android.music.model.CollectionItemView clone();

    java.util.List<com.apple.android.music.model.CollectionItemView> getGroupedCollectionItemAtIndex(int r1);

    com.apple.android.music.model.CollectionItemView getItemAtIndex(int r1);

    int getItemCount();

    int getItemPosition(com.apple.android.music.model.CollectionItemView r1);

    boolean isGroupedCollectionItemDataSource();

    void removeItemAt(int r1);

    void removeObserver(Z6.f.a r1);
}
