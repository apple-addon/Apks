.class public Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->R3(Ljava/lang/String;Ljava/lang/String;)V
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
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$e;->b:Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$e;->a:Ljava/lang/String;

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
    .locals 2

    .line 1
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/Response;->getResultCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$e;->b:Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;

    .line 8
    .line 9
    iget-object p1, p1, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->e:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$e;->a:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/user/HibyUser;->setPwd(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$e;->b:Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;->A3(Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/Response;->getResultCode()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    const/16 v1, -0x11

    .line 27
    .line 28
    if-ne v0, v1, :cond_1

    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$e;->b:Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;

    .line 31
    .line 32
    new-instance v0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$e$a;

    .line 33
    .line 34
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$e$a;-><init>(Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$e;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 38
    .line 39
    .line 40
    const-string p1, "ChangePasswordActivity"

    .line 41
    .line 42
    const-string v0, "Update password failed, old password is wrong!"

    .line 43
    .line 44
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_1
    invoke-static {}, Lcom/auraudio/music/helpers/UserLoginJudgeHelper;->getInstance()Lcom/auraudio/music/helpers/UserLoginJudgeHelper;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$e;->b:Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity;

    .line 53
    .line 54
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/helpers/UserLoginJudgeHelper;->JudgeCurrentUserAccountIsOuttime(Lcom/auraudio/music/smartplayer/user/Response;Landroid/app/Activity;)V

    .line 55
    .line 56
    .line 57
    :goto_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 2
    .line 3
    .line 4
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 5
    .line 6
    const-string v0, "tag-n debug 3-23 change password failed!"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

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
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/ChangePasswordActivity$e;->a(Lcom/auraudio/music/smartplayer/user/Response;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
