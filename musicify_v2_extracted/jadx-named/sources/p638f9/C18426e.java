package p638f9;

import com.apple.android.music.model.CommonHeaderCollectionItem;

/* JADX INFO: renamed from: f9.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18426e extends CommonHeaderCollectionItem {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18427f f59586a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18426e(C18427f c18427f, String str) {
        super(str);
        this.f59586a = c18427f;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.ContentTypeAware
    public final int getContentType() {
        return 39;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getId() {
        return this.f59586a.f59589d0;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView, com.apple.android.music.model.PlaybackItem
    public final long getPersistentId() {
        return this.f59586a.f59588c0;
    }

    @Override // com.apple.android.music.model.CommonHeaderCollectionItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getSubTitle() {
        return this.artistName;
    }
}
