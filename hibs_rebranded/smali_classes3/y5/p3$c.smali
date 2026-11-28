.class public Ly5/p3$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu4/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly5/p3;->lazyFetchData()V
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
.field public final synthetic a:Ly5/p3;


# direct methods
.method public constructor <init>(Ly5/p3;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly5/p3$c;->a:Ly5/p3;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic b(Ly5/p3$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ly5/p3$c;->g()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Ly5/p3$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ly5/p3$c;->f()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Ly5/p3$c;Ly4/r;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ly5/p3$c;->e(Ly4/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic e(Ly4/r;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ly5/p3$c;->a:Ly5/p3;

    .line 2
    .line 3
    invoke-static {v0}, Ly5/p3;->M1(Ly5/p3;)LK6/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LK6/b;->clearData()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Ly5/p3$c;->a:Ly5/p3;

    .line 11
    .line 12
    invoke-static {v0}, Ly5/p3;->M1(Ly5/p3;)LK6/a;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p1}, Ly4/r;->b()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, LK6/b;->addData(Ljava/util/List;)V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Ly5/p3$c;->a:Ly5/p3;

    .line 24
    .line 25
    invoke-static {v0}, Ly5/p3;->N1(Ly5/p3;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Ly5/p3$c;->a:Ly5/p3;

    .line 29
    .line 30
    invoke-static {v0}, Ly5/p3;->O1(Ly5/p3;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Ly4/r;->b()Ljava/util/List;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_0

    .line 42
    .line 43
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-static {}, Lcom/auraudio/music/tools/ResourcesUtil;->getInstance()Lcom/auraudio/music/tools/ResourcesUtil;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-static {}, Lcom/auraudio/music/tools/SmartPlayerApplication;->getInstance()Lcom/auraudio/music/tools/SmartPlayerApplication;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {v0, v1}, Lcom/auraudio/music/tools/ResourcesUtil;->getResources(Landroid/content/Context;)Landroid/content/res/Resources;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    const v1, 0x7f1305a9

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ToastTool;->showToast(Landroid/content/Context;Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    :cond_0
    return-void
.end method

.method private synthetic f()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly5/p3$c;->a:Ly5/p3;

    .line 2
    .line 3
    invoke-static {v0}, Ly5/p3;->G1(Ly5/p3;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Ly5/p3$c;->a:Ly5/p3;

    .line 7
    .line 8
    invoke-static {v0}, Ly5/p3;->H1(Ly5/p3;)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/16 v1, 0x8

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method private synthetic g()V
    .locals 1

    .line 1
    iget-object v0, p0, Ly5/p3$c;->a:Ly5/p3;

    .line 2
    .line 3
    invoke-static {v0}, Ly5/p3;->A1(Ly5/p3;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ly4/r;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ly5/p3$c;->h(Ly4/r;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public h(Ly4/r;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "###resp:"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Lcom/auraudio/music/smartplayer/utils/LogPlus;->d(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Ly5/p3$c;->a:Ly5/p3;

    .line 22
    .line 23
    invoke-static {v0}, Ly5/p3;->E1(Ly5/p3;)Landroid/app/Activity;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    new-instance v1, Ly5/r3;

    .line 28
    .line 29
    invoke-direct {v1, p0, p1}, Ly5/r3;-><init>(Ly5/p3$c;Ly4/r;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 33
    .line 34
    .line 35
    return-void
.end method

.method public onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Ly5/p3$c;->a:Ly5/p3;

    .line 5
    .line 6
    invoke-static {p1}, Ly5/p3;->F1(Ly5/p3;)Landroid/app/Activity;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    new-instance p2, Ly5/q3;

    .line 11
    .line 12
    invoke-direct {p2, p0}, Ly5/q3;-><init>(Ly5/p3$c;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1, p2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public onStart()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly5/p3$c;->a:Ly5/p3;

    .line 2
    .line 3
    invoke-static {v0}, Ly5/p3;->C1(Ly5/p3;)Landroid/app/Activity;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ly5/s3;

    .line 8
    .line 9
    invoke-direct {v1, p0}, Ly5/s3;-><init>(Ly5/p3$c;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
