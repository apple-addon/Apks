package com.apple.android.music.storeapi.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/apple/android/music/storeapi/model/UserProfileStatus;", "", "profile", "Lcom/apple/android/music/storeapi/model/UserProfile;", "<init>", "(Lcom/apple/android/music/storeapi/model/UserProfile;)V", "getProfile", "()Lcom/apple/android/music/storeapi/model/UserProfile;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserProfileStatus {
    private final com.apple.android.music.storeapi.model.UserProfile profile;

    public UserProfileStatus(com.apple.android.music.storeapi.model.UserProfile r1) {
            r0 = this;
            r0.<init>()
            r0.profile = r1
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.UserProfileStatus copy$default(com.apple.android.music.storeapi.model.UserProfileStatus r0, com.apple.android.music.storeapi.model.UserProfile r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            com.apple.android.music.storeapi.model.UserProfile r1 = r0.profile
        L6:
            com.apple.android.music.storeapi.model.UserProfileStatus r0 = r0.copy(r1)
            return r0
    }

    public final com.apple.android.music.storeapi.model.UserProfile component1() {
            r0 = this;
            com.apple.android.music.storeapi.model.UserProfile r0 = r0.profile
            return r0
    }

    public final com.apple.android.music.storeapi.model.UserProfileStatus copy(com.apple.android.music.storeapi.model.UserProfile r1) {
            r0 = this;
            com.apple.android.music.storeapi.model.UserProfileStatus r0 = new com.apple.android.music.storeapi.model.UserProfileStatus
            r0.<init>(r1)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof com.apple.android.music.storeapi.model.UserProfileStatus
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.UserProfileStatus r4 = (com.apple.android.music.storeapi.model.UserProfileStatus) r4
            com.apple.android.music.storeapi.model.UserProfile r3 = r3.profile
            com.apple.android.music.storeapi.model.UserProfile r4 = r4.profile
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final com.apple.android.music.storeapi.model.UserProfile getProfile() {
            r0 = this;
            com.apple.android.music.storeapi.model.UserProfile r0 = r0.profile
            return r0
    }

    public int hashCode() {
            r0 = this;
            com.apple.android.music.storeapi.model.UserProfile r0 = r0.profile
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.hashCode()
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            com.apple.android.music.storeapi.model.UserProfile r2 = r2.profile
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "UserProfileStatus(profile="
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
