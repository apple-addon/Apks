package p119f8;

import Z6.f;
import androidx.recyclerview.widget.m;
import com.apple.android.music.common.w0;
import com.apple.android.music.download.d;
import com.apple.android.music.library.LibraryPrimaryViewModel;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.Artwork;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.SocialProfile;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends m.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f58001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f58002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f58003c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f58004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f58005e;

    public b(f fVar, f fVar2) {
        this.f58001a = fVar;
        this.f58002b = fVar2;
        this.f58004d = fVar != null ? fVar.getItemCount() : 0;
    }

    @Override // androidx.recyclerview.widget.m.b
    public final boolean a(int i10, int i11) {
        String str;
        if (i10 >= this.f58003c && i10 <= this.f58004d) {
            CollectionItemView itemAtIndex = this.f58001a.getItemAtIndex(i10);
            CollectionItemView itemAtIndex2 = this.f58002b.getItemAtIndex(i11);
            if (itemAtIndex == null && itemAtIndex2 == null) {
                this.f58005e = true;
                return false;
            }
            if (!((itemAtIndex == null) ^ (itemAtIndex2 == null))) {
                if ((itemAtIndex instanceof d.a) && (itemAtIndex2 instanceof d.a)) {
                    this.f58005e = true;
                    return false;
                }
                if ((itemAtIndex instanceof LibraryPrimaryViewModel.e) && (itemAtIndex2 instanceof LibraryPrimaryViewModel.e)) {
                    this.f58005e = true;
                    return false;
                }
                if ((itemAtIndex instanceof CommonHeaderCollectionItem) && (itemAtIndex2 instanceof CommonHeaderCollectionItem)) {
                    this.f58005e = true;
                    return false;
                }
                String title = itemAtIndex.getTitle();
                if (title != null && !title.equals(itemAtIndex2.getTitle())) {
                    this.f58005e = true;
                    return false;
                }
                String subTitle = itemAtIndex.getSubTitle();
                if (subTitle != null && !subTitle.equals(itemAtIndex2.getSubTitle())) {
                    this.f58005e = true;
                    return false;
                }
                if ((itemAtIndex instanceof PageModule) && (itemAtIndex2 instanceof PageModule)) {
                    PageModule pageModule = (PageModule) itemAtIndex;
                    PageModule pageModule2 = (PageModule) itemAtIndex2;
                    if (pageModule.getContentItems().size() != pageModule2.getContentItems().size()) {
                        this.f58005e = true;
                        return false;
                    }
                    if (!pageModule.equals(pageModule2)) {
                        this.f58005e = true;
                        return false;
                    }
                }
                String imageUrl = itemAtIndex.getImageUrl();
                if (imageUrl != null && !imageUrl.equals(itemAtIndex2.getImageUrl())) {
                    this.f58005e = true;
                    return false;
                }
                if (imageUrl == null && itemAtIndex2.getImageUrl() == null) {
                    String artworkToken = itemAtIndex.getArtworkToken();
                    String artworkToken2 = itemAtIndex2.getArtworkToken();
                    if (artworkToken != null && !artworkToken.equals(artworkToken2)) {
                        this.f58005e = true;
                        return false;
                    }
                    if (artworkToken2 != null && !artworkToken2.equals(artworkToken)) {
                        this.f58005e = true;
                        return false;
                    }
                }
                if (itemAtIndex2.isHiddenOnSocialProfile() != itemAtIndex.isHiddenOnSocialProfile()) {
                    this.f58005e = true;
                    return false;
                }
                if ((itemAtIndex instanceof SocialProfile) && (itemAtIndex2 instanceof SocialProfile)) {
                    Artwork artwork = ((SocialProfile) itemAtIndex).artwork;
                    Artwork artwork2 = ((SocialProfile) itemAtIndex2).artwork;
                    if (artwork != null && artwork2 != null) {
                        String str2 = artwork.url;
                        if (str2 != null && (str = artwork2.url) != null && !str2.equals(str)) {
                            this.f58005e = true;
                            return false;
                        }
                    } else if ((artwork == null && artwork2 != null) || (artwork != null && artwork2 == null)) {
                        this.f58005e = true;
                        return false;
                    }
                    boolean zEquals = itemAtIndex.equals(itemAtIndex2);
                    if (!this.f58005e && !zEquals) {
                        this.f58005e = true;
                    }
                    return zEquals;
                }
                if ((itemAtIndex instanceof AlbumCollectionItem) && (itemAtIndex2 instanceof AlbumCollectionItem) && ((AlbumCollectionItem) itemAtIndex).getRepresentativeItemPersistentID() != ((AlbumCollectionItem) itemAtIndex2).getRepresentativeItemPersistentID()) {
                    this.f58005e = true;
                    return false;
                }
                if ((itemAtIndex instanceof w0) && (itemAtIndex2 instanceof w0) && ((w0) itemAtIndex).getItemCount() != ((w0) itemAtIndex2).getItemCount()) {
                    this.f58005e = true;
                    return false;
                }
                if (itemAtIndex.isPlaying() != itemAtIndex2.isPlaying()) {
                    return false;
                }
                if (itemAtIndex.getLikeState() != itemAtIndex2.getLikeState()) {
                    this.f58005e = true;
                    return false;
                }
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.m.b
    public final boolean b(int i10, int i11) {
        String title;
        String recoId;
        if (i10 >= this.f58003c && i10 <= this.f58004d) {
            CollectionItemView itemAtIndex = this.f58001a.getItemAtIndex(i10);
            CollectionItemView itemAtIndex2 = this.f58002b.getItemAtIndex(i11);
            if (itemAtIndex == null && itemAtIndex2 == null) {
                this.f58005e = true;
                return false;
            }
            if (itemAtIndex == null || itemAtIndex2 == null) {
                this.f58005e = true;
                return false;
            }
            String id2 = itemAtIndex.getId();
            if (id2 == null || id2.isEmpty() || id2.equals("0") || !id2.equals(itemAtIndex2.getId())) {
                long persistentId = itemAtIndex.getPersistentId();
                if ((persistentId == 0 || persistentId != itemAtIndex2.getPersistentId()) && ((!(itemAtIndex instanceof PageModule) || !(itemAtIndex2 instanceof PageModule) || (recoId = ((PageModule) itemAtIndex).getRecoId()) == null || recoId.isEmpty() || !recoId.equals(((PageModule) itemAtIndex2).getRecoId())) && (id2 != null || persistentId != 0 || (title = itemAtIndex.getTitle()) == null || !title.equals(itemAtIndex2.getTitle())))) {
                    this.f58005e = true;
                    return false;
                }
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.m.b
    public final int d() {
        f fVar = this.f58002b;
        if (fVar == null) {
            return 0;
        }
        return fVar.getItemCount();
    }

    @Override // androidx.recyclerview.widget.m.b
    public final int e() {
        f fVar = this.f58001a;
        if (fVar == null) {
            return 0;
        }
        return fVar.getItemCount();
    }
}
