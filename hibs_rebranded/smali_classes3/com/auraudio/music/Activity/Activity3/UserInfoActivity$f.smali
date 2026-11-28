.class public Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;->c5(I)V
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
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;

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
    .locals 2

    .line 1
    invoke-static {}, Lcom/auraudio/music/helpers/UserLoginJudgeHelper;->getInstance()Lcom/auraudio/music/helpers/UserLoginJudgeHelper;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;

    .line 6
    .line 7
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/helpers/UserLoginJudgeHelper;->JudgeCurrentUserAccountIsOuttime(Lcom/auraudio/music/smartplayer/user/Response;Landroid/app/Activity;)V

    .line 8
    .line 9
    .line 10
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 11
    .line 12
    const-string v0, "tag-n debug 3-23 change sex success"

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;

    .line 18
    .line 19
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;->S3(Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->sex()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    const/4 v0, 0x1

    .line 28
    if-ne p1, v0, :cond_0

    .line 29
    .line 30
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;

    .line 31
    .line 32
    iget-object v0, p1, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;->b:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 33
    .line 34
    const v1, 0x7f1303c6

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;

    .line 46
    .line 47
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;->S3(Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;)Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->sex()I

    .line 52
    .line 53
    .line 54
    move-result p1

    .line 55
    if-nez p1, :cond_1

    .line 56
    .line 57
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;

    .line 58
    .line 59
    iget-object v0, p1, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;->b:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 60
    .line 61
    const v1, 0x7f1307cf

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;

    .line 73
    .line 74
    iget-object v0, p1, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity;->b:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 75
    .line 76
    const v1, 0x7f1305e5

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    :goto_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v0, "tag-n debug 3-23 change sex failed"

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
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/UserInfoActivity$f;->a(Lcom/auraudio/music/smartplayer/user/Response;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
