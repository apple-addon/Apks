.class public final Lcom/apple/android/music/player/M;
.super Landroid/animation/AnimatorListenerAdapter;
.source "MusicApp"


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/LyricsBackgroundLayerView;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/LyricsBackgroundLayerView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/player/M;->a:Lcom/apple/android/music/player/LyricsBackgroundLayerView;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/animation/AnimatorListenerAdapter;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onAnimationEnd(Landroid/animation/Animator;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/M;->a:Lcom/apple/android/music/player/LyricsBackgroundLayerView;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/LyricsBackgroundLayerView;->h:Landroid/graphics/BitmapShader;

    .line 5
    .line 6
    return-void
.end method
