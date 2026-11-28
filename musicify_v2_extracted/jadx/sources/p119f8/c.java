package p119f8;

import androidx.recyclerview.widget.m;
import com.apple.android.music.common.w0;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.SocialProfile;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends m.e<CollectionItemView> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f58006a = new c();

    /* JADX WARN: Code duplicated, block: B:43:0x006f  */
    /* JADX WARN: Code duplicated, block: B:46:0x007a  */
    public static boolean d(CollectionItemView collectionItemView, CollectionItemView collectionItemView2) {
        String subTitle;
        String imageUrl;
        if (collectionItemView != null || collectionItemView2 != null) {
            if (!((collectionItemView == null) ^ (collectionItemView2 == null))) {
                String title = collectionItemView.getTitle();
                if ((title == null || title.equals(collectionItemView2.getTitle())) && (((subTitle = collectionItemView.getSubTitle()) == null || subTitle.equals(collectionItemView2.getSubTitle())) && ((imageUrl = collectionItemView.getImageUrl()) == null || imageUrl.equals(collectionItemView2.getImageUrl())))) {
                    if (imageUrl == null && collectionItemView2.getImageUrl() == null) {
                        String artworkToken = collectionItemView.getArtworkToken();
                        String artworkToken2 = collectionItemView2.getArtworkToken();
                        if ((artworkToken == null || artworkToken.equals(artworkToken2)) && (artworkToken2 == null || artworkToken2.equals(artworkToken))) {
                            if (collectionItemView2.isHiddenOnSocialProfile() == collectionItemView.isHiddenOnSocialProfile()) {
                                if (!(collectionItemView instanceof SocialProfile)) {
                                }
                                if (collectionItemView instanceof AlbumCollectionItem) {
                                }
                            }
                        }
                    } else if (collectionItemView2.isHiddenOnSocialProfile() == collectionItemView.isHiddenOnSocialProfile()) {
                        if (!(collectionItemView instanceof SocialProfile) && (collectionItemView2 instanceof SocialProfile)) {
                            return collectionItemView.equals(collectionItemView2);
                        }
                        if (((collectionItemView instanceof AlbumCollectionItem) || !(collectionItemView2 instanceof AlbumCollectionItem) || ((AlbumCollectionItem) collectionItemView).getRepresentativeItemPersistentID() == ((AlbumCollectionItem) collectionItemView2).getRepresentativeItemPersistentID()) && ((!(collectionItemView instanceof w0) || !(collectionItemView2 instanceof w0) || ((w0) collectionItemView).getItemCount() == ((w0) collectionItemView2).getItemCount()) && collectionItemView.getLikeState() == collectionItemView2.getLikeState())) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static boolean e(CollectionItemView collectionItemView, CollectionItemView collectionItemView2) {
        String title;
        String recoId;
        if ((collectionItemView == null && collectionItemView2 == null) || collectionItemView == null || collectionItemView2 == null) {
            return false;
        }
        String id2 = collectionItemView.getId();
        if (id2 != null && !id2.isEmpty() && !id2.equals("0") && id2.equals(collectionItemView2.getId())) {
            return true;
        }
        long persistentId = collectionItemView.getPersistentId();
        if (persistentId != 0 && persistentId == collectionItemView2.getPersistentId()) {
            return true;
        }
        if ((collectionItemView instanceof PageModule) && (collectionItemView2 instanceof PageModule) && (recoId = ((PageModule) collectionItemView).getRecoId()) != null && !recoId.isEmpty() && recoId.equals(((PageModule) collectionItemView2).getRecoId())) {
            return true;
        }
        return id2 == null && persistentId == 0 && (title = collectionItemView.getTitle()) != null && title.equals(collectionItemView2.getTitle());
    }

    @Override // androidx.recyclerview.widget.m.e
    public final /* bridge */ /* synthetic */ boolean a(CollectionItemView collectionItemView, CollectionItemView collectionItemView2) {
        return d(collectionItemView, collectionItemView2);
    }

    @Override // androidx.recyclerview.widget.m.e
    public final /* bridge */ /* synthetic */ boolean b(CollectionItemView collectionItemView, CollectionItemView collectionItemView2) {
        return e(collectionItemView, collectionItemView2);
    }
}
