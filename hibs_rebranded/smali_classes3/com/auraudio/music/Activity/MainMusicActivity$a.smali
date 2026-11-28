.class public Lcom/auraudio/music/Activity/MainMusicActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/userlogin/LoginUserUtils$Success;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/MainMusicActivity;->U3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/MainMusicActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/MainMusicActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/MainMusicActivity$a;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public badToken()V
    .locals 0

    return-void
.end method

.method public ctrlerror(I)V
    .locals 1

    .line 1
    new-instance p1, Landroid/content/Intent;

    .line 2
    .line 3
    sget-object v0, LP6/F1;->N:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/Activity/MainMusicActivity$a;->a:Lcom/auraudio/music/Activity/MainMusicActivity;

    .line 9
    .line 10
    invoke-static {v0}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0, p1}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public ctrlsuccess()V
    .locals 4

    .line 1
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/auraudio/music/smartplayer/event/UserLoginEvent;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    invoke-direct {v1, v2, v3}, Lcom/auraudio/music/smartplayer/event/UserLoginEvent;-><init>(Lcom/auraudio/music/smartplayer/user/HibyUser;Z)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
