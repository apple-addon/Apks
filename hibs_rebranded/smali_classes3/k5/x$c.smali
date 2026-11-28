.class public Lk5/x$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp4/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk5/x;->X1(Lp4/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lp4/c<",
        "Ljava/util/List<",
        "Lt4/w0;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lp4/c;

.field public final synthetic b:Lk5/x;


# direct methods
.method public constructor <init>(Lk5/x;Lp4/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lk5/x$c;->b:Lk5/x;

    .line 2
    .line 3
    iput-object p2, p0, Lk5/x$c;->a:Lp4/c;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic b(Lk5/x$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lk5/x$c;->f()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lk5/x$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lk5/x$c;->g()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Lk5/x$c;Ljava/util/List;Lp4/c;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lk5/x$c;->e(Ljava/util/List;Lp4/c;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic f()V
    .locals 1

    .line 1
    iget-object v0, p0, Lk5/x$c;->b:Lk5/x;

    .line 2
    .line 3
    invoke-static {v0}, Lk5/x;->H1(Lk5/x;)Landroid/app/Activity;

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
    iget-object v0, p0, Lk5/x$c;->b:Lk5/x;

    .line 12
    .line 13
    invoke-static {v0}, Lk5/x;->M1(Lk5/x;)Landroid/app/Activity;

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
    return-void
.end method

.method private synthetic g()V
    .locals 3

    .line 1
    iget-object v0, p0, Lk5/x$c;->b:Lk5/x;

    .line 2
    .line 3
    invoke-static {v0}, Lk5/x;->P1(Lk5/x;)Landroid/app/Activity;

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
    iget-object v0, p0, Lk5/x$c;->b:Lk5/x;

    .line 12
    .line 13
    invoke-static {v0}, Lk5/x;->B1(Lk5/x;)Landroid/app/Activity;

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
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lk5/x$c;->h(Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final synthetic e(Ljava/util/List;Lp4/c;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lk5/x$c;->b:Lk5/x;

    .line 2
    .line 3
    invoke-static {v0}, Lk5/x;->F1(Lk5/x;)LK6/a;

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
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_1

    .line 24
    .line 25
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    check-cast v2, Lt4/w0;

    .line 30
    .line 31
    invoke-virtual {v2}, Lt4/w0;->i()Ljava/lang/Boolean;

    .line 32
    .line 33
    .line 34
    move-result-object v3

    .line 35
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-eqz v3, :cond_0

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    iget-object v1, p0, Lk5/x$c;->b:Lk5/x;

    .line 47
    .line 48
    invoke-static {v1}, Lk5/x;->F1(Lk5/x;)LK6/a;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v1, v0}, LK6/b;->addData(Ljava/util/List;)V

    .line 53
    .line 54
    .line 55
    iget-object v0, p0, Lk5/x$c;->b:Lk5/x;

    .line 56
    .line 57
    invoke-static {v0}, Lk5/x;->N1(Lk5/x;)Landroid/app/Activity;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    instance-of v0, v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 62
    .line 63
    if-eqz v0, :cond_3

    .line 64
    .line 65
    iget-object v0, p0, Lk5/x$c;->b:Lk5/x;

    .line 66
    .line 67
    invoke-static {v0}, Lk5/x;->O1(Lk5/x;)Landroid/app/Activity;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Lcom/auraudio/music/Activity/BaseActivity;

    .line 72
    .line 73
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->dismissLoaddingDialog()V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, Lk5/x$c;->b:Lk5/x;

    .line 77
    .line 78
    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getView()Landroid/view/View;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    if-eqz v0, :cond_3

    .line 83
    .line 84
    iget-object v1, p0, Lk5/x$c;->b:Lk5/x;

    .line 85
    .line 86
    invoke-static {v1}, Lk5/x;->F1(Lk5/x;)LK6/a;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    invoke-virtual {v1}, LK6/b;->getDatas()Ljava/util/List;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-eqz v1, :cond_2

    .line 99
    .line 100
    const/16 v1, 0x8

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_2
    const/4 v1, 0x0

    .line 104
    :goto_1
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 105
    .line 106
    .line 107
    :cond_3
    if-eqz p2, :cond_4

    .line 108
    .line 109
    invoke-interface {p2, p1}, Lp4/c;->a(Ljava/lang/Object;)V

    .line 110
    .line 111
    .line 112
    :cond_4
    return-void
.end method

.method public h(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lt4/w0;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lk5/x$c;->a:Lp4/c;

    .line 2
    .line 3
    new-instance v1, Lk5/A;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1, v0}, Lk5/A;-><init>(Lk5/x$c;Ljava/util/List;Lp4/c;)V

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
    new-instance v0, Lk5/z;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lk5/z;-><init>(Lk5/x$c;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lk5/x$c;->a:Lp4/c;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {v0, p1, p2}, Lp4/c;->onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    new-instance v0, Lk5/y;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lk5/y;-><init>(Lk5/x$c;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lk5/x$c;->a:Lp4/c;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-interface {v0}, Lp4/c;->onStart()V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
