package M9;

import android.text.TextUtils;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.storeapi.model.UserProfile;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class t extends BaseCollectionItemView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public UserProfile f12369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f12370b;

    public final boolean equals(Object obj) {
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (Objects.equals(this.f12370b, tVar.f12370b) && Objects.equals(this.f12369a, tVar.f12369a)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getCaption() {
        if (TextUtils.isEmpty(this.f12370b)) {
            return null;
        }
        return this.f12370b;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getImageUrl() {
        UserProfile userProfile = this.f12369a;
        if (userProfile == null || userProfile.getProfileImage() == null) {
            return null;
        }
        return this.f12369a.getProfileImage().getUrl();
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getSubTitle() {
        UserProfile userProfile = this.f12369a;
        if (userProfile == null || userProfile.getHandle() == null || this.f12369a.getHandle().isEmpty()) {
            return "";
        }
        if (this.f12369a.getHandle().startsWith("@")) {
            return this.f12369a.getHandle();
        }
        return "@" + this.f12369a.getHandle();
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getTitle() {
        UserProfile userProfile = this.f12369a;
        if (userProfile != null) {
            return userProfile.getName();
        }
        return null;
    }

    public final int hashCode() {
        return Objects.hash(this.f12370b, this.f12369a);
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final boolean isAvailable() {
        return this.f12369a != null;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView
    public final void setCaption(String str) {
        this.f12370b = str;
        notifyPropertyChanged(68);
    }
}
