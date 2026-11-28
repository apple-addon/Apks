package com.apple.android.music.playback.player.metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class PrivateFrameMetadataItem implements com.apple.android.music.playback.player.metadata.MetadataItem {
    private final com.google.android.exoplayer2.metadata.id3.PrivFrame source;

    public PrivateFrameMetadataItem(com.google.android.exoplayer2.metadata.id3.PrivFrame r1) {
            r0 = this;
            r0.<init>()
            r0.source = r1
            return
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof com.apple.android.music.playback.player.metadata.PrivateFrameMetadataItem
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            com.apple.android.music.playback.player.metadata.PrivateFrameMetadataItem r2 = (com.apple.android.music.playback.player.metadata.PrivateFrameMetadataItem) r2
            com.google.android.exoplayer2.metadata.id3.PrivFrame r1 = r1.source
            com.google.android.exoplayer2.metadata.id3.PrivFrame r2 = r2.source
            boolean r1 = r1.equals(r2)
            return r1
    }

    @Override // com.apple.android.music.playback.player.metadata.MetadataItem
    public java.lang.String getId() {
            r0 = this;
            com.google.android.exoplayer2.metadata.id3.PrivFrame r0 = r0.source
            java.lang.String r0 = r0.f52527id
            return r0
    }

    @Override // com.apple.android.music.playback.player.metadata.MetadataItem
    public java.lang.String getInfo() {
            r0 = this;
            com.google.android.exoplayer2.metadata.id3.PrivFrame r0 = r0.source
            java.lang.String r0 = r0.owner
            return r0
    }

    public int hashCode() {
            r0 = this;
            com.google.android.exoplayer2.metadata.id3.PrivFrame r0 = r0.source
            int r0 = r0.hashCode()
            return r0
    }

    @Override // com.apple.android.music.playback.player.metadata.MetadataItem
    public byte[] rawValue() {
            r0 = this;
            com.google.android.exoplayer2.metadata.id3.PrivFrame r0 = r0.source
            byte[] r0 = r0.privateData
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            com.google.android.exoplayer2.metadata.id3.PrivFrame r3 = r3.source
            java.lang.String r0 = r3.f52527id
            java.lang.String r1 = r3.owner
            byte[] r3 = r3.privateData
            java.lang.String r3 = java.util.Arrays.toString(r3)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            java.lang.String r0 = ": {owner = "
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = ", data = "
            r2.append(r0)
            r2.append(r3)
            java.lang.String r3 = "}"
            r2.append(r3)
            java.lang.String r3 = r2.toString()
            return r3
    }

    @Override // com.apple.android.music.playback.player.metadata.MetadataItem
    public java.lang.Number valueAsNumber() {
            r2 = this;
            com.google.android.exoplayer2.metadata.id3.PrivFrame r2 = r2.source
            byte[] r2 = r2.privateData
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.wrap(r2)
            long r0 = r2.getLong()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
    }

    @Override // com.apple.android.music.playback.player.metadata.MetadataItem
    public java.lang.String valueAsString() {
            r1 = this;
            java.lang.String r0 = new java.lang.String
            com.google.android.exoplayer2.metadata.id3.PrivFrame r1 = r1.source
            byte[] r1 = r1.privateData
            r0.<init>(r1)
            return r0
    }
}
