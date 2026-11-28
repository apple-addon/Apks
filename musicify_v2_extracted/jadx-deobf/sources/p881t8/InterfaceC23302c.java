package p881t8;

/* JADX INFO: renamed from: t8.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC23302c {
    String getIdForDownloadProgress();

    void onDownloadProgressChanged(float f10);

    void onDownloadStateChanged(C23301b c23301b, EnumC23303d enumC23303d);

    boolean shouldReceiveDownloadProgress();

    default void onCollectionsDownloadedRefresh() {
    }

    default void onDownloadEventData(C23301b c23301b, Object obj) {
    }
}
