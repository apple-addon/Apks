package p297o7;

import android.view.View;
import androidx.lifecycle.C;
import com.apple.android.music.collection.mediaapi.viewmodel.g;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.CoverArtworkRecipe;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface A {
    void a(MediaEntity mediaEntity, MediaEntity mediaEntity2, int i10);

    void b();

    void c(MediaEntity mediaEntity);

    Boolean d(Album album);

    void e(MediaEntity mediaEntity);

    void f(MediaEntity mediaEntity, int i10);

    void g(MediaApiResponse mediaApiResponse, MediaEntity mediaEntity);

    View getRoot();

    int getSearchItemPos(MediaEntity mediaEntity);

    List<MediaEntity> getSearchResultItems();

    C getViewLifecycleOwner();

    View h();

    View i();

    Boolean isItemInSession(MediaEntity mediaEntity);

    boolean isShowOfflineContentOnly();

    g j();

    void k(MediaEntity mediaEntity);

    void l(CoverArtworkRecipe coverArtworkRecipe);

    void m();

    void n(MediaApiResponse mediaApiResponse, MediaEntity mediaEntity);

    void o(MediaEntity mediaEntity, MediaEntity mediaEntity2, int i10);

    void p(String str);
}
