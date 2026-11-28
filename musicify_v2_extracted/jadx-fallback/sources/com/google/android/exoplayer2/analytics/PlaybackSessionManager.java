package com.google.android.exoplayer2.analytics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface PlaybackSessionManager {

    /* JADX INFO: compiled from: MusicApp */
    public interface Listener {
        void onAdPlaybackStarted(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, java.lang.String r2, java.lang.String r3);

        void onSessionActive(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, java.lang.String r2);

        void onSessionCreated(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, java.lang.String r2);

        void onSessionFinished(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, java.lang.String r2, boolean r3);
    }

    boolean belongsToSession(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, java.lang.String r2);

    java.lang.String getSessionForMediaPeriodId(com.google.android.exoplayer2.Timeline r1, com.google.android.exoplayer2.source.MediaSource.MediaPeriodId r2);

    void handlePositionDiscontinuity(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1, int r2);

    void handleTimelineUpdate(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1);

    void setListener(com.google.android.exoplayer2.analytics.PlaybackSessionManager.Listener r1);

    void updateSessions(com.google.android.exoplayer2.analytics.AnalyticsListener.EventTime r1);
}
