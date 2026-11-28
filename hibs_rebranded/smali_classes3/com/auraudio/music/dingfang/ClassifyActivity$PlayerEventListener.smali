.class Lcom/auraudio/music/dingfang/ClassifyActivity$PlayerEventListener;
.super Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/ClassifyActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "PlayerEventListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;


# direct methods
.method private constructor <init>(Lcom/auraudio/music/dingfang/ClassifyActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    invoke-direct {p0}, Lcom/auraudio/music/smartplayer/SmartPlayer$SimplePlayerStateListener;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/dingfang/ClassifyActivity;Lcom/auraudio/music/dingfang/ClassifyActivity$1;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/ClassifyActivity$PlayerEventListener;-><init>(Lcom/auraudio/music/dingfang/ClassifyActivity;)V

    return-void
.end method


# virtual methods
.method public onPlayModeChanged(Lcom/auraudio/music/smartplayer/meta/PlayMode;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/ClassifyActivity$PlayerEventListener;->this$0:Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 2
    .line 3
    new-instance v0, Lcom/auraudio/music/dingfang/ClassifyActivity$PlayerEventListener$1;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/ClassifyActivity$PlayerEventListener$1;-><init>(Lcom/auraudio/music/dingfang/ClassifyActivity$PlayerEventListener;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
