.class public Lcom/auraudio/music/Activity/BaseActivity$m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/BaseActivity;->P2(Lcom/auraudio/music/smartplayer/player/IPlayer;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/smartplayer/player/IPlayer;

.field public final synthetic b:Lcom/auraudio/music/Activity/BaseActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/BaseActivity;Lcom/auraudio/music/smartplayer/player/IPlayer;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity$m;->b:Lcom/auraudio/music/Activity/BaseActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/BaseActivity$m;->a:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/BaseActivity$m;->b:Lcom/auraudio/music/Activity/BaseActivity;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/auraudio/music/Activity/BaseActivity$m;->a:Lcom/auraudio/music/smartplayer/player/IPlayer;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/auraudio/music/Activity/BaseActivity;->updateVolWindow(Lcom/auraudio/music/smartplayer/player/IPlayer;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
