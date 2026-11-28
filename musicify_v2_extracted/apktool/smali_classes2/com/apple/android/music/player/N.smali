.class public final Lcom/apple/android/music/player/N;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/LyricsBackgroundLayerView;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/LyricsBackgroundLayerView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/N;->a:Lcom/apple/android/music/player/LyricsBackgroundLayerView;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/N;->a:Lcom/apple/android/music/player/LyricsBackgroundLayerView;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->b:Landroid/graphics/Bitmap;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->setArtwork(Landroid/graphics/Bitmap;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->Q:Z

    .line 10
    .line 11
    return-void
.end method
