.class public Lz5/Y$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu4/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lz5/Y;->updateDatas()V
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
.field public final synthetic a:Lz5/Y;


# direct methods
.method public constructor <init>(Lz5/Y;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lz5/Y$a;->a:Lz5/Y;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic b(Lz5/Y$a;Ly4/r;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lz5/Y$a;->d(Ly4/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lz5/Y$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lz5/Y$a;->e()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic d(Ly4/r;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lz5/Y$a;->a:Lz5/Y;

    .line 2
    .line 3
    invoke-static {v0}, Lz5/Y;->w(Lz5/Y;)Lz5/a1$a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {p1}, Ly4/r;->b()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {v0, p1}, Lz5/a1$a;->f(Ljava/util/List;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lz5/Y$a;->a:Lz5/Y;

    .line 15
    .line 16
    invoke-static {p1}, Lz5/Y;->v(Lz5/Y;)Landroid/app/Activity;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method private synthetic e()V
    .locals 3

    .line 1
    iget-object v0, p0, Lz5/Y$a;->a:Lz5/Y;

    .line 2
    .line 3
    invoke-static {v0}, Lz5/Y;->v(Lz5/Y;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;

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
    check-cast p1, Ly4/r;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lz5/Y$a;->f(Ly4/r;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public f(Ly4/r;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lz5/Y$a;->a:Lz5/Y;

    .line 2
    .line 3
    invoke-static {v0}, Lz5/Y;->v(Lz5/Y;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lz5/X;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1}, Lz5/X;-><init>(Lz5/Y$a;Ly4/r;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method

.method public onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    invoke-static {p2}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p2, p0, Lz5/Y$a;->a:Lz5/Y;

    .line 9
    .line 10
    invoke-static {p2}, Lz5/Y;->v(Lz5/Y;)Landroid/app/Activity;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    check-cast p2, Lcom/auraudio/music/jellyfin/activity/ArtistInfoActivity;

    .line 15
    .line 16
    invoke-virtual {p2}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 17
    .line 18
    .line 19
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    invoke-virtual {p1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    invoke-static {p2, p1}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Lz5/Y$a;->a:Lz5/Y;

    .line 2
    .line 3
    invoke-static {v0}, Lz5/Y;->v(Lz5/Y;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lz5/W;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Lz5/W;-><init>(Lz5/Y$a;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
