.class public Ll5/n$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp4/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ll5/n;->updateDatas()V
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
.field public final synthetic a:Ll5/n;


# direct methods
.method public constructor <init>(Ll5/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ll5/n$a;->a:Ll5/n;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic b(Ll5/n$a;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ll5/n$a;->e()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Ll5/n$a;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ll5/n$a;->f(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Ll5/n$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ll5/n$a;->g()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic f(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ll5/n$a;->a:Ll5/n;

    .line 2
    .line 3
    iget-object v0, v0, Ll5/n;->c:Landroid/app/Activity;

    .line 4
    .line 5
    instance-of v1, v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v0, p0, Ll5/n$a;->a:Ll5/n;

    .line 15
    .line 16
    iget-object v0, v0, Ll5/n;->a:Ll5/l0$a;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-interface {v0, v1}, Ll5/l0$a;->a(Z)V

    .line 20
    .line 21
    .line 22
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
    iget-object v0, p0, Ll5/n$a;->a:Ll5/n;

    .line 2
    .line 3
    iget-object v0, v0, Ll5/n;->c:Landroid/app/Activity;

    .line 4
    .line 5
    instance-of v1, v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 10
    .line 11
    const-string v1, "loading..."

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/Activity/BaseActivity;->showLoaddingDialog(Ljava/lang/String;Z)V

    .line 15
    .line 16
    .line 17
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
    invoke-virtual {p0, p1}, Ll5/n$a;->h(Lt4/c2;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic e()V
    .locals 2

    .line 1
    iget-object v0, p0, Ll5/n$a;->a:Ll5/n;

    .line 2
    .line 3
    invoke-static {v0}, Ll5/n;->y(Ll5/n;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Ll5/n$a;->a:Ll5/n;

    .line 10
    .line 11
    iget-object v0, v0, Ll5/n;->a:Ll5/l0$a;

    .line 12
    .line 13
    invoke-interface {v0}, Ll5/l0$a;->clearData()V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Ll5/n$a;->a:Ll5/n;

    .line 17
    .line 18
    iget-object v1, v0, Ll5/n;->a:Ll5/l0$a;

    .line 19
    .line 20
    invoke-static {v0}, Ll5/n;->g(Ll5/n;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-interface {v1, v0}, Ll5/l0$a;->c(Ljava/util/List;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Ll5/n$a;->a:Ll5/n;

    .line 28
    .line 29
    iget-object v0, v0, Ll5/n;->c:Landroid/app/Activity;

    .line 30
    .line 31
    instance-of v1, v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 32
    .line 33
    if-eqz v1, :cond_1

    .line 34
    .line 35
    check-cast v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 36
    .line 37
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 38
    .line 39
    .line 40
    :cond_1
    iget-object v0, p0, Ll5/n$a;->a:Ll5/n;

    .line 41
    .line 42
    iget-object v0, v0, Ll5/n;->a:Ll5/l0$a;

    .line 43
    .line 44
    const/4 v1, 0x0

    .line 45
    invoke-interface {v0, v1}, Ll5/l0$a;->a(Z)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public h(Lt4/c2;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ll5/n$a;->a:Ll5/n;

    .line 2
    .line 3
    invoke-virtual {p1}, Lt4/c2;->b()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {v0, p1}, Ll5/n;->v(Ll5/n;Ljava/util/List;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Ll5/n$a;->a:Ll5/n;

    .line 11
    .line 12
    invoke-static {p1}, Ll5/n;->g(Ll5/n;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {p1, v0}, Ll5/n;->x(Ll5/n;Ljava/util/List;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {p1, v0}, Ll5/n;->w(Ll5/n;Ljava/util/List;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Ll5/n$a;->a:Ll5/n;

    .line 24
    .line 25
    iget-object p1, p1, Ll5/n;->c:Landroid/app/Activity;

    .line 26
    .line 27
    new-instance v0, Ll5/k;

    .line 28
    .line 29
    invoke-direct {v0, p0}, Ll5/k;-><init>(Ll5/n$a;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p2, p0, Ll5/n$a;->a:Ll5/n;

    .line 2
    .line 3
    iget-object p2, p2, Ll5/n;->c:Landroid/app/Activity;

    .line 4
    .line 5
    new-instance v0, Ll5/m;

    .line 6
    .line 7
    invoke-direct {v0, p0, p1}, Ll5/m;-><init>(Ll5/n$a;Ljava/lang/Throwable;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Ll5/n$a;->a:Ll5/n;

    .line 2
    .line 3
    iget-object v0, v0, Ll5/n;->c:Landroid/app/Activity;

    .line 4
    .line 5
    new-instance v1, Ll5/l;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Ll5/l;-><init>(Ll5/n$a;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
