package p398t8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface c {
    java.lang.String getIdForDownloadProgress();

    default void onCollectionsDownloadedRefresh() {
            r0 = this;
            return
    }

    default void onDownloadEventData(p398t8.b r1, java.lang.Object r2) {
            r0 = this;
            return
    }

    void onDownloadProgressChanged(float r1);

    void onDownloadStateChanged(p398t8.b r1, p398t8.d r2);

    boolean shouldReceiveDownloadProgress();
}
