.class public LM6/x$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/meta/playlist/v2/HibyCookCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM6/x;->n2()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field public final synthetic b:LM6/x;


# direct methods
.method public constructor <init>(LM6/x;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LM6/x$b;->b:LM6/x;

    .line 2
    .line 3
    iput-object p2, p0, LM6/x$b;->a:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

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
    .locals 2

    .line 1
    iget-object v0, p0, LM6/x$b;->b:LM6/x;

    .line 2
    .line 3
    iget-object v0, v0, LM6/x;->v:Landroid/os/Handler;

    .line 4
    .line 5
    new-instance v1, LM6/x$b$a;

    .line 6
    .line 7
    invoke-direct {v1, p0, p1, p2, p3}, LM6/x$b$a;-><init>(LM6/x$b;ILcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Lcom/auraudio/music/smartplayer/meta/playlist/v2/CookedAudioInfo;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    return-void
.end method
