package com.apple.android.music.playback.player.metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class TextInfoFrameMetadataItem implements com.apple.android.music.playback.player.metadata.MetadataItem {
    private final com.google.android.exoplayer2.metadata.id3.TextInformationFrame source;

    public TextInfoFrameMetadataItem(com.google.android.exoplayer2.metadata.id3.TextInformationFrame r1) {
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
            boolean r0 = r2 instanceof com.apple.android.music.playback.player.metadata.TextInfoFrameMetadataItem
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            com.apple.android.music.playback.player.metadata.TextInfoFrameMetadataItem r2 = (com.apple.android.music.playback.player.metadata.TextInfoFrameMetadataItem) r2
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r1 = r1.source
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r2 = r2.source
            boolean r1 = r1.equals(r2)
            return r1
    }

    @Override // com.apple.android.music.playback.player.metadata.MetadataItem
    public java.lang.String getId() {
            r0 = this;
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r0 = r0.source
            java.lang.String r0 = r0.f52527id
            return r0
    }

    @Override // com.apple.android.music.playback.player.metadata.MetadataItem
    public java.lang.String getInfo() {
            r0 = this;
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r0 = r0.source
            java.lang.String r0 = r0.description
            return r0
    }

    public int hashCode() {
            r0 = this;
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r0 = r0.source
            int r0 = r0.hashCode()
            return r0
    }

    @Override // com.apple.android.music.playback.player.metadata.MetadataItem
    public byte[] rawValue() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r3 = r3.source
            java.lang.String r0 = r3.f52527id
            java.lang.String r1 = r3.description
            java.lang.String r3 = r3.value
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            java.lang.String r0 = ": {description = "
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = ", value = "
            r2.append(r0)
            r2.append(r3)
            java.lang.String r3 = "}"
            r2.append(r3)
            java.lang.String r3 = r2.toString()
            return r3
    }

    @Override // com.apple.android.music.playback.player.metadata.MetadataItem
    public java.lang.Number valueAsNumber() {
            r0 = this;
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r0 = r0.source     // Catch: java.lang.NumberFormatException -> L9
            java.lang.String r0 = r0.value     // Catch: java.lang.NumberFormatException -> L9
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.NumberFormatException -> L9
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.playback.player.metadata.MetadataItem
    public java.lang.String valueAsString() {
            r0 = this;
            com.google.android.exoplayer2.metadata.id3.TextInformationFrame r0 = r0.source
            java.lang.String r0 = r0.value
            return r0
    }
}
