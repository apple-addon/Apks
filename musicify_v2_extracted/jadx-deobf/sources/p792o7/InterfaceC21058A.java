package p792o7;

import android.view.View;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.collection.mediaapi.viewmodel.InterfaceC11153g;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.CoverArtworkRecipe;
import java.util.List;

/* JADX INFO: renamed from: o7.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC21058A {
    /* JADX INFO: renamed from: a */
    void mo27811a(MediaEntity mediaEntity, MediaEntity mediaEntity2, int i10);

    /* JADX INFO: renamed from: b */
    void mo27812b();

    /* JADX INFO: renamed from: c */
    void mo27813c(MediaEntity mediaEntity);

    /* JADX INFO: renamed from: d */
    Boolean mo27814d(Album album);

    /* JADX INFO: renamed from: e */
    void mo15453e(MediaEntity mediaEntity);

    /* JADX INFO: renamed from: f */
    void mo27815f(MediaEntity mediaEntity, int i10);

    /* JADX INFO: renamed from: g */
    void mo27816g(MediaApiResponse mediaApiResponse, MediaEntity mediaEntity);

    View getRoot();

    int getSearchItemPos(MediaEntity mediaEntity);

    List<MediaEntity> getSearchResultItems();

    InterfaceC9131C getViewLifecycleOwner();

    /* JADX INFO: renamed from: h */
    View mo27817h();

    /* JADX INFO: renamed from: i */
    View mo27818i();

    Boolean isItemInSession(MediaEntity mediaEntity);

    boolean isShowOfflineContentOnly();

    /* JADX INFO: renamed from: j */
    InterfaceC11153g mo27819j();

    /* JADX INFO: renamed from: k */
    void mo27820k(MediaEntity mediaEntity);

    /* JADX INFO: renamed from: l */
    void mo27821l(CoverArtworkRecipe coverArtworkRecipe);

    /* JADX INFO: renamed from: m */
    void mo15454m();

    /* JADX INFO: renamed from: n */
    void mo27822n(MediaApiResponse mediaApiResponse, MediaEntity mediaEntity);

    /* JADX INFO: renamed from: o */
    void mo27823o(MediaEntity mediaEntity, MediaEntity mediaEntity2, int i10);

    /* JADX INFO: renamed from: p */
    void mo27824p(String str);
}
