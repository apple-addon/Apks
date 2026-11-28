.class Lcom/auraudio/music/tools/AudioOption$30;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/AudioOption;->showSongInfo(Landroid/content/Context;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/view/View$OnClickListener;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$mContext:Landroid/content/Context;

.field final synthetic val$mDialog:LP6/A;


# direct methods
.method public constructor <init>(Landroid/content/Context;LP6/A;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/AudioOption$30;->val$mContext:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/tools/AudioOption$30;->val$mDialog:LP6/A;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onResult(ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V
    .locals 0

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/auraudio/music/tools/AudioOption$30;->val$mContext:Landroid/content/Context;

    .line 4
    .line 5
    iget-object p2, p0, Lcom/auraudio/music/tools/AudioOption$30;->val$mDialog:LP6/A;

    .line 6
    .line 7
    invoke-virtual {p3}, Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;->detail()Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;

    .line 8
    .line 9
    .line 10
    move-result-object p3

    .line 11
    invoke-static {p1, p2, p3}, Lcom/auraudio/music/tools/AudioOption;->access$1400(Landroid/content/Context;LP6/A;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioDetail;)V

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 16
    .line 17
    const-string p2, "Get AudioDetail failed , code < 0"

    .line 18
    .line 19
    invoke-virtual {p1, p2}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    :goto_0
    return-void
.end method
