package Ka;

import android.content.Context;
import android.text.format.Formatter;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.R;
import com.apple.android.music.common.w0;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.ArtistCollectionItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import com.apple.android.music.model.Movie;
import com.apple.android.music.model.MusicVideo;
import com.apple.android.music.model.Song;
import com.apple.android.music.model.TvEpisode;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class a extends w0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f10739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l f10740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CommonHeaderCollectionItem f10742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10743g;

    @Override // com.apple.android.music.common.w0, Z6.f
    public final CollectionItemView getItemAtIndex(int i10) {
        l lVar = this.f10740d;
        if (lVar == null || this.f10741e <= 0) {
            return null;
        }
        if (i10 == 0) {
            return this.f10742f;
        }
        CollectionItemView itemAtIndex = lVar.getItemAtIndex(i10 - 1);
        long fileSize = (itemAtIndex.getFileSize() / 1000) * 1024;
        Context context = this.f10739c;
        String fileSize2 = Formatter.formatFileSize(context, fileSize);
        if (itemAtIndex.getContentType() == 6 && (itemAtIndex instanceof ArtistCollectionItem)) {
            ArtistCollectionItem artistCollectionItem = (ArtistCollectionItem) itemAtIndex;
            itemAtIndex.setSubTitle(context.getResources().getQuantityString(R.plurals.song_number, artistCollectionItem.getItemCount(), Integer.valueOf(artistCollectionItem.getItemCount())));
            artistCollectionItem.setSecondarySubTitle(fileSize2);
            return itemAtIndex;
        }
        if ((itemAtIndex.getContentType() == 27) && (itemAtIndex instanceof TvEpisode)) {
            ((TvEpisode) itemAtIndex).setSecondarySubTitle(fileSize2);
            return itemAtIndex;
        }
        if (itemAtIndex.getContentType() == 30 && (itemAtIndex instanceof Movie)) {
            ((Movie) itemAtIndex).setSecondarySubTitle(fileSize2);
            return itemAtIndex;
        }
        if (itemAtIndex.getContentType() == 2) {
            ((MusicVideo) itemAtIndex).setSecondarySubTitle(fileSize2);
            return itemAtIndex;
        }
        if (itemAtIndex.getContentType() == 3 || itemAtIndex.getContentType() == 5) {
            AlbumCollectionItem albumCollectionItem = (AlbumCollectionItem) itemAtIndex;
            itemAtIndex.setSubTitle(context.getResources().getQuantityString(R.plurals.song_number, albumCollectionItem.getDownloadedItemCount(), Integer.valueOf(albumCollectionItem.getDownloadedItemCount())));
            albumCollectionItem.setSecondarySubTitle(fileSize2);
            return itemAtIndex;
        }
        if (itemAtIndex.getContentType() == 1 && (itemAtIndex instanceof Song)) {
            ((Song) itemAtIndex).setSecondarySubTitle(fileSize2);
            itemAtIndex.setSubTitle(null);
        }
        return itemAtIndex;
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final int getItemCount() {
        int i10;
        l lVar = this.f10740d;
        if (lVar == null || lVar.h() || (i10 = this.f10741e) <= 0) {
            return 0;
        }
        return i10 + 1;
    }

    @Override // com.apple.android.music.common.w0
    public final boolean isEnabled() {
        return this.f42691b && !this.f10740d.h() && this.f10741e > 0;
    }

    public final void n(l lVar) {
        this.f10740d = lVar;
        if (lVar == null || lVar.h()) {
            this.f42691b = false;
            return;
        }
        this.f10743g = true;
        int itemCount = this.f10740d.getItemCount();
        this.f10741e = itemCount;
        if (itemCount != 0) {
            this.f42691b = true;
        } else {
            this.f10740d.release();
            this.f42691b = false;
        }
    }

    @Override // com.apple.android.music.common.w0
    public final void release() {
        l lVar = this.f10740d;
        if (lVar != null) {
            lVar.release();
        }
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final void setTitle(String str) {
        this.f10742f = new CommonHeaderCollectionItem(str);
    }
}
