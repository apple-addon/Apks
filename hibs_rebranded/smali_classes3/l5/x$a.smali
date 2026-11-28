.class public Ll5/x$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp4/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ll5/x;->updateDatas()V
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
.field public final synthetic a:Ll5/x;


# direct methods
.method public constructor <init>(Ll5/x;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ll5/x$a;->a:Ll5/x;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic b(Ll5/x$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ll5/x$a;->e()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Ll5/x$a;Lt4/c2;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ll5/x$a;->d(Lt4/c2;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic d(Lt4/c2;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ll5/x$a;->a:Ll5/x;

    .line 2
    .line 3
    invoke-static {v0}, Ll5/x;->w(Ll5/x;)Ll5/o0$a;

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
    invoke-interface {v0, p1}, Ll5/o0$a;->f(Ljava/util/List;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Ll5/x$a;->a:Ll5/x;

    .line 15
    .line 16
    invoke-static {p1}, Ll5/x;->v(Ll5/x;)Landroid/app/Activity;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lcom/auraudio/music/emby/activity/ArtistInfoActivity;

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
    iget-object v0, p0, Ll5/x$a;->a:Ll5/x;

    .line 2
    .line 3
    invoke-static {v0}, Ll5/x;->v(Ll5/x;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/auraudio/music/emby/activity/ArtistInfoActivity;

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
    invoke-virtual {p0, p1}, Ll5/x$a;->f(Lt4/c2;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public f(Lt4/c2;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ll5/x$a;->a:Ll5/x;

    .line 2
    .line 3
    invoke-static {v0}, Ll5/x;->v(Ll5/x;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ll5/w;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1}, Ll5/w;-><init>(Ll5/x$a;Lt4/c2;)V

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
    iget-object p2, p0, Ll5/x$a;->a:Ll5/x;

    .line 9
    .line 10
    invoke-static {p2}, Ll5/x;->v(Ll5/x;)Landroid/app/Activity;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    check-cast p2, Lcom/auraudio/music/emby/activity/ArtistInfoActivity;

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
    iget-object v0, p0, Ll5/x$a;->a:Ll5/x;

    .line 2
    .line 3
    invoke-static {v0}, Ll5/x;->v(Ll5/x;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ll5/v;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Ll5/v;-><init>(Ll5/x$a;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
