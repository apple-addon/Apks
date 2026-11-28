package com.apple.android.music.playback.player.text;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class TextHandler implements com.google.android.exoplayer2.text.TextOutput {
    private final java.util.Set<com.apple.android.music.playback.player.text.TextHandler.Listener> listeners;

    /* JADX INFO: compiled from: MusicApp */
    public interface Listener {
        void onTextOutput(java.util.List<com.apple.android.music.playback.model.PlayerTimedTextItem> r1);
    }

    public TextHandler() {
            r1 = this;
            r1.<init>()
            java.util.concurrent.CopyOnWriteArraySet r0 = new java.util.concurrent.CopyOnWriteArraySet
            r0.<init>()
            r1.listeners = r0
            return
    }

    private java.util.List<com.apple.android.music.playback.model.PlayerTimedTextItem> convertCues(java.util.List<com.google.android.exoplayer2.text.Cue> r3) {
            r2 = this;
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r3 = r3.iterator()
        L9:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L1e
            java.lang.Object r0 = r3.next()
            com.google.android.exoplayer2.text.Cue r0 = (com.google.android.exoplayer2.text.Cue) r0
            com.apple.android.music.playback.player.text.MediaPlayerTimedTextItem r1 = new com.apple.android.music.playback.player.text.MediaPlayerTimedTextItem
            r1.<init>(r0)
            r2.add(r1)
            goto L9
        L1e:
            return r2
    }

    public void addListener(com.apple.android.music.playback.player.text.TextHandler.Listener r1) {
            r0 = this;
            java.util.Set<com.apple.android.music.playback.player.text.TextHandler$Listener> r0 = r0.listeners
            r0.add(r1)
            return
    }

    @Override // com.google.android.exoplayer2.text.TextOutput
    public void onCues(java.util.List<com.google.android.exoplayer2.text.Cue> r4) {
            r3 = this;
            java.util.Set<com.apple.android.music.playback.player.text.TextHandler$Listener> r0 = r3.listeners
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r0.next()
            com.apple.android.music.playback.player.text.TextHandler$Listener r1 = (com.apple.android.music.playback.player.text.TextHandler.Listener) r1
            java.util.List r2 = r3.convertCues(r4)
            r1.onTextOutput(r2)
            goto L6
        L1a:
            return
    }

    public void removeListener(com.apple.android.music.playback.player.text.TextHandler.Listener r1) {
            r0 = this;
            java.util.Set<com.apple.android.music.playback.player.text.TextHandler$Listener> r0 = r0.listeners
            r0.remove(r1)
            return
    }
}
