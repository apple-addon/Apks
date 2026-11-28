package p993z9;

import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.model.BaseContentItem;
import p871s9.InterfaceC23131b;

/* JADX INFO: renamed from: z9.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25769g extends BaseContentItem {
    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getLabel() {
        InterfaceC23131b mediaApiResourceProvider = MediaApiRepositoryHolder.INSTANCE.getMediaApiResourceProvider();
        if (mediaApiResourceProvider != null) {
            return mediaApiResourceProvider.mo27144d();
        }
        return null;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getSubTitle() {
        InterfaceC23131b mediaApiResourceProvider = MediaApiRepositoryHolder.INSTANCE.getMediaApiResourceProvider();
        if (mediaApiResourceProvider != null) {
            return mediaApiResourceProvider.mo27142b();
        }
        return null;
    }

    @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getTitle() {
        InterfaceC23131b mediaApiResourceProvider = MediaApiRepositoryHolder.INSTANCE.getMediaApiResourceProvider();
        if (mediaApiResourceProvider != null) {
            return mediaApiResourceProvider.mo27141a();
        }
        return null;
    }
}
