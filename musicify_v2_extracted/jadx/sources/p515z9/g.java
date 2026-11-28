package p515z9;

import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.model.BaseContentItem;
import p380s9.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends BaseContentItem {
    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getLabel() {
        b mediaApiResourceProvider = MediaApiRepositoryHolder.INSTANCE.getMediaApiResourceProvider();
        if (mediaApiResourceProvider != null) {
            return mediaApiResourceProvider.d();
        }
        return null;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getSubTitle() {
        b mediaApiResourceProvider = MediaApiRepositoryHolder.INSTANCE.getMediaApiResourceProvider();
        if (mediaApiResourceProvider != null) {
            return mediaApiResourceProvider.b();
        }
        return null;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getTitle() {
        b mediaApiResourceProvider = MediaApiRepositoryHolder.INSTANCE.getMediaApiResourceProvider();
        if (mediaApiResourceProvider != null) {
            return mediaApiResourceProvider.a();
        }
        return null;
    }
}
