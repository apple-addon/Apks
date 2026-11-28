package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialOnboardingWelcomeScreenResponse extends com.apple.android.music.model.BaseResponse implements com.apple.android.music.model.MetricsBaseResponse {
    public com.apple.android.music.model.MetricsBase metrics;
    public com.apple.android.music.model.SocialOnboardingWelcomeScreen welcomeScreen;

    public SocialOnboardingWelcomeScreenResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.model.MetricsBaseResponse
    public com.apple.android.music.model.MetricsBase getResponseMetricBase() {
            r0 = this;
            com.apple.android.music.model.MetricsBase r0 = r0.metrics
            return r0
    }
}
