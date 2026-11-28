.class public Ll5/I$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp4/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ll5/I;->updateDatas()V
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
.field public final synthetic a:Ll5/I;


# direct methods
.method public constructor <init>(Ll5/I;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ll5/I$a;->a:Ll5/I;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic b(Ll5/I$a;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ll5/I$a;->h(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Ll5/I$a;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ll5/I$a;->g(Ljava/util/List;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Ll5/I$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ll5/I$a;->i()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic e(Ll5/I$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ll5/I$a;->f()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic f()V
    .locals 2

    .line 1
    iget-object v0, p0, Ll5/I$a;->a:Ll5/I;

    .line 2
    .line 3
    iget-object v0, v0, Ll5/I;->b:Landroid/app/Activity;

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
    return-void
.end method

.method private synthetic i()V
    .locals 3

    .line 1
    iget-object v0, p0, Ll5/I$a;->a:Ll5/I;

    .line 2
    .line 3
    iget-object v0, v0, Ll5/I;->b:Landroid/app/Activity;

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
    invoke-virtual {p0, p1}, Ll5/I$a;->j(Lt4/c2;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic g(Ljava/util/List;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ll5/I$a;->a:Ll5/I;

    .line 2
    .line 3
    invoke-static {v0}, Ll5/I;->B(Ll5/I;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Ll5/I$a;->a:Ll5/I;

    .line 10
    .line 11
    iget-object v0, v0, Ll5/I;->a:Ll5/p0$a;

    .line 12
    .line 13
    invoke-interface {v0}, Ll5/p0$a;->clearData()V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Ll5/I$a;->a:Ll5/I;

    .line 17
    .line 18
    iget-object v0, v0, Ll5/I;->a:Ll5/p0$a;

    .line 19
    .line 20
    invoke-interface {v0, p1}, Ll5/p0$a;->c(Ljava/util/List;)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Ll5/I$a;->a:Ll5/I;

    .line 24
    .line 25
    iget-object p1, p1, Ll5/I;->b:Landroid/app/Activity;

    .line 26
    .line 27
    instance-of v0, p1, Lcom/auraudio/music/Activity/BaseActivity;

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    check-cast p1, Lcom/auraudio/music/Activity/BaseActivity;

    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 34
    .line 35
    .line 36
    :cond_1
    iget-object p1, p0, Ll5/I$a;->a:Ll5/I;

    .line 37
    .line 38
    iget-object p1, p1, Ll5/I;->a:Ll5/p0$a;

    .line 39
    .line 40
    const/4 v0, 0x0

    .line 41
    invoke-interface {p1, v0}, Ll5/p0$a;->a(Z)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public final synthetic h(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ll5/I$a;->a:Ll5/I;

    .line 2
    .line 3
    iget-object v0, v0, Ll5/I;->b:Landroid/app/Activity;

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
    iget-object v0, p0, Ll5/I$a;->a:Ll5/I;

    .line 15
    .line 16
    iget-object v0, v0, Ll5/I;->a:Ll5/p0$a;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-interface {v0, v1}, Ll5/p0$a;->a(Z)V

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

.method public j(Lt4/c2;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ll5/I$a;->a:Ll5/I;

    .line 2
    .line 3
    iget-object v0, v0, Ll5/I;->b:Landroid/app/Activity;

    .line 4
    .line 5
    new-instance v1, Ll5/G;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Ll5/G;-><init>(Ll5/I$a;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    invoke-virtual {p1}, Lt4/c2;->b()Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 23
    .line 24
    invoke-virtual {p1}, Lt4/c2;->b()Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Ll5/I$a;->a:Ll5/I;

    .line 32
    .line 33
    invoke-static {p1, v0}, Ll5/I;->A(Ll5/I;Ljava/util/List;)Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iput-object v1, p1, Ll5/I;->d:Ljava/util/List;

    .line 38
    .line 39
    iget-object p1, p0, Ll5/I$a;->a:Ll5/I;

    .line 40
    .line 41
    iget-object p1, p1, Ll5/I;->b:Landroid/app/Activity;

    .line 42
    .line 43
    new-instance v1, Ll5/H;

    .line 44
    .line 45
    invoke-direct {v1, p0, v0}, Ll5/H;-><init>(Ll5/I$a;Ljava/util/List;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 49
    .line 50
    .line 51
    :cond_1
    :goto_0
    return-void
.end method

.method public onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p2, p0, Ll5/I$a;->a:Ll5/I;

    .line 2
    .line 3
    iget-object p2, p2, Ll5/I;->b:Landroid/app/Activity;

    .line 4
    .line 5
    new-instance v0, Ll5/F;

    .line 6
    .line 7
    invoke-direct {v0, p0, p1}, Ll5/F;-><init>(Ll5/I$a;Ljava/lang/Throwable;)V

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
    iget-object v0, p0, Ll5/I$a;->a:Ll5/I;

    .line 2
    .line 3
    iget-object v0, v0, Ll5/I;->b:Landroid/app/Activity;

    .line 4
    .line 5
    new-instance v1, Ll5/E;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Ll5/E;-><init>(Ll5/I$a;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
