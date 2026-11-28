package p079db;

import com.apple.android.music.storeapi.model.UserProfile;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UserProfile f56726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f56727b;

    public j(UserProfile userProfile, k kVar) {
        this.f56726a = userProfile;
        this.f56727b = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return l.c(this.f56726a, jVar.f56726a) && this.f56727b == jVar.f56727b;
    }

    public final int hashCode() {
        UserProfile userProfile = this.f56726a;
        int iHashCode = (userProfile == null ? 0 : userProfile.hashCode()) * 31;
        k kVar = this.f56727b;
        return iHashCode + (kVar != null ? kVar.hashCode() : 0);
    }

    public final String toString() {
        return "UserProfileRequestData(userProfile=" + this.f56726a + ", userProfileRequestType=" + this.f56727b + ")";
    }
}
