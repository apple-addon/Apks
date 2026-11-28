package com.apple.android.music.social.fragments.onboarding;

import com.apple.android.music.model.SocialProfileStatus;

/* JADX INFO: renamed from: com.apple.android.music.social.fragments.onboarding.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C15192g {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f51564a;

    static {
        int[] iArr = new int[SocialProfileStatus.values().length];
        try {
            iArr[SocialProfileStatus.PROFILE_NOT_FOLLOWING.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[SocialProfileStatus.PROFILE_FOLLOW_REQUESTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f51564a = iArr;
    }
}
