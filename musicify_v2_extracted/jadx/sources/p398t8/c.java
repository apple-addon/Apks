package p398t8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface c {
    String getIdForDownloadProgress();

    void onDownloadProgressChanged(float f10);

    void onDownloadStateChanged(b bVar, d dVar);

    boolean shouldReceiveDownloadProgress();

    default void onCollectionsDownloadedRefresh() {
    }

    default void onDownloadEventData(b bVar, Object obj) {
    }
}
