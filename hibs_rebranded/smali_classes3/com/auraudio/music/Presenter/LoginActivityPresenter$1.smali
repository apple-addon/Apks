.class Lcom/auraudio/music/Presenter/LoginActivityPresenter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/LoginActivityPresenter;->onClickLoginButton(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/auraudio/music/smartplayer/user/Callback<",
        "Lcom/auraudio/music/smartplayer/user/HibyUser;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mView:Lt5/D$a;

    .line 4
    .line 5
    invoke-interface {v0}, Lt5/D$a;->t1()V

    .line 6
    .line 7
    .line 8
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/exception/AccountNotValidException;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 13
    .line 14
    iget-object v0, v0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 15
    .line 16
    const v1, 0x7f13077e

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/exception/PassworkNotValidException;

    .line 28
    .line 29
    const v1, 0x7f13028b

    .line 30
    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 35
    .line 36
    iget-object v0, v0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/exception/LoginFailedException;

    .line 47
    .line 48
    if-eqz v0, :cond_2

    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 51
    .line 52
    iget-object v0, v0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 53
    .line 54
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    instance-of v0, p1, Lcom/auraudio/music/smartplayer/exception/NoSuchUserException;

    .line 63
    .line 64
    if-eqz v0, :cond_3

    .line 65
    .line 66
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 67
    .line 68
    iget-object v0, v0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 69
    .line 70
    const v1, 0x7f130293

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :cond_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    const-string v1, "Email invalid"

    .line 86
    .line 87
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-eqz v0, :cond_4

    .line 92
    .line 93
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 94
    .line 95
    iget-object v0, v0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 96
    .line 97
    const v1, 0x7f130255

    .line 98
    .line 99
    .line 100
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v1

    .line 104
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_4
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    .line 109
    .line 110
    iget-object v0, v0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    .line 111
    .line 112
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-static {v0, v1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 117
    .line 118
    .line 119
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->printStackTrace()V

    .line 120
    .line 121
    .line 122
    return-void
.end method

.method public onSuccess(Lcom/auraudio/music/smartplayer/user/HibyUser;)V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    iget-object v0, v0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mView:Lt5/D$a;

    invoke-interface {v0}, Lt5/D$a;->t1()V

    .line 3
    new-instance v0, Landroid/content/Intent;

    sget-object v1, LP6/F1;->M:Ljava/lang/String;

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 4
    iget-object v1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    iget-object v1, v1, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    invoke-static {v1}, LK0/a;->b(Landroid/content/Context;)LK0/a;

    move-result-object v1

    invoke-virtual {v1, v0}, LK0/a;->d(Landroid/content/Intent;)Z

    .line 5
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    iget-object v0, v0, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->mActivity:Landroid/app/Activity;

    invoke-static {v0}, Lcom/auraudio/music/tools/Util;->checkIsLanShow(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 6
    iget-object v0, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    invoke-static {v0, p1}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->access$000(Lcom/auraudio/music/Presenter/LoginActivityPresenter;Lcom/auraudio/music/smartplayer/user/HibyUser;)V

    .line 7
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/LoginActivityPresenter$1;->this$0:Lcom/auraudio/music/Presenter/LoginActivityPresenter;

    invoke-static {p1}, Lcom/auraudio/music/Presenter/LoginActivityPresenter;->access$100(Lcom/auraudio/music/Presenter/LoginActivityPresenter;)V

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/smartplayer/user/HibyUser;

    invoke-virtual {p0, p1}, Lcom/auraudio/music/Presenter/LoginActivityPresenter$1;->onSuccess(Lcom/auraudio/music/smartplayer/user/HibyUser;)V

    return-void
.end method
