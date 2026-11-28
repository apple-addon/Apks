package com.apple.android.music.storeapi.model;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/UserProfileStatus;", "", "profile", "Lcom/apple/android/music/storeapi/model/UserProfile;", "<init>", "(Lcom/apple/android/music/storeapi/model/UserProfile;)V", "getProfile", "()Lcom/apple/android/music/storeapi/model/UserProfile;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class UserProfileStatus {
    private final UserProfile profile;

    public UserProfileStatus(UserProfile userProfile) {
        this.profile = userProfile;
    }

    public static /* synthetic */ UserProfileStatus copy$default(UserProfileStatus userProfileStatus, UserProfile userProfile, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            userProfile = userProfileStatus.profile;
        }
        return userProfileStatus.copy(userProfile);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UserProfile getProfile() {
        return this.profile;
    }

    public final UserProfileStatus copy(UserProfile profile) {
        return new UserProfileStatus(profile);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UserProfileStatus) && C19981l.m26521c(this.profile, ((UserProfileStatus) other).profile);
    }

    public final UserProfile getProfile() {
        return this.profile;
    }

    public int hashCode() {
        UserProfile userProfile = this.profile;
        if (userProfile == null) {
            return 0;
        }
        return userProfile.hashCode();
    }

    public String toString() {
        return "UserProfileStatus(profile=" + this.profile + ")";
    }
}
