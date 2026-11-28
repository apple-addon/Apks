.class public final synthetic LJ4/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/p;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;


# direct methods
.method public synthetic constructor <init>(LJ4/p;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/o;->a:LJ4/p;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/o;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LJ4/o;->a:LJ4/p;

    .line 2
    .line 3
    iget-object v1, p0, LJ4/o;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 4
    .line 5
    invoke-static {v0, v1}, LJ4/p;->b(LJ4/p;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
