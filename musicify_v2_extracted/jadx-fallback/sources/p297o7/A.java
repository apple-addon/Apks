package p297o7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface A {
    void a(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3);

    void b();

    void c(com.apple.android.music.mediaapi.models.MediaEntity r1);

    java.lang.Boolean d(com.apple.android.music.mediaapi.models.Album r1);

    void e(com.apple.android.music.mediaapi.models.MediaEntity r1);

    void f(com.apple.android.music.mediaapi.models.MediaEntity r1, int r2);

    void g(com.apple.android.music.mediaapi.repository.MediaApiResponse r1, com.apple.android.music.mediaapi.models.MediaEntity r2);

    android.view.View getRoot();

    int getSearchItemPos(com.apple.android.music.mediaapi.models.MediaEntity r1);

    java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> getSearchResultItems();

    androidx.lifecycle.C getViewLifecycleOwner();

    android.view.View h();

    android.view.View i();

    java.lang.Boolean isItemInSession(com.apple.android.music.mediaapi.models.MediaEntity r1);

    boolean isShowOfflineContentOnly();

    com.apple.android.music.collection.mediaapi.viewmodel.g j();

    void k(com.apple.android.music.mediaapi.models.MediaEntity r1);

    void l(com.apple.android.music.model.CoverArtworkRecipe r1);

    void m();

    void n(com.apple.android.music.mediaapi.repository.MediaApiResponse r1, com.apple.android.music.mediaapi.models.MediaEntity r2);

    void o(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.mediaapi.models.MediaEntity r2, int r3);

    void p(java.lang.String r1);
}
