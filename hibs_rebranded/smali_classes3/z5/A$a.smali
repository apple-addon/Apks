.class public Lz5/A$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu4/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lz5/A;->updateDatas()V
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
.field public final synthetic a:Lz5/A;


# direct methods
.method public constructor <init>(Lz5/A;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lz5/A$a;->a:Lz5/A;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic b(Lz5/A$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lz5/A$a;->e()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lz5/A$a;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lz5/A$a;->f(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Lz5/A$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lz5/A$a;->g()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic e()V
    .locals 2

    .line 1
    iget-object v0, p0, Lz5/A$a;->a:Lz5/A;

    .line 2
    .line 3
    iget-object v1, v0, Lz5/A;->a:Lz5/W0$a;

    .line 4
    .line 5
    invoke-static {v0}, Lz5/A;->v(Lz5/A;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v1, v0}, Lz5/W0$a;->c(Ljava/util/List;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lz5/A$a;->a:Lz5/A;

    .line 13
    .line 14
    iget-object v0, v0, Lz5/A;->c:Landroid/app/Activity;

    .line 15
    .line 16
    instance-of v1, v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 17
    .line 18
    if-eqz v1, :cond_0

    .line 19
    .line 20
    check-cast v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 23
    .line 24
    .line 25
    :cond_0
    iget-object v0, p0, Lz5/A$a;->a:Lz5/A;

    .line 26
    .line 27
    iget-object v0, v0, Lz5/A;->a:Lz5/W0$a;

    .line 28
    .line 29
    const/4 v1, 0x0

    .line 30
    invoke-interface {v0, v1}, Lz5/W0$a;->a(Z)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method private synthetic f(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lz5/A$a;->a:Lz5/A;

    .line 2
    .line 3
    iget-object v0, v0, Lz5/A;->c:Landroid/app/Activity;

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
    iget-object v0, p0, Lz5/A$a;->a:Lz5/A;

    .line 15
    .line 16
    iget-object v0, v0, Lz5/A;->a:Lz5/W0$a;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-interface {v0, v1}, Lz5/W0$a;->a(Z)V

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
    .locals 2

    .line 1
    iget-object v0, p0, Lz5/A$a;->a:Lz5/A;

    .line 2
    .line 3
    iget-object v0, v0, Lz5/A;->a:Lz5/W0$a;

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    invoke-interface {v0, v1}, Lz5/W0$a;->a(Z)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ly4/r;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lz5/A$a;->h(Ly4/r;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public h(Ly4/r;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lz5/A$a;->a:Lz5/A;

    .line 2
    .line 3
    invoke-virtual {p1}, Ly4/r;->b()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {v0, p1}, Lz5/A;->w(Lz5/A;Ljava/util/List;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lz5/A$a;->a:Lz5/A;

    .line 11
    .line 12
    invoke-static {p1}, Lz5/A;->v(Lz5/A;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {p1, v0}, Lz5/A;->y(Lz5/A;Ljava/util/List;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {p1, v0}, Lz5/A;->x(Lz5/A;Ljava/util/List;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lz5/A$a;->a:Lz5/A;

    .line 24
    .line 25
    iget-object p1, p1, Lz5/A;->c:Landroid/app/Activity;

    .line 26
    .line 27
    new-instance v0, Lz5/z;

    .line 28
    .line 29
    invoke-direct {v0, p0}, Lz5/z;-><init>(Lz5/A$a;)V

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
    iget-object p2, p0, Lz5/A$a;->a:Lz5/A;

    .line 2
    .line 3
    iget-object p2, p2, Lz5/A;->c:Landroid/app/Activity;

    .line 4
    .line 5
    new-instance v0, Lz5/x;

    .line 6
    .line 7
    invoke-direct {v0, p0, p1}, Lz5/x;-><init>(Lz5/A$a;Ljava/lang/Throwable;)V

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
    iget-object v0, p0, Lz5/A$a;->a:Lz5/A;

    .line 2
    .line 3
    iget-object v0, v0, Lz5/A;->c:Landroid/app/Activity;

    .line 4
    .line 5
    new-instance v1, Lz5/y;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Lz5/y;-><init>(Lz5/A$a;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
