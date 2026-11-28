package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SocialOnboardingWelcomeScreenResponse extends BaseResponse implements MetricsBaseResponse {
    public MetricsBase metrics;
    public SocialOnboardingWelcomeScreen welcomeScreen;

    @Override // com.apple.android.music.model.MetricsBaseResponse
    public MetricsBase getResponseMetricBase() {
        return this.metrics;
    }
}
