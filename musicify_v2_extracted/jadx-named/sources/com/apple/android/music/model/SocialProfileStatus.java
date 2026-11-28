package com.apple.android.music.model;

import p118F9.C1364j;
import p569bk.InterfaceC10096h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC10096h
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
        throw new IllegalArgumentException(C1364j.m2297c("No profile status with code ", str, "found"));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.status;
    }
}
