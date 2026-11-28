package H8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends com.apple.android.music.model.BasePlaybackItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f6181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.String f6183e;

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
    public java.lang.String f6190y;

    public b(H8.a r8) {
            r7 = this;
            int r0 = r8.f6165d
            r7.<init>(r0)
            long r1 = r8.f6162a
            r7.f6179a = r1
            long r1 = r8.f6163b
            r7.f6180b = r1
            int r3 = r8.f6164c
            r7.f6181c = r3
            r7.f6182d = r0
            java.lang.String r0 = r8.f6166e
            r7.f6183e = r0
            long r3 = r8.f6167f
            r7.f6184f = r3
            long r5 = r8.f6168g
            r7.f6185g = r5
            long r5 = r8.f6169h
            r7.f6186h = r5
            int r0 = r8.f6172k
            r7.f6187j = r0
            int r0 = r8.l
            r7.f6188k = r0
            int r0 = r8.f6173m
            r7.l = r0
            int r0 = r8.f6174n
            r7.f6189x = r0
            java.lang.String r0 = r8.f6175o
            r7.setArtworkToken(r0)
            java.lang.String r0 = r8.f6170i
            r7.artistName = r0
            int r0 = r8.f6171j
            r7.trackNumber = r0
            r7.setCollectionPersistentId(r3)
            java.lang.String r0 = java.lang.String.valueOf(r1)
            r7.f45523id = r0
            boolean r0 = r8.f6176p
            r7.setExplicit(r0)
            java.lang.String r0 = r8.f6177q
            r7.setDownloadParams(r0)
            boolean r8 = r8.f6178r
            r7.setHasLyrics(r8)
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public final java.lang.String getArtistId() {
            r2 = this;
            long r0 = r2.f6186h
            java.lang.String r2 = java.lang.String.valueOf(r0)
            return r2
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public final int getContentType() {
            r0 = this;
            int r0 = r0.f6182d
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.PlaybackItem
    public final long getPersistentId() {
            r2 = this;
            long r0 = r2.f6179a
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final float getProgress() {
            r0 = this;
            int r0 = r0.f6188k
            float r0 = (float) r0
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.f6183e
            return r0
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public final boolean hasVideo() {
            r1 = this;
            r0 = 2
            int r1 = r1.f6182d
            if (r1 == r0) goto L10
            r0 = 30
            if (r1 == r0) goto L10
            r0 = 27
            if (r1 != r0) goto Le
            goto L10
        Le:
            r1 = 0
            return r1
        L10:
            r1 = 1
            return r1
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final boolean isDownloaded() {
            r1 = this;
            G8.A r0 = G8.A.DOWNLOADED
            int r0 = r0.a()
            int r1 = r1.f6187j
            if (r1 != r0) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public final boolean isDownloading() {
            r1 = this;
            G8.A r0 = G8.A.DOWNLOADING
            int r0 = r0.a()
            int r1 = r1.f6187j
            if (r1 != r0) goto Lc
            r1 = 1
            return r1
        Lc:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final boolean isInLibrary() {
            r0 = this;
            r0 = 1
            return r0
    }
}
