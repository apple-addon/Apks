package com.apple.android.music.playback.reporting;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.SOURCE)
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0002\b\u0087\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002B\u0000¨\u0006\u0003"}, d2 = {"Lcom/apple/android/music/playback/reporting/PlayActivityEventAttenuationType;", "", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public @interface PlayActivityEventAttenuationType {
    public static final com.apple.android.music.playback.reporting.PlayActivityEventAttenuationType.Companion Companion = null;
    public static final int FALSE = 2;
    public static final int TRUE = 1;
    public static final int UNKNOWN = 0;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/apple/android/music/playback/reporting/PlayActivityEventAttenuationType$Companion;", "", "<init>", "()V", "UNKNOWN", "", "TRUE", "FALSE", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ com.apple.android.music.playback.reporting.PlayActivityEventAttenuationType.Companion $$INSTANCE = null;
        public static final int FALSE = 2;
        public static final int TRUE = 1;
        public static final int UNKNOWN = 0;

        static {
                com.apple.android.music.playback.reporting.PlayActivityEventAttenuationType$Companion r0 = new com.apple.android.music.playback.reporting.PlayActivityEventAttenuationType$Companion
                r0.<init>()
                com.apple.android.music.playback.reporting.PlayActivityEventAttenuationType.Companion.$$INSTANCE = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            com.apple.android.music.playback.reporting.PlayActivityEventAttenuationType$Companion r0 = com.apple.android.music.playback.reporting.PlayActivityEventAttenuationType.Companion.$$INSTANCE
            com.apple.android.music.playback.reporting.PlayActivityEventAttenuationType.Companion = r0
            return
    }
}
