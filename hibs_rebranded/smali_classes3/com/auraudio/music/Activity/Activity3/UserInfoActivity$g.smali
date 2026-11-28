.class public Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;->b5(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Lcom/auraudio/music/smartplayer/user/Response;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$g;->a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/smartplayer/user/Response;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/Response;->getResultCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lcom/auraudio/music/helpers/UserLoginJudgeHelper;->getInstance()Lcom/auraudio/music/helpers/UserLoginJudgeHelper;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$g;->a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;

    .line 12
    .line 13
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/helpers/UserLoginJudgeHelper;->JudgeCurrentUserAccountIsOuttime(Lcom/auraudio/music/smartplayer/user/Response;Landroid/app/Activity;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$g;->a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;

    .line 18
    .line 19
    iget-object v0, p1, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;->a:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 20
    .line 21
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;->S3(Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->name()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    new-instance v0, Lcom/auraudio/music/smartplayer/event/UserLoginEvent;

    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    const/4 v2, 0x1

    .line 40
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/smartplayer/event/UserLoginEvent;-><init>(Lcom/auraudio/music/smartplayer/user/HibyUser;Z)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    :goto_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v1, "tag-n debug 3-23 change sex failed"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/user/Response;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$g;->a(Lcom/auraudio/music/smartplayer/user/Response;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
