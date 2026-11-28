.class public Lz5/P$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu4/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lz5/P;->updateDatas()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lu4/a<",
        "Ly4/r;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lz5/P;


# direct methods
.method public constructor <init>(Lz5/P;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lz5/P$a;->a:Lz5/P;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic b(Lz5/P$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lz5/P$a;->g()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lz5/P$a;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lz5/P$a;->f(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Lz5/P$a;Ly4/r;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lz5/P$a;->e(Ly4/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic e(Ly4/r;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    iget-object v0, p0, Lz5/P$a;->a:Lz5/P;

    .line 4
    .line 5
    invoke-static {v0}, Lz5/P;->H(Lz5/P;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lz5/P$a;->a:Lz5/P;

    .line 12
    .line 13
    invoke-static {v0}, Lz5/P;->G(Lz5/P;)Lz5/Y0$a;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0}, Lz5/Y0$a;->clearData()V

    .line 18
    .line 19
    .line 20
    :cond_0
    invoke-virtual {p1}, Ly4/r;->b()Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Ly4/d;

    .line 39
    .line 40
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    invoke-virtual {v2, v1}, Lu4/b;->G(Ly4/d;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v2

    .line 48
    iput-object v2, v1, Ly4/d;->Yb:Ljava/lang/String;

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_1
    iget-object v0, p0, Lz5/P$a;->a:Lz5/P;

    .line 52
    .line 53
    invoke-static {v0}, Lz5/P;->G(Lz5/P;)Lz5/Y0$a;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-interface {v0, p1}, Lz5/Y0$a;->E(Ljava/util/List;)V

    .line 58
    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_2
    iget-object p1, p0, Lz5/P$a;->a:Lz5/P;

    .line 62
    .line 63
    invoke-static {p1}, Lz5/P;->G(Lz5/P;)Lz5/Y0$a;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-interface {p1}, Lz5/Y0$a;->clearData()V

    .line 68
    .line 69
    .line 70
    invoke-static {}, Lx5/a;->j()Lx5/a;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p1}, Lx5/a;->a()Ljava/util/List;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    if-eqz v1, :cond_3

    .line 87
    .line 88
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    check-cast v1, Ly4/d;

    .line 93
    .line 94
    invoke-static {}, Lu4/b;->u()Lu4/b;

    .line 95
    .line 96
    .line 97
    move-result-object v2

    .line 98
    invoke-virtual {v2, v1}, Lu4/b;->G(Ly4/d;)Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    iput-object v2, v1, Ly4/d;->Yb:Ljava/lang/String;

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_3
    iget-object v0, p0, Lz5/P$a;->a:Lz5/P;

    .line 106
    .line 107
    invoke-static {v0}, Lz5/P;->G(Lz5/P;)Lz5/Y0$a;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-interface {v0, p1}, Lz5/Y0$a;->E(Ljava/util/List;)V

    .line 112
    .line 113
    .line 114
    :goto_2
    iget-object p1, p0, Lz5/P$a;->a:Lz5/P;

    .line 115
    .line 116
    invoke-static {p1}, Lz5/P;->F(Lz5/P;)Landroid/app/Activity;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    instance-of p1, p1, Lcom/auraudio/music/Activity/BaseActivity;

    .line 121
    .line 122
    if-eqz p1, :cond_4

    .line 123
    .line 124
    iget-object p1, p0, Lz5/P$a;->a:Lz5/P;

    .line 125
    .line 126
    invoke-static {p1}, Lz5/P;->F(Lz5/P;)Landroid/app/Activity;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    check-cast p1, Lcom/auraudio/music/Activity/BaseActivity;

    .line 131
    .line 132
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 133
    .line 134
    .line 135
    :cond_4
    return-void
.end method

.method private synthetic f(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lz5/P$a;->a:Lz5/P;

    .line 2
    .line 3
    invoke-static {v0}, Lz5/P;->F(Lz5/P;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    instance-of v0, v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lz5/P$a;->a:Lz5/P;

    .line 12
    .line 13
    invoke-static {v0}, Lz5/P;->F(Lz5/P;)Landroid/app/Activity;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 20
    .line 21
    .line 22
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    const-string v0, "Unauthorized"

    .line 33
    .line 34
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-nez v0, :cond_1

    .line 43
    .line 44
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    return-void
.end method

.method private synthetic g()V
    .locals 2

    .line 1
    iget-object v0, p0, Lz5/P$a;->a:Lz5/P;

    .line 2
    .line 3
    invoke-static {v0}, Lz5/P;->G(Lz5/P;)Lz5/Y0$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-interface {v0, v1}, Lz5/Y0$a;->a(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ly4/r;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lz5/P$a;->h(Ly4/r;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public h(Ly4/r;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lz5/P$a;->a:Lz5/P;

    .line 2
    .line 3
    invoke-static {v0}, Lz5/P;->G(Lz5/P;)Lz5/Y0$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-interface {v0, v1}, Lz5/Y0$a;->a(Z)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lz5/P$a;->a:Lz5/P;

    .line 12
    .line 13
    invoke-static {v0}, Lz5/P;->F(Lz5/P;)Landroid/app/Activity;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Lz5/O;

    .line 18
    .line 19
    invoke-direct {v1, p0, p1}, Lz5/O;-><init>(Lz5/P$a;Ly4/r;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p2, p0, Lz5/P$a;->a:Lz5/P;

    .line 2
    .line 3
    invoke-static {p2}, Lz5/P;->G(Lz5/P;)Lz5/Y0$a;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-interface {p2, v0}, Lz5/Y0$a;->a(Z)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p0, Lz5/P$a;->a:Lz5/P;

    .line 12
    .line 13
    invoke-static {p2}, Lz5/P;->F(Lz5/P;)Landroid/app/Activity;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    new-instance v0, Lz5/N;

    .line 18
    .line 19
    invoke-direct {v0, p0, p1}, Lz5/N;-><init>(Lz5/P$a;Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Lz5/P$a;->a:Lz5/P;

    .line 2
    .line 3
    invoke-static {v0}, Lz5/P;->F(Lz5/P;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lz5/M;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lz5/M;-><init>(Lz5/P$a;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
