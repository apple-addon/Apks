package p120f9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends com.apple.android.music.model.CommonHeaderCollectionItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p120f9.f f58042a;

    public e(p120f9.f r1, java.lang.String r2) {
            r0 = this;
            r0.f58042a = r1
            r0.<init>(r2)
            return
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public final int getContentType() {
            r0 = this;
            r0 = 39
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final java.lang.String getId() {
            r0 = this;
            f9.f r0 = r0.f58042a
            java.lang.String r0 = r0.f58045d0
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.PlaybackItem
    public final long getPersistentId() {
            r2 = this;
            f9.f r2 = r2.f58042a
            long r0 = r2.f58044c0
            return r0
    }

    @Override // com.apple.android.music.model.CommonHeaderCollectionItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final java.lang.String getSubTitle() {
            r0 = this;
            java.lang.String r0 = r0.artistName
            return r0
    }
}
