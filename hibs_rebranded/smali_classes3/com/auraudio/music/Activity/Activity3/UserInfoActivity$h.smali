.class public Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;->d5(Ljava/io/File;)V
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
.field public final synthetic a:Ljava/io/File;

.field public final synthetic b:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;Ljava/io/File;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$h;->b:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$h;->a:Ljava/io/File;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/smartplayer/user/Response;)V
    .locals 3

    .line 1
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v1, "tag-n debug 3-23 uploadCover success!"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lcom/auraudio/music/helpers/UserLoginJudgeHelper;->getInstance()Lcom/auraudio/music/helpers/UserLoginJudgeHelper;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$h;->b:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;

    .line 13
    .line 14
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/helpers/UserLoginJudgeHelper;->JudgeCurrentUserAccountIsOuttime(Lcom/auraudio/music/smartplayer/user/Response;Landroid/app/Activity;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$h;->b:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;

    .line 18
    .line 19
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;->P3(Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;)V

    .line 20
    .line 21
    .line 22
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    new-instance v0, Lcom/auraudio/music/smartplayer/event/UserLoginEvent;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    const/4 v2, 0x1

    .line 30
    invoke-direct {v0, v1, v2}, Lcom/auraudio/music/smartplayer/event/UserLoginEvent;-><init>(Lcom/auraudio/music/smartplayer/user/HibyUser;Z)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    :try_start_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$h;->a:Ljava/io/File;

    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-eqz p1, :cond_0

    .line 43
    .line 44
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$h;->a:Ljava/io/File;

    .line 45
    .line 46
    invoke-virtual {p1}, Ljava/io/File;->delete()Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :catch_0
    move-exception p1

    .line 51
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 52
    .line 53
    .line 54
    :cond_0
    :goto_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v0, "tag-n debug 3-23 uploadCover Failed!"

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/user/Response;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$h;->a(Lcom/auraudio/music/smartplayer/user/Response;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
