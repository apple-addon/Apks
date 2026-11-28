.class public Ll5/j$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp4/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ll5/j;->updateDatas()V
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
.field public final synthetic a:Lcom/auraudio/music/emby/activity/AlbumInfoActivity$f;

.field public final synthetic b:Ll5/j;


# direct methods
.method public constructor <init>(Ll5/j;Lcom/auraudio/music/emby/activity/AlbumInfoActivity$f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ll5/j$a;->b:Ll5/j;

    .line 2
    .line 3
    iput-object p2, p0, Ll5/j$a;->a:Lcom/auraudio/music/emby/activity/AlbumInfoActivity$f;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic b(Ll5/j$a;Lt4/c2;Lcom/auraudio/music/emby/activity/AlbumInfoActivity$f;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Ll5/j$a;->e(Lt4/c2;Lcom/auraudio/music/emby/activity/AlbumInfoActivity$f;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Ll5/j$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ll5/j$a;->g()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Ll5/j$a;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ll5/j$a;->f(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic g()V
    .locals 3

    .line 1
    iget-object v0, p0, Ll5/j$a;->b:Ll5/j;

    .line 2
    .line 3
    invoke-static {v0}, Ll5/j;->B(Ll5/j;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/emby/activity/AlbumInfoActivity;

    .line 8
    .line 9
    const-string v1, "loading..."

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/Activity/BaseActivity;->showLoaddingDialog(Ljava/lang/String;Z)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lt4/c2;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ll5/j$a;->h(Lt4/c2;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic e(Lt4/c2;Lcom/auraudio/music/emby/activity/AlbumInfoActivity$f;)V
    .locals 3

    .line 1
    iget-object v0, p0, Ll5/j$a;->b:Ll5/j;

    .line 2
    .line 3
    invoke-static {v0}, Ll5/j;->C(Ll5/j;)Ll5/m0$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Lt4/c2;->b()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {v0, p1}, Ll5/m0$a;->f(Ljava/util/List;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Ll5/j$a;->b:Ll5/j;

    .line 15
    .line 16
    invoke-static {p1}, Ll5/j;->C(Ll5/j;)Ll5/m0$a;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget-object v0, p2, Lcom/auraudio/music/emby/activity/AlbumInfoActivity$f;->b:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v1, p2, Lcom/auraudio/music/emby/activity/AlbumInfoActivity$f;->d:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v2, p2, Lcom/auraudio/music/emby/activity/AlbumInfoActivity$f;->e:Ljava/lang/String;

    .line 25
    .line 26
    iget-object p2, p2, Lcom/auraudio/music/emby/activity/AlbumInfoActivity$f;->f:Ljava/lang/String;

    .line 27
    .line 28
    invoke-interface {p1, v0, v1, v2, p2}, Ll5/m0$a;->v(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iget-object p1, p0, Ll5/j$a;->b:Ll5/j;

    .line 32
    .line 33
    invoke-static {p1}, Ll5/j;->B(Ll5/j;)Landroid/app/Activity;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Lcom/auraudio/music/emby/activity/AlbumInfoActivity;

    .line 38
    .line 39
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 40
    .line 41
    .line 42
    return-void
.end method

.method public final synthetic f(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ll5/j$a;->b:Ll5/j;

    .line 2
    .line 3
    invoke-static {v0}, Ll5/j;->B(Ll5/j;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/emby/activity/AlbumInfoActivity;

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_0

    .line 21
    .line 22
    const-string v0, "Unauthorized"

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_0

    .line 33
    .line 34
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-static {v0, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    :cond_0
    return-void
.end method

.method public h(Lt4/c2;)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Lt4/c2;->b()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lt4/f;

    .line 20
    .line 21
    invoke-static {}, Lp4/b;->l()Lp4/b;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {v2, v1}, Lp4/b;->r(Lt4/f;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    iput-object v2, v1, Lt4/f;->qc:Ljava/lang/String;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget-object v0, p0, Ll5/j$a;->b:Ll5/j;

    .line 33
    .line 34
    invoke-static {v0}, Ll5/j;->B(Ll5/j;)Landroid/app/Activity;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget-object v1, p0, Ll5/j$a;->a:Lcom/auraudio/music/emby/activity/AlbumInfoActivity$f;

    .line 39
    .line 40
    new-instance v2, Ll5/g;

    .line 41
    .line 42
    invoke-direct {v2, p0, p1, v1}, Ll5/g;-><init>(Ll5/j$a;Lt4/c2;Lcom/auraudio/music/emby/activity/AlbumInfoActivity$f;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p2, p0, Ll5/j$a;->b:Ll5/j;

    .line 2
    .line 3
    invoke-static {p2}, Ll5/j;->B(Ll5/j;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    new-instance v0, Ll5/h;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, Ll5/h;-><init>(Ll5/j$a;Ljava/lang/Throwable;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p2, v0}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Ll5/j$a;->b:Ll5/j;

    .line 2
    .line 3
    invoke-static {v0}, Ll5/j;->B(Ll5/j;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ll5/i;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Ll5/i;-><init>(Ll5/j$a;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
