.class public Lcom/hiby/music/sdk/MediaPlayer$PlayerSeekOPEvent;
.super Lcom/hiby/music/sdk/MediaPlayer$PlayerOPEvent;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hiby/music/sdk/MediaPlayer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "PlayerSeekOPEvent"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hiby/music/sdk/MediaPlayer;

.field private timeInMill:I


# direct methods
.method public constructor <init>(Lcom/hiby/music/sdk/MediaPlayer;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerSeekOPEvent;->this$0:Lcom/hiby/music/sdk/MediaPlayer;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/hiby/music/sdk/MediaPlayer$PlayerOPEvent;-><init>()V

    .line 4
    .line 5
    .line 6
    iput p2, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerSeekOPEvent;->timeInMill:I

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic access$3502(Lcom/hiby/music/sdk/MediaPlayer$PlayerSeekOPEvent;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerSeekOPEvent;->timeInMill:I

    .line 2
    .line 3
    return p1
.end method


# virtual methods
.method public bridge synthetic handle()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/hiby/music/sdk/MediaPlayer$PlayerSeekOPEvent;->handle()Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method

.method public handle()Ljava/lang/Void;
    .locals 2

    .line 2
    invoke-static {}, Lcom/hiby/music/sdk/SmartAv;->getInstance()Lcom/hiby/music/sdk/SmartAv;

    move-result-object v0

    iget v1, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerSeekOPEvent;->timeInMill:I

    invoke-virtual {v0, v1}, Lcom/hiby/music/sdk/SmartAv;->native_seek(I)V

    const/4 v0, 0x0

    return-object v0
.end method

.method public setTimeInMill(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/hiby/music/sdk/MediaPlayer$PlayerSeekOPEvent;->timeInMill:I

    .line 2
    .line 3
    return-void
.end method
