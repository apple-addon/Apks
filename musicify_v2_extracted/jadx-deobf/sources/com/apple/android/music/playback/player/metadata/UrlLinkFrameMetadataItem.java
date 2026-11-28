package com.apple.android.music.playback.player.metadata;

import com.google.android.exoplayer2.metadata.id3.UrlLinkFrame;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class UrlLinkFrameMetadataItem implements MetadataItem {
    private final UrlLinkFrame source;

    public UrlLinkFrameMetadataItem(UrlLinkFrame urlLinkFrame) {
        this.source = urlLinkFrame;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UrlLinkFrameMetadataItem) {
            return this.source.equals(((UrlLinkFrameMetadataItem) obj).source);
        }
        return false;
    }

    @Override // com.apple.android.music.playback.player.metadata.MetadataItem
    public String getId() {
        return this.source.f53950id;
    }

    @Override // com.apple.android.music.playback.player.metadata.MetadataItem
    public String getInfo() {
        return this.source.description;
    }

    public int hashCode() {
        return this.source.hashCode();
    }

    @Override // com.apple.android.music.playback.player.metadata.MetadataItem
    public byte[] rawValue() {
        return null;
    }

    public String toString() {
        UrlLinkFrame urlLinkFrame = this.source;
        return urlLinkFrame.f53950id + ": {description = " + urlLinkFrame.description + ", url = " + urlLinkFrame.url + "}";
    }

    @Override // com.apple.android.music.playback.player.metadata.MetadataItem
    public Number valueAsNumber() {
        return null;
    }

    @Override // com.apple.android.music.playback.player.metadata.MetadataItem
    public String valueAsString() {
        return this.source.url;
    }
}
