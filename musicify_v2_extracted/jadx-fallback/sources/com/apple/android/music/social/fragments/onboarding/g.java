package com.apple.android.music.social.fragments.onboarding;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f50193a = null;

    static {
            com.apple.android.music.model.SocialProfileStatus[] r0 = com.apple.android.music.model.SocialProfileStatus.values()
            int r0 = r0.length
            int[] r0 = new int[r0]
            com.apple.android.music.model.SocialProfileStatus r1 = com.apple.android.music.model.SocialProfileStatus.PROFILE_NOT_FOLLOWING     // Catch: java.lang.NoSuchFieldError -> L10
            int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
            r2 = 1
            r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
        L10:
            com.apple.android.music.model.SocialProfileStatus r1 = com.apple.android.music.model.SocialProfileStatus.PROFILE_FOLLOW_REQUESTED     // Catch: java.lang.NoSuchFieldError -> L19
            int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
            r2 = 2
            r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
        L19:
            com.apple.android.music.social.fragments.onboarding.g.f50193a = r0
            return
    }
}
