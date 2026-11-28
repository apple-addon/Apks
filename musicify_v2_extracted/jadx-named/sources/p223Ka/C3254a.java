package p223Ka;

import android.content.Context;
import android.text.format.Formatter;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.R;
import com.apple.android.music.common.C12174w0;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.ArtistCollectionItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import com.apple.android.music.model.Movie;
import com.apple.android.music.model.MusicVideo;
import com.apple.android.music.model.Song;
import com.apple.android.music.model.TvEpisode;

/* JADX INFO: renamed from: Ka.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class C3254a extends C12174w0 {

    /* JADX INFO: renamed from: c */
    public Context f10861c;

    /* JADX INFO: renamed from: d */
    public AbstractC10525l f10862d;

    /* JADX INFO: renamed from: e */
    public int f10863e;

    /* JADX INFO: renamed from: f */
    public CommonHeaderCollectionItem f10864f;

    /* JADX INFO: renamed from: g */
    public boolean f10865g;

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final CollectionItemView getItemAtIndex(int i10) {
        AbstractC10525l abstractC10525l = this.f10862d;
        if (abstractC10525l == null || this.f10863e <= 0) {
            return null;
        }
        if (i10 == 0) {
            return this.f10864f;
        }
        CollectionItemView itemAtIndex = abstractC10525l.getItemAtIndex(i10 - 1);
        long fileSize = (itemAtIndex.getFileSize() / 1000) * 1024;
        Context context = this.f10861c;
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

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final int getItemCount() {
        int i10;
        AbstractC10525l abstractC10525l = this.f10862d;
        if (abstractC10525l == null || abstractC10525l.m15162h() || (i10 = this.f10863e) <= 0) {
            return 0;
        }
        return i10 + 1;
    }

    @Override // com.apple.android.music.common.C12174w0
    public final boolean isEnabled() {
        return this.f43897b && !this.f10862d.m15162h() && this.f10863e > 0;
    }

    /* JADX INFO: renamed from: n */
    public final void m5110n(AbstractC10525l abstractC10525l) {
        this.f10862d = abstractC10525l;
        if (abstractC10525l == null || abstractC10525l.m15162h()) {
            this.f43897b = false;
            return;
        }
        this.f10865g = true;
        int itemCount = this.f10862d.getItemCount();
        this.f10863e = itemCount;
        if (itemCount != 0) {
            this.f43897b = true;
        } else {
            this.f10862d.release();
            this.f43897b = false;
        }
    }

    @Override // com.apple.android.music.common.C12174w0
    public final void release() {
        AbstractC10525l abstractC10525l = this.f10862d;
        if (abstractC10525l != null) {
            abstractC10525l.release();
        }
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final void setTitle(String str) {
        this.f10864f = new CommonHeaderCollectionItem(str);
    }
}
