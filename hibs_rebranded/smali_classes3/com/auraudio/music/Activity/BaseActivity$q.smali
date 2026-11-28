.class public Lcom/auraudio/music/Activity/BaseActivity$q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/player/IPlayer$BaseStateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/BaseActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/BaseActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/BaseActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity$q;->a:Lcom/auraudio/music/Activity/BaseActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onConnectionStateChange(Lcom/auraudio/music/smartplayer/player/IPlayer;Lcom/auraudio/music/smartplayer/player/IPlayer$ConnectionState;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity$q;->a:Lcom/auraudio/music/Activity/BaseActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->isTopActivity(Landroid/app/Activity;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/BaseActivity$q;->a:Lcom/auraudio/music/Activity/BaseActivity;

    .line 11
    .line 12
    sget-object v0, Lcom/auraudio/music/smartplayer/player/IPlayer$ConnectionState;->Reconnecting:Lcom/auraudio/music/smartplayer/player/IPlayer$ConnectionState;

    .line 13
    .line 14
    if-ne p2, v0, :cond_1

    .line 15
    .line 16
    const/4 p2, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/4 p2, 0x0

    .line 19
    :goto_0
    invoke-static {p1, p2}, Lcom/auraudio/music/Activity/BaseActivity;->access$300(Lcom/auraudio/music/Activity/BaseActivity;Z)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public onVolumeChange(Lcom/auraudio/music/smartplayer/player/IPlayer;I)V
    .locals 0

    .line 1
    iget-object p2, p0, Lcom/auraudio/music/Activity/BaseActivity$q;->a:Lcom/auraudio/music/Activity/BaseActivity;

    .line 2
    .line 3
    invoke-static {p2}, Lcom/auraudio/music/tools/SmartPlayerApplication;->isTopActivity(Landroid/app/Activity;)Z

    .line 4
    .line 5
    .line 6
    move-result p2

    .line 7
    if-nez p2, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-object p2, p0, Lcom/auraudio/music/Activity/BaseActivity$q;->a:Lcom/auraudio/music/Activity/BaseActivity;

    .line 11
    .line 12
    invoke-static {p2, p1}, Lcom/auraudio/music/Activity/BaseActivity;->access$200(Lcom/auraudio/music/Activity/BaseActivity;Lcom/auraudio/music/smartplayer/player/IPlayer;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
