package com.apple.android.music.playback.player.text;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class MediaPlayerTimedTextItem implements com.apple.android.music.playback.model.PlayerTimedTextItem {
    private final com.google.android.exoplayer2.text.Cue cue;

    public MediaPlayerTimedTextItem(com.google.android.exoplayer2.text.Cue r1) {
            r0 = this;
            r0.<init>()
            r0.cue = r1
            return
    }

    @Override // com.apple.android.music.playback.model.PlayerTimedTextItem
    public int getAnchorType() {
            r0 = this;
            com.google.android.exoplayer2.text.Cue r0 = r0.cue
            int r0 = r0.lineAnchor
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerTimedTextItem
    public int getBackgroundColor() {
            r0 = this;
            com.google.android.exoplayer2.text.Cue r0 = r0.cue
            int r0 = r0.windowColor
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerTimedTextItem
    public android.graphics.Bitmap getImage() {
            r0 = this;
            com.google.android.exoplayer2.text.Cue r0 = r0.cue
            android.graphics.Bitmap r0 = r0.bitmap
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerTimedTextItem
    public float getImageHeight() {
            r0 = this;
            com.google.android.exoplayer2.text.Cue r0 = r0.cue
            float r0 = r0.bitmapHeight
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerTimedTextItem
    public int getLineAnchorType() {
            r0 = this;
            com.google.android.exoplayer2.text.Cue r0 = r0.cue
            int r0 = r0.positionAnchor
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerTimedTextItem
    public float getLinePosition() {
            r0 = this;
            com.google.android.exoplayer2.text.Cue r0 = r0.cue
            float r0 = r0.line
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerTimedTextItem
    public int getLineType() {
            r0 = this;
            com.google.android.exoplayer2.text.Cue r0 = r0.cue
            int r0 = r0.lineType
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerTimedTextItem
    public float getPosition() {
            r0 = this;
            com.google.android.exoplayer2.text.Cue r0 = r0.cue
            float r0 = r0.position
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerTimedTextItem
    public float getSize() {
            r0 = this;
            com.google.android.exoplayer2.text.Cue r0 = r0.cue
            float r0 = r0.size
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerTimedTextItem
    public java.lang.CharSequence getText() {
            r0 = this;
            com.google.android.exoplayer2.text.Cue r0 = r0.cue
            java.lang.CharSequence r0 = r0.text
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerTimedTextItem
    public android.text.Layout.Alignment getTextAlignment() {
            r0 = this;
            com.google.android.exoplayer2.text.Cue r0 = r0.cue
            android.text.Layout$Alignment r0 = r0.textAlignment
            return r0
    }

    @Override // com.apple.android.music.playback.model.PlayerTimedTextItem
    public boolean hasBackgroundColor() {
            r0 = this;
            com.google.android.exoplayer2.text.Cue r0 = r0.cue
            boolean r0 = r0.windowColorSet
            return r0
    }
}
