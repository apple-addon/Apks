.class public Ly5/h0$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu4/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly5/h0;->Q1(Lu4/a;)V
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
.field public final synthetic a:Lu4/a;

.field public final synthetic b:Ly5/h0;


# direct methods
.method public constructor <init>(Ly5/h0;Lu4/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ly5/h0$c;->b:Ly5/h0;

    .line 2
    .line 3
    iput-object p2, p0, Ly5/h0$c;->a:Lu4/a;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic b(Ly5/h0$c;Ly4/r;Lu4/a;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Ly5/h0$c;->e(Ly4/r;Lu4/a;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Ly5/h0$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ly5/h0$c;->g()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Ly5/h0$c;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Ly5/h0$c;->f()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic g()V
    .locals 3

    .line 1
    iget-object v0, p0, Ly5/h0$c;->b:Ly5/h0;

    .line 2
    .line 3
    invoke-static {v0}, Ly5/h0;->G1(Ly5/h0;)Landroid/app/Activity;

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
    iget-object v0, p0, Ly5/h0$c;->b:Ly5/h0;

    .line 12
    .line 13
    invoke-static {v0}, Ly5/h0;->H1(Ly5/h0;)Landroid/app/Activity;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 18
    .line 19
    const-string v1, ""

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    invoke-virtual {v0, v1, v2}, Lcom/auraudio/music/Activity/BaseActivity;->showLoaddingDialog(Ljava/lang/String;Z)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ly4/r;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ly5/h0$c;->h(Ly4/r;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic e(Ly4/r;Lu4/a;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ly5/h0$c;->b:Ly5/h0;

    .line 2
    .line 3
    invoke-static {v0}, Ly5/h0;->z1(Ly5/h0;)LK6/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LK6/b;->clearData()V

    .line 8
    .line 9
    .line 10
    new-instance v0, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {p1}, Ly4/r;->b()Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Ly5/h0$c;->b:Ly5/h0;

    .line 20
    .line 21
    invoke-static {v1}, Ly5/h0;->z1(Ly5/h0;)LK6/a;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1, v0}, LK6/b;->addData(Ljava/util/List;)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Ly5/h0$c;->b:Ly5/h0;

    .line 29
    .line 30
    invoke-static {v0}, Ly5/h0;->E1(Ly5/h0;)Landroid/app/Activity;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    instance-of v0, v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 35
    .line 36
    if-eqz v0, :cond_0

    .line 37
    .line 38
    iget-object v0, p0, Ly5/h0$c;->b:Ly5/h0;

    .line 39
    .line 40
    invoke-static {v0}, Ly5/h0;->F1(Ly5/h0;)Landroid/app/Activity;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 45
    .line 46
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 47
    .line 48
    .line 49
    :cond_0
    iget-object v0, p0, Ly5/h0$c;->b:Ly5/h0;

    .line 50
    .line 51
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    if-eqz v0, :cond_2

    .line 56
    .line 57
    iget-object v1, p0, Ly5/h0$c;->b:Ly5/h0;

    .line 58
    .line 59
    invoke-static {v1}, Ly5/h0;->z1(Ly5/h0;)LK6/a;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v1}, LK6/b;->getDatas()Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-eqz v1, :cond_1

    .line 72
    .line 73
    const/16 v1, 0x8

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_1
    const/4 v1, 0x0

    .line 77
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 78
    .line 79
    .line 80
    :cond_2
    if-eqz p2, :cond_3

    .line 81
    .line 82
    invoke-interface {p2, p1}, Lu4/a;->a(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    :cond_3
    return-void
.end method

.method public final synthetic f()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly5/h0$c;->b:Ly5/h0;

    .line 2
    .line 3
    invoke-static {v0}, Ly5/h0;->B1(Ly5/h0;)Landroid/app/Activity;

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
    iget-object v0, p0, Ly5/h0$c;->b:Ly5/h0;

    .line 12
    .line 13
    invoke-static {v0}, Ly5/h0;->C1(Ly5/h0;)Landroid/app/Activity;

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
    iget-object v0, p0, Ly5/h0$c;->b:Ly5/h0;

    .line 23
    .line 24
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    iget-object v1, p0, Ly5/h0$c;->b:Ly5/h0;

    .line 31
    .line 32
    invoke-static {v1}, Ly5/h0;->z1(Ly5/h0;)LK6/a;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {v1}, LK6/b;->getDatas()Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_1

    .line 45
    .line 46
    const/16 v1, 0x8

    .line 47
    .line 48
    goto :goto_0

    .line 49
    :cond_1
    const/4 v1, 0x0

    .line 50
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 51
    .line 52
    .line 53
    :cond_2
    return-void
.end method

.method public h(Ly4/r;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ly5/h0$c;->a:Lu4/a;

    .line 2
    .line 3
    new-instance v1, Ly5/i0;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1, v0}, Ly5/i0;-><init>(Ly5/h0$c;Ly4/r;Lu4/a;)V

    .line 6
    .line 7
    .line 8
    invoke-static {v1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Ly5/k0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ly5/k0;-><init>(Ly5/h0$c;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ly5/h0$c;->a:Lu4/a;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {v0, p1, p2}, Lu4/a;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    new-instance v0, Ly5/j0;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ly5/j0;-><init>(Ly5/h0$c;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Ly5/h0$c;->a:Lu4/a;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Lu4/a;->onStart()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
