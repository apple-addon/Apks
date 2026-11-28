package p262M9;

import android.text.TextUtils;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.storeapi.model.UserProfile;
import java.util.Objects;

/* JADX INFO: renamed from: M9.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3675t extends BaseCollectionItemView {

    /* JADX INFO: renamed from: a */
    public UserProfile f12521a;

    /* JADX INFO: renamed from: b */
    public String f12522b;

    public final boolean equals(Object obj) {
        if (obj instanceof C3675t) {
            C3675t c3675t = (C3675t) obj;
            if (Objects.equals(this.f12522b, c3675t.f12522b) && Objects.equals(this.f12521a, c3675t.f12521a)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getCaption() {
        if (TextUtils.isEmpty(this.f12522b)) {
            return null;
        }
        return this.f12522b;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getImageUrl() {
        UserProfile userProfile = this.f12521a;
        if (userProfile == null || userProfile.getProfileImage() == null) {
            return null;
        }
        return this.f12521a.getProfileImage().getUrl();
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getSubTitle() {
        UserProfile userProfile = this.f12521a;
        if (userProfile == null || userProfile.getHandle() == null || this.f12521a.getHandle().isEmpty()) {
            return "";
        }
        if (this.f12521a.getHandle().startsWith("@")) {
            return this.f12521a.getHandle();
        }
        return "@" + this.f12521a.getHandle();
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getTitle() {
        UserProfile userProfile = this.f12521a;
        if (userProfile != null) {
            return userProfile.getName();
        }
        return null;
    }

    public final int hashCode() {
        return Objects.hash(this.f12522b, this.f12521a);
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final boolean isAvailable() {
        return this.f12521a != null;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView
    public final void setCaption(String str) {
        this.f12522b = str;
        notifyPropertyChanged(68);
    }
}
