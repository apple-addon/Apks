.class public final synthetic Lcom/apple/android/music/playback/player/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/util/Predicate;


# instance fields
.field public final synthetic a:Z


# direct methods
.method public synthetic constructor <init>(Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/apple/android/music/playback/player/v;->a:Z

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final evaluate(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/apple/android/music/playback/player/v;->a:Z

    .line 2
    .line 3
    check-cast p1, Lcom/google/android/exoplayer2/Format;

    .line 4
    .line 5
    invoke-static {p0, p1}, Lcom/apple/android/music/playback/player/PlayerTrackSelector;->d(ZLcom/google/android/exoplayer2/Format;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method
