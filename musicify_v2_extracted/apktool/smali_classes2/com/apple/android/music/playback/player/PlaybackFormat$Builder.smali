.class public final Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/PlaybackFormat;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0005J\u000e\u0010\u0008\u001a\u00020\u00002\u0006\u0010\u0008\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u00002\u0008\u0010\n\u001a\u0004\u0018\u00010\tJ\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0005J\u0010\u0010\u000c\u001a\u00020\u00002\u0008\u0010\u000c\u001a\u0004\u0018\u00010\tJ\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000c\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;",
        "",
        "<init>",
        "()V",
        "bitDepth",
        "",
        "bitRate",
        "sampleRate",
        "codecMimeType",
        "",
        "codecs",
        "channelCount",
        "audioGroupId",
        "build",
        "Lcom/apple/android/music/playback/player/PlaybackFormat;",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private audioGroupId:Ljava/lang/String;

.field private bitDepth:I

.field private bitRate:I

.field private channelCount:I

.field private codecMimeType:Ljava/lang/String;

.field private codecs:Ljava/lang/String;

.field private sampleRate:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->codecMimeType:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final audioGroupId(Ljava/lang/String;)Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->audioGroupId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final bitDepth(I)Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->bitDepth:I

    .line 2
    .line 3
    return-object p0
.end method

.method public final bitRate(I)Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->bitRate:I

    .line 2
    .line 3
    return-object p0
.end method

.method public final build()Lcom/apple/android/music/playback/player/PlaybackFormat;
    .locals 9

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/player/PlaybackFormat;

    .line 2
    .line 3
    iget v1, p0, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->bitDepth:I

    .line 4
    .line 5
    iget v2, p0, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->bitRate:I

    .line 6
    .line 7
    iget v3, p0, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->sampleRate:I

    .line 8
    .line 9
    iget-object v4, p0, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->codecMimeType:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->codecs:Ljava/lang/String;

    .line 12
    .line 13
    iget v6, p0, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->channelCount:I

    .line 14
    .line 15
    iget-object v7, p0, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->audioGroupId:Ljava/lang/String;

    .line 16
    .line 17
    const/4 v8, 0x0

    .line 18
    invoke-direct/range {v0 .. v8}, Lcom/apple/android/music/playback/player/PlaybackFormat;-><init>(IIILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Lkotlin/jvm/internal/g;)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public final channelCount(I)Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->channelCount:I

    .line 2
    .line 3
    return-object p0
.end method

.method public final codecMimeType(Ljava/lang/String;)Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;
    .locals 1

    .line 1
    const-string v0, "codecMimeType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->codecMimeType:Ljava/lang/String;

    .line 7
    .line 8
    return-object p0
.end method

.method public final codecs(Ljava/lang/String;)Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->codecs:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final sampleRate(I)Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;
    .locals 0

    .line 1
    iput p1, p0, Lcom/apple/android/music/playback/player/PlaybackFormat$Builder;->sampleRate:I

    .line 2
    .line 3
    return-object p0
.end method
