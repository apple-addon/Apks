.class public Lcom/apple/android/music/playback/player/text/MediaPlayerTimedTextItem;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/playback/model/PlayerTimedTextItem;


# instance fields
.field private final cue:Lcom/google/android/exoplayer2/text/Cue;


# direct methods
.method public constructor <init>(Lcom/google/android/exoplayer2/text/Cue;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/text/MediaPlayerTimedTextItem;->cue:Lcom/google/android/exoplayer2/text/Cue;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public getAnchorType()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/text/MediaPlayerTimedTextItem;->cue:Lcom/google/android/exoplayer2/text/Cue;

    .line 2
    .line 3
    iget p0, p0, Lcom/google/android/exoplayer2/text/Cue;->lineAnchor:I

    .line 4
    .line 5
    return p0
.end method

.method public getBackgroundColor()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/text/MediaPlayerTimedTextItem;->cue:Lcom/google/android/exoplayer2/text/Cue;

    .line 2
    .line 3
    iget p0, p0, Lcom/google/android/exoplayer2/text/Cue;->windowColor:I

    .line 4
    .line 5
    return p0
.end method

.method public getImage()Landroid/graphics/Bitmap;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/text/MediaPlayerTimedTextItem;->cue:Lcom/google/android/exoplayer2/text/Cue;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/exoplayer2/text/Cue;->bitmap:Landroid/graphics/Bitmap;

    .line 4
    .line 5
    return-object p0
.end method

.method public getImageHeight()F
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/text/MediaPlayerTimedTextItem;->cue:Lcom/google/android/exoplayer2/text/Cue;

    .line 2
    .line 3
    iget p0, p0, Lcom/google/android/exoplayer2/text/Cue;->bitmapHeight:F

    .line 4
    .line 5
    return p0
.end method

.method public getLineAnchorType()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/text/MediaPlayerTimedTextItem;->cue:Lcom/google/android/exoplayer2/text/Cue;

    .line 2
    .line 3
    iget p0, p0, Lcom/google/android/exoplayer2/text/Cue;->positionAnchor:I

    .line 4
    .line 5
    return p0
.end method

.method public getLinePosition()F
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/text/MediaPlayerTimedTextItem;->cue:Lcom/google/android/exoplayer2/text/Cue;

    .line 2
    .line 3
    iget p0, p0, Lcom/google/android/exoplayer2/text/Cue;->line:F

    .line 4
    .line 5
    return p0
.end method

.method public getLineType()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/text/MediaPlayerTimedTextItem;->cue:Lcom/google/android/exoplayer2/text/Cue;

    .line 2
    .line 3
    iget p0, p0, Lcom/google/android/exoplayer2/text/Cue;->lineType:I

    .line 4
    .line 5
    return p0
.end method

.method public getPosition()F
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/text/MediaPlayerTimedTextItem;->cue:Lcom/google/android/exoplayer2/text/Cue;

    .line 2
    .line 3
    iget p0, p0, Lcom/google/android/exoplayer2/text/Cue;->position:F

    .line 4
    .line 5
    return p0
.end method

.method public getSize()F
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/text/MediaPlayerTimedTextItem;->cue:Lcom/google/android/exoplayer2/text/Cue;

    .line 2
    .line 3
    iget p0, p0, Lcom/google/android/exoplayer2/text/Cue;->size:F

    .line 4
    .line 5
    return p0
.end method

.method public getText()Ljava/lang/CharSequence;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/text/MediaPlayerTimedTextItem;->cue:Lcom/google/android/exoplayer2/text/Cue;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/exoplayer2/text/Cue;->text:Ljava/lang/CharSequence;

    .line 4
    .line 5
    return-object p0
.end method

.method public getTextAlignment()Landroid/text/Layout$Alignment;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/text/MediaPlayerTimedTextItem;->cue:Lcom/google/android/exoplayer2/text/Cue;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/exoplayer2/text/Cue;->textAlignment:Landroid/text/Layout$Alignment;

    .line 4
    .line 5
    return-object p0
.end method

.method public hasBackgroundColor()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/text/MediaPlayerTimedTextItem;->cue:Lcom/google/android/exoplayer2/text/Cue;

    .line 2
    .line 3
    iget-boolean p0, p0, Lcom/google/android/exoplayer2/text/Cue;->windowColorSet:Z

    .line 4
    .line 5
    return p0
.end method
