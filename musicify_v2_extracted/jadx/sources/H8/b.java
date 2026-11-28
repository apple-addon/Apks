package H8;

import G8.A;
import com.apple.android.music.model.BasePlaybackItem;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends BasePlaybackItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f6183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f6184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f6185g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f6186h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f6187j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f6188k;
    public final int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f6189x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f6190y;

    /* JADX WARN: Illegal instructions before constructor call */
    public b(a aVar) {
        int i10 = aVar.f6165d;
        super(i10);
        this.f6179a = aVar.f6162a;
        long j10 = aVar.f6163b;
        this.f6180b = j10;
        this.f6181c = aVar.f6164c;
        this.f6182d = i10;
        this.f6183e = aVar.f6166e;
        long j11 = aVar.f6167f;
        this.f6184f = j11;
        this.f6185g = aVar.f6168g;
        this.f6186h = aVar.f6169h;
        this.f6187j = aVar.f6172k;
        this.f6188k = aVar.l;
        this.l = aVar.f6173m;
        this.f6189x = aVar.f6174n;
        setArtworkToken(aVar.f6175o);
        this.artistName = aVar.f6170i;
        this.trackNumber = aVar.f6171j;
        setCollectionPersistentId(j11);
        this.f45523id = String.valueOf(j10);
        setExplicit(aVar.f6176p);
        setDownloadParams(aVar.f6177q);
        setHasLyrics(aVar.f6178r);
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public final String getArtistId() {
        return String.valueOf(this.f6186h);
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public final int getContentType() {
        return this.f6182d;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.PlaybackItem
    public final long getPersistentId() {
        return this.f6179a;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final float getProgress() {
        return this.f6188k;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getTitle() {
        return this.f6183e;
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public final boolean hasVideo() {
        int i10 = this.f6182d;
        return i10 == 2 || i10 == 30 || i10 == 27;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final boolean isDownloaded() {
        return this.f6187j == A.DOWNLOADED.a();
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public final boolean isDownloading() {
        return this.f6187j == A.DOWNLOADING.a();
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final boolean isInLibrary() {
        return true;
    }
}
