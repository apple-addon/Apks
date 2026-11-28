package p602db;

import com.apple.android.music.storeapi.model.UserProfile;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: db.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C18084j {

    /* JADX INFO: renamed from: a */
    public final UserProfile f58232a;

    /* JADX INFO: renamed from: b */
    public final EnumC18085k f58233b;

    public C18084j(UserProfile userProfile, EnumC18085k enumC18085k) {
        this.f58232a = userProfile;
        this.f58233b = enumC18085k;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18084j)) {
            return false;
        }
        C18084j c18084j = (C18084j) obj;
        return C19981l.m26521c(this.f58232a, c18084j.f58232a) && this.f58233b == c18084j.f58233b;
    }

    public final int hashCode() {
        UserProfile userProfile = this.f58232a;
        int iHashCode = (userProfile == null ? 0 : userProfile.hashCode()) * 31;
        EnumC18085k enumC18085k = this.f58233b;
        return iHashCode + (enumC18085k != null ? enumC18085k.hashCode() : 0);
    }

    public final String toString() {
        return "UserProfileRequestData(userProfile=" + this.f58232a + ", userProfileRequestType=" + this.f58233b + ")";
    }
}
