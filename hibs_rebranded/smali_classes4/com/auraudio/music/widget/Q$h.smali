.class public Lcom/auraudio/music/widget/Q$h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/user/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/widget/Q;->p0(I)V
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
.field public final synthetic a:Lcom/auraudio/music/widget/Q;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/widget/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/widget/Q$h;->a:Lcom/auraudio/music/widget/Q;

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
    iget-object v1, p0, Lcom/auraudio/music/widget/Q$h;->a:Lcom/auraudio/music/widget/Q;

    .line 6
    .line 7
    iget-object v1, v1, Lcom/auraudio/music/widget/Q;->b:Landroid/app/Activity;

    .line 8
    .line 9
    invoke-virtual {v0, p1, v1}, Lcom/auraudio/music/helpers/UserLoginJudgeHelper;->JudgeCurrentUserAccountIsOuttime(Lcom/auraudio/music/smartplayer/user/Response;Landroid/app/Activity;)V

    .line 10
    .line 11
    .line 12
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 13
    .line 14
    const-string v0, "tag-n debug 3-23 change sex success"

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/auraudio/music/widget/Q$h;->a:Lcom/auraudio/music/widget/Q;

    .line 20
    .line 21
    iget-object p1, p1, Lcom/auraudio/music/widget/Q;->j:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 22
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
    iget-object p1, p0, Lcom/auraudio/music/widget/Q$h;->a:Lcom/auraudio/music/widget/Q;

    .line 31
    .line 32
    iget-object v0, p1, Lcom/auraudio/music/widget/Q;->g:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 33
    .line 34
    iget-object p1, p1, Lcom/auraudio/music/widget/Q;->a:Landroid/content/Context;

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const v1, 0x7f1303c6

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/widget/Q$h;->a:Lcom/auraudio/music/widget/Q;

    .line 52
    .line 53
    iget-object p1, p1, Lcom/auraudio/music/widget/Q;->j:Lcom/auraudio/music/smartplayer/user/HibyUser;

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/auraudio/music/smartplayer/user/HibyUser;->sex()I

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-nez p1, :cond_1

    .line 60
    .line 61
    iget-object p1, p0, Lcom/auraudio/music/widget/Q$h;->a:Lcom/auraudio/music/widget/Q;

    .line 62
    .line 63
    iget-object v0, p1, Lcom/auraudio/music/widget/Q;->g:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 64
    .line 65
    iget-object p1, p1, Lcom/auraudio/music/widget/Q;->a:Landroid/content/Context;

    .line 66
    .line 67
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    const v1, 0x7f1307cf

    .line 72
    .line 73
    .line 74
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/widget/Q$h;->a:Lcom/auraudio/music/widget/Q;

    .line 83
    .line 84
    iget-object v0, p1, Lcom/auraudio/music/widget/Q;->g:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 85
    .line 86
    iget-object p1, p1, Lcom/auraudio/music/widget/Q;->a:Landroid/content/Context;

    .line 87
    .line 88
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 89
    .line 90
    .line 91
    move-result-object p1

    .line 92
    const v1, 0x7f1305e5

    .line 93
    .line 94
    .line 95
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/widgets/UserInfoItem3;->setinfo(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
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
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/Q$h;->a(Lcom/auraudio/music/smartplayer/user/Response;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
