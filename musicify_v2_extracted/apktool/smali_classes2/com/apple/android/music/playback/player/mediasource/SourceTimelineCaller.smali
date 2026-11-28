.class final Lcom/apple/android/music/playback/player/mediasource/SourceTimelineCaller;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/google/android/exoplayer2/source/MediaSource$MediaSourceCaller;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/player/mediasource/SourceTimelineCaller$MediaSourceCallerListener;
    }
.end annotation


# instance fields
.field private final mediaSourceCallerListener:Lcom/apple/android/music/playback/player/mediasource/SourceTimelineCaller$MediaSourceCallerListener;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/mediasource/SourceTimelineCaller$MediaSourceCallerListener;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/playback/player/mediasource/SourceTimelineCaller;->mediaSourceCallerListener:Lcom/apple/android/music/playback/player/mediasource/SourceTimelineCaller$MediaSourceCallerListener;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onSourceInfoRefreshed(Lcom/google/android/exoplayer2/source/MediaSource;Lcom/google/android/exoplayer2/Timeline;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/player/mediasource/SourceTimelineCaller;->mediaSourceCallerListener:Lcom/apple/android/music/playback/player/mediasource/SourceTimelineCaller$MediaSourceCallerListener;

    .line 2
    .line 3
    invoke-interface {p0, p2}, Lcom/apple/android/music/playback/player/mediasource/SourceTimelineCaller$MediaSourceCallerListener;->onSourceInfoRefreshed(Lcom/google/android/exoplayer2/Timeline;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
