.class public final synthetic Lz5/l0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroid/app/Activity;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;


# direct methods
.method public synthetic constructor <init>(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz5/l0;->a:Landroid/app/Activity;

    .line 5
    .line 6
    iput-object p2, p0, Lz5/l0;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lz5/l0;->a:Landroid/app/Activity;

    .line 2
    .line 3
    iget-object v1, p0, Lz5/l0;->b:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lz5/t0;->A(Landroid/app/Activity;Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
