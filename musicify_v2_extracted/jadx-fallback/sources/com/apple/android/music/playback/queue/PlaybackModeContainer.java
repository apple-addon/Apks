package com.apple.android.music.playback.queue;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlaybackModeContainer {
    private java.lang.Integer continuousPlaybackMode;
    private java.lang.Integer repeatMode;
    private java.lang.Integer shuffleMode;

    public PlaybackModeContainer() {
            r1 = this;
            r1.<init>()
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.shuffleMode = r0
            r1.repeatMode = r0
            r0 = 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.continuousPlaybackMode = r0
            return
    }

    public boolean didAnythingChanged() {
            r1 = this;
            boolean r0 = r1.didShuffleModeChange()
            if (r0 != 0) goto L15
            boolean r0 = r1.didRepeatModeChanged()
            if (r0 != 0) goto L15
            boolean r1 = r1.didContinuousPlaybackModeChanged()
            if (r1 == 0) goto L13
            goto L15
        L13:
            r1 = 0
            return r1
        L15:
            r1 = 1
            return r1
    }

    public boolean didContinuousPlaybackModeChanged() {
            r0 = this;
            java.lang.Integer r0 = r0.continuousPlaybackMode
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public boolean didRepeatModeChanged() {
            r0 = this;
            java.lang.Integer r0 = r0.repeatMode
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public boolean didShuffleModeChange() {
            r0 = this;
            java.lang.Integer r0 = r0.shuffleMode
            if (r0 == 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public int getContinuousPlaybackMode() {
            r0 = this;
            java.lang.Integer r0 = r0.continuousPlaybackMode
            if (r0 == 0) goto L9
            int r0 = r0.intValue()
            return r0
        L9:
            r0 = 1
            return r0
    }

    public int getRepeatMode() {
            r0 = this;
            java.lang.Integer r0 = r0.repeatMode
            if (r0 == 0) goto L9
            int r0 = r0.intValue()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public int getShuffleMode() {
            r0 = this;
            java.lang.Integer r0 = r0.shuffleMode
            if (r0 == 0) goto L9
            int r0 = r0.intValue()
            return r0
        L9:
            r0 = 0
            return r0
    }

    public void setContinuousPlaybackMode(java.lang.Integer r1) {
            r0 = this;
            r0.continuousPlaybackMode = r1
            return
    }

    public void setRepeatMode(java.lang.Integer r1) {
            r0 = this;
            r0.repeatMode = r1
            return
    }

    public void setShuffleMode(java.lang.Integer r1) {
            r0 = this;
            r0.shuffleMode = r1
            return
    }
}
