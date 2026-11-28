.class public final synthetic Lz5/m0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

.field public final synthetic b:Landroid/app/Activity;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/app/Activity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz5/m0;->a:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 5
    .line 6
    iput-object p2, p0, Lz5/m0;->b:Landroid/app/Activity;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lz5/m0;->a:Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;

    .line 2
    .line 3
    iget-object v1, p0, Lz5/m0;->b:Landroid/app/Activity;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lz5/t0;->x(Lcom/auraudio/music/smartplayer/meta/playlist/v2/AudioInfo;Landroid/app/Activity;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
