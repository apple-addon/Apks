package p159H8;

import com.apple.android.music.model.BasePlaybackItem;
import p138G8.EnumC1579A;

/* JADX INFO: renamed from: H8.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1909b extends BasePlaybackItem {

    /* JADX INFO: renamed from: a */
    public final long f6232a;

    /* JADX INFO: renamed from: b */
    public final long f6233b;

    /* JADX INFO: renamed from: c */
    public final int f6234c;

    /* JADX INFO: renamed from: d */
    public final int f6235d;

    /* JADX INFO: renamed from: e */
    public final String f6236e;

    /* JADX INFO: renamed from: f */
    public final long f6237f;

    /* JADX INFO: renamed from: g */
    public final long f6238g;

    /* JADX INFO: renamed from: h */
    public final long f6239h;

    /* JADX INFO: renamed from: j */
    public final int f6240j;

    /* JADX INFO: renamed from: k */
    public final int f6241k;

    /* JADX INFO: renamed from: l */
    public final int f6242l;

    /* JADX INFO: renamed from: x */
    public int f6243x;

    /* JADX INFO: renamed from: y */
    public String f6244y;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1909b(C1908a c1908a) {
        int i10 = c1908a.f6217d;
        super(i10);
        this.f6232a = c1908a.f6214a;
        long j10 = c1908a.f6215b;
        this.f6233b = j10;
        this.f6234c = c1908a.f6216c;
        this.f6235d = i10;
        this.f6236e = c1908a.f6218e;
        long j11 = c1908a.f6219f;
        this.f6237f = j11;
        this.f6238g = c1908a.f6220g;
        this.f6239h = c1908a.f6221h;
        this.f6240j = c1908a.f6224k;
        this.f6241k = c1908a.f6225l;
        this.f6242l = c1908a.f6226m;
        this.f6243x = c1908a.f6227n;
        setArtworkToken(c1908a.f6228o);
        this.artistName = c1908a.f6222i;
        this.trackNumber = c1908a.f6223j;
        setCollectionPersistentId(j11);
        this.f46767id = String.valueOf(j10);
        setExplicit(c1908a.f6229p);
        setDownloadParams(c1908a.f6230q);
        setHasLyrics(c1908a.f6231r);
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public final String getArtistId() {
        return String.valueOf(this.f6239h);
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public final int getContentType() {
        return this.f6235d;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.PlaybackItem
    public final long getPersistentId() {
        return this.f6232a;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final float getProgress() {
        return this.f6241k;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getTitle() {
        return this.f6236e;
    }

    @Override // com.apple.android.music.model.BasePlaybackItem, com.apple.android.music.model.PlaybackItem
    public final boolean hasVideo() {
        int i10 = this.f6235d;
        return i10 == 2 || i10 == 30 || i10 == 27;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final boolean isDownloaded() {
        return this.f6240j == EnumC1579A.DOWNLOADED.m2674a();
    }

    @Override // com.apple.android.music.model.BaseContentItem
    public final boolean isDownloading() {
        return this.f6240j == EnumC1579A.DOWNLOADING.m2674a();
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final boolean isInLibrary() {
        return true;
    }
}
