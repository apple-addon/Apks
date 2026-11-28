.class public Lcom/apple/android/music/playback/player/MediaPlayer$VariantChangedMsgPayload;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/MediaPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "VariantChangedMsgPayload"
.end annotation


# instance fields
.field public newFormat:Lcom/google/android/exoplayer2/Format;

.field public oldFormat:Lcom/google/android/exoplayer2/Format;

.field public periodId:J

.field public trackVariant:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
