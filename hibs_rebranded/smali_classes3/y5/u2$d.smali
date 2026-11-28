.class public Ly5/u2$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu4/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly5/u2;->B2()V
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
.field public final synthetic a:Ly5/u2;


# direct methods
.method public constructor <init>(Ly5/u2;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly5/u2$d;->a:Ly5/u2;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic b(Ly5/u2$d;Ly4/r;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ly5/u2$d;->e(Ly4/r;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Ly5/u2$d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ly5/u2$d;->g()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic d(Ly5/u2$d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ly5/u2$d;->f()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private synthetic e(Ly4/r;)V
    .locals 4

    .line 1
    iget-object v0, p0, Ly5/u2$d;->a:Ly5/u2;

    .line 2
    .line 3
    invoke-static {v0}, Ly5/u2;->O1(Ly5/u2;)Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Ly5/u2$d;->a:Ly5/u2;

    .line 12
    .line 13
    invoke-static {v0}, Ly5/u2;->c2(Ly5/u2;)LK6/a;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, LK6/b;->clearData()V

    .line 18
    .line 19
    .line 20
    new-instance v0, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-virtual {p1}, Ly4/r;->b()Ljava/util/List;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Ly5/u2$d;->a:Ly5/u2;

    .line 30
    .line 31
    invoke-static {p1}, Ly5/u2;->c2(Ly5/u2;)LK6/a;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1, v0}, LK6/b;->addData(Ljava/util/List;)V

    .line 36
    .line 37
    .line 38
    iget-object p1, p0, Ly5/u2$d;->a:Ly5/u2;

    .line 39
    .line 40
    invoke-static {p1}, Ly5/u2;->P1(Ly5/u2;)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Ly5/u2$d;->a:Ly5/u2;

    .line 44
    .line 45
    invoke-static {p1}, Ly5/u2;->Q1(Ly5/u2;)Landroid/widget/TextView;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    if-eqz p1, :cond_0

    .line 50
    .line 51
    iget-object p1, p0, Ly5/u2$d;->a:Ly5/u2;

    .line 52
    .line 53
    invoke-static {p1}, Ly5/u2;->Q1(Ly5/u2;)Landroid/widget/TextView;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    iget-object v0, p0, Ly5/u2$d;->a:Ly5/u2;

    .line 58
    .line 59
    const v2, 0x7f1306e6

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0, v2}, Landroidx/fragment/app/Fragment;->getString(I)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    iget-object v2, p0, Ly5/u2$d;->a:Ly5/u2;

    .line 67
    .line 68
    invoke-static {v2}, Ly5/u2;->c2(Ly5/u2;)LK6/a;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {v2}, LK6/b;->getItemCount()I

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    const/4 v3, 0x1

    .line 81
    new-array v3, v3, [Ljava/lang/Object;

    .line 82
    .line 83
    aput-object v2, v3, v1

    .line 84
    .line 85
    invoke-static {v0, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 90
    .line 91
    .line 92
    :cond_0
    return-void
.end method

.method private synthetic f()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly5/u2$d;->a:Ly5/u2;

    .line 2
    .line 3
    invoke-static {v0}, Ly5/u2;->O1(Ly5/u2;)Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method private synthetic g()V
    .locals 2

    .line 1
    iget-object v0, p0, Ly5/u2$d;->a:Ly5/u2;

    .line 2
    .line 3
    invoke-static {v0}, Ly5/u2;->O1(Ly5/u2;)Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x1

    .line 8
    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ly4/r;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ly5/u2$d;->h(Ly4/r;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public h(Ly4/r;)V
    .locals 1

    .line 1
    new-instance v0, Ly5/v2;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Ly5/v2;-><init>(Ly5/u2$d;Ly4/r;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 0

    .line 1
    new-instance p1, Ly5/w2;

    .line 2
    .line 3
    invoke-direct {p1, p0}, Ly5/w2;-><init>(Ly5/u2$d;)V

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public onStart()V
    .locals 1

    .line 1
    new-instance v0, Ly5/x2;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Ly5/x2;-><init>(Ly5/u2$d;)V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lcom/auraudio/music/tools/SmartPlayerApplication;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
