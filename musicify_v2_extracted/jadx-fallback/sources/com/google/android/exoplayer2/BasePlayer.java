package com.google.android.exoplayer2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class BasePlayer implements com.google.android.exoplayer2.Player {
    protected final com.google.android.exoplayer2.Timeline.Window window;

    /* JADX INFO: compiled from: MusicApp */
    public static final class ListenerHolder {
        public final com.google.android.exoplayer2.Player.EventListener listener;
        private boolean released;

        public ListenerHolder(com.google.android.exoplayer2.Player.EventListener r1) {
                r0 = this;
                r0.<init>()
                r0.listener = r1
                return
        }

        public boolean equals(java.lang.Object r3) {
                r2 = this;
                if (r2 != r3) goto L4
                r2 = 1
                return r2
            L4:
                if (r3 == 0) goto L1a
                java.lang.Class r0 = r3.getClass()
                java.lang.Class<com.google.android.exoplayer2.BasePlayer$ListenerHolder> r1 = com.google.android.exoplayer2.BasePlayer.ListenerHolder.class
                if (r1 == r0) goto Lf
                goto L1a
            Lf:
                com.google.android.exoplayer2.Player$EventListener r2 = r2.listener
                com.google.android.exoplayer2.BasePlayer$ListenerHolder r3 = (com.google.android.exoplayer2.BasePlayer.ListenerHolder) r3
                com.google.android.exoplayer2.Player$EventListener r3 = r3.listener
                boolean r2 = r2.equals(r3)
                return r2
            L1a:
                r2 = 0
                return r2
        }

        public int hashCode() {
                r0 = this;
                com.google.android.exoplayer2.Player$EventListener r0 = r0.listener
                int r0 = r0.hashCode()
                return r0
        }

        public void invoke(com.google.android.exoplayer2.BasePlayer.ListenerInvocation r2) {
                r1 = this;
                boolean r0 = r1.released
                if (r0 != 0) goto L9
                com.google.android.exoplayer2.Player$EventListener r1 = r1.listener
                r2.invokeListener(r1)
            L9:
                return
        }

        public void release() {
                r1 = this;
                r0 = 1
                r1.released = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface ListenerInvocation {
        void invokeListener(com.google.android.exoplayer2.Player.EventListener r1);
    }

    public BasePlayer() {
            r1 = this;
            r1.<init>()
            com.google.android.exoplayer2.Timeline$Window r0 = new com.google.android.exoplayer2.Timeline$Window
            r0.<init>()
            r1.window = r0
            return
    }

    private int getRepeatModeForNavigation() {
            r1 = this;
            int r1 = r1.getRepeatMode()
            r0 = 1
            if (r1 != r0) goto L8
            r1 = 0
        L8:
            return r1
    }

    @Override // com.google.android.exoplayer2.Player
    public final int getBufferedPercentage() {
            r9 = this;
            long r0 = r9.getBufferedPosition()
            long r2 = r9.getDuration()
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r9 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            r6 = 0
            if (r9 == 0) goto L2a
            int r9 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r9 != 0) goto L17
            goto L2a
        L17:
            r4 = 0
            int r9 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r4 = 100
            if (r9 != 0) goto L20
            return r4
        L20:
            r7 = 100
            long r0 = r0 * r7
            long r0 = r0 / r2
            int r9 = (int) r0
            int r9 = com.google.android.exoplayer2.util.Util.constrainValue(r9, r6, r4)
            return r9
        L2a:
            return r6
    }

    @Override // com.google.android.exoplayer2.Player
    public final long getContentDuration() {
            r2 = this;
            com.google.android.exoplayer2.Timeline r0 = r2.getCurrentTimeline()
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L10
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            return r0
        L10:
            int r1 = r2.getCurrentWindowIndex()
            com.google.android.exoplayer2.Timeline$Window r2 = r2.window
            com.google.android.exoplayer2.Timeline$Window r2 = r0.getWindow(r1, r2)
            long r0 = r2.getDurationMs()
            return r0
    }

    @Override // com.google.android.exoplayer2.Player
    public final java.lang.Object getCurrentManifest() {
            r2 = this;
            com.google.android.exoplayer2.Timeline r0 = r2.getCurrentTimeline()
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Lc
            r2 = 0
            return r2
        Lc:
            int r1 = r2.getCurrentWindowIndex()
            com.google.android.exoplayer2.Timeline$Window r2 = r2.window
            com.google.android.exoplayer2.Timeline$Window r2 = r0.getWindow(r1, r2)
            java.lang.Object r2 = r2.manifest
            return r2
    }

    @Override // com.google.android.exoplayer2.Player
    public final java.lang.Object getCurrentTag() {
            r2 = this;
            com.google.android.exoplayer2.Timeline r0 = r2.getCurrentTimeline()
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Lc
            r2 = 0
            return r2
        Lc:
            int r1 = r2.getCurrentWindowIndex()
            com.google.android.exoplayer2.Timeline$Window r2 = r2.window
            com.google.android.exoplayer2.Timeline$Window r2 = r0.getWindow(r1, r2)
            java.lang.Object r2 = r2.tag
            return r2
    }

    @Override // com.google.android.exoplayer2.Player
    public final int getNextWindowIndex() {
            r3 = this;
            com.google.android.exoplayer2.Timeline r0 = r3.getCurrentTimeline()
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Lc
            r3 = -1
            return r3
        Lc:
            int r1 = r3.getCurrentWindowIndex()
            int r2 = r3.getRepeatModeForNavigation()
            boolean r3 = r3.getShuffleModeEnabled()
            int r3 = r0.getNextWindowIndex(r1, r2, r3)
            return r3
    }

    @Override // com.google.android.exoplayer2.Player
    public final int getPreviousWindowIndex() {
            r3 = this;
            com.google.android.exoplayer2.Timeline r0 = r3.getCurrentTimeline()
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Lc
            r3 = -1
            return r3
        Lc:
            int r1 = r3.getCurrentWindowIndex()
            int r2 = r3.getRepeatModeForNavigation()
            boolean r3 = r3.getShuffleModeEnabled()
            int r3 = r0.getPreviousWindowIndex(r1, r2, r3)
            return r3
    }

    @Override // com.google.android.exoplayer2.Player
    public final boolean hasNext() {
            r1 = this;
            int r1 = r1.getNextWindowIndex()
            r0 = -1
            if (r1 == r0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.google.android.exoplayer2.Player
    public final boolean hasPrevious() {
            r1 = this;
            int r1 = r1.getPreviousWindowIndex()
            r0 = -1
            if (r1 == r0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.google.android.exoplayer2.Player
    public final boolean isCurrentWindowDynamic() {
            r2 = this;
            com.google.android.exoplayer2.Timeline r0 = r2.getCurrentTimeline()
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L1a
            int r1 = r2.getCurrentWindowIndex()
            com.google.android.exoplayer2.Timeline$Window r2 = r2.window
            com.google.android.exoplayer2.Timeline$Window r2 = r0.getWindow(r1, r2)
            boolean r2 = r2.isDynamic
            if (r2 == 0) goto L1a
            r2 = 1
            return r2
        L1a:
            r2 = 0
            return r2
    }

    @Override // com.google.android.exoplayer2.Player
    public final boolean isCurrentWindowLive() {
            r2 = this;
            com.google.android.exoplayer2.Timeline r0 = r2.getCurrentTimeline()
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L1a
            int r1 = r2.getCurrentWindowIndex()
            com.google.android.exoplayer2.Timeline$Window r2 = r2.window
            com.google.android.exoplayer2.Timeline$Window r2 = r0.getWindow(r1, r2)
            boolean r2 = r2.isLive
            if (r2 == 0) goto L1a
            r2 = 1
            return r2
        L1a:
            r2 = 0
            return r2
    }

    @Override // com.google.android.exoplayer2.Player
    public final boolean isCurrentWindowSeekable() {
            r2 = this;
            com.google.android.exoplayer2.Timeline r0 = r2.getCurrentTimeline()
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L1a
            int r1 = r2.getCurrentWindowIndex()
            com.google.android.exoplayer2.Timeline$Window r2 = r2.window
            com.google.android.exoplayer2.Timeline$Window r2 = r0.getWindow(r1, r2)
            boolean r2 = r2.isSeekable
            if (r2 == 0) goto L1a
            r2 = 1
            return r2
        L1a:
            r2 = 0
            return r2
    }

    @Override // com.google.android.exoplayer2.Player
    public final boolean isPlaying() {
            r2 = this;
            int r0 = r2.getPlaybackState()
            r1 = 3
            if (r0 != r1) goto L15
            boolean r0 = r2.getPlayWhenReady()
            if (r0 == 0) goto L15
            int r2 = r2.getPlaybackSuppressionReason()
            if (r2 != 0) goto L15
            r2 = 1
            return r2
        L15:
            r2 = 0
            return r2
    }

    @Override // com.google.android.exoplayer2.Player
    public final void next() {
            r2 = this;
            int r0 = r2.getNextWindowIndex()
            r1 = -1
            if (r0 == r1) goto La
            r2.seekToDefaultPosition(r0)
        La:
            return
    }

    @Override // com.google.android.exoplayer2.Player
    public final void previous() {
            r2 = this;
            int r0 = r2.getPreviousWindowIndex()
            r1 = -1
            if (r0 == r1) goto La
            r2.seekToDefaultPosition(r0)
        La:
            return
    }

    @Override // com.google.android.exoplayer2.Player
    public final void seekTo(long r2) {
            r1 = this;
            int r0 = r1.getCurrentWindowIndex()
            r1.seekTo(r0, r2)
            return
    }

    @Override // com.google.android.exoplayer2.Player
    public final void seekToDefaultPosition() {
            r1 = this;
            int r0 = r1.getCurrentWindowIndex()
            r1.seekToDefaultPosition(r0)
            return
    }

    @Override // com.google.android.exoplayer2.Player
    public final void seekToDefaultPosition(int r3) {
            r2 = this;
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r2.seekTo(r3, r0)
            return
    }

    @Override // com.google.android.exoplayer2.Player
    public final void stop() {
            r1 = this;
            r0 = 0
            r1.stop(r0)
            return
    }
}
