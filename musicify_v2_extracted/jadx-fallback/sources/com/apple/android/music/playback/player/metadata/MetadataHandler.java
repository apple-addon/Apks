package com.apple.android.music.playback.player.metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class MetadataHandler implements com.google.android.exoplayer2.metadata.MetadataOutput {
    private final java.util.Set<com.apple.android.music.playback.player.metadata.MetadataHandler.Listener> listeners;

    /* JADX INFO: compiled from: MusicApp */
    public interface Listener {
        void onPlaybackMetadataUpdated(java.util.List<com.apple.android.music.playback.player.metadata.MetadataItem> r1);
    }

    public MetadataHandler() {
            r1 = this;
            r1.<init>()
            java.util.concurrent.CopyOnWriteArraySet r0 = new java.util.concurrent.CopyOnWriteArraySet
            r0.<init>()
            r1.listeners = r0
            return
    }

    private com.apple.android.music.playback.player.metadata.MetadataItem convertMetadata(com.google.android.exoplayer2.metadata.Metadata.Entry r1) {
            r0 = this;
            boolean r0 = r1 instanceof com.google.android.exoplayer2.metadata.id3.TextInformationFrame
            if (r0 == 0) goto Lc
            com.apple.android.music.playback.player.metadata.TextInfoFrameMetadataItem r0 = new com.apple.android.music.playback.player.metadata.TextInfoFrameMetadataItem
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r1 = (com.google.android.exoplayer2.metadata.id3.TextInformationFrame) r1
            r0.<init>(r1)
            return r0
        Lc:
            boolean r0 = r1 instanceof com.google.android.exoplayer2.metadata.id3.PrivFrame
            if (r0 == 0) goto L18
            com.apple.android.music.playback.player.metadata.PrivateFrameMetadataItem r0 = new com.apple.android.music.playback.player.metadata.PrivateFrameMetadataItem
            com.google.android.exoplayer2.metadata.id3.PrivFrame r1 = (com.google.android.exoplayer2.metadata.id3.PrivFrame) r1
            r0.<init>(r1)
            return r0
        L18:
            boolean r0 = r1 instanceof com.google.android.exoplayer2.metadata.id3.UrlLinkFrame
            if (r0 == 0) goto L24
            com.apple.android.music.playback.player.metadata.UrlLinkFrameMetadataItem r0 = new com.apple.android.music.playback.player.metadata.UrlLinkFrameMetadataItem
            com.google.android.exoplayer2.metadata.id3.UrlLinkFrame r1 = (com.google.android.exoplayer2.metadata.id3.UrlLinkFrame) r1
            r0.<init>(r1)
            return r0
        L24:
            r0 = 0
            return r0
    }

    public void addListener(com.apple.android.music.playback.player.metadata.MetadataHandler.Listener r1) {
            r0 = this;
            java.util.Set<com.apple.android.music.playback.player.metadata.MetadataHandler$Listener> r0 = r0.listeners
            r0.add(r1)
            return
    }

    @Override // com.google.android.exoplayer2.metadata.MetadataOutput
    public void onMetadata(com.google.android.exoplayer2.metadata.Metadata r5) {
            r4 = this;
            int r0 = r5.length()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            r2 = 0
        La:
            if (r2 >= r0) goto L1c
            com.google.android.exoplayer2.metadata.Metadata$Entry r3 = r5.get(r2)
            com.apple.android.music.playback.player.metadata.MetadataItem r3 = r4.convertMetadata(r3)
            if (r3 == 0) goto L19
            r1.add(r3)
        L19:
            int r2 = r2 + 1
            goto La
        L1c:
            boolean r5 = r1.isEmpty()
            if (r5 != 0) goto L38
            java.util.Set<com.apple.android.music.playback.player.metadata.MetadataHandler$Listener> r4 = r4.listeners
            java.util.Iterator r4 = r4.iterator()
        L28:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L38
            java.lang.Object r5 = r4.next()
            com.apple.android.music.playback.player.metadata.MetadataHandler$Listener r5 = (com.apple.android.music.playback.player.metadata.MetadataHandler.Listener) r5
            r5.onPlaybackMetadataUpdated(r1)
            goto L28
        L38:
            return
    }

    public void removeListener(com.apple.android.music.playback.player.metadata.MetadataHandler.Listener r1) {
            r0 = this;
            java.util.Set<com.apple.android.music.playback.player.metadata.MetadataHandler$Listener> r0 = r0.listeners
            r0.remove(r1)
            return
    }
}
