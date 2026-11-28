package p637f8;

import androidx.recyclerview.widget.C9444m;
import com.apple.android.music.common.C12174w0;
import com.apple.android.music.download.C12358d;
import com.apple.android.music.library.LibraryPrimaryViewModel;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.Artwork;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.SocialProfile;
import p524Z6.InterfaceC8239f;

/* JADX INFO: renamed from: f8.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18416b extends C9444m.b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8239f f59544a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8239f f59545b;

    /* JADX INFO: renamed from: c */
    public int f59546c = 0;

    /* JADX INFO: renamed from: d */
    public int f59547d;

    /* JADX INFO: renamed from: e */
    public boolean f59548e;

    public C18416b(InterfaceC8239f interfaceC8239f, InterfaceC8239f interfaceC8239f2) {
        this.f59544a = interfaceC8239f;
        this.f59545b = interfaceC8239f2;
        this.f59547d = interfaceC8239f != null ? interfaceC8239f.getItemCount() : 0;
    }

    @Override // androidx.recyclerview.widget.C9444m.b
    /* JADX INFO: renamed from: a */
    public final boolean mo8634a(int i10, int i11) {
        String str;
        if (i10 >= this.f59546c && i10 <= this.f59547d) {
            CollectionItemView itemAtIndex = this.f59544a.getItemAtIndex(i10);
            CollectionItemView itemAtIndex2 = this.f59545b.getItemAtIndex(i11);
            if (itemAtIndex == null && itemAtIndex2 == null) {
                this.f59548e = true;
                return false;
            }
            if (!((itemAtIndex == null) ^ (itemAtIndex2 == null))) {
                if ((itemAtIndex instanceof C12358d.a) && (itemAtIndex2 instanceof C12358d.a)) {
                    this.f59548e = true;
                    return false;
                }
                if ((itemAtIndex instanceof LibraryPrimaryViewModel.C12606e) && (itemAtIndex2 instanceof LibraryPrimaryViewModel.C12606e)) {
                    this.f59548e = true;
                    return false;
                }
                if ((itemAtIndex instanceof CommonHeaderCollectionItem) && (itemAtIndex2 instanceof CommonHeaderCollectionItem)) {
                    this.f59548e = true;
                    return false;
                }
                String title = itemAtIndex.getTitle();
                if (title != null && !title.equals(itemAtIndex2.getTitle())) {
                    this.f59548e = true;
                    return false;
                }
                String subTitle = itemAtIndex.getSubTitle();
                if (subTitle != null && !subTitle.equals(itemAtIndex2.getSubTitle())) {
                    this.f59548e = true;
                    return false;
                }
                if ((itemAtIndex instanceof PageModule) && (itemAtIndex2 instanceof PageModule)) {
                    PageModule pageModule = (PageModule) itemAtIndex;
                    PageModule pageModule2 = (PageModule) itemAtIndex2;
                    if (pageModule.getContentItems().size() != pageModule2.getContentItems().size()) {
                        this.f59548e = true;
                        return false;
                    }
                    if (!pageModule.equals(pageModule2)) {
                        this.f59548e = true;
                        return false;
                    }
                }
                String imageUrl = itemAtIndex.getImageUrl();
                if (imageUrl != null && !imageUrl.equals(itemAtIndex2.getImageUrl())) {
                    this.f59548e = true;
                    return false;
                }
                if (imageUrl == null && itemAtIndex2.getImageUrl() == null) {
                    String artworkToken = itemAtIndex.getArtworkToken();
                    String artworkToken2 = itemAtIndex2.getArtworkToken();
                    if (artworkToken != null && !artworkToken.equals(artworkToken2)) {
                        this.f59548e = true;
                        return false;
                    }
                    if (artworkToken2 != null && !artworkToken2.equals(artworkToken)) {
                        this.f59548e = true;
                        return false;
                    }
                }
                if (itemAtIndex2.isHiddenOnSocialProfile() != itemAtIndex.isHiddenOnSocialProfile()) {
                    this.f59548e = true;
                    return false;
                }
                if ((itemAtIndex instanceof SocialProfile) && (itemAtIndex2 instanceof SocialProfile)) {
                    Artwork artwork = ((SocialProfile) itemAtIndex).artwork;
                    Artwork artwork2 = ((SocialProfile) itemAtIndex2).artwork;
                    if (artwork != null && artwork2 != null) {
                        String str2 = artwork.url;
                        if (str2 != null && (str = artwork2.url) != null && !str2.equals(str)) {
                            this.f59548e = true;
                            return false;
                        }
                    } else if ((artwork == null && artwork2 != null) || (artwork != null && artwork2 == null)) {
                        this.f59548e = true;
                        return false;
                    }
                    boolean zEquals = itemAtIndex.equals(itemAtIndex2);
                    if (!this.f59548e && !zEquals) {
                        this.f59548e = true;
                    }
                    return zEquals;
                }
                if ((itemAtIndex instanceof AlbumCollectionItem) && (itemAtIndex2 instanceof AlbumCollectionItem) && ((AlbumCollectionItem) itemAtIndex).getRepresentativeItemPersistentID() != ((AlbumCollectionItem) itemAtIndex2).getRepresentativeItemPersistentID()) {
                    this.f59548e = true;
                    return false;
                }
                if ((itemAtIndex instanceof C12174w0) && (itemAtIndex2 instanceof C12174w0) && ((C12174w0) itemAtIndex).getItemCount() != ((C12174w0) itemAtIndex2).getItemCount()) {
                    this.f59548e = true;
                    return false;
                }
                if (itemAtIndex.isPlaying() != itemAtIndex2.isPlaying()) {
                    return false;
                }
                if (itemAtIndex.getLikeState() != itemAtIndex2.getLikeState()) {
                    this.f59548e = true;
                    return false;
                }
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.C9444m.b
    /* JADX INFO: renamed from: b */
    public final boolean mo8635b(int i10, int i11) {
        String title;
        String recoId;
        if (i10 >= this.f59546c && i10 <= this.f59547d) {
            CollectionItemView itemAtIndex = this.f59544a.getItemAtIndex(i10);
            CollectionItemView itemAtIndex2 = this.f59545b.getItemAtIndex(i11);
            if (itemAtIndex == null && itemAtIndex2 == null) {
                this.f59548e = true;
                return false;
            }
            if (itemAtIndex == null || itemAtIndex2 == null) {
                this.f59548e = true;
                return false;
            }
            String id2 = itemAtIndex.getId();
            if (id2 == null || id2.isEmpty() || id2.equals("0") || !id2.equals(itemAtIndex2.getId())) {
                long persistentId = itemAtIndex.getPersistentId();
                if ((persistentId == 0 || persistentId != itemAtIndex2.getPersistentId()) && ((!(itemAtIndex instanceof PageModule) || !(itemAtIndex2 instanceof PageModule) || (recoId = ((PageModule) itemAtIndex).getRecoId()) == null || recoId.isEmpty() || !recoId.equals(((PageModule) itemAtIndex2).getRecoId())) && (id2 != null || persistentId != 0 || (title = itemAtIndex.getTitle()) == null || !title.equals(itemAtIndex2.getTitle())))) {
                    this.f59548e = true;
                    return false;
                }
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.C9444m.b
    /* JADX INFO: renamed from: d */
    public final int mo8637d() {
        InterfaceC8239f interfaceC8239f = this.f59545b;
        if (interfaceC8239f == null) {
            return 0;
        }
        return interfaceC8239f.getItemCount();
    }

    @Override // androidx.recyclerview.widget.C9444m.b
    /* JADX INFO: renamed from: e */
    public final int mo8638e() {
        InterfaceC8239f interfaceC8239f = this.f59544a;
        if (interfaceC8239f == null) {
            return 0;
        }
        return interfaceC8239f.getItemCount();
    }
}
