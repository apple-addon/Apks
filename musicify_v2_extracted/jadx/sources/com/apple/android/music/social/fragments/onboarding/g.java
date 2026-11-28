package com.apple.android.music.social.fragments.onboarding;

import com.apple.android.music.model.SocialProfileStatus;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f50193a;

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
        f50193a = iArr;
    }
}
