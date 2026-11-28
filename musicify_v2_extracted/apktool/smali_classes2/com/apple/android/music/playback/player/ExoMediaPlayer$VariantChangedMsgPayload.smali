.class Lcom/apple/android/music/playback/player/ExoMediaPlayer$VariantChangedMsgPayload;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/playback/player/ExoMediaPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "VariantChangedMsgPayload"
.end annotation


# instance fields
.field public newFormat:Lcom/google/android/exoplayer2/Format;

.field public oldFormat:Lcom/google/android/exoplayer2/Format;

.field public periodId:J

.field final synthetic this$0:Lcom/apple/android/music/playback/player/ExoMediaPlayer;

.field public trackVariant:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/player/ExoMediaPlayer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/player/ExoMediaPlayer$VariantChangedMsgPayload;->this$0:Lcom/apple/android/music/playback/player/ExoMediaPlayer;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
