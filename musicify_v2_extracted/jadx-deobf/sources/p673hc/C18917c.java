package p673hc;

import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.model.ArtistCollectionItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.MusicVideo;
import java.util.BitSet;

/* JADX INFO: renamed from: hc.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C18917c extends C11931r {

    /* JADX INFO: renamed from: T */
    public BitSet f60752T;

    @Override // com.apple.android.music.common.C11931r, p747l7.InterfaceC20132b
    /* JADX INFO: renamed from: m */
    public final boolean mo2730m(int i10) {
        return this.f60752T.get(i10);
    }

    @Override // com.apple.android.music.common.C11931r, com.apple.android.music.common.InterfaceC11571R0
    /* JADX INFO: renamed from: z */
    public final void mo2737z(int i10, View view, CollectionItemView collectionItemView) {
        if (view.getId() != R.id.header_page_d_title2_textview || collectionItemView.getContentType() != 2) {
            m16077a0(collectionItemView, view, 0, null);
            return;
        }
        MusicVideo musicVideo = (MusicVideo) collectionItemView;
        ArtistCollectionItem artistCollectionItem = new ArtistCollectionItem();
        artistCollectionItem.setId(musicVideo.getArtistId());
        artistCollectionItem.setPersistentId(musicVideo.getArtistPersistentId());
        artistCollectionItem.setUrl(musicVideo.getArtistUrl());
        artistCollectionItem.setTitle(musicVideo.getArtistName());
        mo2737z(0, view, artistCollectionItem);
    }
}
