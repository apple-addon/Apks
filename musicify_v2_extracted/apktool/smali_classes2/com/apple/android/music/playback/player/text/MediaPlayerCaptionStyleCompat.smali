.class public Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final DEFAULT:Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;

.field public static final EDGE_TYPE_DEPRESSED:I = 0x4

.field public static final EDGE_TYPE_DROP_SHADOW:I = 0x2

.field public static final EDGE_TYPE_OUTLINE:I = 0x1

.field public static final EDGE_TYPE_RAISED:I = 0x3


# instance fields
.field private captionStyleCompat:Lcom/google/android/exoplayer2/text/CaptionStyleCompat;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;

    .line 2
    .line 3
    sget-object v1, Lcom/google/android/exoplayer2/text/CaptionStyleCompat;->DEFAULT:Lcom/google/android/exoplayer2/text/CaptionStyleCompat;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;-><init>(Lcom/google/android/exoplayer2/text/CaptionStyleCompat;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;->DEFAULT:Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;

    .line 9
    .line 10
    return-void
.end method

.method private constructor <init>(Lcom/google/android/exoplayer2/text/CaptionStyleCompat;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;->captionStyleCompat:Lcom/google/android/exoplayer2/text/CaptionStyleCompat;

    .line 5
    .line 6
    return-void
.end method

.method public static createFromCaptionStyle(Landroid/view/accessibility/CaptioningManager$CaptionStyle;)Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/google/android/exoplayer2/text/CaptionStyleCompat;->createFromCaptionStyle(Landroid/view/accessibility/CaptioningManager$CaptionStyle;)Lcom/google/android/exoplayer2/text/CaptionStyleCompat;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;

    .line 6
    .line 7
    invoke-direct {v0, p0}, Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;-><init>(Lcom/google/android/exoplayer2/text/CaptionStyleCompat;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method


# virtual methods
.method public getBackGroundColor()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;->captionStyleCompat:Lcom/google/android/exoplayer2/text/CaptionStyleCompat;

    .line 2
    .line 3
    iget p0, p0, Lcom/google/android/exoplayer2/text/CaptionStyleCompat;->backgroundColor:I

    .line 4
    .line 5
    return p0
.end method

.method public getEdgeColor()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;->captionStyleCompat:Lcom/google/android/exoplayer2/text/CaptionStyleCompat;

    .line 2
    .line 3
    iget p0, p0, Lcom/google/android/exoplayer2/text/CaptionStyleCompat;->edgeColor:I

    .line 4
    .line 5
    return p0
.end method

.method public getEdgeType()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;->captionStyleCompat:Lcom/google/android/exoplayer2/text/CaptionStyleCompat;

    .line 2
    .line 3
    iget p0, p0, Lcom/google/android/exoplayer2/text/CaptionStyleCompat;->edgeType:I

    .line 4
    .line 5
    return p0
.end method

.method public getForegroundColor()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;->captionStyleCompat:Lcom/google/android/exoplayer2/text/CaptionStyleCompat;

    .line 2
    .line 3
    iget p0, p0, Lcom/google/android/exoplayer2/text/CaptionStyleCompat;->foregroundColor:I

    .line 4
    .line 5
    return p0
.end method

.method public getTypeface()Landroid/graphics/Typeface;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;->captionStyleCompat:Lcom/google/android/exoplayer2/text/CaptionStyleCompat;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/exoplayer2/text/CaptionStyleCompat;->typeface:Landroid/graphics/Typeface;

    .line 4
    .line 5
    return-object p0
.end method

.method public getWindowColor()I
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/text/MediaPlayerCaptionStyleCompat;->captionStyleCompat:Lcom/google/android/exoplayer2/text/CaptionStyleCompat;

    .line 2
    .line 3
    iget p0, p0, Lcom/google/android/exoplayer2/text/CaptionStyleCompat;->windowColor:I

    .line 4
    .line 5
    return p0
.end method
