.class Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread$PlayArgs;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "PlayArgs"
.end annotation


# instance fields
.field end:I

.field extra:Ljava/lang/String;

.field index:I

.field playExtra:Ljava/lang/String;

.field start:I

.field final synthetic this$1:Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread;

.field uri:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread;Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread$PlayArgs;->this$1:Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread$PlayArgs;->uri:Ljava/lang/String;

    .line 7
    .line 8
    iput p3, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread$PlayArgs;->start:I

    .line 9
    .line 10
    iput p4, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread$PlayArgs;->end:I

    .line 11
    .line 12
    iput p5, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread$PlayArgs;->index:I

    .line 13
    .line 14
    iput-object p6, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread$PlayArgs;->extra:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayAudioThread$PlayArgs;->playExtra:Ljava/lang/String;

    .line 17
    .line 18
    return-void
.end method
