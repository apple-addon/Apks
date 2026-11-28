package p515z9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends com.apple.android.music.model.BaseContentItem {
    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final java.lang.String getLabel() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            s9.b r0 = r0.getMediaApiResourceProvider()
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.d()
            return r0
        Ld:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final java.lang.String getSubTitle() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            s9.b r0 = r0.getMediaApiResourceProvider()
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.b()
            return r0
        Ld:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final java.lang.String getTitle() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            s9.b r0 = r0.getMediaApiResourceProvider()
            if (r0 == 0) goto Ld
            java.lang.String r0 = r0.a()
            return r0
        Ld:
            r0 = 0
            return r0
    }
}
