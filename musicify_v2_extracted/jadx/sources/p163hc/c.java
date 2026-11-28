package p163hc;

import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.r;
import com.apple.android.music.model.ArtistCollectionItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.MusicVideo;
import java.util.BitSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends r {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public BitSet f59192T;

    @Override // com.apple.android.music.common.r, p239l7.b
    public final boolean m(int i10) {
        return this.f59192T.get(i10);
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void z(int i10, View view, CollectionItemView collectionItemView) {
        if (view.getId() != R.id.header_page_d_title2_textview || collectionItemView.getContentType() != 2) {
            a0(collectionItemView, view, 0, null);
            return;
        }
        MusicVideo musicVideo = (MusicVideo) collectionItemView;
        ArtistCollectionItem artistCollectionItem = new ArtistCollectionItem();
        artistCollectionItem.setId(musicVideo.getArtistId());
        artistCollectionItem.setPersistentId(musicVideo.getArtistPersistentId());
        artistCollectionItem.setUrl(musicVideo.getArtistUrl());
        artistCollectionItem.setTitle(musicVideo.getArtistName());
        z(0, view, artistCollectionItem);
    }
}
