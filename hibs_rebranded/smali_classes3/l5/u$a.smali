.class public Ll5/u$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp4/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ll5/u;->updateDatas()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lp4/c<",
        "Lt4/c2;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ll5/u;


# direct methods
.method public constructor <init>(Ll5/u;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ll5/u$a;->a:Ll5/u;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic b(Ll5/u$a;Lt4/c2;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ll5/u$a;->e(Lt4/c2;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Ll5/u$a;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ll5/u$a;->f(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Ll5/u$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ll5/u$a;->g()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic f(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ll5/u$a;->a:Ll5/u;

    .line 2
    .line 3
    invoke-static {v0}, Ll5/u;->x(Ll5/u;)Landroid/app/Activity;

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
    iget-object v0, p0, Ll5/u$a;->a:Ll5/u;

    .line 12
    .line 13
    invoke-static {v0}, Ll5/u;->x(Ll5/u;)Landroid/app/Activity;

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
    .locals 3

    .line 1
    iget-object v0, p0, Ll5/u$a;->a:Ll5/u;

    .line 2
    .line 3
    invoke-static {v0}, Ll5/u;->y(Ll5/u;)Ll5/n0$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-interface {v0, v1}, Ll5/n0$a;->a(Z)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Ll5/u$a;->a:Ll5/u;

    .line 12
    .line 13
    invoke-static {v0}, Ll5/u;->x(Ll5/u;)Landroid/app/Activity;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    instance-of v0, v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Ll5/u$a;->a:Ll5/u;

    .line 22
    .line 23
    invoke-static {v0}, Ll5/u;->x(Ll5/u;)Landroid/app/Activity;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 28
    .line 29
    const-string v2, "loading..."

    .line 30
    .line 31
    invoke-virtual {v0, v2, v1}, Lcom/auraudio/music/Activity/BaseActivity;->showLoaddingDialog(Ljava/lang/String;Z)V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lt4/c2;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ll5/u$a;->h(Lt4/c2;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic e(Lt4/c2;)V
    .locals 3

    .line 1
    iget-object v0, p0, Ll5/u$a;->a:Ll5/u;

    .line 2
    .line 3
    invoke-static {v0}, Ll5/u;->z(Ll5/u;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Ll5/u$a;->a:Ll5/u;

    .line 10
    .line 11
    invoke-static {v0}, Ll5/u;->y(Ll5/u;)Ll5/n0$a;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-interface {v0}, Ll5/n0$a;->clearData()V

    .line 16
    .line 17
    .line 18
    :cond_0
    invoke-virtual {p1}, Lt4/c2;->b()Ljava/util/List;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Lt4/f;

    .line 37
    .line 38
    invoke-static {}, Lp4/b;->l()Lp4/b;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    invoke-virtual {v2, v1}, Lp4/b;->r(Lt4/f;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    iput-object v2, v1, Lt4/f;->qc:Ljava/lang/String;

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    iget-object v0, p0, Ll5/u$a;->a:Ll5/u;

    .line 50
    .line 51
    invoke-static {v0}, Ll5/u;->y(Ll5/u;)Ll5/n0$a;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-interface {v0, p1}, Ll5/n0$a;->E(Ljava/util/List;)V

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Ll5/u$a;->a:Ll5/u;

    .line 59
    .line 60
    invoke-static {p1}, Ll5/u;->x(Ll5/u;)Landroid/app/Activity;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    instance-of p1, p1, Lcom/auraudio/music/Activity/BaseActivity;

    .line 65
    .line 66
    if-eqz p1, :cond_2

    .line 67
    .line 68
    iget-object p1, p0, Ll5/u$a;->a:Ll5/u;

    .line 69
    .line 70
    invoke-static {p1}, Ll5/u;->x(Ll5/u;)Landroid/app/Activity;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    check-cast p1, Lcom/auraudio/music/Activity/BaseActivity;

    .line 75
    .line 76
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 77
    .line 78
    .line 79
    :cond_2
    return-void
.end method

.method public h(Lt4/c2;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ll5/u$a;->a:Ll5/u;

    .line 2
    .line 3
    invoke-static {v0}, Ll5/u;->y(Ll5/u;)Ll5/n0$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-interface {v0, v1}, Ll5/n0$a;->a(Z)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Ll5/u$a;->a:Ll5/u;

    .line 12
    .line 13
    invoke-static {v0}, Ll5/u;->x(Ll5/u;)Landroid/app/Activity;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Ll5/s;

    .line 18
    .line 19
    invoke-direct {v1, p0, p1}, Ll5/s;-><init>(Ll5/u$a;Lt4/c2;)V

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
    iget-object p2, p0, Ll5/u$a;->a:Ll5/u;

    .line 2
    .line 3
    invoke-static {p2}, Ll5/u;->y(Ll5/u;)Ll5/n0$a;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-interface {p2, v0}, Ll5/n0$a;->a(Z)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p0, Ll5/u$a;->a:Ll5/u;

    .line 12
    .line 13
    invoke-static {p2}, Ll5/u;->x(Ll5/u;)Landroid/app/Activity;

    .line 14
    .line 15
    .line 16
    move-result-object p2

    .line 17
    new-instance v0, Ll5/r;

    .line 18
    .line 19
    invoke-direct {v0, p0, p1}, Ll5/r;-><init>(Ll5/u$a;Ljava/lang/Throwable;)V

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
    iget-object v0, p0, Ll5/u$a;->a:Ll5/u;

    .line 2
    .line 3
    invoke-static {v0}, Ll5/u;->x(Ll5/u;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ll5/t;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Ll5/t;-><init>(Ll5/u$a;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
