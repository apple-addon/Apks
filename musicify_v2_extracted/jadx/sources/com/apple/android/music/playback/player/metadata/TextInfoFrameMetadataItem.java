package com.apple.android.music.playback.player.metadata;

import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
final class TextInfoFrameMetadataItem implements MetadataItem {
    private final TextInformationFrame source;

    public TextInfoFrameMetadataItem(TextInformationFrame textInformationFrame) {
        this.source = textInformationFrame;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TextInfoFrameMetadataItem) {
            return this.source.equals(((TextInfoFrameMetadataItem) obj).source);
        }
        return false;
    }

    @Override // com.apple.android.music.playback.player.metadata.MetadataItem
    public String getId() {
        return this.source.f52527id;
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
        TextInformationFrame textInformationFrame = this.source;
        return textInformationFrame.f52527id + ": {description = " + textInformationFrame.description + ", value = " + textInformationFrame.value + "}";
    }

    @Override // com.apple.android.music.playback.player.metadata.MetadataItem
    public Number valueAsNumber() {
        try {
            return Long.valueOf(this.source.value);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @Override // com.apple.android.music.playback.player.metadata.MetadataItem
    public String valueAsString() {
        return this.source.value;
    }
}
