package com.apple.android.music.model;

import F9.j;
import p044bk.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@h
public enum SocialProfileStatus {
    PROFILE_NONE("none"),
    PROFILE_SELF("self"),
    PROFILE_NOT_FOLLOWING("notFollowing"),
    PROFILE_FOLLOWING("following"),
    PROFILE_FOLLOW_REQUESTED("requested"),
    PROFILE_BLOCKED("blocked");

    private final String status;

    SocialProfileStatus(String str) {
        this.status = str;
    }

    public static SocialProfileStatus fromString(String str) {
        for (SocialProfileStatus socialProfileStatus : values()) {
            if (socialProfileStatus.status.equals(str)) {
                return socialProfileStatus;
            }
        }
        throw new IllegalArgumentException(j.c("No profile status with code ", str, "found"));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.status;
    }
}
